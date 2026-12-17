export const apiFetch = (url, options = {}) => {
  const token = sessionStorage.getItem('fiteaseToken') || localStorage.getItem('fiteaseToken')
  const headers = new Headers(options.headers)

  if (token) {
    headers.set('Authorization', `Bearer ${token}`)
  }

  return fetch(url, { ...options, headers })
}
