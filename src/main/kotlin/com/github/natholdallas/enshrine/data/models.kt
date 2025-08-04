package com.github.natholdallas.enshrine.data

import com.github.natholdallas.enshrine.common.CURTIME
import jakarta.persistence.*
import org.hibernate.annotations.OnDelete
import org.hibernate.annotations.OnDeleteAction
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener

@Entity
data class UserModel(
    @Column(unique = true)
    var username: String = "",
    var password: String = "",
    var appearence: AppearenceModel = AppearenceModel(),
    var profile: ProfileModel = ProfileModel(),
    var system: SystemModel = SystemModel()
) : LongIdRecord()

@Embeddable
data class AppearenceModel(
    var primaryColor: String = ""
)

@Embeddable
data class ProfileModel(
    var avatar: String = ""
)

@Embeddable
data class SystemModel(
    var ad: String = ""
)

@Entity
data class StarModel(
    @ManyToOne @OnDelete(action = OnDeleteAction.CASCADE)
    var submitter: UserModel = UserModel(),
    var name: String = "",
    var description: String? = null,
    var cover: String? = null
) : LongIdRecord()


@Entity
data class VideoModel(
    @ManyToOne @OnDelete(action = OnDeleteAction.CASCADE)
    var submitter: UserModel = UserModel(),
    var name: String = "",
    var description: String? = null,
    var url: String? = null
) : LongIdRecord()


@Entity
data class WebsiteModel(
    @ManyToOne @OnDelete(action = OnDeleteAction.CASCADE)
    var submitter: UserModel = UserModel(),
    var name: String = "",
    var description: String? = null,
    var url: String? = null
) : LongIdRecord()


@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
open class RecordModel(
    @CreatedDate
    var createTime: Long = CURTIME,
    @LastModifiedDate
    var lastUpdate: Long = CURTIME
)


@MappedSuperclass
open class LongIdTable(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null
)


@MappedSuperclass
open class LongIdRecord(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    createTime: Long = CURTIME,
    updateTime: Long = CURTIME
) : RecordModel(createTime, updateTime)
