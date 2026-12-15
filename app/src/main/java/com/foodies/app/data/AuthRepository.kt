package com.foodies.app.data

/** In-memory accounts for stage 1 (stage 2 persists them with Room). */
object AuthRepository {
    private data class Account(val name: String, val email: String, val password: String)
    private val accounts = mutableListOf<Account>()
    var currentUserName: String? = null
        private set

    fun signUp(name: String, email: String, password: String): String? {
        if (name.isBlank()) return "اكتب اسمك"
        if (!email.contains("@") || !email.contains(".")) return "البريد الإلكتروني غير صالح"
        if (password.length < 6) return "كلمة المرور لازم تكون 6 أحرف على الأقل"
        if (accounts.any { it.email.equals(email.trim(), true) }) return "البريد ده مسجل بالفعل"
        accounts += Account(name.trim(), email.trim(), password)
        currentUserName = name.trim()
        return null
    }

    fun signIn(email: String, password: String): String? {
        val account = accounts.firstOrNull { it.email.equals(email.trim(), true) && it.password == password }
            ?: return "البريد أو كلمة المرور غير صحيحة"
        currentUserName = account.name
        return null
    }

    fun signOut() { currentUserName = null }
}
