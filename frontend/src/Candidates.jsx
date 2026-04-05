import { useState, useEffect } from 'react'

function Candidates() {
    const [candidates, setCandidates] = useState([])
    const [skills, setSkills] = useState([])
    const [searchName, setSearchName] = useState('')
    const [searchSkill, setSearchSkill] = useState('')

    const [showForm, setShowForm] = useState(false)
    const [editId, setEditId] = useState(null)
    const [name, setName] = useState('')
    const [dob, setDob] = useState('')
    const [phone, setPhone] = useState('')
    const [email, setEmail] = useState('')

    useEffect(() => {
        fetchCandidates()
        fetch('/api/skills').then(r => r.json()).then(setSkills)
    }, [])

    function fetchCandidates() {
        fetch('/api/candidates').then(r => r.json()).then(setCandidates)
    }

    function openAdd() {
        setEditId(null)
        setName('')
        setDob('')
        setPhone('')
        setEmail('')
        setShowForm(true)
    }

    function openEdit(c) {
        setEditId(c.id)
        setName(c.name)
        setDob(c.dateOfBirth || '')
        setPhone(c.contactNumber || '')
        setEmail(c.email)
        setShowForm(true)
    }

    function saveCandidate() {
        const body = { name, dateOfBirth: dob, contactNumber: phone, email }
        const url = editId ? `/api/candidates/${editId}` : '/api/candidates'
        const method = editId ? 'PUT' : 'POST'

        fetch(url, {
            method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        }).then(() => {
            setShowForm(false)
            fetchCandidates()
        })
    }

    function deleteCandidate(id) {
        if (!window.confirm('Delete?')) return
        fetch(`/api/candidates/${id}`, { method: 'DELETE' }).then(fetchCandidates)
    }

    function assignSkill(candidateId, skillId) {
        if (!skillId) return
        fetch(`/api/candidates/${candidateId}/skills/${skillId}`, { method: 'PUT' })
            .then(fetchCandidates)
    }

    function removeSkill(candidateId, skillId) {
        fetch(`/api/candidates/${candidateId}/skills/${skillId}`, { method: 'DELETE' })
            .then(fetchCandidates)
    }

    function search() {
        if (searchName) {
            fetch(`/api/candidates/search?name=${searchName}`).then(r => r.json()).then(setCandidates)
        } else if (searchSkill) {
            fetch(`/api/candidates/by-skills?skills=${searchSkill}`).then(r => r.json()).then(setCandidates)
        } else {
            fetchCandidates()
        }
    }

    return (
        <div>
            <div className="section">
                <h2>Search</h2>
                <input value={searchName} onChange={e => setSearchName(e.target.value)} placeholder="Search by name" />
                <input value={searchSkill} onChange={e => setSearchSkill(e.target.value)} placeholder="Search by skill" />
                <button onClick={search}>Search</button>
                <button onClick={() => { setSearchName(''); setSearchSkill(''); fetchCandidates() }}>Reset</button>
            </div>

            <div className="section">
                <h2>Candidates</h2>
                <button onClick={openAdd}>+ Add Candidate</button>

                {showForm && (
                    <div style={{ margin: '15px 0', padding: '15px', border: '1px solid #ccc', borderRadius: '4px' }}>
                        <h3>{editId ? 'Edit Candidate' : 'New Candidate'}</h3>
                        <div>
                            <input value={name} onChange={e => setName(e.target.value)} placeholder="Full name" />
                            <input type="date" value={dob} onChange={e => setDob(e.target.value)} />
                        </div>
                        <div>
                            <input value={phone} onChange={e => setPhone(e.target.value)} placeholder="Phone" />
                            <input value={email} onChange={e => setEmail(e.target.value)} placeholder="Email" type="email" />
                        </div>
                        <button onClick={saveCandidate}>Save</button>
                        <button onClick={() => setShowForm(false)}>Cancel</button>
                    </div>
                )}

                <table>
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Date of Birth</th>
                            <th>Phone</th>
                            <th>Email</th>
                            <th>Skills</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        {candidates.map(c => (
                            <tr key={c.id}>
                                <td>{c.name}</td>
                                <td>{c.dateOfBirth || '-'}</td>
                                <td>{c.contactNumber || '-'}</td>
                                <td>{c.email}</td>
                                <td>
                                    {c.skills && c.skills.map(s => (
                                        <span key={s.id}>
                                            {s.name} <button onClick={() => removeSkill(c.id, s.id)}>x</button>
                                            {' '}
                                        </span>
                                    ))}
                                    <select defaultValue="" onChange={e => { assignSkill(c.id, e.target.value); e.target.value = '' }}>
                                        <option value="">+ skill</option>
                                        {skills.filter(s => !c.skills.find(cs => cs.id === s.id)).map(s => (
                                            <option key={s.id} value={s.id}>{s.name}</option>
                                        ))}
                                    </select>
                                </td>
                                <td>
                                    <button onClick={() => openEdit(c)}>Edit</button>
                                    <button onClick={() => deleteCandidate(c.id)}>Delete</button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    )
}

export default Candidates
