package animal.board.model

import animal.board.enum.Animal
import animal.board.enum.Player
import java.awt.image.BufferedImage

class AnimalPiece(val animal: Animal, val image: BufferedImage, val player: Player) {

    var alive: Boolean = true
    var x: Int = 0
    var y: Int = 0

    fun captured() {
        alive = false
    }

    fun reset() {
        alive = true
    }

}