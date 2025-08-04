package com.github.natholdallas.enshrine.common

import com.github.natholdallas.enshrine.controller.PageOut
import com.github.natholdallas.enshrine.declaration.Modifiable
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.repository.findByIdOrNull
import java.util.*

fun <T, R> Optional<T>.datify(tf: (T) -> R): R {
    val data = get()
    return tf(data)
}

fun <T> Page<T>.datify(): PageOut<T> {
    return PageOut(this)
}

fun <T, R> Page<T>.datify(tf: (T) -> R): PageOut<R> {
    return PageOut(map(tf))
}

fun <T, ID : Any> JpaRepository<T, ID>.byId(id: ID): T {
    return findById(id).orElseThrow()
}

fun <T, ID : Any, R> JpaRepository<T, ID>.byId(id: ID, transform: (T) -> R): R {
    val data = findById(id).get()
    return transform(data)
}

fun <T, ID : Any> JpaRepository<T, ID>.byIdOrNull(id: ID): T? {
    return findByIdOrNull(id)
}

fun <T, ID : Any, R> JpaRepository<T, ID>.byIdOrNull(id: ID, transform: (T) -> R): R? {
    return findByIdOrNull(id)?.let(transform)
}

fun <T : Any, ID : Any> JpaRepository<T, ID>.modifyThenSave(data: T, modifiable: Modifiable<T>): T {
    modifiable.modify(data)
    return save(data)
}

fun <T, ID : Any> JpaRepository<T, ID>.byIdThenUpdate(id: ID, modifiable: Modifiable<T>): T {
    val data = findById(id).get()
    modifiable.modify(data)
    return save(data)
}

fun <T, ID : Any> JpaRepository<T, ID>.byIdThenUpdate(id: ID, modifiable: T.() -> Unit): T {
    val data = findById(id).get()
    modifiable(data)
    return save(data)
}

fun <T, ID : Any> JpaRepository<T, ID>.byIdThenUpdate(
    id: ID,
    modifiable: Modifiable<T>,
    beforeModify: T.() -> Unit
): T {
    val data = findById(id).get()
    beforeModify(data)
    modifiable.modify(data)
    return save(data)
}

fun <T, ID : Any> JpaRepository<T, ID>.all(): List<T> {
    return findAll()
}

fun <T, ID : Any, R> JpaRepository<T, ID>.all(tf: (T) -> R): List<R> {
    return findAll().map(tf)
}

fun <T, ID : Any> JpaRepository<T, ID>.all(page: Pageable): Page<T> {
    return findAll(page)
}

fun <T, ID : Any, R> JpaRepository<T, ID>.all(page: Pageable, tf: (T) -> R): Page<R> {
    return findAll(page).map(tf)
}
