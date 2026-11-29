package dev.shipit.fixed.profile.impl

import dev.shipit.fixed.profile.api.Address
import dev.shipit.fixed.profile.api.ProfileApi
import dev.shipit.fixed.profile.api.User

internal class DefaultProfileRepository : ProfileApi {

    override fun currentUser(): User {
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
    fun probe1(): Int {
        return 0
    }
}

fun createProfileApi(): ProfileApi {
    return DefaultProfileRepository()
}
