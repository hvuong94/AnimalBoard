package animal.chess.model

import animal.chess.enum.Animal
import animal.chess.enum.Player
import java.io.File
import javax.imageio.ImageIO

class AnimalBoard {

    private val COL = 7
    private val ROW = 9
    var board = Array<Array<AnimalPiece?>>(COL) { arrayOfNulls<AnimalPiece>(ROW) }
    private val pieces = arrayOfNulls<AnimalPiece>(16)

    private var playerTurn = Player.PLAYER_1

    init {
        for (i in 0 until pieces.size) {
            try {
                val animal = Animal.values()[i % 8]
                val player = if (i < 8) Player.PLAYER_1 else Player.PLAYER_2
                pieces[i] = AnimalPiece(animal, ImageIO.read(File("images/${animal.name.toLowerCase()}_${player.ordinal + 1}.png")), player)
            } catch(ex: Exception) {
                println("Error loading piece[$i]")
            }
        }
        reset()
    }

    fun reset() {
        board = Array<Array<AnimalPiece?>>(COL) { arrayOfNulls<AnimalPiece>(ROW) }
        board[0][0] = pieces[14]
        pieces[14]!!.x = 0
        pieces[14]!!.y = 0

        board[6][0] = pieces[13]
        pieces[13]!!.x = 6
        pieces[13]!!.y = 0

        board[1][1] = pieces[11]
        pieces[11]!!.x = 1
        pieces[11]!!.y = 1

        board[5][1] = pieces[9]
        pieces[9]!!.x = 5
        pieces[9]!!.y = 1

        board[0][2] = pieces[8]
        pieces[8]!!.x = 0
        pieces[8]!!.y = 2

        board[2][2] = pieces[12]
        pieces[12]!!.x = 2
        pieces[12]!!.y = 2

        board[4][2] = pieces[10]
        pieces[10]!!.x = 4
        pieces[10]!!.y = 2

        board[6][2] = pieces[15]
        pieces[15]!!.x = 6
        pieces[15]!!.y = 2

        board[0][6] = pieces[7]
        pieces[7]!!.x = 0
        pieces[7]!!.y = 6

        board[2][6] = pieces[2]
        pieces[2]!!.x = 2
        pieces[2]!!.y = 6

        board[4][6] = pieces[4]
        pieces[4]!!.x = 4
        pieces[4]!!.y = 6

        board[6][6] = pieces[0]
        pieces[0]!!.x = 6
        pieces[0]!!.y = 6

        board[1][7] = pieces[1]
        pieces[1]!!.x = 1
        pieces[1]!!.y = 7

        board[5][7] = pieces[3]
        pieces[3]!!.x = 5
        pieces[3]!!.y = 7

        board[0][8] = pieces[5]
        pieces[5]!!.x = 0
        pieces[5]!!.y = 8

        board[6][8] = pieces[6]
        pieces[6]!!.x = 6
        pieces[6]!!.y = 8
    }
}