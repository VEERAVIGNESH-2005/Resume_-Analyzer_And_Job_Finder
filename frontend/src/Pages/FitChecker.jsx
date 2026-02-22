import { useState } from 'react';
import { checkResumeFit } from '../Services/Api';

const FitChecker = () => {
  const [file, setFile] = useState(null);
  const [role, setRole] = useState('');
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');

  const handleFileChange = (e) => {
    setFile(e.target.files[0]);
    setError('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (!file || !role) {
      setError('Please upload a resume and enter a job role');
      return;
    }

    setLoading(true);
    setError('');
    setResult(null);

    try {
      const data = await checkResumeFit(file, role);
      setResult(data);
    } catch (err) {
      setError(err.response?.data || 'Failed to analyze resume');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100 py-12 px-4">
      <div className="max-w-7xl mx-auto">
        <h1 className="text-4xl font-bold text-center text-gray-800 mb-8">
          Resume Fit Checker
        </h1>

        {/* Upload Form */}
        <div className="bg-white rounded-lg shadow-lg p-8 mb-8">
          <form onSubmit={handleSubmit} className="space-y-6">
            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                Upload Resume (PDF/DOCX)
              </label>
              <input
                type="file"
                accept=".pdf,.docx"
                onChange={handleFileChange}
                className="block w-full text-sm text-gray-500 file:mr-4 file:py-2 file:px-4 file:rounded-full file:border-0 file:text-sm file:font-semibold file:bg-indigo-50 file:text-indigo-700 hover:file:bg-indigo-100"
              />
            </div>

            <div>
              <label className="block text-sm font-medium text-gray-700 mb-2">
                Job Role
              </label>
              <input
                type="text"
                value={role}
                onChange={(e) => setRole(e.target.value)}
                placeholder="e.g., Java Developer, React Developer"
                className="w-full px-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-indigo-500 focus:border-transparent"
              />
            </div>

            {error && (
              <div className="bg-red-50 border border-red-200 text-red-700 px-4 py-3 rounded">
                {error}
              </div>
            )}

            <button
              type="submit"
              disabled={loading}
              className="w-full bg-indigo-600 text-white py-3 px-6 rounded-lg font-semibold hover:bg-indigo-700 disabled:bg-gray-400 disabled:cursor-not-allowed transition"
            >
              {loading ? 'Analyzing...' : 'Check Fit'}
            </button>
          </form>
        </div>

        {/* Results */}
        {result && (
          <div className="space-y-6">
            {/* Fit Score */}
            <div className="bg-white rounded-lg shadow-lg p-8">
              <div className="text-center">
                <div className="text-6xl font-bold text-indigo-600 mb-2">
                  {result.fitScore}%
                </div>
                <div className={`text-2xl font-semibold mb-4 ${
                  result.decision === 'Strong Fit' ? 'text-green-600' :
                  result.decision === 'Moderate Fit' ? 'text-yellow-600' :
                  'text-red-600'
                }`}>
                  {result.decision}
                </div>
                <p className="text-gray-600">{result.explanation}</p>
              </div>

              <div className="grid md:grid-cols-2 gap-6 mt-8">
                <div>
                  <h3 className="font-semibold text-green-700 mb-2">✓ Matched Skills</h3>
                  <div className="flex flex-wrap gap-2">
                    {result.matchedSkills.map((skill, i) => (
                      <span key={i} className="bg-green-100 text-green-800 px-3 py-1 rounded-full text-sm">
                        {skill}
                      </span>
                    ))}
                  </div>
                </div>
                <div>
                  <h3 className="font-semibold text-red-700 mb-2">✗ Missing Skills</h3>
                  <div className="flex flex-wrap gap-2">
                    {result.missingSkills.map((skill, i) => (
                      <span key={i} className="bg-red-100 text-red-800 px-3 py-1 rounded-full text-sm">
                        {skill}
                      </span>
                    ))}
                  </div>
                </div>
              </div>
            </div>

            {/* Recommendations */}
            {result.recommendations && (
              <>
                {/* Courses */}
                <div className="bg-white rounded-lg shadow-lg p-8">
                  <h2 className="text-2xl font-bold text-gray-800 mb-6">📚 Recommended Courses</h2>
                  <div className="grid md:grid-cols-3 gap-6">
                    {result.recommendations.courses.map((course, i) => (
                      <div key={i} className="border border-gray-200 rounded-lg p-4 hover:shadow-md transition">
                        <h3 className="font-semibold text-lg mb-2">{course.title}</h3>
                        <p className="text-sm text-gray-600 mb-2">{course.platform} • {course.duration}</p>
                        <p className="text-sm text-gray-700 mb-4">{course.description}</p>
                        <a
                          href={course.url}
                          target="_blank"
                          rel="noopener noreferrer"
                          className="inline-block bg-indigo-600 text-white px-4 py-2 rounded text-sm hover:bg-indigo-700"
                        >
                          Enroll Now →
                        </a>
                      </div>
                    ))}
                  </div>
                </div>

                {/* Projects */}
                <div className="bg-white rounded-lg shadow-lg p-8">
                  <h2 className="text-2xl font-bold text-gray-800 mb-6">🛠️ Projects to Build</h2>
                  <div className="space-y-4">
                    {result.recommendations.projects.map((project, i) => (
                      <div key={i} className="border border-gray-200 rounded-lg p-4">
                        <h3 className="font-semibold text-lg mb-2">{project.title}</h3>
                        <p className="text-gray-700 mb-3">{project.description}</p>
                        <div className="flex flex-wrap gap-2 mb-3">
                          {project.technologies.map((tech, j) => (
                            <span key={j} className="bg-blue-100 text-blue-800 px-2 py-1 rounded text-xs">
                              {tech}
                            </span>
                          ))}
                        </div>
                        <div className="bg-yellow-50 border-l-4 border-yellow-400 p-3">
                          <p className="text-sm text-gray-700">
                            <strong>Why this helps:</strong> {project.whyThisHelps}
                          </p>
                        </div>
                      </div>
                    ))}
                  </div>
                </div>

                {/* Certifications */}
                <div className="bg-white rounded-lg shadow-lg p-8">
                  <h2 className="text-2xl font-bold text-gray-800 mb-6">🏆 Certifications</h2>
                  <div className="grid md:grid-cols-3 gap-6">
                    {result.recommendations.certifications.map((cert, i) => (
                      <div key={i} className="border border-gray-200 rounded-lg p-4 hover:shadow-md transition">
                        <h3 className="font-semibold text-lg mb-2">{cert.name}</h3>
                        <p className="text-sm text-gray-600 mb-2">{cert.provider} • {cert.level}</p>
                        <p className="text-sm text-gray-700 mb-4">{cert.description}</p>
                        <a
                          href={cert.url}
                          target="_blank"
                          rel="noopener noreferrer"
                          className="inline-block bg-green-600 text-white px-4 py-2 rounded text-sm hover:bg-green-700"
                        >
                          Register →
                        </a>
                      </div>
                    ))}
                  </div>
                </div>

                {/* Learning Path */}
                <div className="bg-white rounded-lg shadow-lg p-8">
                  <h2 className="text-2xl font-bold text-gray-800 mb-6">🎯 Learning Path</h2>
                  <p className="text-gray-600 mb-4">
                    Estimated Time: <strong>{result.recommendations.learningPath.estimatedTime}</strong>
                  </p>
                  <ol className="space-y-3">
                    {result.recommendations.learningPath.steps.map((step, i) => (
                      <li key={i} className="flex items-start">
                        <span className="bg-indigo-600 text-white rounded-full w-8 h-8 flex items-center justify-center mr-3 flex-shrink-0">
                          {i + 1}
                        </span>
                        <span className="text-gray-700 pt-1">{step}</span>
                      </li>
                    ))}
                  </ol>
                </div>
              </>
            )}
          </div>
        )}
      </div>
    </div>
  );
};

export default FitChecker;
