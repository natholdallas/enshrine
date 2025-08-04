package com.github.natholdallas.enshrine.controller

import com.github.natholdallas.enshrine.common.JRegexp
import com.github.natholdallas.enshrine.common.USER
import com.github.natholdallas.enshrine.data.StarModel
import com.github.natholdallas.enshrine.data.UserModel
import com.github.natholdallas.enshrine.data.VideoModel
import com.github.natholdallas.enshrine.data.WebsiteModel
import com.github.natholdallas.enshrine.declaration.Modifiable
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Pattern
import org.hibernate.validator.constraints.Length
import org.hibernate.validator.constraints.Range
import org.hibernate.validator.constraints.URL
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort

data class PageIn(
    @field:[NotNull Range(max = 100_000_000)]
    val page: Int?,
    @field:[NotNull Range(min = 10, max = 200)]
    val size: Int?
) : PageRequest(page!! - 1, size!!, Sort.unsorted())


data class RegisterIn(
    @field:[NotNull]
    val username: String?,
    @field:[NotNull Pattern(regexp = JRegexp.PASSWORD)]
    val password: String?
) : Modifiable<UserModel> {
    override fun modify(v: UserModel) {
        v.username = username!!
        v.password = password!!
    }
}


data class LoginIn(
    @field:[NotNull]
    val username: String?,
    @field:[NotNull Pattern(regexp = JRegexp.PASSWORD)]
    val password: String?
)

data class UserIn(
    @field:[NotNull]
    val username: String?
) : Modifiable<UserModel> {
    override fun modify(v: UserModel) {
        v.username = username!!
    }
}


data class PasswordPatcher(
    @field:[NotNull Pattern(regexp = JRegexp.PASSWORD)]
    val password: String?
) : Modifiable<UserModel> {
    override fun modify(v: UserModel) {
        v.password = password!!
    }
}


data class StarIn(
    @field:[NotNull NotBlank NotEmpty Length(max = 100)]
    val name: String?,
    @field:[Length(max = 200)]
    val description: String?,
    @field:[Length(max = 200) URL]
    val cover: String?,
) : Modifiable<StarModel> {
    override fun modify(v: StarModel) {
        v.submitter = USER
        v.name = name!!
        v.description = description
        v.cover = cover
    }
}


data class VideoIn(
    @field:[NotNull NotBlank NotEmpty Length(max = 100)]
    val name: String?,
    @field:[Length(max = 200)]
    val description: String?,
    @field:[Length(max = 200) URL]
    val url: String?
) : Modifiable<VideoModel> {
    override fun modify(v: VideoModel) {
        v.submitter = USER
        v.name = name!!
        v.description = description
        v.url = url
    }
}


data class WebsiteIn(
    @field:[NotNull NotBlank NotEmpty Length(max = 100)]
    val name: String?,
    @field:[Length(max = 200)]
    val description: String?,
    @field:[Length(max = 200) URL]
    val url: String?,
) : Modifiable<WebsiteModel> {
    override fun modify(v: WebsiteModel) {
        v.submitter = USER
        v.name = name!!
        v.description = description
        v.url = url
    }
}
