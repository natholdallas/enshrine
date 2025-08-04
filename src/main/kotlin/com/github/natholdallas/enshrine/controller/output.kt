package com.github.natholdallas.enshrine.controller

import com.github.natholdallas.enshrine.data.*
import org.springframework.data.domain.Page

@Suppress("UNUSED")
open class LongIdTableOut(val id: Long) {
    constructor(v: LongIdTable) : this(v.id!!)
    constructor(v: LongIdRecord) : this(v.id!!)
}


@Suppress("UNUSED")
open class LongIdRecordOut(val id: Long, val createTime: Long, val lastUpdate: Long) {
    constructor(v: LongIdRecord) : this(v.id!!, v.createTime, v.lastUpdate)
}


@Suppress("UNUSED")
open class RecordOut(val createTime: Long, val lastUpdate: Long) {
    constructor(v: RecordModel) : this(v.createTime, v.lastUpdate)
}


@Suppress("UNUSED")
class PageOut<T>(v: Page<T>) {
    val total: Long = v.totalElements
    val pages: Int = v.totalPages
    val content: List<T> = v.content
}


@Suppress("UNUSED")
data class ValueOut(val value: Any)


@Suppress("UNUSED")
class User(v: UserModel) : LongIdRecordOut(v) {
    val username = v.username
}


@Suppress("UNUSED")
class Star(v: StarModel) : LongIdRecordOut(v) {
    val name = v.name
    val description = v.description
    val cover = v.cover
}


@Suppress("UNUSED")
class Video(v: VideoModel) : LongIdRecordOut(v) {
    val name = v.name
    val description = v.description
    val url = v.url
}


@Suppress("UNUSED")
class Website(v: WebsiteModel) : LongIdRecordOut(v) {
    val name = v.name
    val description = v.description
    val url = v.url
}

@Suppress("UNUSED")
data class DashboardStats(
    val stars: Long,
    val videos: Long,
    val websites: Long
)
