package com.abear.windly.dddcommerce.domain.product.model

import java.time.LocalDateTime

class ProductReview private constructor(
	val id: Long = 0L,
	val userId: Long,
	val purchaseOption: String,
	val body: String,
	images: List<String>,
	val createdAt: LocalDateTime = LocalDateTime.now(),
) {
	var images: List<String> = images
		private set

	init {
		check(purchaseOption.isNotBlank()) { "구매한 옵션 선택란은 비어있을 수 없습니다." }
		check(body.isNotBlank()) { "후기 본문은 비어있을 수 없습니다." }
		checkImageUrls()
	}

	fun updateImageUrls(imageUrls: List<String>) {
		checkImageUrls(imageUrls)
		this.images = imageUrls
	}

	private fun checkImageUrls(imageUrls: List<String> = this.images) {
		check(imageUrls.all { it.startsWith("https://") }) { "비정상적인 이미지 URL이 있습니다." }
	}

	companion object {
		fun create(
			userId: Long,
			purchaseOption: String,
			body: String,
			imageUrls: List<String> = emptyList()
		): ProductReview {
			check(userId != 0L) { "userId는 반드시 필요합니다." }

			return ProductReview(
				userId = userId,
				purchaseOption = purchaseOption,
				body = body,
				images = imageUrls,
			)
		}

		/**
		 * Entity → Domain Model 복원 전용.
		 * 비즈니스 로직에서 사용 금지.
		 */
		fun reconstitute(
			id: Long,
			userId: Long,
			purchaseOption: String,
			body: String,
			images: List<String>,
			createdAt: LocalDateTime,
		) = ProductReview(
			id = id,
			userId = userId,
			purchaseOption = purchaseOption,
			body = body,
			images = images,
			createdAt = createdAt,
		)
	}
}