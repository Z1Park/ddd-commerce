package com.abear.windly.dddcommerce.application.product.dto

import com.abear.windly.dddcommerce.domain.product.model.Product
import com.abear.windly.dddcommerce.domain.product.model.ProductPackageType
import com.abear.windly.dddcommerce.domain.product.model.SellingUnitType
import java.time.LocalDateTime

data class ProductInfo(
	val id: Long,
	val sellerId: Long,
	val productName: String,
	val images: List<String>,
	val packageType: ProductPackageType,
	val sellingUnitAmount: Int,
	val sellingUnitType: SellingUnitType,
	val options: List<ProductOptionInfo>,
	val description: String,
	val reviews: List<ProductReviewInfo>,
) {
	data class ProductOptionInfo(
		val optionName: String,
		val price: Long,
		val discountedPrice: Long,
	)

	data class ProductReviewInfo(
		val id: Long,
		val userId: Long,
		val purchaseOption: String,
		val body: String,
		val images: List<String>,
		val createdAt: LocalDateTime,
	)

	companion object {
		fun from(product: Product): ProductInfo {
			return ProductInfo(
				id = product.id,
				sellerId = product.sellerId,
				productName = product.productName,
				images = product.images,
				packageType = product.packageType,
				sellingUnitAmount = product.sellingUnitAmount,
				sellingUnitType = product.sellingUnitType,
				options = product.options.map {
					ProductOptionInfo(
						optionName = it.optionName,
						price = it.price,
						discountedPrice = it.discountedPrice,
					)
				},
				description = product.description,
				reviews = product.productReviews.map {
					ProductReviewInfo(
						id = it.id,
						userId = it.userId,
						purchaseOption = it.purchaseOption,
						body = it.body,
						images = it.images,
						createdAt = it.createdAt,
					)
				},
			)
		}
	}
}
