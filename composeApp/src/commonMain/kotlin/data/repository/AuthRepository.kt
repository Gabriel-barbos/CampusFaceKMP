package data.repository

import data.model.User
import data.model.UserRole

class AuthRepository {

    // Mock de usuários
    private val mockUsers = listOf(
        User("1", "membro@email.com", "Membro", UserRole.MEMBER),
        User("2", "validador@email.com", "Validador", UserRole.VALIDATOR),
        User("3", "admin@email.com", "Admin", UserRole.ADMIN)
    )

    suspend fun login(email: String, password: String): Result<User> {
        // Mock: simula delay de rede
        kotlinx.coroutines.delay(1000)

        // Mock: valida credenciais
        val user = mockUsers.find { it.email == email }

        return if (user != null && password == "123456") {
            Result.success(user)
        } else {
            Result.failure(Exception("Credenciais inválidas"))
        }
    }

    suspend fun register(name: String, email: String, password: String): Result<User> {
        kotlinx.coroutines.delay(1000)

        // Mock: cria novo usuário como MEMBER
        val newUser = User(
            id = (mockUsers.size + 1).toString(),
            email = email,
            name = name,
            role = UserRole.MEMBER
        )

        return Result.success(newUser)
    }
}