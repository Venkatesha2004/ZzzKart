import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import '../css/Login.css';

const Login = () => {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(false);
  const [loading, setLoading] = useState(false);
  
  const { login } = useAuth();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      await login(username, password);
      setSuccess(true);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  if (success) {
    return (
      <div className="login-wrapper">
        <div className="top-bar"></div>
        <div className="login-container">
          <div className="login-card">
            <div className="success-message">
              <h2>Login Successful!</h2>
              <p>Welcome, {username}!</p>
            </div>
          </div>
        </div>
        <div className="bottom-bar"></div>
      </div>
    );
  }

  return (
    <div className="login-wrapper">
      <div className="top-bar"></div>
      <div className="login-container">
        <div className="login-card">
          <div className="branding">
            <div className="logo">
              <span className="logo-z">zz</span>
              <span className="logo-moon">🌙</span>
            </div>
            <h1 className="brand-name">Digital Marketing</h1>
            <p className="tagline">Your Success Awaits</p>
          </div>

          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <input
                type="text"
                id="username"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                required
                placeholder="Username"
                className="form-input"
              />
            </div>
            
            <div className="form-group">
              <input
                type="password"
                id="password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
                placeholder="Password"
                className="form-input"
              />
            </div>

            {error && <div className="error-message">{error}</div>}

            <button type="submit" className="submit-button" disabled={loading}>
              {loading ? 'LOGGING IN...' : 'LOG IN'}
            </button>
          </form>

          <div className="form-links">
            <Link to="/register" className="link-text">Forgot Password?</Link>
            <Link to="/register" className="link-text">Create Account</Link>
          </div>

          <div className="social-icons">
            <a href="#" className="social-icon social-facebook" aria-label="Facebook">f</a>
            <a href="#" className="social-icon social-instagram" aria-label="Instagram">📷</a>
            <a href="#" className="social-icon social-twitter" aria-label="Twitter">🐦</a>
          </div>
        </div>
      </div>
      <div className="bottom-bar">
        <div className="star-decoration">✦</div>
      </div>
    </div>
  );
};

export default Login;

