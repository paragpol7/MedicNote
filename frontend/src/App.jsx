import React, {useEffect, useState} from 'react';
import axios from 'axios';

export default function App(){
  const [pres, setPres] = useState([]);
  useEffect(() => {
    axios.get('http://localhost:8080/api/prescriptions')
      .then(res => setPres(res.data))
      .catch(err => console.error(err));
  }, []);
  return (
    <div style={{padding:20, fontFamily:'Arial'}}>
      <h1>MedicNote — Prescriptions</h1>
      <ul>
        {pres.map(p => (
          <li key={p.id}>
            <strong>{p.id}</strong> — {p.content} <em>({new Date(p.createdAt).toLocaleString()})</em>
          </li>
        ))}
      </ul>
      <p>Open backend (mvn spring-boot:run) and frontend (npm install & npm run dev)</p>
    </div>
  );
}
