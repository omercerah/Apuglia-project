/* eslint-env node */
const { configure } = require('quasar/wrappers')

module.exports = configure(function () {
  return {
    boot: [],

    css: ['app.scss'],

    extras: ['roboto-font', 'material-icons'],

    build: {
      vueRouterMode: 'history',
      env: {
        API_BASE_URL: process.env.API_BASE_URL || 'http://localhost:8090/api'
      }
    },

    devServer: {
      port: 9000,
      open: true
    },

    framework: {
      config: {},
      plugins: ['Notify']
    },

    animations: []
  }
})
