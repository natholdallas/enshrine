package com.github.natholdallas.enshrine.etc

import cn.dev33.satoken.interceptor.SaInterceptor
import cn.dev33.satoken.router.SaRouter
import cn.dev33.satoken.stp.StpUtil
import com.github.natholdallas.enshrine.common.ApiViews
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.InterceptorRegistry
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

const val initialize: Boolean = true
const val imagePath: String = "./stores/imgs"
const val imagePreview: String = "/imgs"

@Configuration
open class WebConfiguration : WebMvcConfigurer {

    override fun addInterceptors(registry: InterceptorRegistry) {
        registry
            .addInterceptor(SaInterceptor { SaRouter.match("/api/v1/**") { _ -> StpUtil.checkLogin() } })
            .addPathPatterns("/**")
    }

    override fun configurePathMatch(configurer: PathMatchConfigurer) {
        configurer.addPathPrefix("/api/v1") { it.isAnnotationPresent(ApiViews::class.java) }
    }

}
