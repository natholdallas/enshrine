<script setup lang="ts">
import type { CommonFormProps } from '@/types'
import type { LoginIn } from '@/lib/api'

defineProps<CommonFormProps>()

const model = defineModel<LoginIn>({ required: true })
</script>

<template>
  <v-form @submit.prevent="submit">
    <v-text-field v-model="model.username" label="Username" />
    <v-text-field v-model="model.password" label="Password" />
    <div class="grid gird-cols-2 gap-2">
      <v-btn color="black" type="submit">Login</v-btn>
    </div>
  </v-form>
</template>
