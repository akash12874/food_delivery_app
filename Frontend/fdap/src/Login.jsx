import React, { useState } from 'react';
import axios from 'axios';
import './Login.css';

const Login = () => {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [showPassword, setShowPassword] = useState(false);

  const validateEmail = (email) => {
    const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return re.test(email);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!email || !password) {
      setError('Please enter both email and password.');
      return;
    }

    if (!validateEmail(email)) {
      setError('Please enter a valid email address.');
      return;
    }

    try {
      const response = await axios.post('http://localhost:8080/api/auth/login', {
        email,
        password,
      });

      const { token, role } = response.data;

      // Save token and user role to localStorage
      localStorage.setItem('token', token);
      localStorage.setItem('role', role);

      alert('✅ Login Successful!');

      // Redirect to role-based dashboard
      if (role === 'CUSTOMER') {
        window.location.href = '/customer/dashboard';
      } else if (role === 'RESTAURANT_OWNER') {
        window.location.href = '/restaurant/dashboard';
      } else if (role === 'DELIVERY_AGENT') {
        window.location.href = '/delivery/dashboard';
      } else if (role === 'ADMIN') {
        window.location.href = '/admin/dashboard';
      }

      setError('');
    } catch (err) {
      if (
        err.response &&
        err.response.data &&
        err.response.data.message === 'Your account is not approved by admin. Please wait.'
      ) {
        setError('❌ Your account is not approved by admin. Please wait.');
      } else if (err.response && err.response.data && err.response.data.message) {
        setError(err.response.data.message);
      } else {
        setError('Login failed. Please try again.');
      }
    }
  };

  return (
    <div className="container">
      <form onSubmit={handleSubmit} className="form">
        <h2 style={{ textAlign: 'center', marginBottom: '1rem' }}>🔐 Login</h2>

        {error && <p className="error">{error}</p>}

        <div className="input-group">
          <label>Email</label>
          <input
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            className="input"
            placeholder="Enter your email"
          />
        </div>

        <div className="input-group" style={{ position: 'relative' }}>
          <label>Password</label>
          <input
            type={showPassword ? 'text' : 'password'}
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            className="input"
            placeholder="Enter your password"
            style={{ paddingRight: '50px' }}
          />
          <button
            type="button"
            onClick={() => setShowPassword(!showPassword)}
            className="show-btn"
          >
            {showPassword ? 'Hide' : 'Show'}
          </button>
        </div>

        <button type="submit" className="button">Login</button>
      </form>
    </div>
  );
};

export default Login;
