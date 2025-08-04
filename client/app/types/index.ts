export type VerifyFunc = () => boolean

export type RouteCTL = {
  auth?: VerifyFunc[]
  backPath?: string
  nextPath?: string
}

export type CommonFormProps = {
  loading: boolean
  submit: () => void
}
