package com.github.natholdallas.enshrine.declaration

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam

typealias Body = RequestBody

typealias Param = RequestParam

typealias Attr = ModelAttribute

typealias Path = PathVariable

typealias Response<T> = ResponseEntity<T>
