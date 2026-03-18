package com.abear.windly.dddcommerce.infrastructure.product.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "product_option")
class ProductOptionEntity(
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long = 0L,

	@Column(name = "product_id")
	val productId: Long,

	@Column(name = "option_name")
	val optionName: String,

	val price: Long,

	@Column(name = "discounted_price")
	val discountedPrice: Long,
)
