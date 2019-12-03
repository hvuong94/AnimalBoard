package animal.board.view

import animal.board.model.AnimalPiece
import java.awt.Color
import java.awt.Graphics
import javax.swing.JButton
import javax.swing.BorderFactory
import java.awt.image.BufferedImage

class BoardSquare : JButton() {

    private var shown: Boolean = false
    private var img: BufferedImage? = null

    override fun paintComponent(g: Graphics) {
        if (shown) {
            g.drawImage(img, 2, 2, width - 2, height - 2, null)
        }

        if (isSelected) {
            isBorderPainted = true
            border = BorderFactory.createLineBorder(Color.black, 5)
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