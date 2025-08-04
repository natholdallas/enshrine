<script setup lang="ts">
import { Page, PageIn, Star, StarIn, Stars } from '@/lib/api'
import { useRequest } from 'alova/client'

definePageMeta({
  layout: 'home'
})

const pagination = ref(PageIn.inst())
const modelIn = ref(StarIn.inst())
const modelOut = ref(Star.inst())
const { data: stars, loading } = useRequest(() => Stars.list(pagination.value), {
  initialData: Page.inst()
})
const { send: create, loading: createLoading } = useRequest(() => Stars.create(modelIn.value), {
  immediate: false
})
const { send: update, loading: updateLoading } = useRequest(() => Stars.update(modelOut.value), {
  immediate: false
})
const { send: destroy, loading: destroyLoading } = useRequest(() => Stars.destroy(modelOut.value.id), {
  immediate: false
})
</script>

<template>
  <com-ctl :loading="loading">
    <template #model>
    </template>
  </com-ctl>
</template>
