import React, { useState } from 'react';
import axios from 'axios';
import './RegisterDelivery.css';

const RegisterDelivery = () => {
  const [formData, setFormData] = useState({
    name: '', email: '', password: '', vehicleType: '', licenseNumber: '', phoneNumber: ''
  });

  const handleChange = e => setFormData({ ...formData, [e.target.name]: e.target.value });

  const handleSubmit = async e => {
    e.preventDefault();
    try {
      const response = await axios.post('http://localhost:8080/api/auth/register/delivery', formData);
      console.log('Delivery agent registered:', response.data);
      alert('Delivery agent registered successfully!');
    } catch (error) {
      console.error('Delivery registration failed:', error.response?.data || error.message);
      alert('Delivery registration failed.');
    }
  };

  return (
    <div className="delivery-register-wrapper">
      <form className="delivery-register" onSubmit={handleSubmit}>
        <h2>Delivery Agent Registration</h2>
        {Object.entries(formData).map(([key, value]) => (
          <input key={key} name={key} value={value} onChange={handleChange} placeholder={key} required />
        ))}
        <button type="submit">Register</button>
      </form>
    </div>
  );
};

export default RegisterDelivery;
