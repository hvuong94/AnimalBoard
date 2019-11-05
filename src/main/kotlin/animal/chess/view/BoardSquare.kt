package animal.chess.view

import java.awt.Color
import java.awt.Dimension
import java.awt.Graphics
import javax.swing.JButton
import javax.swing.BorderFactory
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

class BoardSquare : JButton() {

    private val visible = false
    private var img: BufferedImage? = null

    init {
//        border = BorderFactory.createLineBorder(Color.black, 1)
        img = ImageIO.read(File("images/dog.png"))
    }

    override fun paintComponent(g: Graphics) {
//        g.drawImage(img, 5, 5, width - 5, height - 5, null)
        if (visible) {
//            g.drawImage(img, 5, 5, width - 5, height - 5, null)
        }

        if (isSelected) {
            isBorderPainted = true
            border = BorderFactory.createLineBorder(Color.blue, 5)
            paintBorder(g)
        }
    }

//    /** displays image of chess piece if it is alive  */
//    fun showPiece(p: ChessPiece) {
//        if (p.isAlive()) {
//            img = p.getImage()
//            visible = true
//        }
//    }
//
//    /** removes image of chess piece  */
//    fun removePiece() {
//        img = null
//        visible = false
//    }
}