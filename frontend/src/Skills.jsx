import { useState, useEffect } from 'react'

function Skills() {
    const [skills, setSkills] = useState([])
    const [name, setName] = useState('')

    useEffect(() => {
        fetchSkills()
    }, [])

    function fetchSkills() {
        fetch('/api/skills')
            .then(r => r.json())
            .then(data => setSkills(data))
    }

    function addSkill() {
        if (!name) return
        fetch('/api/skills', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name })
        }).then(() => {
            setName('')
            fetchSkills()
        })
    }

    return (
        <div>
            <div className="section">
                <h2>Add Skill</h2>
                <input value={name} onChange={e => setName(e.target.value)} placeholder="Skill name" />
                <button onClick={addSkill}>Add</button>
            </div>

            <div className="section">
                <h2>All Skills</h2>
                {skills.length === 0 && <p>No skills yet.</p>}
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                        </tr>
                    </thead>
                    <tbody>
                        {skills.map(s => (
                            <tr key={s.id}>
                                <td>{s.id}</td>
                                <td>{s.name}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    )
}

export default Skills
