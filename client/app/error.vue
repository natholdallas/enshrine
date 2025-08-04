<script setup lang="ts">
import type { NuxtError } from '#app'

const error: Ref<NuxtError | undefined> = useError()
</script>

<template>
  <VhcPage v-if="error">
    <v-empty-state
      v-if="error.statusCode === 404"
      headline="Whoops, 404"
      title="Page not found"
      text="The page you were looking for does not exist"
      image="https://vuetifyjs.b-cdn.net/docs/images/logos/v.png"
    />
    <v-empty-state
      v-else-if="error.statusCode === 403"
      headline="Whoops, 403"
      title="Trespassing"
      text="The Page you have no access in here"
      image="https://vuetifyjs.b-cdn.net/docs/images/logos/v.png"
    />
    <v-empty-state
      v-else
      headline="Whoops"
      image="https://vuetifyjs.b-cdn.net/docs/images/logos/v.png"
      :title="error.statusCode.toString()"
      :text="error.message"
    />
  </VhcPage>
</template>
