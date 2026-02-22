import React from 'react';

/**
 * JobCard Component
 * Displays a single job recommendation with match score, skills, and details
 */
const JobCard = ({ job, onViewDetails }) => {
  // Calculate match percentage (finalScore is 0-1, convert to 0-100)
  const matchPercentage = Math.round((job?.finalScore || 0) * 100);

  // Determine color based on match percentage
  const getMatchColor = (percentage) => {
    if (percentage >= 80) return 'bg-green-500';
    if (percentage >= 60) return 'bg-yellow-500';
    return 'bg-orange-500';
  };

  return (
    <div className="bg-white rounded-lg shadow-md p-6 hover:shadow-lg transition-shadow">
      {/* Job Title & Company */}
      <div className="mb-4">
        <h3 className="text-xl font-semibold text-gray-800">{job?.title || 'Untitled Position'}</h3>
        <p className="text-gray-600">{job?.company || 'Company Not Listed'}</p>
        {job?.location && (
          <p className="text-sm text-gray-500 mt-1">📍 {job.location}</p>
        )}
      </div>

      {/* Match Percentage with Progress Bar */}
      <div className="mb-4">
        <div className="flex justify-between items-center mb-2">
          <span className="text-sm font-medium text-gray-700">Match Score</span>
          <span className="text-lg font-bold text-gray-800">{matchPercentage}%</span>
        </div>
        <div className="w-full bg-gray-200 rounded-full h-3">
          <div
            className={`h-3 rounded-full ${getMatchColor(matchPercentage)} transition-all`}
            style={{ width: `${matchPercentage}%` }}
          ></div>
        </div>
      </div>

      {/* Matching Skills */}
      {job?.matchedSkills?.length > 0 && (
        <div className="mb-4">
          <p className="text-sm font-medium text-gray-700 mb-2">✅ Matching Skills</p>
          <div className="flex flex-wrap gap-2">
            {job.matchedSkills.map((skill, index) => (
              <span
                key={index}
                className="px-3 py-1 bg-green-100 text-green-700 text-xs rounded-full"
              >
                {skill}
              </span>
            ))}
          </div>
        </div>
      )}

      {/* Missing Skills */}
      {job?.missingSkills?.length > 0 && (
        <div className="mb-4">
          <p className="text-sm font-medium text-gray-700 mb-2">❌ Missing Skills</p>
          <div className="flex flex-wrap gap-2">
            {job.missingSkills.map((skill, index) => (
              <span
                key={index}
                className="px-3 py-1 bg-red-100 text-red-700 text-xs rounded-full"
              >
                {skill}
              </span>
            ))}
          </div>
        </div>
      )}

      {/* Suitability Status */}
      {job?.suitabilityStatus && (
        <div className="mb-4">
          <span className="text-sm text-gray-600">
            Status: <span className="font-medium">{job.suitabilityStatus}</span>
          </span>
        </div>
      )}

      {/* View Details Button */}
      <button 
        onClick={() => onViewDetails(job)}
        className="w-full bg-blue-600 hover:bg-blue-700 text-white font-medium py-2 px-4 rounded-lg transition-colors"
      >
        View Details
      </button>
    </div>
  );
};

export default JobCard;
