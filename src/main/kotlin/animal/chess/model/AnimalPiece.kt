package animal.chess.model

import animal.chess.enum.Animal
import animal.chess.enum.Player
import java.awt.image.BufferedImage

class AnimalPiece(val animal: Animal, val image: BufferedImage, val player: Player) : Comparable<Animal> {

    var alive: Boolean = true
    var x: Int = 0
    var y: Int = 0

    override fun compareTo(other: Animal): Int {
        return animal.ordinal - other.ordinal
    }

    fun capture() {
        alive = false
    }

    fun reset() {
        alive = true
    }

}