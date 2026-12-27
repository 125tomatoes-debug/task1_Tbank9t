import robots.Robot

class Battle(
    val rb1: Robot,
    val rb2: Robot
) : ActionPerformer {

    fun startBattle() {
        var roundCount = 1
        while (rb1.isAlive() && rb2.isAlive()) {
            println("=== РАУНД $roundCount ===")
            rb1.showInfo()
            rb2.showInfo()
            println()

            takeTurn(rb1, rb2)
            if (rb2.isAlive()) {
                takeTurn(rb2, rb1)
            }
            roundCount++
        }

        val winner = if (rb1.isAlive()) rb1 else rb2
        println("Победитель: ${winner.name}!")
    }

    override fun perform(action: Action, actor: Robot, target: Robot): Boolean = when (action) {
        Action.ATTACK -> {
            actor.attack(target)
            true
        }
        Action.DEFEND -> {
            actor.block()
            true
        }
        Action.ABILITY -> actor.ability(target)
    }

    private fun takeTurn(actor: Robot, target: Robot) {
        if (!actor.isAlive()) return

        while (true) {
            println("Ход робота ${actor.name}:")
            println("1. Атака")
            println("2. Защита")
            println("3. Способность")
            print("> ")

            val action = Action.fromInput(readlnOrNull().orEmpty())
            if (action == null) {
                println("Неизвестная команда. Введите 1, 2 или 3. Ход не расходуется.")
                continue
            }
            if (perform(action, actor, target)) {
                return
            }
        }
    }
}
