package dev.shipit.broken.profile

data class Address(
    val street: String,
    val city: String,
)

data class User(
    val name: String,
    val address: Address,
)

class ProfileRepository {

    fun currentUser(): User {
        val address = Address(
            street = "12 Harbor Street",
            city = "Lisbon",
        )
        return User(
            name = "Sam Rivera",
            address = address,
        )
    }

    // ./gradlew editProbe renames this to simulate an API change.
    fun probe5(): Int {
        return 0
    }
}
