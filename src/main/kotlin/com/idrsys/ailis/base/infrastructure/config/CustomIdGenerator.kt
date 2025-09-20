package com.idrsys.ailis.base.infrastructure.config

import org.springframework.data.relational.core.conversion.MutableAggregateChange
import org.springframework.data.relational.core.mapping.event.BeforeSaveCallback
import org.springframework.stereotype.Component
import java.util.*

@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.FIELD)
annotation class UuidGeneratedId(val idFieldName: String = "id")

/**
 * ID가 없는 엔티티에 대해 UUID를 ID로 생성하여 할당하는 제네릭 콜백
 */
@Component
class UuidIdGeneratorCallback<T : Any> : BeforeSaveCallback<T> {
//    override fun onBeforeSave(entity: T, row: OutboundRow, table: SqlIdentifier): Publisher<T> = mono {
//        try {
//            // UuidGeneratedId 어노테이션이 붙은 필드를 찾습니다.
//            val annotatedIdField = entity::class.java.declaredFields.firstOrNull { field ->
//                field.isAnnotationPresent(UuidGeneratedId::class.java)
//            }
//
//            // 어노테이션이 존재하면 idField 속성값을 가져옵니다.
//            if (annotatedIdField != null) {
//                val uuidAnnotation = annotatedIdField.getAnnotation(UuidGeneratedId::class.java)
//                val idFieldName = uuidAnnotation.idFieldName
//
//                // 실제 ID 필드에 접근
//                val idField = entity::class.java.getDeclaredField(idFieldName)
//                idField.isAccessible = true
//
//                if (idField.get(entity) == null) {
//                    val newId = UUID.randomUUID().toString()
//                    idField.set(entity, newId)
//                    row[SqlIdentifier.unquoted(idFieldName)] = Parameter.from(newId)
//                }
//            }
//        } catch (e: Exception) {
//            // 필드가 없거나 접근 오류 시 예외 처리
//            throw IllegalStateException("ID 생성 오류: ${e.message}", e)
//        }
//
//        entity
//    }

    override fun onBeforeSave(aggregate: T, aggregateChange: MutableAggregateChange<T>): T =
        try {
            // UuidGeneratedId 어노테이션이 붙은 필드를 찾습니다.
            val annotatedIdField = aggregate::class.java.declaredFields.firstOrNull { field ->
                field.isAnnotationPresent(UuidGeneratedId::class.java)
            }

            // 어노테이션이 존재하면 idField 속성값을 가져옵니다.
            if (annotatedIdField != null) {
                val uuidAnnotation = annotatedIdField.getAnnotation(UuidGeneratedId::class.java)
                val idFieldName = uuidAnnotation.idFieldName

                // 실제 ID 필드에 접근
                val idField = aggregate::class.java.getDeclaredField(idFieldName)
                idField.isAccessible = true

                if (idField.get(aggregate) == null) {
                    val newId = UUID.randomUUID().toString()
                    idField.set(aggregate, newId)
                }
            }
            aggregate
        } catch (e: Exception) {
            // 필드가 없거나 접근 오류 시 예외 처리
            throw IllegalStateException("ID 생성 오류: ${e.message}", e)
        }
}
