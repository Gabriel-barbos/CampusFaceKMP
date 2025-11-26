package data.model

data class User(
    val id: String,
    val email: String,
    val name: String,
    val role: UserRole
)

enum class UserRole {
    MEMBER,
    VALIDATOR,
    ADMIN
}