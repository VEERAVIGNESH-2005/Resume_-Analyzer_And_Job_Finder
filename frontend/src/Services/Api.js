import axios from 'axios';

// Base API URL - change this to your backend URL
const API_BASE_URL = 'http://localhost:8080/api';

// Create axios instance with default config
const apiClient = axios.create({
  baseURL: API_BASE_URL,
});

/**
 * Upload resume and get job recommendations
 * @param {File} file - Resume file (PDF/DOCX)
 * @returns {Promise} - API response with recommended jobs
 */
/**
 * Normalize backend response to match UI expectations
 */
const normalizeJobData = (job) => ({
  // Frontend fields (normalized)
  jobId: job.jobId,
  title: job.jobTitle || job.title,
  company: job.company || 'Company Name Not Mentioned',
  location: job.location || 'Location Not Specified',
  finalScore: job.finalScore,
  matchedSkills: job.matchingSkills || job.matchedSkills || [],
  missingSkills: job.missingSkills || [],
  experienceMatch: job.experienceMatchScore >= 0.5,
  educationMatch: job.educationMatchScore >= 0.5,
  suitabilityStatus: job.finalScore >= 0.8 ? 'Highly Suitable' : 
                     job.finalScore >= 0.6 ? 'Suitable' : 'Moderately Suitable',
  
  // Keep original backend fields for API calls
  jobTitle: job.jobTitle,
  jobDescription: job.jobDescription,
  jobType: job.jobType,
  requiredSkills: job.requiredSkills,
  minimumExperienceYears: job.minimumExperienceYears,
  minimumEducationLevel: job.minimumEducationLevel,
  semanticScore: job.semanticScore,
  skillMatchScore: job.skillMatchScore,
  experienceMatchScore: job.experienceMatchScore,
  educationMatchScore: job.educationMatchScore,
  matchingSkills: job.matchingSkills || job.matchedSkills || []
});

export const analyzeResume = async (file) => {
  const formData = new FormData();
  formData.append('file', file);

  try {
    const response = await apiClient.post('/match', formData);
    
    console.log('🔍 Raw Backend Response:', response.data);
    console.log('📋 First Job (if exists):', response.data.recommendedJobs?.[0]);
    
    const jobs = response.data.recommendedJobs || [];
    const normalized = jobs.map(normalizeJobData);
    
    console.log('✅ Normalized Data:', { recommendedJobs: normalized });
    
    return {
      recommendedJobs: normalized
    };
  } catch (error) {
    console.error('❌ API Error:', error);
    throw error;
  }
};

/**
 * Check resume fit for a specific role
 * @param {File} file - Resume file (PDF/DOCX)
 * @param {string} role - Job role name
 * @returns {Promise} - Fit analysis with recommendations
 */
export const checkResumeFit = async (file, role) => {
  const formData = new FormData();
  formData.append('file', file);
  formData.append('role', role);

  try {
    const response = await apiClient.post('/fit-checker', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    });
    return response.data;
  } catch (error) {
    console.error('❌ Fit Checker Error:', error);
    throw error;
  }
};

/**
 * Get detailed job analysis
 * @param {Object} job - Job object (contains both normalized and original backend fields)
 * @returns {Promise} - Detailed job analysis with LLM-generated explanation
 */
export const getJobDetails = async (job) => {
  try {
    console.log('Sending to backend:', job);
    const response = await apiClient.post('/job-details', job);
    console.log('Received from backend:', response.data);
    return response.data;
  } catch (error) {
    console.error('Job Details Error:', error);
    throw error;
  }
};

/**
 * Mock API response for testing without backend
 */
export const getMockJobRecommendations = () => {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve({
        recommendedJobs: [
          {
            jobId: 'J001',
            title: 'Senior Full Stack Developer',
            company: 'Tech Corp',
            location: 'San Francisco, CA',
            finalScore: 0.92,
            matchedSkills: ['React', 'Node.js', 'MongoDB', 'REST APIs', 'Git'],
            missingSkills: ['Docker', 'Kubernetes'],
            experienceMatch: true,
            educationMatch: true,
            suitabilityStatus: 'Highly Suitable',
          },
          {
            jobId: 'J002',
            title: 'Frontend Developer',
            company: 'StartupXYZ',
            location: 'Remote',
            finalScore: 0.85,
            matchedSkills: ['React', 'JavaScript', 'CSS', 'HTML'],
            missingSkills: ['TypeScript', 'Next.js', 'Testing'],
            experienceMatch: true,
            educationMatch: true,
            suitabilityStatus: 'Suitable',
          },
          {
            jobId: 'J003',
            title: 'Backend Engineer',
            company: 'Enterprise Inc',
            location: 'New York, NY',
            finalScore: 0.78,
            matchedSkills: ['Node.js', 'MongoDB', 'REST APIs'],
            missingSkills: ['PostgreSQL', 'Redis', 'Microservices'],
            experienceMatch: true,
            educationMatch: false,
            suitabilityStatus: 'Suitable',
          },
          {
            jobId: 'J004',
            title: 'React Developer',
            company: 'Digital Agency',
            location: 'Austin, TX',
            finalScore: 0.72,
            matchedSkills: ['React', 'JavaScript', 'Git'],
            missingSkills: ['Redux', 'GraphQL', 'Jest'],
            experienceMatch: false,
            educationMatch: true,
            suitabilityStatus: 'Moderately Suitable',
          },
          {
            jobId: 'J005',
            title: 'Software Engineer',
            company: 'Innovation Labs',
            location: 'Seattle, WA',
            finalScore: 0.68,
            matchedSkills: ['JavaScript', 'Git', 'REST APIs'],
            missingSkills: ['Python', 'AWS', 'CI/CD', 'Agile'],
            experienceMatch: true,
            educationMatch: true,
            suitabilityStatus: 'Moderately Suitable',
          },
        ],
      });
    }, 2000); // Simulate 2s API delay
  });
};
