import { urls } from '@/lib/urls'
import { Method, createAlova } from 'alova'
import fetchAdapter from 'alova/fetch'
import VueHook from 'alova/vue'
import { Model } from './model'

const alova = createAlova({
  statesHook: VueHook,
  requestAdapter: fetchAdapter(),
  responded: { onSuccess }
})

async function onSuccess(response: Response, method: Method) {
  switch (response.status) {
    case 200: {
      if (method.type !== 'GET') {
        console.info({ title: '操作成功', content: '你真是个天才' })
      }
      break
    }
    case 400: {
      const json: string[] = await response.json()
      console.error({ content: json[0] })
      throw response
    }
    case 401:
      navigateTo(urls.entrance)
      break
    case 403:
      console.error({ title: '你没有权限进行此操作', content: '请提升自己的权限等级或者滚出去' })
      throw new Error('FORBIDDEN')
    case 404:
      console.error({ title: '参数解析出错', content: '请重新尝试' })
      throw new Error('NOTFOUND')
    case 423:
      console.error({ title: '请求资源锁定', content: '请稍后再试' })
      throw new Error('LOCKED')
    case 500:
      console.error({ title: '服务器内部出错', content: '请致电开发人员' })
      throw response
  }
  const text = await response.text()
  if (text) return JSON.parse(text)
  return {}
}

export type RequestConfig<T> = {
  subUrl: string
  params: any
  headers: object
  data: any
  transformData: (data: any, headers: any) => T | Promise<T>
}

export class BaseRequest {
  constructor(public baseUrl: string = '') {}

  static getUrl(url?: string, subUrl?: string) {
    return `${url ?? ''}${subUrl ?? ''}`
  }

  static modelDatify(model?: any): object | undefined {
    if (!model) return undefined
    if (model instanceof Model) return model.datify()
    return model
  }

  static paramsDatify(params?: any): object | undefined {
    const data = this.modelDatify(params)
    if (!data) return undefined
    return Object.keys(data)
      .filter((k) => (data as any)[k])
      .reduce((acc, key) => ({ ...acc, [key]: (data as any)[key] }), {})
  }

  static convertConfigToAlovaConfig(allowDataTransfer: boolean = true) {
    const a = {
      url: '',
      config: {}
    }
    alova.Get(...['', {}])
  }

  get<T = void>(config: Partial<RequestConfig<T>> = {}) {
    return alova.Get<T>(BaseRequest.getUrl(this.baseUrl, config?.subUrl), {
      ...config,
      params: BaseRequest.paramsDatify(config.params)
    })
  }

  post<T = void>(config: Partial<RequestConfig<T>> = {}) {
    return alova.Post<T>(BaseRequest.getUrl(this.baseUrl, config?.subUrl), BaseRequest.modelDatify(config.data), {
      ...config,
      params: BaseRequest.paramsDatify(config.params)
    })
  }

  put<T = void>(config: Partial<RequestConfig<T>> = {}) {
    return alova.Put<T>(BaseRequest.getUrl(this.baseUrl, config?.subUrl), BaseRequest.modelDatify(config.data), {
      ...config,
      params: BaseRequest.paramsDatify(config.params)
    })
  }

  patch<T = void>(config: Partial<RequestConfig<T>> = {}) {
    return alova.Patch<T>(BaseRequest.getUrl(this.baseUrl, config?.subUrl), BaseRequest.modelDatify(config.data), {
      ...config,
      params: BaseRequest.paramsDatify(config.params)
    })
  }

  delete<T = void>(config: Partial<RequestConfig<T>> = {}) {
    return alova.Delete<T>(BaseRequest.getUrl(this.baseUrl, config?.subUrl), BaseRequest.modelDatify(config.data), {
      ...config,
      params: BaseRequest.paramsDatify(config.params)
    })
  }
}
