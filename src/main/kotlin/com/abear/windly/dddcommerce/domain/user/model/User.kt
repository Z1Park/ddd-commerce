package com.abear.windly.dddcommerce.domain.user.model

class User private constructor(
	val id: Long = 0L,
	name: String,				// 유저 이름
	val identifiedName: String,	// 유저가 입력한 아이디
	password: String,			// 비밀번호
	gender: Gender,			// 성별
	val role: UserRole,			// 구분(일반 유저/파트너)
) {
	var name: String = name
		private set
	var password: String = password
		private set
	var gender: Gender = gender
		private set

	init {
		check(identifiedName.isNotBlank()) { "유저 아이디는 비어있을 수 없습니다." }
		checkName()
		checkPassword()
	}

	fun verifyPassword(password: String) {
		require(this.password == password) { "비밀번호가 일치하지 않습니다." }
	}

	fun update(
		name: String,
		password: String,
		gender: Gender,
	) {
		checkName(name)
		checkPassword(password)

		this.name = name
		this.password = password
		this.gender = gender
	}

	/**
	 * 이름 불변식 검증
	 */
	private fun checkName(name: String = this.name) {
		check(name.isNotBlank()) { "이름을 입력해주세요." }
	}

	/**
	 * 비밀번호 불변식 검증
	 */
	private fun checkPassword(password: String = this.password) {
		check(password.length >= 10) { "비밀번호는 10글자 이상이여야 합니다." }
		check(passwordRegex.matches(password)) { "비밀번호는 영문, 숫자, 공백 제외 특수문자만 가능합니다." }
		var combinationCount = 0
		if (password.any { it.isLetter() }) combinationCount++
		if (password.any { it.isDigit() }) combinationCount++
		if (password.any { !it.isLetterOrDigit() && it != ' ' }) combinationCount++
		check(combinationCount >= 2) { "비밀번호는 영문, 숫자, 공백 제외 특수문자 중 2가지 이상을 조합해야 합니다." }
	}

	companion object {
		private val passwordRegex = Regex("^[A-Za-z0-9!@#\$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?`~]+\$")

		fun create(
			name: String,
			identifiedName: String,
			password: String,
			gender: Gender,
		): User {
			return User(
				name = name,
				identifiedName = identifiedName,
				password = password,
				gender = gender,
				role = UserRole.BUYER,
			)
		}

		/**
		 * Entity → Domain Model 복원 전용.
		 * 비즈니스 로직에서 사용 금지.
		 */
		fun reconstitute(
			id: Long,
			name: String,
			identifiedName: String,
			password: String,
			gender: Gender,
			role: UserRole,
		) = User(
			id = id,
			name = name,
			identifiedName = identifiedName,
			password = password,
			gender = gender,
			role = role,
		)
	}
}