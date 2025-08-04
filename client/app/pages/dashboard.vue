<script setup lang="ts">
import { useRequest } from 'alova/client'
import { DashboardStat, Statistics } from '@/lib/api'

definePageMeta({
  layout: 'home'
})

const { data: dashboard, loading } = useRequest(() => Statistics.dashboard(), {
  initialData: DashboardStat.inst()
})
</script>

<template>
  <com-ctl :loading="loading" content-class="flex flex-col gap-2">
    <div class="grid sm:grid-cols-2 md:grid-cols-4 lg:grid-cols-6 gap-4">
      <v-card>
        <v-card-title>Stars</v-card-title>
        <v-card-subtitle>Star can make you happy</v-card-subtitle>
        <v-card-text>
          <div class="text-2xl font-semibold">{{ dashboard.stars }}</div>
        </v-card-text>
      </v-card>
      <v-card>
        <v-card-title>Videos</v-card-title>
        <v-card-subtitle>This is your video favorites</v-card-subtitle>
        <v-card-text>
          <div class="text-2xl font-semibold">{{ dashboard.videos }}</div>
        </v-card-text>
      </v-card>
      <v-card>
        <v-card-title>Websites</v-card-title>
        <v-card-subtitle>You can fav any website if you need it</v-card-subtitle>
        <v-card-text>
          <div class="text-2xl font-semibold">{{ dashboard.websites }}</div>
        </v-card-text>
      </v-card>
    </div>
  </com-ctl>
</template>
