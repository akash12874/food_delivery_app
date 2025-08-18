import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';

import Home from './Home';
import Login from './Login';
import RegisterCustomer from './RegisterCustomer';
import RegisterRestaurant from './RegisterRestaurant';
import RegisterDelivery from './RegisterDelivery';
import RegisterAdmin from './RegisterAdmin';
import AdminDashboard from './AdminDashboard';

// import DashboardCustomer from './pages/DashboardCustomer';
// import DashboardRestaurant from './pages/DashboardRestaurant';
// import DashboardDelivery from './pages/DashboardDelivery';
// import DashboardAdmin from './pages/DashboardAdmin';

// import './index.css'; // Only minimal base styles

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Home />} />

        {/* Registration Routes */}
        <Route path="/register/customer" element={<RegisterCustomer />} />
        <Route path="/register/restaurant" element={<RegisterRestaurant />} />
        <Route path="/register/delivery" element={<RegisterDelivery />} />
        <Route path="/register/admin" element={<RegisterAdmin />} /> 

        {/* Login Route */}
        <Route path="/login" element={<Login />} />

        {/* Dashboards */}
        {/* <Route path="/dashboard/customer" element={<DashboardCustomer />} />
        <Route path="/dashboard/restaurant" element={<DashboardRestaurant />} />
        <Route path="/dashboard/delivery" element={<DashboardDelivery />} /> */}
        <Route path="/admin/dashboard" element={<AdminDashboard />} />
      </Routes>
    </Router>
  );
}

export default App;
