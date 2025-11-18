import React from 'react'

export default function AdminLogin() {
  return (
    <div>
        <h2>Admin Login</h2>
      <form>

        <label>UserName</label>
        <input type="text" name='auname' required/>
        <label>Password</label>
        <input type="password" name='apwd' required/>
        

      </form>
    </div>
  )
}
