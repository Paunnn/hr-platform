import { useState } from 'react'
import './App.css'
import Candidates from './Candidates'
import Skills from './Skills'

function App() {
    const [tab, setTab] = useState('candidates')

    return (
        <div>
            <h1>HR Platform</h1>
            <div className="nav">
                <button className={tab === 'candidates' ? 'active' : ''} onClick={() => setTab('candidates')}>Candidates</button>
                <button className={tab === 'skills' ? 'active' : ''} onClick={() => setTab('skills')}>Skills</button>
            </div>
            {tab === 'candidates' && <Candidates />}
            {tab === 'skills' && <Skills />}
        </div>
    )
}

export default App
