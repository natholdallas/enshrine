import { Model, NumberIdRecordModel, type Mutable } from './core'

export class Page<T = Model> extends Model {
  readonly total: number = 0
  readonly page: number = 0
  readonly content: T[] = []
  readonly $modelType?: typeof Model

  override initialize(data?: Mutable<this>): void {
    if (data?.$modelType) {
      data.content = data.content.map((x: any) => data.$modelType?.inst(x) as any)
    }
    super.initialize(data)
  }
}

export class PageIn extends Model {
  page: number = 1
  size: number = 20
}

export class RegisterIn extends Model {
  username: string = ''
  password: string = ''
}

export class LoginIn extends Model {
  username: string = ''
  password: string = ''
}

export class User extends NumberIdRecordModel {
  username: string = ''

  override datify(): object {
    return {
      username: this.username
    }
  }
}

export class UserIn extends Model {
  username: string = ''
}

export class Star extends NumberIdRecordModel {
  name: string = ''
  description: string = ''
  cover: string = ''

  override datify(): object {
    return {
      name: this.name,
      description: this.description,
      cover: this.cover
    }
  }
}

export class StarIn extends Model {
  name: string = ''
  description: string = ''
  cover: string = ''
}

export class Video extends NumberIdRecordModel {
  name: string = ''
  description: string = ''
  url: string = ''

  override datify(): object {
    return {
      name: this.name,
      description: this.description,
      url: this.url
    }
  }
}

export class VideoIn extends Model {
  name: string = ''
  description: string = ''
  url: string = ''
}

export class Website extends NumberIdRecordModel {
  name: string = ''
  description: string = ''
  url: string = ''

  override datify(): object {
    return {
      name: this.name,
      description: this.description,
      url: this.url
    }
  }
}

export class WebsiteIn extends Model {
  name: string = ''
  description: string = ''
  url: string = ''
}

export class DashboardStat extends Model {
  stars: number = 0
  videos: number = 0
  websites: number = 0
}
