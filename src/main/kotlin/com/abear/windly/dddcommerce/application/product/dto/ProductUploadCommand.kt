package com.abear.windly.dddcommerce.application.product.dto

import com.abear.windly.dddcommerce.domain.product.model.Product
import com.abear.windly.dddcommerce.domain.product.model.ProductOption
import com.abear.windly.dddcommerce.domain.product.model.ProductPackageType
import com.abear.windly.dddcommerce.domain.product.model.SellingUnitType

data class ProductUploadCommand(
	val sellerId: Long,
	val productName: String,
	val images: List<String>,
	val packageType: ProductPackageType,
	val sellingUnitAmount: Int,
	val sellingUnitType: SellingUnitType,
	val options: List<ProductOptionCommand>,
	val description: String,
) {
	data class ProductOptionCommand(
		val optionName: String,
		val price: Long,
		val discountedPrice: Long,
	)

	fun toProduct(): Product {
		return Product.create(
			sellerId = this.sellerId,
			productName = this.productName,
			images = this.images,
			packageType = this.packageType,
			sellingUnitAmount = this.sellingUnitAmount,
			sellingUnitType = this.sellingUnitType,
			options = this.options.map {
				ProductOption(
					optionName = it.optionName,
					price = it.price,
					discountedPrice = it.discountedPrice,
				)
			},
			description = this.description,
		)
	}
}
