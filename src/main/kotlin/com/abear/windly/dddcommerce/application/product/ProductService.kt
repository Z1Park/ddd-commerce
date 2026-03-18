package com.abear.windly.dddcommerce.application.product

import com.abear.windly.dddcommerce.application.product.dto.ProductInfo
import com.abear.windly.dddcommerce.application.product.dto.ProductUploadCommand
import com.abear.windly.dddcommerce.domain.product.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductService(
	private val productRepository: ProductRepository,
) {

	fun uploadProduct(command: ProductUploadCommand): ProductInfo {
		val saved = productRepository.save(command.toProduct())
		return ProductInfo.from(saved)
	}

	fun getProduct(productId: Long): ProductInfo {
		val product = productRepository.findById(productId)
			?: throw IllegalArgumentException("상품을 찾을 수 없습니다.")
		return ProductInfo.from(product)
	}
}
