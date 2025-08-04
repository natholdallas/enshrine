import { urls } from './app/lib/urls'

// https://nuxt.com/docs/api/configuration/nuxt-config
export default defineNuxtConfig({
  compatibilityDate: '2024-04-03',
  future: {
    compatibilityVersion: 4
  },
  devtools: { enabled: true },
  modules: ['@nuxtjs/color-mode', '@unocss/nuxt', 'nuxt-particles', 'vuetify-nuxt-module'],
  app: {
    pageTransition: { name: 'page', mode: 'out-in' }
  },
  components: [
    {
      path: '@/components'
    }
  ],
  routeRules: {
    '/': {
      redirect: urls.star
    },
    '/api/v1/**': {
      proxy: 'http://127.0.0.1:8080/api/v1/**'
    }
  }
})
