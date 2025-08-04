package com.github.natholdallas.enshrine.common

import org.springframework.core.annotation.AliasFor
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseBody

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@Controller
@ResponseBody
@RequestMapping
annotation class ApiViews(
    @get:AliasFor(annotation = Controller::class)
    val value: String = "",
    @get:AliasFor(annotation = RequestMapping::class)
    val path: Array<String> = [],
    @get:AliasFor(annotation = RequestMapping::class)
    val name: String = ""
)


@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@Controller
@RequestMapping
annotation class Views(
    @get:AliasFor(annotation = Controller::class)
    val value: String = "",
    @get:AliasFor(annotation = RequestMapping::class)
    val path: Array<String> = []
)
