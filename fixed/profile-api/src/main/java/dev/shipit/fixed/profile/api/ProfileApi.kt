package dev.shipit.fixed.profile.api

data class Address(
    val street: String,
    val city: String,
)

data class User(
    val name: String,
    val address: Address,
)

interface ProfileApi {
    fun currentUser(): User

    // ./gradlew editProbe renames this to simulate a contract change.
    fun contractProbe(): Int {
        return 0
    }
}
