package com.github.natholdallas.enshrine.etc

import cn.dev33.satoken.exception.NotLoginException
import cn.dev33.satoken.exception.NotPermissionException
import cn.dev33.satoken.stp.StpUtil
import com.github.natholdallas.enshrine.common.resolveInvalid
import com.github.natholdallas.enshrine.data.*
import com.github.natholdallas.enshrine.declaration.InvalidException
import com.github.natholdallas.enshrine.declaration.Response
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.http.HttpStatus
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.stereotype.Component
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.io.File

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(NotLoginException::class)
    fun notLogin(): Response<Any> {
        StpUtil.logout()
        return Response(HttpStatus.UNAUTHORIZED)
    }

    @ExceptionHandler(NotPermissionException::class)
    fun notPermission(): Response<Any> {
        return Response(HttpStatus.FORBIDDEN)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class, InvalidException::class, NoSuchElementException::class)
    fun invalid(e: Exception) = when (e) {
        is MethodArgumentNotValidException -> Response(e.allErrors.map(::resolveInvalid), HttpStatus.BAD_REQUEST)
        is InvalidException -> Response(e.msgs, HttpStatus.BAD_REQUEST)
        is NoSuchElementException -> Response(arrayOf("通过ID查询的东西不存在"), HttpStatus.BAD_REQUEST)
        is HttpMessageNotReadableException -> Response(
            arrayOf(
                "Faild to resolve body content, please type '/swagger' to reference our api doc.",
                "Required parameters are not filled in."
            ),
            HttpStatus.BAD_REQUEST
        )

        else -> Response(HttpStatus.BAD_REQUEST)
    }

}


@Component
class InitSchedule(
    private val users: Users,
    private val stars: Stars,
    private val videos: Videos,
    private val websites: Websites
) : ApplicationRunner {

    private val logger: Logger = LoggerFactory.getLogger(InitSchedule::class.java)

    override fun run(args: ApplicationArguments?) {
        // mkdirs
        File(imagePath).mkdirs()
        // data init
        val user = UserModel(username = "natholdallas", password = "xs1234")
        users.save(user)
        stars.saveAll(
            listOf(
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Candy Love"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Somi"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Gina"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Luna"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Skylar Vox"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Lena Star"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Ahh"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Aguasdn"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "AmigosCode"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "LenaAssss"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Oasudb"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Oilver"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Sinu"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Xunn"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Luna Mixx"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Mixin"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Jssssuuu"),
                StarModel(submitter = user, cover = "https://picsum.photos/300/300", name = "Jade Kush"),
            )
        )
        videos.saveAll(
            listOf(
                VideoModel(submitter = user, name = "Kotlin Video", description = "Learning Kotlin"),
                VideoModel(submitter = user, name = "Java Video", description = "Learning Java"),
                VideoModel(submitter = user, name = "Dart Video", description = "Learning Dart")
            )
        )
        websites.saveAll(
            listOf(
                WebsiteModel(submitter = user, name = "bilibili", description = "Watch video"),
                WebsiteModel(submitter = user, name = "pixel", description = "A website"),
                WebsiteModel(submitter = user, name = "steam", description = "Gaming")
            )
        )
        logger.info("Init database completed.")
    }

}
