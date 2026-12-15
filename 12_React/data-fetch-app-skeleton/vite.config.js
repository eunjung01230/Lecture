
import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],

  // 명화 API Proxy 설정
  server: {
    proxy: {
      '/art-api': {
        target: 'https://api.artic.edu',
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/art-api/, '')
      }
    }
  }
})
