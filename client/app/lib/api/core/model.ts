import { cloneDeep } from 'lodash'

export type Mutable<T> = { -readonly [P in keyof T]: T[P] }
export type NonFunctionProperties<T> = Pick<T, { [K in keyof T]: T[K] extends Function ? never : K }[keyof T]>
export type ModelProperties<T> = Omit<NonFunctionProperties<T>, '$initialData'>
export type InitialData = Record<string, any>

export class Model {
  readonly $initialData?: Readonly<InitialData>

  static inst<T extends Model>(this: new () => T, data?: Partial<ModelProperties<T>>): T {
    const model = new this()
    // @ts-ignore
    model.initialize(data)
    // @ts-ignore
    model.$initialData = data
    return model
  }

  initialize(data?: Mutable<this>): void {
    Object.assign(this, data)
  }

  datify(): object {
    const data = JSON.parse(this.stringify())
    delete data.$initialData
    return data
  }

  stringify(): string {
    return JSON.stringify(this)
  }

  clone() {
    return cloneDeep(this)
  }

  reset() {
    this.initialize({ ...(this.constructor as any).inst(), ...this.$initialData })
  }
}

export class RecordModel extends Model {
  readonly createTime: number = 0
  readonly lastUpdate: number = 0
}

export class NumberIdModel extends Model {
  readonly id: number = 0
}

export class NumberIdRecordModel extends RecordModel {
  readonly id: number = 0
}
