package com.abear.windly.dddcommerce.infrastructure.product

import com.abear.windly.dddcommerce.domain.product.ProductRepository
import com.abear.windly.dddcommerce.domain.product.model.Product
import com.abear.windly.dddcommerce.domain.product.model.ProductOption
import com.abear.windly.dddcommerce.domain.product.model.ProductReview
import com.abear.windly.dddcommerce.infrastructure.product.entity.ProductEntity
import com.abear.windly.dddcommerce.infrastructure.product.entity.ProductOptionEntity
import com.abear.windly.dddcommerce.infrastructure.product.entity.ProductReviewEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class ProductRepositoryImpl(
	private val productJpaRepository: ProductJpaRepository,
	private val productOptionJpaRepository: ProductOptionJpaRepository,
	private val productReviewJpaRepository: ProductReviewJpaRepository,
) : ProductRepository {

	override fun findById(productId: Long): Product? {
		val entity = productJpaRepository.findByIdOrNull(productId) ?: return null
		val options = productOptionJpaRepository.findAllByProductId(productId)
		val reviews = productReviewJpaRepository.findAllByProductId(productId)
		return entity.toModel(options, reviews)
	}

	override fun findAllByUserId(userId: Long): List<Product> {
		val entities = productJpaRepository.findAllBySellerId(userId)
		val entityIds = entities.map { it.id }

		val options = productOptionJpaRepository.findAllByProductIdIn(entityIds)
			.groupBy { it.id }
		val reviews = productReviewJpaRepository.findAllByProductIdIn(entityIds)
			.groupBy { it.id }

		return entities.map { entity ->
			entity.toModel(
				options = options[entity.id] ?: emptyList(),
				reviews = reviews[entity.id] ?: emptyList()
			)
		}
	}

	@Transactional
	override fun save(product: Product): Product {
		val savedEntity = productJpaRepository.save(product.toEntity())
		val productId = savedEntity.id

		// 에그리게이트 옵션 VO 전체 삭제 후 추가
		productOptionJpaRepository.deleteAllByProductId(productId)
		val savedOptions = productOptionJpaRepository.saveAll(
			product.options.map { it.toEntity(productId) }
		)

		// 에그리게이트 리뷰 엔티티 업데이트
		val reviews = product.productReviews.map { it.toEntity(productId) }
		val savedReviews = productReviewJpaRepository.saveAll(reviews)

		return savedEntity.toModel(savedOptions, savedReviews)
	}
}

private fun ProductEntity.toModel(
	options: List<ProductOptionEntity>,
	reviews: List<ProductReviewEntity>,
): Product {
	return Product.reconstitute(
		id = id,
		sellerId = sellerId,
		productName = productName,
		images = images,
		packageType = packageType,
		sellingUnitAmount = sellingUnitAmount,
		sellingUnitType = sellingUnitType,
		options = options.map { it.toModel() },
		description = description,
		productReviews = reviews.map { it.toModel() },
	)
}

private fun Product.toEntity(): ProductEntity {
	return ProductEntity(
		id = id,
		sellerId = sellerId,
		productName = productName,
		images = images,
		packageType = packageType,
		sellingUnitAmount = sellingUnitAmount,
		sellingUnitType = sellingUnitType,
		description = description,
	)
}

private fun ProductOptionEntity.toModel(): ProductOption {
	return ProductOption(
		optionName = optionName,
		price = price,
		discountedPrice = discountedPrice,
	)
}

private fun ProductOption.toEntity(productId: Long): ProductOptionEntity {
	return ProductOptionEntity(
		productId = productId,
		optionName = optionName,
		price = price,
		discountedPrice = discountedPrice,
	)
}

private fun ProductReviewEntity.toModel(): ProductReview {
	return ProductReview.reconstitute(
		id = id,
		userId = userId,
		purchaseOption = purchaseOption,
		body = body,
		images = images,
		createdAt = createdAt,
	)
}

private fun ProductReview.toEntity(productId: Long): ProductReviewEntity {
	return ProductReviewEntity(
		id = id,
		productId = productId,
		userId = userId,
		purchaseOption = purchaseOption,
		body = body,
		images = images,
		createdAt = createdAt
	)
}
