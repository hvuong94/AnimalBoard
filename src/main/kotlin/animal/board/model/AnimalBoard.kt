package animal.board.model

import animal.board.enum.Animal
import animal.board.enum.Player
import java.io.File
import javax.imageio.ImageIO
import javax.sound.sampled.AudioInputStream
import javax.sound.sampled.AudioSystem
import kotlin.math.abs


class AnimalBoard {

    private val COL = 7
    private val ROW = 9
    var board = Array<Array<AnimalPiece?>>(COL) { arrayOfNulls<AnimalPiece>(ROW) }
    private val pieces = arrayOfNulls<AnimalPiece>(16)
    private val captureSound = "sounds/capture.wav"

    var wonPlayer: Player? = null
    var playerTurn = Player.PLAYER_1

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
        for (y in board[0].indices) {
            for (element in board) {
                element[y] = null
            }
        }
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

        for (x in pieces.indices) {
            pieces[x]?.alive = true
        }
    }

    fun move(piece: AnimalPiece, x: Int, y: Int): Boolean {
        if (piece.x == x && piece.y == y) {
            return false
        }
        if (!isMovable(piece, x, y)) {
            return false
        }
        if (board[x][y] != null && !capture(piece, x, y)) {
            return false
        }
        if (isInOpponentDen(piece, x, y)) {
            wonPlayer = playerTurn
        }
        if (noOpponentAnimalLeft(piece)) {
            wonPlayer = playerTurn
        }
        board[x][y] = board[piece.x][piece.y]
        board[piece.x][piece.y] = null
        return true
    }

    private fun isInRiver(x: Int, y: Int) = (((x in 1..2) || (x in 4..5)) && (y in 3..5))

    private fun isTrapped(piece: AnimalPiece) =
        (piece.player == Player.PLAYER_1 && (piece.x == 2 && piece.y == 0) || (piece.x == 3 && piece.y == 1) || (piece.x == 4 && piece.y == 0)) ||
                (piece.player == Player.PLAYER_2 && (piece.x == 2 && piece.y == 8) || (piece.x == 3 && piece.y == 7) || (piece.x == 4 && piece.y == 8))

    private fun isInOwnDen(piece: AnimalPiece, nextX: Int, nextY: Int) =
        (piece.player == Player.PLAYER_1 && (nextX == 3 && nextY == 8)) ||
            (piece.player == Player.PLAYER_2 && (nextX == 3 && nextY == 0))

    private fun isInOpponentDen(piece: AnimalPiece, nextX: Int, nextY: Int) =
        (piece.player == Player.PLAYER_1 && (nextX == 3 && nextY == 0)) ||
            (piece.player == Player.PLAYER_2 && (nextX == 3 && nextY == 8))

    private fun jumpOverRiver(piece: AnimalPiece, nextX: Int, nextY: Int): Boolean {
        return if (piece.animal in listOf(Animal.LION, Animal.TIGER)) {
            if ((piece.x == 0 || piece.x == 3 || piece.x == 6) && (piece.y in 3..5)) {
                if ((Math.abs(nextX - piece.x) == 3 && (piece.y == nextY))) {
                    for (i in 1..2) {
                        val sign = (nextX - piece.x) % 2
                        if (board[piece.x + sign * i][piece.y] != null) {
                            return false
                        }
                    }
                    return true
                }
            }
            if ((piece.y == 2 || piece.y == 6) && (piece.x == 1 || piece.x == 2 || piece.x == 4 || piece.x == 5)) {
                if (Math.abs(nextY - piece.y) == 4 && nextX == piece.x) {
                    for (i in 1..3) {
                        val sign = (nextY - piece.y) % 3
                        if (board[piece.x][piece.y + sign * i] != null) {
                            return false
                        }
                    }
                    return true
                }
            }
            return false
        } else false
    }

    private fun oneStepAway(curX: Int, curY: Int, nextX: Int, nextY: Int) = Math.abs(nextX - curX) == 1 && nextY == curY || abs(nextY - curY) == 1 && nextX == curX

    private fun isMovable(piece: AnimalPiece, nextX: Int, nextY: Int) = when {
            !oneStepAway(piece.x, piece.y, nextX, nextY) && !jumpOverRiver(piece, nextX, nextY) -> false
            isInRiver(nextX, nextY) && piece.animal != Animal.MOUSE -> false
            isInOwnDen(board[piece.x][piece.y]!!, nextX, nextY) -> false
            else -> true
        }

    private fun capture(piece: AnimalPiece, x: Int, y: Int): Boolean {
        val targetAnimal = board[x][y] ?: return false
        if (piece.animal.ordinal < targetAnimal.animal.ordinal && piece.animal != Animal.MOUSE && !isTrapped(targetAnimal)) {
            return false
        }
        if ((piece.animal == Animal.MOUSE && targetAnimal.animal !in listOf(Animal.MOUSE, Animal.ELEPHANT)) || (isInRiver(piece.x, piece.y) != isInRiver(x, y))) {
            return false
        }
        if (piece.animal == Animal.ELEPHANT && targetAnimal.animal == Animal.MOUSE) {
            return false
        }

        val audioIn: AudioInputStream = AudioSystem.getAudioInputStream(File(captureSound))
        val clip = AudioSystem.getClip()
        clip.open(audioIn)
        clip.start()
        targetAnimal.captured()
        return true
    }

    private fun noOpponentAnimalLeft(piece: AnimalPiece): Boolean {
        for (i in 0 until pieces.size) {
            if (piece.player != pieces[i]?.player && pieces[i]?.alive == true) {
                return false
            }
            if (i == pieces.size - 1) return true
        }
        return false
    }
}