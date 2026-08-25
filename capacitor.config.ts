import type { CapacitorConfig } from '@capacitor/cli'

const config: CapacitorConfig = {
  appId: 'com.walletiq.app',
  appName: 'WalletIQ',

  webDir: 'capacitor-web',

  server: {
    url: 'https://ai-expense-tracker-sage-seven.vercel.app',
    hostname: 'ai-expense-tracker-sage-seven.vercel.app',
    androidScheme: 'https',
    cleartext: false,
  },
}

export default config