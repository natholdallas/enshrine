package com.github.natholdallas.enshrine.controller

import cn.dev33.satoken.annotation.SaIgnore
import cn.dev33.satoken.stp.StpUtil
import com.github.natholdallas.enshrine.common.*
import com.github.natholdallas.enshrine.data.*
import com.github.natholdallas.enshrine.declaration.Attr
import com.github.natholdallas.enshrine.declaration.Body
import com.github.natholdallas.enshrine.declaration.Param
import com.github.natholdallas.enshrine.declaration.Path
import com.github.natholdallas.enshrine.etc.imagePath
import com.github.natholdallas.enshrine.etc.imagePreview
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@SaIgnore
@ApiViews
class AccountController(private val users: Users) {

    @PostMapping("/register")
    fun register(@Body @Valid data: RegisterIn) {
        val user = UserModel(username = data.username!!, password = data.password!!)
        users.save(user)
    }

    @PostMapping("/login")
    fun login(@Body @Valid data: LoginIn) {
        val user = users.login(data.username!!, data.password!!).get()
        StpUtil.login(user.id)
    }

    @PostMapping("/logout")
    fun logout() {
        StpUtil.logout()
    }

}


@ApiViews(path = ["/user"])
class UserController(private val users: Users) {

    @GetMapping
    fun retrieve(): User {
        return users.byId(LOGINID, ::User)
    }

    @PutMapping
    fun update(@Body @Valid data: UserIn): User {
        return users.byIdThenUpdate(LOGINID, data).let(::User)
    }

    @PatchMapping("/password")
    fun resetPassword(@Body @Valid data: PasswordPatcher) {
        users.byIdThenUpdate(LOGINID, data)
    }

    @DeleteMapping
    fun destroy() {
        users.deleteById(LOGINID)
    }

}


@ApiViews(path = ["/star"])
class StarController(private val stars: Stars) {

    @GetMapping
    fun list(@Attr @Valid data: PageIn): PageOut<Star> {
        return stars.findAllBySubmitter(USER, data).datify(::Star)
    }

    @GetMapping("/{id}")
    fun retrieve(@Path @Valid id: Long): Star {
        return stars.findByIdAndSubmitter(id, USER).datify(::Star)
    }

    @PostMapping
    fun create(@Body @Valid data: StarIn): Star {
        return stars.modifyThenSave(StarModel(), data).let(::Star)
    }

    @PutMapping("/{id}")
    fun update(@Path id: Long, @Body @Valid data: StarIn): Star {
        val star = stars.findByIdAndSubmitter(id, USER).get()
        data.modify(star)
        return Star(star)
    }

    @DeleteMapping("/{id}")
    fun destroy(@Path id: Long) {
        stars.deleteByIdAndSubmitter(id, USER)
    }

}


@ApiViews(path = ["/video"])
class VideoController(private val videos: Videos) {

    @GetMapping
    fun list(@Attr @Valid data: PageIn): PageOut<Video> {
        return videos.findAllBySubmitter(USER, data).datify(::Video)
    }

    @GetMapping("/{id}")
    fun retrieve(@Path id: Long): Video {
        return videos.findByIdAndSubmitter(id, USER).datify(::Video)
    }

    @PostMapping
    fun create(@Body @Valid data: VideoIn): Video {
        return videos.modifyThenSave(VideoModel(), data).let(::Video)
    }

    @PutMapping("/{id}")
    fun update(@Path id: Long, @Body @Valid data: VideoIn): Video {
        val video = videos.findByIdAndSubmitter(id, USER).get()
        data.modify(video)
        return Video(video)
    }

    @DeleteMapping("/{id}")
    fun destroy(@Path id: Long) {
        videos.deleteByIdAndSubmitter(id, USER)
    }

}


@ApiViews(path = ["/website"])
class WebsiteController(private val websites: Websites) {

    @GetMapping
    fun list(@Attr @Valid page: PageIn): PageOut<Website> {
        return websites.findAllBySubmitter(USER, page).datify(::Website)
    }

    @GetMapping("/{id}")
    fun retrieve(@Path id: Long): Website {
        return websites.findByIdAndSubmitter(id, USER).datify(::Website)
    }

    @PostMapping
    fun create(@Body @Valid data: WebsiteIn): Website {
        return websites.modifyThenSave(WebsiteModel(), data).let(::Website)
    }

    @PutMapping("/{id}")
    fun update(@Path id: Long, @Body @Valid data: WebsiteIn): Website {
        val website = websites.findByIdAndSubmitter(id, USER).get()
        data.modify(website)
        return Website(website)
    }

    @DeleteMapping("/{id}")
    fun destroy(@Path id: Long) {
        websites.deleteByIdAndSubmitter(id, USER)
    }

}

@ApiViews(path = ["/statistic"])
class StatisticController(private val stars: Stars, private val videos: Videos, private val websites: Websites) {

    @GetMapping("/dashboard")
    fun dashboard(): DashboardStats {
        return DashboardStats(stars.countBySubmitter(), videos.countBySubmitter(), websites.countBySubmitter())
    }

}


@ApiViews(path = ["/upload"])
class UploadController {

    @PostMapping
    fun uploadImage(@Param file: MultipartFile): ValueOut {
        val filename = "$UNIQUE_UUID${file.originalFilename?.run { substring(lastIndexOf('.')) }}"
        file.transferTo(kotlin.io.path.Path("$imagePath/$filename"))
        return ValueOut("$imagePreview/$filename")
    }

}
