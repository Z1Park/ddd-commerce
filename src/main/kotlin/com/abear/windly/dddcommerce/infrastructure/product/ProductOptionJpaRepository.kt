package com.abear.windly.dddcommerce.infrastructure.product

import com.abear.windly.dddcommerce.infrastructure.product.entity.ProductOptionEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query

interface ProductOptionJpaRepository : JpaRepository<ProductOptionEntity, Long> {

	fun findAllByProductId(productId: Long): List<ProductOptionEntity>

	fun findAllByProductIdIn(productIds: List<Long>): List<ProductOptionEntity>

	@Modifying
	@Query("""
		DELETE FROM ProductOptionEntity po 
			WHERE po.productId = :productId
	""")
	fun deleteAllByProductId(productId: Long)
}
