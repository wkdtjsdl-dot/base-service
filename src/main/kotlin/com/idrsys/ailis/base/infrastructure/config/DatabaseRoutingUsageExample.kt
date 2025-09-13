package com.idrsys.ailis.base.infrastructure.config

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

/**
 * Database Routing 사용 예제
 * 
 * @Transactional 애노테이션의 readOnly 속성에 따라 자동으로 Master/Slave DB 라우팅
 */
@Service
class DatabaseRoutingUsageExample {

    /**
     * Read-Only 작업 - Slave DB 사용
     * @Transactional(readOnly = true) 설정으로 Slave DB로 자동 라우팅
     */
    @Transactional(readOnly = true)
    fun faqDetail(seq: Long): Mono<String> {
        // 이 메소드는 자동으로 Slave DB를 사용합니다
        return Mono.just("FAQ Detail: $seq")
    }

    /**
     * Read-Only 작업 - 목록 조회
     */
    @Transactional(readOnly = true)
    fun findAllFaqs(): Flux<String> {
        // Slave DB에서 목록을 조회합니다
        return Flux.just("FAQ 1", "FAQ 2", "FAQ 3")
    }

    /**
     * Write 작업 - Master DB 사용
     * @Transactional(readOnly = false) 또는 @Transactional만 사용하면 Master DB 사용
     */
    @Transactional(readOnly = false)
    fun createFaq(title: String, content: String): Mono<Long> {
        // 이 메소드는 자동으로 Master DB를 사용합니다
        return Mono.just(System.currentTimeMillis())
    }

    /**
     * Write 작업 - readOnly 기본값 false
     */
    @Transactional
    fun updateFaq(seq: Long, title: String): Mono<Void> {
        // readOnly가 명시되지 않으면 기본값 false로 Master DB 사용
        return Mono.empty()
    }

    /**
     * 명시적으로 Slave DB 사용 (애노테이션 없이)
     */
    fun searchFaqsWithExplicitReadOnly(keyword: String): Flux<String> {
        // ReactiveContextUtils를 사용하여 명시적으로 Slave DB 지정
        return Flux.just("Search result for: $keyword")
            .contextWrite(ReactiveContextUtils.withSlaveContext())
    }

    /**
     * 트랜잭션 없는 메소드 - 기본적으로 Master DB 사용
     */
    fun findFaqByTitle(title: String): Mono<String> {
        // @Transactional 애노테이션이 없으면 기본적으로 Master DB 사용
        // 필요시 contextWrite로 명시적 라우팅 가능
        return Mono.just("FAQ found: $title")
    }
}

/**
 * Repository 레이어에서의 사용 예제
 */
interface FaqRepository {
    
    @Transactional(readOnly = true)
    fun findById(id: Long): Mono<String>
    
    @Transactional(readOnly = true)
    fun findAll(): Flux<String>
    
    @Transactional
    fun save(entity: String): Mono<String>
    
    @Transactional
    fun deleteById(id: Long): Mono<Void>
}

/**
 * 수동 라우팅이 필요한 경우의 예제
 */
@Service
class ManualRoutingExample {
    
    fun complexQuery(): Mono<String> {
        // 복잡한 로직에서 조건에 따라 다른 DB 사용
        val useSlaveForHeavyQuery = true
        
        return if (useSlaveForHeavyQuery) {
            // 무거운 조회 작업은 Slave DB 사용
            Mono.just("Heavy query result")
                .contextWrite(ReactiveContextUtils.withSlaveContext())
        } else {
            // 일반 작업은 Master DB 사용
            Mono.just("Normal query result")
                .contextWrite(ReactiveContextUtils.withMasterContext())
        }
    }
}

/**
 * 주의사항과 베스트 프랙티스
 * 
 * 1. @Transactional(readOnly = true) 사용 시:
 *    - 자동으로 Slave DB로 라우팅됩니다
 *    - 읽기 전용 작업에만 사용하세요
 * 
 * 2. @Transactional(readOnly = false) 또는 @Transactional 사용 시:
 *    - 자동으로 Master DB로 라우팅됩니다
 *    - 쓰기 작업이나 트랜잭션이 필요한 작업에 사용하세요
 * 
 * 3. 애노테이션 없는 메소드:
 *    - 기본적으로 Master DB를 사용합니다
 *    - 필요시 ReactiveContextUtils.withSlaveContext()로 Slave DB 지정 가능
 * 
 * 4. 성능 최적화:
 *    - 읽기 전용 작업은 가능한 Slave DB 사용을 권장합니다
 *    - Master DB의 부하를 줄이고 읽기 성능을 향상시킬 수 있습니다
 */