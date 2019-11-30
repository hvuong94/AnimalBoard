package animal.chess.view

import animal.chess.model.AnimalBoard
import java.awt.Dimension
import java.awt.Graphics
import java.awt.GridLayout
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO
import javax.swing.JPanel

class AnimalBoardPanel : JPanel() {
    private val MIN_HEIGHT = 648
    private val MIN_WIDTH = 504
    private val MIN_SIZE = Dimension(
        MIN_WIDTH,
        MIN_HEIGHT
    )
    private var bg: BufferedImage? = null
    private val COL = 7
    private val ROW = 9

    val boardSquares = Array<Array<BoardSquare?>>(COL) { arrayOfNulls<BoardSquare>(ROW) }
    val board = AnimalBoard()

    init {
        layout = GridLayout(ROW, COL)
        bg = ImageIO.read(File("images/board.png"))

        drawBoardSquares()
    }

    override fun getPreferredSize(): Dimension {
        return MIN_SIZE
    }

    override fun paintComponent(g: Graphics) {
        g.drawImage(bg, 0, 0, width, height, null)
        for (j in 0 until boardSquares[0].size) {
            for (i in 0 until boardSquares.size) {
                // repaint each button
                boardSquares[i][j]?.repaint()
            }
        }
        drawPieces()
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

    private fun drawPieces() {
        for (y in 0 until ROW) {
            for (x in 0 until COL) {
                val piece = board.board[x][y]
                if (piece != null) {
                    boardSquares[x][y]?.showPiece(piece)
                }
            }
        }
    }
}