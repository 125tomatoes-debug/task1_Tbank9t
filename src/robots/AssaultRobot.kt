package robots

class AssaultRobot(
    name: String
) : Robot(name, 100, 25, 4) {

    override fun ability(other: Robot): Boolean {
        if (!checkAbilityAvailable()) return false

        val damage = other.getDamage(attack + 15)
        println("$name использует «Мощный удар» по ${other.name}.")
        println("Нанесено $damage урона.")
        println("${other.name}: ${other.health}/${other.maxHP} HP")
        return true
    }
}
