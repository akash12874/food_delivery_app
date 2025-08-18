import React, { useState } from 'react';
import axios from 'axios';
import './RegisterAdmin.css';

const RegisterAdmin = () => {
  const [formData, setFormData] = useState({ name: '', email: '', password: '' });

  const handleChange = e => setFormData({ ...formData, [e.target.name]: e.target.value });

  const handleSubmit = async e => {
    e.preventDefault();
    try {
      const response = await axios.post('http://localhost:8080/api/auth/register/admin', formData);
      console.log('Admin registered successfully:', response.data);
      alert('Admin registered successfully!');
    } catch (error) {
      console.error('Admin registration failed:', error.response?.data || error.message);
      alert('Admin registration failed.');
    }
  };

  return (
    <div className="admin-register-wrapper">
      <form className="admin-register" onSubmit={handleSubmit}>
        <h2>Admin Registration</h2>
        {Object.entries(formData).map(([key, value]) => (
          <input key={key} name={key} value={value} onChange={handleChange} placeholder={key} required />
        ))}
        <button type="submit">Register</button>
      </form>
    </div>
  );
};
export default RegisterAdmin;
