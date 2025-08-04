import { AlovaGenerics } from 'alova'
import type { AlovaFrontMiddleware } from 'alova/client'
import { isArray } from 'lodash'

type ExpressionFunc = () => Promise<boolean>

export function middlewares(func: ExpressionFunc | ExpressionFunc[]): AlovaFrontMiddleware<AlovaGenerics> {
  return async (context, next) => {
    const $bool = await (isArray(func) ? func.some((x) => x()) : func())
    if ($bool) await next()
  }
}
