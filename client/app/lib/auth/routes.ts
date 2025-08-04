import type { NavigationGuardWithThis } from 'vue-router'
import type { RouteCTL } from '@/types'

export function routeCtl({ auth, backPath, nextPath }: RouteCTL = {}): NavigationGuardWithThis<undefined> {
  return async (_, __, next) => {
    if (!auth) return next()
    const $auth = auth.some((e) => e())
    const path = $auth ? nextPath : backPath
    if (!path) return next()
    return next(useRouter().resolve(path))
  }
}
