import React from 'react';
import './Home.css';

const Home = () => {
  return (
    <div className="homepage">
      {/* NAVBAR */}
      <header className="navbar">
        <div className="logo">FDA</div>
        <nav>
          <a href="/">Home</a>
          <div className="dropdown">
            <button className="dropbtn">Register</button>
            <div className="dropdown-content">
              <a href="/register/customer">Customer</a>
              <a href="/register/restaurant">Restaurant</a>
              <a href="/register/delivery">Delivery</a>
              <a href="/register/admin">Admin</a>
            </div>
          </div>
          <a href="/login">Login</a>
        </nav>
      </header>

      {/* HERO SECTION */}
      <section
        className="hero"
        style={{
          backgroundImage:
            'url(https://img.freepik.com/premium-photo/spring-rolls-salad-rolls-fresh-vegetables-white-plate_1150-27380.jpg)',
        }}
      >
        <div className="hero-text">
          <h1>Get Fresh Food Delivered Fast!</h1>
          <p>Your favorite meals from trusted restaurants</p>
        </div>
      </section>

      {/* INFO SECTION */}
      <section className="info">
        <h2>Why Choose FDA?</h2>
        <div className="features">
          <div className="feature-card">
            <h3>Fast Delivery</h3>
            <p>Quick service from top-rated partners.</p>
          </div>
          <div className="feature-card">
            <h3>Mood Notes</h3>
            <p>Feel-good messages with your meal.</p>
          </div>
          <div className="feature-card">
            <h3>Secure Orders</h3>
            <p>Safe, contactless delivery experience.</p>
          </div>
        </div>
      </section>

      {/* FOOTER */}
      <footer className="footer">
        <h3>Contact Us</h3>
        <div className="branches">
          <div className="branch">
            <h4>Head Office</h4>
            <p>795 Fake Ave, USA</p>
          </div>
          <div className="branch">
            <h4>Paris Branch</h4>
            <p>795 Fake Ave, France</p>
          </div>
          <div className="branch">
            <h4>London Branch</h4>
            <p>795 Fake Ave, England</p>
          </div>
          <div className="branch">
            <h4>Venice Branch</h4>
            <p>795 Fake Ave, Italy</p>
          </div>
        </div>
      </footer>
    </div>
  );
};

export default Home;
