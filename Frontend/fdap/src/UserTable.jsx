import React, { useState } from "react";
import './UsrTable.css';
import axios from 'axios';

const UserTable = ({ users, fetchPendingUsers }) => {
  const token = localStorage.getItem("token");
  const [rejecting, setRejecting] = useState({}); // Track which users have been rejected

  const handleApprove = async (userId) => {
    try {
      const response = await fetch(`http://localhost:8080/admin/approve/${userId}`, {
        method: "POST",
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });

      if (response.ok) {
        alert("✅ User approved successfully");
        fetchPendingUsers();
      } else if (response.status === 403) {
        alert("❌ Unauthorized. Please log in as admin.");
      } else {
        alert("❌ Failed to approve user.");
      }
    } catch (err) {
      console.error("Error approving:", err);
    }
  };

  // const handleReject = async (email) => {
  //   setRejecting(prev => ({ ...prev, [email]: true }));
  //   try {
  //     const response = await axios.put(
  //       `http://localhost:8080/admin/reject-user/${email}`,
  //       {},
  //       {
  //         headers: {
  //           Authorization: `Bearer ${token}`,
  //         },
  //       }
  //     );
  //     alert(response.data);
  //   } catch (error) {
  //     alert("Rejection failed: " + (error.response?.data || error.message));
  //     setRejecting(prev => ({ ...prev, [email]: false })); // Reset in case of error
  //   } finally {
  //     fetchPendingUsers();
  //   }
  // };
  const handleReject = async (email) => {
  setRejecting(prev => ({ ...prev, [email]: true }));

  try {
    const response = await axios.put(
      `http://localhost:8080/admin/reject-user/${email}`,
      {},
      {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      }
    );

    alert(response.data); // Expecting plain string from backend
  } catch (error) {
    const errorMessage =
      error.response?.data?.message || // JSON { "message": "..." }
      (typeof error.response?.data === 'string' ? error.response?.data : null) || // plain string
      error.message; // Fallback

    alert("❌ Rejection failed: " + errorMessage);
  } finally {
    setRejecting(prev => ({ ...prev, [email]: false }));
    fetchPendingUsers();
  }
};

  return (
    <div className="user-table">
      <h2>Pending Approvals</h2>
      <table>
        <thead>
          <tr>
            <th>Email</th>
            <th>Role</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {users.length === 0 ? (
            <tr>
              <td colSpan="3">✅ No pending users.</td>
            </tr>
          ) : (
            users.map((user) => (
              <tr key={user.id}>
                <td>{user.email}</td>
                <td>{user.role}</td>
                <td>
                  <button onClick={() => handleApprove(user.id)}>Approve</button>
                  <button
                    onClick={() => handleReject(user.email)}
                    disabled={rejecting[user.email]}
                  >
                    {rejecting[user.email] ? "Email Sent" : "Reject"}
                  </button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
};

export default UserTable;