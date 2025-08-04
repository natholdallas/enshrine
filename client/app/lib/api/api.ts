import type { Method } from 'alova'
import { useRequest } from 'alova/client'
import { BaseRequest, Model } from './core'
import { DashboardStat, LoginIn, Page, PageIn, RegisterIn, Star, StarIn, User, Video, VideoIn, Website, WebsiteIn } from './models'

interface CrudRequest {
  list(params: PageIn): Method

  retrieve(id: number): Method

  create(data: Model): Method

  update(data: Model): Method

  destroy(id: number): Method
}

export function useCrud(req: CrudRequest) {
  const pagination = ref(PageIn.inst())
  const modelIn = ref()
  const modelOut = ref()
  const loading = computed(() => listLoading || createLoading || updateLoading || destroyLoading)
  const { data, loading: listLoading } = useRequest(() => req.list(pagination.value), {
    initialData: Page.inst()
  })
  const { send: create, loading: createLoading } = useRequest(() => req.create(modelIn.value), {
    immediate: false
  }).onSuccess((data) => data)
  const { send: update, loading: updateLoading } = useRequest(() => req.update(modelOut.value), {
    immediate: false
  })
  const { send: destroy, loading: destroyLoading } = useRequest(() => req.destroy(modelOut.value.id), {
    immediate: false
  })
  return { pagination, modelIn, modelOut, data, loading, create, update, destroy }
}

export function useSeamlessCrud() { }

function createRequest(url: string = '') {
  return class extends BaseRequest {
    static readonly request = new this()

    constructor() {
      super(`/api/v1${url}`)
    }
  }
}

export class Accounts extends createRequest() {
  static register(data: RegisterIn) {
    return this.request.post({ subUrl: '/register', data })
  }

  static login(data: LoginIn) {
    return this.request.post({ subUrl: '/login', data })
  }

  static logout() {
    return this.request.post({ subUrl: '/logout' })
  }
}

export class Users extends createRequest('/user') {
  static retrieve() {
    return this.request.get<User>({ transformData: (data) => User.inst(data) })
  }

  static update(data: User) {
    return this.request.put({ data })
  }

  static resetPassword() {
    return this.request.patch({ subUrl: `/password` })
  }

  static destroy() {
    return this.request.delete()
  }
}

export class Stars extends createRequest('/star') {
  static list(params: PageIn) {
    return this.request.get<Page<Star>>({
      params,
      transformData: (data) => Page.inst<any>({ ...data, $modelType: Star })
    })
  }

  static retrieve(id: number) {
    return this.request.get<Star>({ subUrl: `/${id}`, transformData: (data) => Star.inst(data) })
  }

  static create(data: StarIn) {
    return this.request.post<Star>({ data, transformData: (data) => Star.inst(data) })
  }

  static update(data: Star) {
    return this.request.put<Star>({ subUrl: `/${data.id}`, data, transformData: (data) => Star.inst(data) })
  }

  static destroy(id: number) {
    return this.request.delete({ subUrl: `/${id}` })
  }
}

export class Videos extends createRequest('/videos') {
  static list(params: PageIn) {
    return this.request.get<Page<Video>>({
      params,
      transformData: (data) => Page.inst<any>({ ...data, $modelType: Video })
    })
  }

  static retrieve(id: number) {
    return this.request.get<Video>({ subUrl: `/${id}`, transformData: (data) => Video.inst(data) })
  }

  static create(data: VideoIn) {
    return this.request.post<Video>({ data, transformData: (data) => Video.inst(data) })
  }

  static update(data: Video) {
    return this.request.put<Video>({ subUrl: `/${data.id}`, data, transformData: (data) => Video.inst(data) })
  }

  static destroy(id: number) {
    return this.request.delete({ subUrl: `/${id}` })
  }
}

export class Websites extends createRequest('/website') {
  static list(params: PageIn) {
    return this.request.get<Page<Website>>({
      params,
      transformData: (data) => Page.inst<any>({ ...data, $modelType: Website })
    })
  }

  static retrieve(id: number) {
    return this.request.get<Website>({ subUrl: `/${id}`, transformData: (data) => Website.inst(data) })
  }

  static create(data: WebsiteIn) {
    return this.request.post<Website>({ data, transformData: (data) => Website.inst(data) })
  }

  static update(data: Website) {
    return this.request.put<Website>({ subUrl: `/${data.id}`, data, transformData: (data) => Website.inst(data) })
  }

  static destroy(id: number) {
    return this.request.delete({ subUrl: `/${id}` })
  }
}

export class Statistics extends createRequest('/statistic') {
  static dashboard() {
    return this.request.get<DashboardStat>({ subUrl: '/dashboard' })
  }
}
