import { useState } from 'react'
import './Login.css'

export const Login = () => {
  const [showPassword, setShowPassword] = useState(false)
  const [notice, setNotice] = useState('')
  const [isSubmitting, setIsSubmitting] = useState(false)

  const handleSubmit = async (event) => {
    event.preventDefault()
    setIsSubmitting(true)
    setNotice('')

    const formData = new FormData(event.currentTarget)
    try {
      const response = await fetch('/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          email: formData.get('email'),
          password: formData.get('password'),
        }),
      })

      if (!response.ok) {
        setNotice(response.status === 401
          ? 'Email or password is incorrect.'
          : 'We could not sign you in. Please try again.')
        return
      }

      const session = await response.json()
      if (!session.token) {
        setNotice('The server did not return a valid sign-in session.')
        return
      }

      sessionStorage.removeItem('fiteaseToken')
      localStorage.removeItem('fiteaseToken')
      const storage = formData.get('remember') ? localStorage : sessionStorage
      storage.setItem('fiteaseToken', session.token)
      window.location.assign('/home')
    } catch {
      setNotice('Could not reach the server. Please try again in a moment.')
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <main className="login-page">
      <section className="login-card" aria-label="Sign in to Fitease">
        <div className="login-form-panel">
          <a className="login-brand" href="/" aria-label="Fitease home">
            <span className="login-brand-mark" aria-hidden="true">
              <svg viewBox="0 0 32 32" fill="none">
                <path d="M5 18h4l3-8 5 14 3-8h7" />
                <path d="M4 24h24" />
              </svg>
            </span>
            <span>fitease</span>
          </a>

          <div className="login-heading">
            <p className="login-eyebrow">YOUR HEALTHIER ROUTINE STARTS HERE</p>
            <h1>Welcome back</h1>
            <p>Sign in to pick up where you left off.</p>
          </div>

          <form className="login-form" onSubmit={handleSubmit}>
            <label htmlFor="login-email">Email address</label>
            <div className="login-input-wrap">
              <svg aria-hidden="true" viewBox="0 0 24 24" fill="none">
                <rect x="3.5" y="5.5" width="17" height="13" rx="2.5" />
                <path d="m5 7 7 5.5L19 7" />
              </svg>
              <input
                autoComplete="email"
                id="login-email"
                name="email"
                placeholder="you@example.com"
                required
                type="email"
              />
            </div>

            <div className="login-password-label">
              <label htmlFor="login-password">Password</label>
              <a href="/forgot-password">Forgot password?</a>
            </div>
            <div className="login-input-wrap">
              <svg aria-hidden="true" viewBox="0 0 24 24" fill="none">
                <rect x="4.5" y="10" width="15" height="10" rx="2" />
                <path d="M8 10V7a4 4 0 0 1 8 0v3" />
                <path d="M12 14v2" />
              </svg>
              <input
                autoComplete="current-password"
                id="login-password"
                name="password"
                placeholder="Enter your password"
                required
                type={showPassword ? 'text' : 'password'}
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

            <label className="login-remember">
              <input name="remember" type="checkbox" />
              <span>Keep me signed in</span>
            </label>

            <button className="login-submit" disabled={isSubmitting} type="submit">
              {isSubmitting ? 'Signing in...' : 'Sign in'}
              {!isSubmitting && (
                <svg aria-hidden="true" viewBox="0 0 20 20" fill="none">
                  <path d="M4 10h12m-5-5 5 5-5 5" />
                </svg>
              )}
            </button>
            <p aria-live="polite" className="login-notice">{notice}</p>
          </form>

          <p className="login-signup">
            New to Fitease? <a href="/register">Create an account</a>
          </p>
          <p className="login-legal">
            By continuing, you agree to our <a href="/terms">Terms</a> and{' '}
            <a href="/privacy">Privacy Policy</a>.
          </p>
        </div>

        <aside className="login-feature-panel">
          <div className="login-feature-orbit login-feature-orbit-one" />
          <div className="login-feature-orbit login-feature-orbit-two" />
          <div className="login-feature-content">
            <span className="login-feature-tag">
              <span aria-hidden="true" /> SMALL STEPS. BIG CHANGE.
            </span>
            <h2>Make feeling good your new normal.</h2>
            <p>
              Build healthy habits, stay consistent, and celebrate every step
              forward.
            </p>
            <div className="login-feature-stat">
              <span className="login-stat-icon" aria-hidden="true">
                <svg viewBox="0 0 24 24" fill="none">
                  <path d="M3 16.5 8.5 11l4 4L21 6.5" />
                  <path d="M15 6.5h6v6" />
                </svg>
              </span>
              <span>
                <strong>Progress, at your pace</strong>
                <small>Every day is a fresh start.</small>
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

export default Login
