import react from '@vitejs/plugin-react'
import { fileURLToPath } from 'node:url'
import { defineConfig, loadEnv } from 'vite'

const aiServiceEnvDir = fileURLToPath(new URL('../AIService/', import.meta.url))

export default defineConfig(({ mode }) => {
  const aiServiceEnv = loadEnv(mode, aiServiceEnvDir, '')

  return {
    plugins: [react()],
    server: {
      proxy: {
        '/api': {
          target: 'http://localhost:8080',
          changeOrigin: true,
        },
        '/ai': {
          target: 'http://127.0.0.1:8001',
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/ai/, ''),
          configure: (proxy) => {
            proxy.on('proxyReq', (proxyRequest) => {
              if (aiServiceEnv.AI_SERVICE_TOKEN) {
                proxyRequest.setHeader('X-Internal-Token', aiServiceEnv.AI_SERVICE_TOKEN)
              }
            })
          },
        },
      },
    },
  }
})
