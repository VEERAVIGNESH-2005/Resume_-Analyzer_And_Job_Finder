import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link, useLocation } from 'react-router-dom';
import Home from './Pages/Home';
import FitChecker from './Pages/FitChecker';
import './index.css';

/**
 * Navigation Component
 */
function Navigation() {
  const location = useLocation();

  return (
    <nav className="bg-white shadow-md">
      <div className="max-w-7xl mx-auto px-4 py-4">
        <div className="flex items-center justify-between">
          <h1 className="text-2xl font-bold text-indigo-600">Resume Analyzer</h1>
          <div className="flex space-x-4">
            <Link
              to="/"
              className={`px-4 py-2 rounded-lg font-semibold transition ${
                location.pathname === '/'
                  ? 'bg-indigo-600 text-white'
                  : 'text-gray-700 hover:bg-gray-100'
              }`}
            >
              Job Matcher
            </Link>
            <Link
              to="/fit-checker"
              className={`px-4 py-2 rounded-lg font-semibold transition ${
                location.pathname === '/fit-checker'
                  ? 'bg-indigo-600 text-white'
                  : 'text-gray-700 hover:bg-gray-100'
              }`}
            >
              Fit Checker
            </Link>
          </div>
        </div>
      </div>
    </nav>
  );
}

/**
 * Main App Component
 * Entry point for the Resume Analyzer application
 */
function App() {
  return (
    <Router>
      <div className="App">
        <Navigation />
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/fit-checker" element={<FitChecker />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
