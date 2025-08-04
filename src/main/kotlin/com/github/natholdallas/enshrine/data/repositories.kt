package com.github.natholdallas.enshrine.data

import com.github.natholdallas.enshrine.common.USER
import jakarta.transaction.Transactional
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.util.*

@Transactional
interface Users : JpaRepository<UserModel, Long> {

    @Query("from UserModel o where o.username = :username and o.password = :password")
    fun login(username: String, password: String): Optional<UserModel>

}


@Transactional
interface Stars : JpaRepository<StarModel, Long> {

    fun findAllBySubmitter(submitter: UserModel = USER, pageable: Pageable): Page<StarModel>

    fun findByIdAndSubmitter(id: Long, submitter: UserModel = USER): Optional<StarModel>

    fun deleteByIdAndSubmitter(id: Long, submitter: UserModel = USER)

    fun countBySubmitter(submitter: UserModel = USER): Long

}


@Transactional
interface Videos : JpaRepository<VideoModel, Long> {

    fun findAllBySubmitter(submitter: UserModel = USER, pageable: Pageable): Page<VideoModel>

    fun findByIdAndSubmitter(id: Long, submitter: UserModel = USER): Optional<VideoModel>

    fun deleteByIdAndSubmitter(id: Long, submitter: UserModel = USER)

    fun countBySubmitter(submitter: UserModel = USER): Long

}


@Transactional
interface Websites : JpaRepository<WebsiteModel, Long> {

    fun findAllBySubmitter(submitter: UserModel, pageable: Pageable): Page<WebsiteModel>

    fun findByIdAndSubmitter(id: Long, submitter: UserModel = USER): Optional<WebsiteModel>

    fun deleteByIdAndSubmitter(id: Long, submitter: UserModel = USER)

    fun countBySubmitter(submitter: UserModel = USER): Long

}

interface Statistics : JpaRepository<UserModel, Long> {

}
