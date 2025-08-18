import React from 'react';
import './AnalyticsCards.css';

const AnalyticsCards = ({ data }) => {
  return (
    <div className="analytics-cards">
      <div className="card">
        <h3>Total Orders</h3>
        <p>{data.totalOrders}</p>
      </div>
      <div className="card">
        <h3>Total Revenue</h3>
        <p>₹ {data.totalRevenue}</p>
      </div>
      <div className="card">
        <h3>Active Users</h3>
        <p>{data.activeUsers}</p>
      </div>
    </div>
  );
};

export default AnalyticsCards;
