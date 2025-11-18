//import { useState } from 'react'
//import reactLogo from './assets/react.svg'
//import viteLogo from '/vite.svg'
//import './App.css'

import { BrowserRouter } from "react-router-dom"
import NavBar from "./pages/NavBar"

function App() 
{
  return (
    <div>
    <h1>Student Certification Portal</h1>
    <h2>3rd Year</h2>
    <BrowserRouter>
    <NavBar/>
    </BrowserRouter>
    </div>
  )
}

export default App
