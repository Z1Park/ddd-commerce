package com.abear.windly.dddcommerce.infrastructure.product.entity

import com.abear.windly.dddcommerce.domain.product.model.ProductPackageType
import com.abear.windly.dddcommerce.domain.product.model.SellingUnitType
import com.abear.windly.dddcommerce.infrastructure.converter.StringListConverter
import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "product")
class ProductEntity(
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long = 0L,

	@Column(name = "seller_id")
	val sellerId: Long,

	@Column(name = "product_name")
	val productName: String,

	@Column(name = "images", columnDefinition = "TEXT")
	@Convert(converter = StringListConverter::class)
	val images: List<String>,

	@Column(name = "package_type")
	@Enumerated(EnumType.STRING)
	val packageType: ProductPackageType,

	@Column(name = "selling_unit_amount")
	val sellingUnitAmount: Int,

	@Column(name = "selling_unit_type")
	@Enumerated(EnumType.STRING)
	val sellingUnitType: SellingUnitType,

	val description: String,
)
