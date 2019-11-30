package animal.chess.controller

import animal.chess.enum.Action
import animal.chess.enum.Player
import animal.chess.model.AnimalPiece
import animal.chess.view.AnimalBoardPanel
import java.awt.event.ActionEvent
import javax.swing.JFrame
import javax.swing.JLabel

class GameController(var animalBoardPanel: AnimalBoardPanel,
                     val scoreLabel: JLabel,
                     val winFrame: JFrame,
                     var winMessage: JLabel,
                     val player1Name: String,
                     val player2Name: String) {

    private var selectedPiece: AnimalPiece? = null
    private var currentAction: Action = Action.SELECT
    private var finished: Boolean = false
    var player1Score: Int = 0
    var player2Score: Int = 0

    init {
        initializeListeners()
    }

    private fun initializeListeners() {
        for (y in 0 until animalBoardPanel.boardSquares[0].size) {
            for (x in 0 until animalBoardPanel.boardSquares.size) {
                animalBoardPanel.boardSquares[x][y]?.addActionListener { e ->
                    if (!finished) {
                        click(e)
                    }
                }
            }
        }
    }

    private fun click(actionEvent: ActionEvent) {
        val piece = actionEvent.source
        val coordinate = getClickedSquareXY(piece)
        coordinate?.let {
            val x = coordinate.first
            val y = coordinate.second
            when(currentAction) {
                Action.SELECT -> {
                    selectedPiece = animalBoardPanel.board.board[x][y]
                    if (selectedPiece == null) return
                    if (selectedPiece!!.player != animalBoardPanel.board.playerTurn) return
                    selectSquare(x, y)
                    currentAction = Action.MOVE
                }
                Action.MOVE -> {
                    if (animalBoardPanel.boardSquares[x][y] != null && animalBoardPanel.board.board[x][y]?.player == animalBoardPanel.board.playerTurn) {
                        selectSquare(x, y)
                        selectedPiece = animalBoardPanel.board.board[x][y]
                        return
                    }
                    val prevX = selectedPiece!!.x
                    val prevY = selectedPiece!!.y
                    if (animalBoardPanel.board.move(selectedPiece!!, x, y)) {
                        animalBoardPanel.boardSquares[prevX][prevY]?.removePiece()
                        selectedPiece!!.x = x
                        selectedPiece!!.y= y
                        animalBoardPanel.boardSquares[x][y]?.isSelected = true
                        selectedPiece = null
                        animalBoardPanel.boardSquares[prevX][prevY]?.isSelected = false
                        animalBoardPanel.boardSquares[prevX][prevY]?.isBorderPainted = false
                        currentAction = Action.SELECT
                        if (animalBoardPanel.board.wonPlayer != null) {
                            finished = true
                        }
                        nextTurn()
                    }
                }
            }
        }
        animalBoardPanel.repaint()
        if (finished) {
            displayWinner()
            updateScore()
        }
    }

    private fun getClickedSquareXY(square: Any): Pair<Int, Int>? {
        for (y in 0 until animalBoardPanel.boardSquares[0].size) {
            for (x in 0 until animalBoardPanel.boardSquares.size) {
                if (square.equals(animalBoardPanel.boardSquares[x][y])) {
                    return Pair(x, y)
                }
            }
        }
        return null
    }

    private fun selectSquare(x: Int, y: Int) {
        unselectAllSquares()
        animalBoardPanel.boardSquares[x][y]?.isSelected = true
    }

    private fun unselectAllSquares() {
        for (y in 0 until animalBoardPanel.boardSquares[0].size) {
            for (x in 0 until animalBoardPanel.boardSquares.size) {
                animalBoardPanel.boardSquares[x][y]?.isSelected = false
                animalBoardPanel.boardSquares[x][y]?.isBorderPainted = false
            }
        }
    }

    private fun nextTurn() {
        animalBoardPanel.board.playerTurn = when (animalBoardPanel.board.playerTurn) {
            Player.PLAYER_1 -> Player.PLAYER_2
            Player.PLAYER_2 -> Player.PLAYER_1
        }
    }

    private fun displayWinner() {
        if (animalBoardPanel.board.wonPlayer == Player.PLAYER_1) {
            player1Score++
            winMessage.text = "$player1Name won!"
        } else if (animalBoardPanel.board.wonPlayer == Player.PLAYER_2) {
            player2Score++
            winMessage.text = "$player2Name won!"
        }
        winFrame.isVisible = true
    }

    private fun updateScore() {
        scoreLabel.text = "$player1Name: $player1Score $player2Name: $player2Score"
    }

    fun resetGame() {
        animalBoardPanel.board.wonPlayer = null
        animalBoardPanel.board.playerTurn = Player.PLAYER_1
        currentAction = Action.SELECT
        unselectAllSquares()
        winFrame.isVisible = false
        animalBoardPanel.board.reset()
        for (y in 0 until animalBoardPanel.boardSquares[0].size) {
            for (x in 0 until animalBoardPanel.boardSquares.size) {
                animalBoardPanel.boardSquares[x][y]?.removePiece()
            }
        }
        initializeListeners()
        selectedPiece = null
        finished = false
        animalBoardPanel.repaint()
    }
}