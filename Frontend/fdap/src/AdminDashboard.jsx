// AdminDashboard.jsx
import React, { useEffect, useState } from "react";
import Sidebar from "./Sidebar";
import Topbar from "./Topbar";
import AnalyticsCards from "./AnalyticsCards";
import UserTable from "./UserTable";
import ReviewTable from "./ReviewTable";
import "./AdminDashboard.css";

const AdminDashboard = () => {
  const [analytics, setAnalytics] = useState({});
  const [unverifiedUsers, setUnverifiedUsers] = useState([]);
  const [flaggedReviews, setFlaggedReviews] = useState([]);
  const token = localStorage.getItem("token");

  // Helper function to attach headers
  const authHeaders = {
    Authorization: `Bearer ${token}`,
    "Content-Type": "application/json",
  };

  useEffect(() => {
    fetch("http://localhost:8080/admin/analytics", {
      headers: authHeaders,
    })
      .then((res) => res.json())
      .then(setAnalytics);

    fetch("http://localhost:8080/admin/pending-users", {
      headers: authHeaders,
    })
      .then((res) => res.json())
      .then(setUnverifiedUsers);

    fetch("http://localhost:8080/admin/reviews/flagged", {
      headers: authHeaders,
    })
      .then((res) => res.json())
      .then(setFlaggedReviews);
  }, []);

  const handleApprove = (userId) => {
    fetch(`http://localhost:8080/admin/approve/${userId}`, {
      method: "POST",
      headers: authHeaders,
    }).then(() => {
      setUnverifiedUsers((prev) => prev.filter((u) => u.id !== userId));
    });
  };

  const handleReject = (userId) => {
    fetch(`http://localhost:8080/admin/reject/${userId}`, {
      method: "POST",
      headers: authHeaders,
    }).then(() => {
      setUnverifiedUsers((prev) => prev.filter((u) => u.id !== userId));
    });
  };

  const handleDeleteReview = (reviewId) => {
    fetch(`http://localhost:8080/admin/review/${reviewId}`, {
      method: "DELETE",
      headers: authHeaders,
    }).then(() => {
      setFlaggedReviews((prev) => prev.filter((r) => r.id !== reviewId));
    });
  };

  const handleUnflagReview = (reviewId) => {
    fetch(`http://localhost:8080/admin/review/${reviewId}/unflag`, {
      method: "POST",
      headers: authHeaders,
    }).then(() => {
      setFlaggedReviews((prev) => prev.filter((r) => r.id !== reviewId));
    });
  };

  return (
    <div className="admin-dashboard">
      <Sidebar />
      <div className="main-content">
        <Topbar />
        <AnalyticsCards data={analytics} />
        {/* <UserTable
          users={unverifiedUsers}
          onApprove={handleApprove}
          onReject={handleReject}
        /> */}
        <UserTable
  users={unverifiedUsers}
  fetchPendingUsers={() => {
    fetch("http://localhost:8080/admin/pending-users", {
      headers: authHeaders,
    })
      .then((res) => res.json())
      .then(setUnverifiedUsers);
  }}
/>

        <ReviewTable
          reviews={flaggedReviews}
          onDelete={handleDeleteReview}
          onUnflag={handleUnflagReview}
        />
      </div>
    </div>
  );
};

export default AdminDashboard;
