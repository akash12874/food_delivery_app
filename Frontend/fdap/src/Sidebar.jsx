import React from 'react';
import './Sidebar.css';

const Sidebar = ({ onSelect }) => {
  return (
    <div className="sidebar">
      <h2 className="sidebar-title">FDAP Admin</h2>
      <ul className="sidebar-list">
        <li onClick={() => onSelect('dashboard')}>Dashboard</li>
        <li onClick={() => onSelect('users')}>User Approvals</li>
        <li onClick={() => onSelect('reviews')}>Review Moderation</li>
        <li onClick={() => onSelect('analytics')}>Analytics</li>
      </ul>
    </div>
  );
};

export default Sidebar;
