import React from 'react'
import { Routes,Route } from 'react-router-dom';
import AdminLogin from './AdminLogin';

export default function NavBar() {
  return (
    <div>
      <Routes>
        <Route path="/" element={<h2>Home Page</h2>}   />
        <Route path="/about" element={<h2>About Page</h2>}  />
        <Route path="/contact" element={<h2>Contact Page</h2>}   />
        <Route path="/search" element={<h3>Search Page</h3>}   />
        <Route path="adminlogin" element={<AdminLogin/>}   />

        <Route path="*" element={<h3>Page Not Found</h3>}  />

      </Routes>
    </div>
  )
}
