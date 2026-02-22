import React, { useState, useEffect } from 'react';
import { getJobDetails } from '../Services/api';

const JobDetailsModal = ({ job, onClose }) => {
  const [details, setDetails] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchDetails = async () => {
      try {
        const response = await getJobDetails(job);
        setDetails(response);
      } catch (error) {
        console.error('Failed to fetch job details:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchDetails();
  }, [job]);

  const matchPercentage = Math.round((job?.finalScore || 0) * 100);

  return (
    <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50 p-4">
      <div className="bg-white rounded-lg max-w-4xl w-full max-h-[90vh] overflow-y-auto">
        {/* Header */}
        <div className="sticky top-0 bg-white border-b px-6 py-4 flex justify-between items-center">
          <div>
            <h2 className="text-2xl font-bold text-gray-800">{job?.title}</h2>
            <p className="text-gray-600">{job?.company}</p>
          </div>
          <button
            onClick={onClose}
            className="text-gray-500 hover:text-gray-700 text-2xl"
          >
            ×
          </button>
        </div>

        {/* Content */}
        <div className="p-6">
          {loading ? (
            <div className="flex justify-center items-center py-12">
              <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
            </div>
          ) : (
            <>
              {/* Match Score */}
              <div className="mb-6 p-4 bg-gradient-to-r from-blue-50 to-indigo-50 rounded-lg">
                <div className="flex justify-between items-center mb-2">
                  <span className="text-lg font-semibold text-gray-700">Overall Match</span>
                  <span className="text-3xl font-bold text-blue-600">{matchPercentage}%</span>
                </div>
                <div className="w-full bg-gray-200 rounded-full h-4">
                  <div
                    className="bg-blue-600 h-4 rounded-full transition-all"
                    style={{ width: `${matchPercentage}%` }}
                  ></div>
                </div>
              </div>

              {/* AI-Generated Explanation */}
              <div className="mb-6">
                <h3 className="text-xl font-semibold text-gray-800 mb-3">📊 Match Analysis</h3>
                <div className="prose max-w-none text-gray-700 whitespace-pre-line">
                  {details?.detailedExplanation}
                </div>
              </div>

              {/* Skills Breakdown */}
              <div className="grid md:grid-cols-2 gap-6 mb-6">
                {/* Matched Skills */}
                <div>
                  <h3 className="text-lg font-semibold text-gray-800 mb-3">✅ Matching Skills</h3>
                  <div className="flex flex-wrap gap-2">
                    {job?.matchedSkills?.length > 0 ? (
                      job.matchedSkills.map((skill, index) => (
                        <span
                          key={index}
                          className="px-3 py-1 bg-green-100 text-green-700 text-sm rounded-full"
                        >
                          {skill}
                        </span>
                      ))
                    ) : (
                      <p className="text-gray-500 text-sm">No matching skills found</p>
                    )}
                  </div>
                </div>

                {/* Missing Skills */}
                <div>
                  <h3 className="text-lg font-semibold text-gray-800 mb-3">❌ Skills to Develop</h3>
                  <div className="flex flex-wrap gap-2">
                    {job?.missingSkills?.length > 0 ? (
                      job.missingSkills.map((skill, index) => (
                        <span
                          key={index}
                          className="px-3 py-1 bg-red-100 text-red-700 text-sm rounded-full"
                        >
                          {skill}
                        </span>
                      ))
                    ) : (
                      <p className="text-gray-500 text-sm">All skills matched!</p>
                    )}
                  </div>
                </div>
              </div>

              {/* Job Requirements */}
              <div className="border-t pt-6">
                <h3 className="text-xl font-semibold text-gray-800 mb-4">Job Requirements</h3>
                <div className="space-y-3">
                  <div>
                    <span className="font-medium text-gray-700">Experience:</span>
                    <span className="ml-2 text-gray-600">{details?.minimumExperience} years</span>
                  </div>
                  <div>
                    <span className="font-medium text-gray-700">Education:</span>
                    <span className="ml-2 text-gray-600">{details?.minimumEducation}</span>
                  </div>
                  <div>
                    <span className="font-medium text-gray-700">Description:</span>
                    <p className="mt-1 text-gray-600">{details?.jobDescription}</p>
                  </div>
                </div>
              </div>
            </>
          )}
        </div>

        {/* Footer */}
        <div className="sticky bottom-0 bg-gray-50 px-6 py-4 border-t">
          <button
            onClick={onClose}
            className="w-full bg-blue-600 hover:bg-blue-700 text-white font-medium py-3 px-6 rounded-lg transition-colors"
          >
            Close
          </button>
        </div>
      </div>
    </div>
  );
};

export default JobDetailsModal;
