package com.abear.windly.dddcommerce.infrastructure.product

import com.abear.windly.dddcommerce.infrastructure.product.entity.ProductEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ProductJpaRepository : JpaRepository<ProductEntity, Long> {

	fun findAllBySellerId(sellerId: Long): List<ProductEntity>
}