import type { VerifyFunc } from '@/types'

export const isLogin: VerifyFunc = () => !!useCookie('token').value
