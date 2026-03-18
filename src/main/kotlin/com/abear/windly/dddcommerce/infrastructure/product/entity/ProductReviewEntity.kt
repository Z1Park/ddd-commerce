package com.abear.windly.dddcommerce.infrastructure.product.entity

import com.abear.windly.dddcommerce.infrastructure.converter.StringListConverter
import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime

@Entity
@Table(name = "product_review")
class ProductReviewEntity(
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long = 0L,

	@Column(name = "user_id")
	val userId: Long,

	@Column(name = "product_id")
	val productId: Long,

	@Column(name = "purchase_option")
	val purchaseOption: String,

	val body: String,

	@Column(name = "images", columnDefinition = "TEXT")
	@Convert(converter = StringListConverter::class)
	val images: List<String>,

	@Column(name = "created_at")
	val createdAt: LocalDateTime = LocalDateTime.now(),
)
