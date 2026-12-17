import Login from './Components/Login.jsx'
import Register from './Components/Register.jsx'
import Home from './Components/Home.jsx'

export const App = () => {
  const path = window.location.pathname
  if (path === '/register') return <Register />
  if (path === '/home') return <Home />
  return <Login />
}

export default App
