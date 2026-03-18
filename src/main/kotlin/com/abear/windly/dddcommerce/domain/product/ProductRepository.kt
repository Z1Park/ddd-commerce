package com.abear.windly.dddcommerce.domain.product

import com.abear.windly.dddcommerce.domain.product.model.Product

interface ProductRepository {

	fun findById(productId: Long): Product?

	fun findAllByUserId(userId: Long): List<Product>

	fun save(product: Product): Product
}