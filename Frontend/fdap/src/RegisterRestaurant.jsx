import React, { useState } from 'react';
import axios from 'axios';

const RegisterRestaurant = () => {
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    password: '',
    restaurantName: '',
    location: '',
    contactNumber: '',
    openingHours: '',
  });

  const [logoImage, setLogoImage] = useState(null);
  const [menuImage, setMenuImage] = useState(null);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleFileChange = (e) => {
    const { name, files } = e.target;
    if (name === 'logoImage') setLogoImage(files[0]);
    else if (name === 'menuImage') setMenuImage(files[0]);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const payload = new FormData();
    payload.append('request', new Blob([JSON.stringify(formData)], { type: 'application/json' }));
    if (logoImage) payload.append('logoImage', logoImage);
    if (menuImage) payload.append('menuImage', menuImage);

    try {
      const response = await axios.post('http://localhost:8080/api/auth/register/restaurant', payload, {
        headers: { 'Content-Type': 'multipart/form-data' }
      });
      alert('Registration successful: ' + response.data.message);
    } catch (err) {
      const msg = err.response?.data?.message || JSON.stringify(err.response?.data || err.message);
      alert('Error: ' + msg);
    }
  };

  return (
    <form onSubmit={handleSubmit} encType="multipart/form-data">
      <input name="name" placeholder="Full Name" onChange={handleChange} required />
      <input name="email" type="email" placeholder="Email" onChange={handleChange} required />
      <input name="password" type="password" placeholder="Password" onChange={handleChange} required />
      <input name="restaurantName" placeholder="Restaurant Name" onChange={handleChange} required />
      <input name="location" placeholder="Location" onChange={handleChange} required />
      <input name="contactNumber" placeholder="Contact Number" onChange={handleChange} required />
      <input name="openingHours" placeholder="Opening Hours" onChange={handleChange} required />
      <input type="file" name="logoImage" onChange={handleFileChange} />
      <input type="file" name="menuImage" onChange={handleFileChange} />
      <button type="submit">Register</button>
    </form>
  );
};

export default RegisterRestaurant;
