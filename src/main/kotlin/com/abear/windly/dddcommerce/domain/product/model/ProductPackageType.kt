package com.abear.windly.dddcommerce.domain.product.model

enum class ProductPackageType(
	val description: String,
) {
	FROZEN("냉동 포장"),
	REFRIGERATED("냉장 포장"),
	VACUUMED("진공 포장"),
}
