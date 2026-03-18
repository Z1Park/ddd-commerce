package com.abear.windly.dddcommerce.infrastructure.product

import com.abear.windly.dddcommerce.infrastructure.product.entity.ProductReviewEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ProductReviewJpaRepository : JpaRepository<ProductReviewEntity, Long> {

	fun findAllByProductId(productId: Long): List<ProductReviewEntity>

	fun findAllByProductIdIn(productIds: List<Long>): List<ProductReviewEntity>
}
