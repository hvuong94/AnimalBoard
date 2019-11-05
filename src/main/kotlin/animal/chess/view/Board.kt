package animal.chess.view

import java.awt.Color
import javax.swing.JPanel
import java.awt.image.BufferedImage
import java.awt.Dimension
import java.awt.Graphics
import java.awt.GridLayout

class Board : JPanel() {
    private val MIN_HEIGHT = 636
    private val MIN_WIDTH = 500
    private val MIN_SIZE = Dimension(
        MIN_WIDTH,
        MIN_HEIGHT
    )
    private val bg: BufferedImage? = null
    private val COL = 7
    private val ROW = 9

    private val boardSquares = Array<Array<BoardSquare?>>(COL) { arrayOfNulls<BoardSquare>(ROW) }

    init {
        layout = GridLayout(ROW, COL)
        minimumSize = MIN_SIZE
        background = Color.WHITE

        drawBoardSquares()
    }

    override fun getPreferredSize(): Dimension {
        return MIN_SIZE
    }

    override fun paintComponent(g: Graphics) {
        super.paintComponent(g)
        g.drawImage(bg, 0, 0, width, height, null)
        for (j in 0 until boardSquares[0].size) {
            for (i in 0 until boardSquares.size) {
                // repaint each button
                boardSquares[i][j]?.repaint()
            }
        }
//        drawPieces()
    }

    private fun drawBoardSquares() {
        for (y in 0 until ROW) {
            for (x in 0 until COL) {
                boardSquares[x][y] = BoardSquare()
                boardSquares[x][y]?.isSelected = false
                add(boardSquares[x][y])
            }
        }
    }
//
//    private fun drawPieces() {
//        for (y in 0 until ROW) {
//            for (x in 0 until COL) {
//                if (model[x][y] != null) {
//                    boardSquares[x][y]?.showSquare(model[x][y])
//                }
//            }
//        }
//    }
}