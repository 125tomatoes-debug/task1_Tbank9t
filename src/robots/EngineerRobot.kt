package robots

class EngineerRobot(
    name: String
) : Robot(name, 90, 16, 3) {

    override fun ability(other: Robot): Boolean {
        if (!checkAbilityAvailable()) return false

        restoreHealth(25)
        println("$name использует «Ремонт». Здоровье: $health/$maxHP HP")
        return true
    }
}
