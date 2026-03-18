package com.abear.windly.dddcommerce.domain.product.model

class Product private constructor(
	val id: Long = 0L,
	val sellerId: Long,
	productName: String,
	images: List<String>,
	packageType: ProductPackageType,
	sellingUnitAmount: Int,
	sellingUnitType: SellingUnitType,
	options: List<ProductOption>,
	description: String,
	productReviews: List<ProductReview>,
) {
	var productName: String = productName
		private set
	var images: List<String> = images
		private set
	var packageType: ProductPackageType = packageType
		private set
	var sellingUnitAmount: Int = sellingUnitAmount
		private set
	var sellingUnitType: SellingUnitType = sellingUnitType
		private set
	var options: List<ProductOption> = options
		private set
	var description: String = description
		private set
	var productReviews: List<ProductReview> = productReviews
		private set

	init {
		check(productName.isNotBlank()) { "상품명은 비어 있을 수 없습니다." }
		check(images.all { it.startsWith("https://") }) { "비정상적인 이미지 URL입니다." }
		check(sellingUnitAmount > 0) { "판매 단위 수량은 0보다 커야 합니다." }
		check(description.isNotBlank()) { "상세페이지는 비어 있을 수 없습니다." }
	}

	companion object {
		fun create(
			sellerId: Long,
			productName: String,
			images: List<String>,
			packageType: ProductPackageType,
			sellingUnitAmount: Int,
			sellingUnitType: SellingUnitType,
			options: List<ProductOption> = emptyList(),
			description: String,
			productReviews: List<ProductReview> = emptyList(),
		) = Product(
			sellerId = sellerId,
			productName = productName,
			images = images,
			packageType = packageType,
			sellingUnitAmount = sellingUnitAmount,
			sellingUnitType = sellingUnitType,
			options = options,
			description = description,
			productReviews = productReviews,
		)

		/**
		 * Entity → Domain Model 복원 전용.
		 * 비즈니스 로직에서 사용 금지.
		 */
		fun reconstitute(
			id: Long,
			sellerId: Long,
			productName: String,
			images: List<String>,
			packageType: ProductPackageType,
			sellingUnitAmount: Int,
			sellingUnitType: SellingUnitType,
			options: List<ProductOption>,
			description: String,
			productReviews: List<ProductReview>,
		) = Product(
			id = id,
			sellerId = sellerId,
			productName = productName,
			images = images,
			packageType = packageType,
			sellingUnitAmount = sellingUnitAmount,
			sellingUnitType = sellingUnitType,
			options = options,
			description = description,
			productReviews = productReviews,
		)
	}
}