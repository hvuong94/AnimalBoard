package animal.chess.view

import animal.chess.model.AnimalPiece
import java.awt.Color
import java.awt.Graphics
import javax.swing.JButton
import javax.swing.BorderFactory
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

class BoardSquare : JButton() {

    private var shown: Boolean = false
    private var img: BufferedImage? = null

    init {
        border = BorderFactory.createLineBorder(Color.black, 1)
        img = ImageIO.read(File("images/elephant_1.png"))
    }

    override fun paintComponent(g: Graphics) {
        if (shown) {
            g.drawImage(img, 5, 5, width - 5, height - 5, null)
        }

        if (isSelected) {
            isBorderPainted = true
            border = BorderFactory.createLineBorder(Color.blue, 5)
            paintBorder(g)
        }
    }

    fun showPiece(a: AnimalPiece) {
        if (a.alive) {
            img = a.image
            shown = true
        }
    }

    fun removePiece() {
        img = null
        shown = false
    }
}