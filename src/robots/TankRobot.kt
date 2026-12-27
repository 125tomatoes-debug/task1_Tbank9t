package robots

class TankRobot(
    name: String
) : Robot(name, 130, 18, 8) {

    override fun ability(other: Robot): Boolean {
        if (!checkAbilityAvailable()) return false

        bonusArmor = 10
        println("$name использует «Укрепление». Броня увеличена на 10 до следующей полученной атаки.")
        return true
    }
}
