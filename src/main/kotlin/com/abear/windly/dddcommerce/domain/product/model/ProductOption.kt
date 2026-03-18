package com.abear.windly.dddcommerce.domain.product.model

data class ProductOption(
	val optionName: String,
	val price: Long,
	val discountedPrice: Long,
) {
	init {
		check(optionName.isNotBlank()) { "옵션 이름은 비어 있을 수 없습니다." }
		check(price > 0L) { "옵션 가격은 0원보다 커야합니다." }
		check(discountedPrice > 0) { "할인된 가격은 0원보다 커야합니다." }
		check(price > discountedPrice) { "할인된 가격이 원가격보다 클 수 없습니다." }
	}
}