package com.github.natholdallas.enshrine.common

import cn.dev33.satoken.stp.StpUtil
import com.fasterxml.jackson.databind.ObjectMapper
import com.github.natholdallas.*
import com.github.natholdallas.enshrine.context
import com.github.natholdallas.enshrine.data.Users
import com.github.natholdallas.enshrine.declaration.InvalidException
import org.springframework.validation.FieldError
import org.springframework.validation.ObjectError
import java.io.FileWriter
import java.util.*
import kotlin.reflect.KClass

inline val USER get() = getBean(Users::class).byId(LOGINID)
inline val USERNAME get() = USER.username.uppercase()
inline val LOGINID get() = StpUtil.getLoginIdAsLong()
inline val CURTIME get() = System.currentTimeMillis()
inline val UNIQUE_UUID get() = UUID(UUID.randomUUID().mostSignificantBits, CURTIME)

fun isTrue(expression: Boolean, vararg invalidOut: String) {
    if (expression) return
    throw InvalidException(*invalidOut)
}

fun isFalse(expression: Boolean, vararg invalidOut: String) {
    isTrue(!expression, *invalidOut)
}

fun <T> jsonify(v: String, classType: Class<T>): T = ObjectMapper().readValue(v, classType)

fun stringify(v: Any): String? = ObjectMapper().writeValueAsString(v)

fun writeJson(path: String, v: Any) = ObjectMapper().writeValue(FileWriter(path), v)

fun <T : Any> getBean(clazz: KClass<T>): T = context.getBean(clazz.java)

fun resolveInvalid(v: ObjectError): String =
    if (v is FieldError) "${v.field} : ${v.defaultMessage}"
    else "${v.objectName} : ${v.defaultMessage}"

class JRegexp private constructor() {
    companion object {
        const val EMAIL: String = "^\\s*\\w+(?:\\.{0,1}[\\w-]+)*@[a-zA-Z0-9]+(?:[-.][a-zA-Z0-9]+)*\\.[a-zA-Z]+\\s*$"
        const val PASSWORD: String = "^(?=.*[a-zA-Z])(?=.*\\d).{4,20}$"
    }
}
