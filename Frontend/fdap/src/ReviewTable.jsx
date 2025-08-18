import React from 'react';
import './ReviewTable.css';

const ReviewTable = ({ reviews, onRemove }) => {
  return (
    <div className="review-table">
      <h2>Review Moderation</h2>
      <table>
        <thead>
          <tr>
            <th>User Email</th>
            <th>Role</th>
            <th>Rating</th>
            <th>Comment</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {reviews.map(review => (
            <tr key={review.id}>
              <td>{review.userEmail}</td>
              <td>{review.role}</td>
              <td>{review.rating}</td>
              <td>{review.comment}</td>
              <td>
                <button onClick={() => onRemove(review.id)}>Remove</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default ReviewTable;
