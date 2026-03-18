package com.idrsys.ailis.base.shared.exception

import com.idrsys.reactive.upload.FileNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateDepartmentException::class)
    fun handleDuplicateDepartmentException(ex: DuplicateDepartmentException): ResponseEntity<Map<String, String>> {
        val body = mapOf("message" to (ex.message ?: "이미 존재하는 부서입니다."))
        return ResponseEntity(body, HttpStatus.CONFLICT) // 409
    }

    @ExceptionHandler(FileNotFoundException::class)
    fun handleFileNotFoundException(ex: FileNotFoundException): ResponseEntity<Map<String, String>> {
        val body = mapOf("message" to (ex.message ?: "파일이 존재하지 않습니다."))
        return ResponseEntity(body, HttpStatus.NOT_FOUND) // 404
    }
}
