<script setup lang="ts">
import { Accounts, LoginIn } from '@/lib/api'
import { useRequest } from 'alova/client'
import { urls } from '@/lib/urls'

const appConfig = useAppConfig()
const loginIn = ref(LoginIn.inst())

const { loading: loginLoading, send: login } = useRequest(() => Accounts.login(loginIn.value), {
  immediate: false
}).onSuccess(() => navigateTo(urls.home))
</script>

<template>
  <vhc-page>
    <nuxt-particles id="tsparticles" class="fixed w-full h-full z-[-1]" :options="appConfig.particles" />
    <v-card width="400">
      <v-card-title>Login</v-card-title>
      <v-card-subtitle>Login with your username or password</v-card-subtitle>
      <v-card-text>
        <form-entrance v-model="loginIn" :loading="loginLoading" :submit="login" />
      </v-card-text>
    </v-card>
  </vhc-page>
</template>
