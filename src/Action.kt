import robots.Robot

enum class Action {
    ATTACK,
    DEFEND,
    ABILITY;

    companion object {
        fun fromInput(input: String): Action? = when (input.trim().lowercase()) {
            "1", "атака", "attack" -> ATTACK
            "2", "защита", "defend", "defense" -> DEFEND
            "3", "способность", "ability" -> ABILITY
            else -> null
        }
    }
}

interface ActionPerformer {
    fun perform(action: Action, actor: Robot, target: Robot): Boolean
}
