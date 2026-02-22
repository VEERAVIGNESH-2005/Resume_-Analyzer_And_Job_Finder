import React, { useState } from 'react';
import FileUpload from '../Components/FileUpload';
import LoadingSpinner from '../Components/LoadingSpinner';
import JobCard from '../Components/JobCard';
import JobDetailsModal from '../Components/JobDetailsModal';
import { analyzeResume, getMockJobRecommendations } from '../Services/api';

/**
 * Home Page - Main Job Matching Interface
 * Handles resume upload and displays job recommendations
 */
const Home = () => {
  const [selectedFile, setSelectedFile] = useState(null);
  const [loading, setLoading] = useState(false);
  const [jobs, setJobs] = useState([]);
  const [error, setError] = useState(null);
  const [useMockData, setUseMockData] = useState(false);
  const [selectedJob, setSelectedJob] = useState(null);

  // Handle file selection
  const handleFileSelect = (file) => {
    setSelectedFile(file);
    setError(null);
  };

  // Handle resume analysis
  const handleAnalyze = async () => {
    if (!selectedFile) {
      setError('Please select a resume file');
      return;
    }

    setLoading(true);
    setError(null);
    setJobs([]);

    try {
      let response;
      
      if (useMockData) {
        // Use mock data for testing
        response = await getMockJobRecommendations();
      } else {
        // Call real backend API
        response = await analyzeResume(selectedFile);
      }

      setJobs(response.recommendedJobs || []);
      
      if (!response.recommendedJobs || response.recommendedJobs.length === 0) {
        setError('No matching jobs found. Try updating your resume.');
      }
    } catch (err) {
      console.error('Analysis error:', err);
      setError(
        err.response?.data?.message || 
        'Failed to analyze resume. Please check if the backend is running or enable mock data.'
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100">
      {/* Header */}
      <header className="bg-white shadow-sm">
        <div className="max-w-7xl mx-auto px-4 py-6">
          <h1 className="text-3xl font-bold text-gray-800">
            🎯 AI Resume Analyzer
          </h1>
          <p className="text-gray-600 mt-1">
            Upload your resume and find the best matching jobs
          </p>
        </div>
      </header>

      {/* Main Content */}
      <main className="max-w-7xl mx-auto px-4 py-8">
        {/* Upload Section */}
        <div className="bg-white rounded-lg shadow-md p-6 mb-8">
          <h2 className="text-xl font-semibold text-gray-800 mb-4">
            Upload Your Resume
          </h2>
          
          <FileUpload 
            onFileSelect={handleFileSelect} 
            disabled={loading}
          />

          {/* Mock Data Toggle (for testing) */}
          <div className="mt-4 flex items-center">
            <input
              type="checkbox"
              id="mockData"
              checked={useMockData}
              onChange={(e) => setUseMockData(e.target.checked)}
              className="mr-2"
            />
            <label htmlFor="mockData" className="text-sm text-gray-600">
              Use mock data (for testing without backend)
            </label>
          </div>

          {/* Analyze Button */}
          <button
            onClick={handleAnalyze}
            disabled={!selectedFile || loading}
            className={`mt-6 w-full py-3 px-6 rounded-lg font-medium text-white transition-colors ${
              !selectedFile || loading
                ? 'bg-gray-400 cursor-not-allowed'
                : 'bg-blue-600 hover:bg-blue-700'
            }`}
          >
            {loading ? 'Analyzing...' : 'Analyze Resume'}
          </button>

          {/* Error Message */}
          {error && (
            <div className="mt-4 p-4 bg-red-50 border border-red-200 rounded-lg">
              <p className="text-red-700 text-sm">{error}</p>
            </div>
          )}
        </div>

        {/* Loading State */}
        {loading && <LoadingSpinner />}

        {/* Results Section */}
        {!loading && jobs.length > 0 && (
          <div>
            <div className="mb-6">
              <h2 className="text-2xl font-bold text-gray-800">
                Top {jobs.length} Matching Jobs
              </h2>
              <p className="text-gray-600 mt-1">
                Based on your skills and experience
              </p>
            </div>

            {/* Job Cards Grid */}
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {jobs.map((job) => (
                <JobCard 
                  key={job.jobId} 
                  job={job} 
                  onViewDetails={setSelectedJob}
                />
              ))}
            </div>
          </div>
        )}

        {/* Empty State */}
        {!loading && jobs.length === 0 && !error && (
          <div className="text-center py-12">
            <div className="text-6xl mb-4">📋</div>
            <h3 className="text-xl font-semibold text-gray-700 mb-2">
              No Results Yet
            </h3>
            <p className="text-gray-500">
              Upload your resume to get personalized job recommendations
            </p>
          </div>
        )}
      </main>

      {/* Footer */}
      <footer className="bg-white border-t mt-12">
        <div className="max-w-7xl mx-auto px-4 py-6 text-center text-gray-600 text-sm">
          <p>© 2026 AI Resume Analyzer. Built with React + Spring Boot</p>
        </div>
      </footer>

      {/* Job Details Modal */}
      {selectedJob && (
        <JobDetailsModal 
          job={selectedJob} 
          onClose={() => setSelectedJob(null)} 
        />
      )}
    </div>
  );
};

export default Home;
