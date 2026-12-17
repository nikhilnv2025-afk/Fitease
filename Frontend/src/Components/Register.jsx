import { useState } from 'react'
import './Login.css'
import './Register.css'

const initialFormData = {
  firstName: '',
  lastName: '',
  email: '',
  password: '',
}

export const Register = () => {
  const [formData, setFormData] = useState(initialFormData)
  const [showPassword, setShowPassword] = useState(false)
  const [submitState, setSubmitState] = useState({ type: '', message: '' })
  const [isSubmitting, setIsSubmitting] = useState(false)

  const handleChange = (event) => {
    const { name, value } = event.target
    setFormData((currentFormData) => ({
      ...currentFormData,
      [name]: value,
    }))
  }

  const handleSubmit = async (event) => {
    event.preventDefault()
    setIsSubmitting(true)
    setSubmitState({ type: '', message: '' })

    try {
      const response = await fetch('/api/auth/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData),
      })

      if (!response.ok) {
        setSubmitState({
          type: 'error',
          message: 'We could not create your account. Please try again.',
        })
        return
      }

      setSubmitState({
        type: 'success',
        message: 'Your account is ready. You can now sign in.',
      })
      setFormData(initialFormData)
    } catch {
      setSubmitState({
        type: 'error',
        message: 'Could not reach the server. Please try again in a moment.',
      })
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <main className="login-page">
      <section className="login-card register-card" aria-label="Create a Fitease account">
        <div className="login-form-panel register-form-panel">
          <a className="login-brand" href="/" aria-label="Fitease home">
            <span className="login-brand-mark" aria-hidden="true">
              <svg viewBox="0 0 32 32" fill="none">
                <path d="M5 18h4l3-8 5 14 3-8h7" />
                <path d="M4 24h24" />
              </svg>
            </span>
            <span>fitease</span>
          </a>

          <div className="login-heading register-heading">
            <p className="login-eyebrow">START YOUR NEXT CHAPTER</p>
            <h1>Create your account</h1>
            <p>A few details to get your wellness journey started.</p>
          </div>

          <form className="login-form register-form" onSubmit={handleSubmit}>
            <div className="register-name-fields">
              <div className="register-field">
                <label htmlFor="register-first-name">First name</label>
                <input
                  autoComplete="given-name"
                  id="register-first-name"
                  name="firstName"
                  onChange={handleChange}
                  placeholder="First name"
                  required
                  value={formData.firstName}
                />
              </div>
              <div className="register-field">
                <label htmlFor="register-last-name">Last name</label>
                <input
                  autoComplete="family-name"
                  id="register-last-name"
                  name="lastName"
                  onChange={handleChange}
                  placeholder="Last name"
                  required
                  value={formData.lastName}
                />
              </div>
            </div>

            <div className="register-field">
              <label htmlFor="register-email">Email address</label>
              <input
                autoComplete="email"
                id="register-email"
                name="email"
                onChange={handleChange}
                placeholder="you@example.com"
                required
                type="email"
                value={formData.email}
              />
            </div>

            <div className="register-field">
              <label htmlFor="register-password">Password</label>
              <div className="login-input-wrap">
                <input
                  autoComplete="new-password"
                  id="register-password"
                  minLength={8}
                  name="password"
                  onChange={handleChange}
                  placeholder="At least 8 characters"
                  required
                  type={showPassword ? 'text' : 'password'}
                  value={formData.password}
                />
                <button
                  aria-label={showPassword ? 'Hide password' : 'Show password'}
                  className="login-password-toggle"
                  onClick={() => setShowPassword((visible) => !visible)}
                  type="button"
                >
                  {showPassword ? 'Hide' : 'Show'}
                </button>
              </div>
            </div>

            <button className="login-submit register-submit" disabled={isSubmitting} type="submit">
              {isSubmitting ? 'Creating account...' : 'Create account'}
              {!isSubmitting && (
                <svg aria-hidden="true" viewBox="0 0 20 20" fill="none">
                  <path d="M4 10h12m-5-5 5 5-5 5" />
                </svg>
              )}
            </button>
            <p
              aria-live="polite"
              className={`register-status register-status-${submitState.type}`}
              role={submitState.type === 'error' ? 'alert' : 'status'}
            >
              {submitState.message}
            </p>
          </form>

          <p className="login-signup register-login-link">
            Already have an account? <a href="/">Sign in</a>
          </p>
          <p className="login-legal">
            By creating an account, you agree to our <a href="/terms">Terms</a> and{' '}
            <a href="/privacy">Privacy Policy</a>.
          </p>
        </div>

        <aside className="login-feature-panel register-feature-panel">
          <div className="login-feature-orbit login-feature-orbit-one" />
          <div className="login-feature-orbit login-feature-orbit-two" />
          <div className="login-feature-content">
            <span className="login-feature-tag">
              <span aria-hidden="true" /> YOUR JOURNEY, YOUR PACE
            </span>
            <h2>Start with one small step.</h2>
            <p>
              Create a routine that fits your life and make progress you can
              feel good about.
            </p>
            <div className="login-feature-stat">
              <span className="login-stat-icon" aria-hidden="true">
                <svg viewBox="0 0 24 24" fill="none">
                  <path d="M12 21s-8-4.4-8-11a4.5 4.5 0 0 1 8-2.8A4.5 4.5 0 0 1 20 10c0 6.6-8 11-8 11Z" />
                  <path d="M8.5 12h2l1.2-2.5 1.8 5 1.2-2.5h1.3" />
                </svg>
              </span>
              <span>
                <strong>Wellness that works for you</strong>
                <small>Build lasting habits, one day at a time.</small>
              </span>
            </div>
          </div>
          <div aria-hidden="true" className="login-feature-decoration">
            <span className="login-decoration-dot login-decoration-dot-one" />
            <span className="login-decoration-dot login-decoration-dot-two" />
            <span className="login-decoration-dot login-decoration-dot-three" />
            <span className="login-decoration-ring" />
          </div>
          <p className="login-feature-footer">A little better, every day.</p>
        </aside>
      </section>
    </main>
  )
}

export default Register
