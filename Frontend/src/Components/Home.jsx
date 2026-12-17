import { useEffect, useState } from 'react'
import { apiFetch } from '../api.js'
import './Home.css'

const emptyActivity = {
  activityType: '',
  duration: '',
  caloriesBurned: '',
}

const clearSessionAndRedirect = () => {
  sessionStorage.removeItem('fiteaseToken')
  localStorage.removeItem('fiteaseToken')
  window.location.assign('/')
}

const displayActivityType = (activityType = '') =>
  activityType
    .toLowerCase()
    .split('_')
    .map((word) => word.charAt(0).toUpperCase() + word.slice(1))
    .join(' ')

export const Home = () => {
  const [user, setUser] = useState(null)
  const [activities, setActivities] = useState([])
  const [activityTypes, setActivityTypes] = useState([])
  const [activityForm, setActivityForm] = useState(emptyActivity)
  const [isLoading, setIsLoading] = useState(true)
  const [isSubmitting, setIsSubmitting] = useState(false)
  const [pageError, setPageError] = useState('')
  const [formMessage, setFormMessage] = useState({ type: '', text: '' })

  useEffect(() => {
    let isMounted = true

    const loadDashboard = async () => {
      try {
        const responses = await Promise.all([
          apiFetch('/api/auth/me'),
          apiFetch('/api/activity/mine'),
          apiFetch('/api/activity/types'),
        ])

        if (responses.some((response) => response.status === 401)) {
          clearSessionAndRedirect()
          return
        }

        if (responses.some((response) => !response.ok)) {
          throw new Error('Could not load your dashboard. Please try again.')
        }

        const [currentUser, userActivities, types] = await Promise.all(
          responses.map((response) => response.json()),
        )

        if (!isMounted) return
        setUser(currentUser)
        setActivities(userActivities)
        setActivityTypes(types)
      } catch {
        if (isMounted) {
          setPageError('Could not load your dashboard. Please try again.')
        }
      } finally {
        if (isMounted) setIsLoading(false)
      }
    }

    loadDashboard()
    return () => {
      isMounted = false
    }
  }, [])

  const handleActivityChange = (event) => {
    const { name, value } = event.target
    setActivityForm((current) => ({ ...current, [name]: value }))
  }

  const handleAddActivity = async (event) => {
    event.preventDefault()
    setIsSubmitting(true)
    setFormMessage({ type: '', text: '' })

    try {
      const response = await apiFetch('/api/activity/create', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          activityType: activityForm.activityType,
          duration: Number(activityForm.duration),
          caloriesBurned: Number(activityForm.caloriesBurned),
        }),
      })

      if (response.status === 401) {
        clearSessionAndRedirect()
        return
      }
      if (!response.ok) {
        setFormMessage({ type: 'error', text: 'Could not save this activity. Please try again.' })
        return
      }

      const refreshResponse = await apiFetch('/api/activity/mine')
      if (refreshResponse.status === 401) {
        clearSessionAndRedirect()
        return
      }
      if (!refreshResponse.ok) {
        setFormMessage({
          type: 'error',
          text: 'Your activity was saved, but the activity list could not be refreshed.',
        })
        return
      }

      setActivities(await refreshResponse.json())
      setActivityForm(emptyActivity)
      setFormMessage({ type: 'success', text: 'Activity added to your log.' })
    } catch {
      setFormMessage({
        type: 'error',
        text: 'Could not reach the server. Please try again in a moment.',
      })
    } finally {
      setIsSubmitting(false)
    }
  }

  const handleLogout = () => {
    sessionStorage.removeItem('fiteaseToken')
    localStorage.removeItem('fiteaseToken')
    window.location.assign('/')
  }

  if (isLoading) {
    return (
      <main className="dashboard-page">
        <p className="dashboard-loading" role="status">Loading your Fitease dashboard...</p>
      </main>
    )
  }

  return (
    <main className="dashboard-page">
      <div className="dashboard-shell">
        <header className="dashboard-header">
          <a className="dashboard-brand" href="/home">
            <span className="dashboard-brand-mark" aria-hidden="true">F</span>
            <span>fitease</span>
          </a>
          <button className="dashboard-logout" onClick={handleLogout} type="button">
            Sign out
          </button>
        </header>

        <section className="dashboard-welcome">
          <p className="dashboard-eyebrow">YOUR WELLNESS, YOUR PACE</p>
          <h1>Welcome back, {user?.firstName} {user?.lastName}.</h1>
          <p>Keep showing up for yourself. Every activity counts.</p>
        </section>

        {pageError && (
          <p className="dashboard-error" role="alert">{pageError}</p>
        )}

        <section aria-labelledby="activity-form-heading" className="dashboard-panel">
          <div className="dashboard-section-heading">
            <div>
              <p className="dashboard-eyebrow">MAKE TODAY COUNT</p>
              <h2 id="activity-form-heading">Add an activity</h2>
            </div>
          </div>
          <form className="activity-form" onSubmit={handleAddActivity}>
            <label>
              <span>Activity type</span>
              <select
                name="activityType"
                onChange={handleActivityChange}
                required
                value={activityForm.activityType}
              >
                <option disabled value="">Select an activity type</option>
                {activityTypes.map((activityType) => (
                  <option key={activityType} value={activityType}>
                    {displayActivityType(activityType)}
                  </option>
                ))}
              </select>
            </label>
            <label>
              <span>Duration <small>(minutes)</small></span>
              <input
                min="1"
                name="duration"
                onChange={handleActivityChange}
                placeholder="30"
                required
                step="1"
                type="number"
                value={activityForm.duration}
              />
            </label>
            <label>
              <span>Calories burned <small>(kcal)</small></span>
              <input
                min="0"
                name="caloriesBurned"
                onChange={handleActivityChange}
                placeholder="200"
                required
                step="1"
                type="number"
                value={activityForm.caloriesBurned}
              />
            </label>
            <button className="activity-submit" disabled={isSubmitting || activityTypes.length === 0} type="submit">
              {isSubmitting ? 'Saving...' : 'Add activity'}
            </button>
          </form>
          {formMessage.text && (
            <p className={`activity-form-message activity-form-message-${formMessage.type}`} role="status">
              {formMessage.text}
            </p>
          )}
        </section>

        <section aria-labelledby="activity-log-heading" className="activity-log-section">
          <div className="dashboard-section-heading">
            <div>
              <p className="dashboard-eyebrow">YOUR RECENT MOVEMENT</p>
              <h2 id="activity-log-heading">Activity log</h2>
            </div>
            <span className="activity-count">{activities.length} {activities.length === 1 ? 'activity' : 'activities'}</span>
          </div>

          {activities.length === 0 ? (
            <div className="activity-empty">
              <span aria-hidden="true">+</span>
              <h3>Your activity log is ready</h3>
              <p>Add your first activity above to start tracking your progress.</p>
            </div>
          ) : (
            <div className="activity-list">
              {activities.map((activity) => (
                <article className="activity-card" key={activity.id}>
                    <div className="activity-card-heading">
                      <span aria-hidden="true" className="activity-type-icon">↗</span>
                      <div>
                        <h3>{displayActivityType(activity.activityType)}</h3>
                        <p>{activity.duration} min <span aria-hidden="true">·</span> {activity.caloriesBurned} kcal</p>
                      </div>
                    </div>
                    <div className="activity-recommendations">
                      <h4>Recommendations</h4>
                      {activity.recommendations?.length ? (
                        activity.recommendations.map((recommendation) => (
                          <div className="recommendation-item" key={recommendation.id}>
                            {recommendation.type && (
                              <p className="recommendation-type">{recommendation.type}</p>
                            )}
                            {recommendation.recommendation && <p>{recommendation.recommendation}</p>}
                            {recommendation.suggestion?.length > 0 && (
                              <ul>
                                {recommendation.suggestion.map((suggestion, index) => (
                                  <li key={`${recommendation.id}-suggestion-${index}`}>{suggestion}</li>
                                ))}
                              </ul>
                            )}
                            {recommendation.improvements?.length > 0 && (
                              <ul>
                                {recommendation.improvements.map((improvement, index) => (
                                  <li key={`${recommendation.id}-improvement-${index}`}>{improvement}</li>
                                ))}
                              </ul>
                            )}
                            {recommendation.safety?.length > 0 && (
                              <p className="recommendation-safety">
                                Safety: {recommendation.safety.join(' ')}
                              </p>
                            )}
                          </div>
                        ))
                      ) : (
                        <p className="recommendation-empty">No recommendation is available for this activity yet.</p>
                      )}
                    </div>
                </article>
              ))}
            </div>
          )}
        </section>
      </div>
    </main>
  )
}

export default Home
