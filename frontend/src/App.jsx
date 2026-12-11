import { useEffect, useState } from 'react'
import { Activity, Boxes, GitBranch, Rocket, RefreshCw, Plus, Trash2, CheckCircle2, XCircle, Server } from 'lucide-react'

const api = async (url, options={}) => {
  const response = await fetch(url, { headers: {'Content-Type':'application/json'}, ...options })
  if (!response.ok) {
    const message = await response.text()
    throw new Error(message || `Request failed: ${response.status}`)
  }
  if (response.status === 204) return null
  return response.json()
}

export default function App() {
  const [projects,setProjects] = useState([])
  const [metrics,setMetrics] = useState(null)
  const [pipelines,setPipelines] = useState([])
  const [deployments,setDeployments] = useState([])
  const [error,setError] = useState('')
  const [busy,setBusy] = useState(false)
  const [form,setForm] = useState({name:'',repositoryUrl:'',description:'',environment:'DEVELOPMENT'})
  const [deployment,setDeployment] = useState({projectId:'',environment:'STAGING',version:'v1.0.0'})

  async function refresh() {
    setError('')
    try {
      const [p,m,pl,d] = await Promise.all([
        api('/api/projects'), api('/api/dashboard'), api('/api/pipelines'), api('/api/deployments')
      ])
      setProjects(p); setMetrics(m); setPipelines(pl); setDeployments(d)
      if (!deployment.projectId && p.length) setDeployment(v=>({...v,projectId:String(p[0].id)}))
    } catch(e) { setError('Backend se connect nahi ho pa raha. Pehle Spring Boot backend start karo. ' + e.message) }
  }
  useEffect(()=>{ refresh() }, [])

  async function addProject(e) {
    e.preventDefault(); setBusy(true)
    try {
      await api('/api/projects',{method:'POST',body:JSON.stringify(form)})
      setForm({name:'',repositoryUrl:'',description:'',environment:'DEVELOPMENT'})
      await refresh()
    } catch(e) { setError(e.message) } finally { setBusy(false) }
  }
  async function removeProject(id) {
    if (!confirm('Delete this project?')) return
    try { await api(`/api/projects/${id}`,{method:'DELETE'}); await refresh() }
    catch(e) { setError(e.message) }
  }
  async function trigger(id) {
    try { await api(`/api/pipelines/trigger/${id}`,{method:'POST'}); await refresh() }
    catch(e) { setError(e.message) }
  }
  async function createDeployment(e) {
    e.preventDefault()
    try {
      await api('/api/deployments',{method:'POST',body:JSON.stringify({...deployment,projectId:Number(deployment.projectId)})})
      await refresh()
    } catch(e) { setError(e.message) }
  }

  return <div className="app-shell">
    <aside className="sidebar">
      <div className="brand"><div className="brand-icon"><Activity size={22}/></div><div><b>DevOpsPilot</b><small>DELIVERY CONTROL</small></div></div>
      <div className="nav-label">WORKSPACE</div>
      <a className="nav-item active"><Boxes size={18}/> Overview</a>
      <a className="nav-item"><GitBranch size={18}/> Projects & Pipelines</a>
      <a className="nav-item"><Rocket size={18}/> Deployments</a>
      <div className="sidebar-bottom"><span className="status-dot"/> Local environment <small>Demo mode</small></div>
    </aside>
    <main className="main">
      <header className="topbar"><div><span className="crumb">Workspace /</span> Overview</div><button className="refresh" onClick={refresh}><RefreshCw size={15}/> Refresh data</button></header>
      <section className="welcome"><div><div className="eyebrow">DEVOPSPILOT · DELIVERY INTELLIGENCE</div><h1>Deployment overview</h1><p>Track your projects, pipeline runs and release activity in one place.</p></div><div className="live-pill"><span className="status-dot"/> SYSTEM ONLINE</div></section>
      {error && <div className="error">{error}</div>}
      <section className="stats">
        <Stat icon={<Boxes/>} label="Total projects" value={metrics?.totalProjects ?? '—'} note="Registered projects"/>
        <Stat icon={<GitBranch/>} label="Pipeline runs" value={metrics?.totalPipelines ?? '—'} note="Simulated executions"/>
        <Stat icon={<CheckCircle2/>} label="Successful runs" value={metrics?.successfulPipelines ?? '—'} note="Passed demo runs"/>
        <Stat icon={<Rocket/>} label="Deployments" value={metrics?.totalDeployments ?? '—'} note="Recorded releases"/>
      </section>
      <div className="content-grid">
        <section className="panel">
          <div className="panel-heading"><div><h2>Project registry</h2><p>Connect a repository to your workspace.</p></div><span className="count">{projects.length} PROJECTS</span></div>
          <form className="project-form" onSubmit={addProject}>
            <input required placeholder="Project name" value={form.name} onChange={e=>setForm({...form,name:e.target.value})}/>
            <input placeholder="GitHub repository URL" value={form.repositoryUrl} onChange={e=>setForm({...form,repositoryUrl:e.target.value})}/>
            <input placeholder="Short description" value={form.description} onChange={e=>setForm({...form,description:e.target.value})}/>
            <select value={form.environment} onChange={e=>setForm({...form,environment:e.target.value})}><option>DEVELOPMENT</option><option>STAGING</option><option>PRODUCTION</option></select>
            <button className="primary" disabled={busy}><Plus size={16}/> Add project</button>
          </form>
          <div className="project-list">{projects.length===0?<div className="empty"><Server size={25}/><b>No projects yet</b><span>Add your first project using the form above.</span></div>:projects.map(p=><div className="project-row" key={p.id}><div className="project-avatar">{p.name.slice(0,1).toUpperCase()}</div><div className="project-info"><b>{p.name}</b><span>{p.repositoryUrl || 'Repository URL not added'}</span></div><span className="env">{p.environment}</span><button className="icon-button" title="Delete project" onClick={()=>removeProject(p.id)}><Trash2 size={16}/></button><button className="small-button" onClick={()=>trigger(p.id)}>Run pipeline</button></div>)}</div>
        </section>
        <section className="panel">
          <div className="panel-heading"><div><h2>Recent pipeline runs</h2><p>Latest build and test simulations.</p></div></div>
          <div className="table-wrap"><table><thead><tr><th>PROJECT</th><th>STATUS</th><th>DURATION</th></tr></thead><tbody>
            {pipelines.slice().reverse().slice(0,7).map(r=><tr key={r.id}><td>{r.projectName}<small>{r.commitMessage}</small></td><td><Status value={r.status}/></td><td>{r.durationSeconds}s</td></tr>)}
            {pipelines.length===0&&<tr><td colSpan="3" className="muted">No pipeline runs yet.</td></tr>}
          </tbody></table></div>
          <div className="divider"/>
          <div className="panel-heading compact"><div><h2>Record deployment</h2><p>Save a release event in the deployment history.</p></div></div>
          <form className="deploy-form" onSubmit={createDeployment}>
            <select required value={deployment.projectId} onChange={e=>setDeployment({...deployment,projectId:e.target.value})}><option value="">Select project</option>{projects.map(p=><option key={p.id} value={p.id}>{p.name}</option>)}</select>
            <select value={deployment.environment} onChange={e=>setDeployment({...deployment,environment:e.target.value})}><option>STAGING</option><option>PRODUCTION</option><option>DEVELOPMENT</option></select>
            <input required value={deployment.version} onChange={e=>setDeployment({...deployment,version:e.target.value})} placeholder="Version e.g. v1.0.0"/>
            <button className="primary" disabled={!projects.length}><Rocket size={15}/> Record release</button>
          </form>
          <div className="deployment-list">{deployments.slice().reverse().slice(0,4).map(d=><div className="deployment-row" key={d.id}><div><b>{d.projectName}</b><span>{d.environment} · {d.version}</span></div><Status value={d.status}/></div>)}</div>
        </section>
      </div>
      <footer>DevOpsPilot · Portfolio project · Local demo mode · Built with Java & Spring Boot</footer>
    </main>
  </div>
}
function Stat({icon,label,value,note}) { return <div className="stat-card"><div className="stat-top"><span>{label}</span><i>{icon}</i></div><strong>{value}</strong><small>{note}</small></div> }
function Status({value}) { return <span className={`status ${value==='SUCCESS'?'success':'failed'}`}>{value==='SUCCESS'?<CheckCircle2 size={13}/>:<XCircle size={13}/>} {value}</span> }
