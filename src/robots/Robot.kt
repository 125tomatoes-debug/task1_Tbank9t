package robots

abstract class Robot(
    val name: String,
    val maxHP: Int,
    protected val attack: Int,
    protected val armor: Int
) {
    private var hp: Int = maxHP
    private var isDefending: Boolean = false
    private var abilityUsed: Boolean = false
    protected var bonusArmor: Int = 0

    val health: Int
        get() = hp

    fun isAlive(): Boolean = hp > 0

    open fun getDamage(incomingAttack: Int): Int {
        val damageAfterArmor = maxOf(1, incomingAttack - (armor + bonusArmor))
        val damage = if (isDefending) maxOf(1, damageAfterArmor / 2) else damageAfterArmor

        hp = maxOf(0, hp - damage)
        isDefending = false
        bonusArmor = 0
        return damage
    }

    fun block() {
        isDefending = true
    }

    fun attack(other: Robot) {
        val damage = other.getDamage(attack)
        println("$name атакует ${other.name}.")
        println("Нанесено $damage урона.")
        println("${other.name}: ${other.health}/${other.maxHP} HP")
    }

    abstract fun ability(other: Robot): Boolean

    protected fun checkAbilityAvailable(): Boolean {
        if (abilityUsed) {
            println("Ошибка: способность робота $name уже использована в этом бою. Ход не расходуется.")
            return false
        }
        abilityUsed = true
        return true
    }

    protected fun restoreHealth(amount: Int) {
        hp = minOf(maxHP, hp + amount)
    }

    fun getRobotName(): String = name

    fun showInfo() {
        println("$name [$hp/$maxHP HP]")
    }
}
