<script setup lang="ts">
import { User, Users } from '@/lib/api'
import { useRequest } from 'alova/client'
import { urls } from '@/lib/urls'

definePageMeta({
  layout: 'home'
})

const drawer = ref(false)
const avatarMenuList = ref([
  {
    title: 'Profile',
    redirect: urls.profile
  },
  {
    title: 'Appearence',
    redirect: urls.appearence
  },
  {
    title: 'System',
    redirect: urls.system
  }
])
const drawerMenuList = ref([
  {
    title: 'Dashboard',
    redirect: urls.dashboard
  },
  {
    title: 'Star',
    redirect: urls.star
  },
  {
    title: 'Video',
    redirect: urls.video
  },
  {
    title: 'Website',
    redirect: urls.website
  }
])

const { data: user, loading: userLoading } = useRequest(() => Users.retrieve(), {
  initialData: User.inst()
})
</script>

<template>
  <com-ctl :loading="userLoading">
    <v-app>
      <v-app-bar title="ENSHRINE">
        <template #prepend>
          <v-app-bar-nav-icon @click.stop="drawer = !drawer" />
        </template>
        <template #append>
          <v-menu>
            <template #activator="{ props }">
              <v-btn class="border mr-2" v-bind="props" icon>
                <v-avatar>{{ user.username[0] }}</v-avatar>
              </v-btn>
            </template>
            <v-list width="200">
              <v-list-item v-for="(item, index) in avatarMenuList" :key="index" @click="navigateTo(item.redirect)">
                {{ item.title }}
              </v-list-item>
            </v-list>
          </v-menu>
        </template>
      </v-app-bar>
      <v-navigation-drawer v-model="drawer" :location="$vuetify.display.mobile ? 'bottom' : undefined">
        <v-list>
          <v-list-item
            class="border-b"
            v-for="(item, index) in drawerMenuList"
            :key="index"
            @click="navigateTo(item.redirect)"
          >
            {{ item.title }}
          </v-list-item>
        </v-list>
      </v-navigation-drawer>
      <v-main>
        <slot></slot>
      </v-main>
    </v-app>
  </com-ctl>
</template>
