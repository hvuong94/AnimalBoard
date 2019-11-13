package animal.chess.controller

import animal.chess.enum.Action
import animal.chess.enum.Player
import animal.chess.model.AnimalPiece
import animal.chess.view.AnimalBoardPanel
import javax.swing.JLabel
import java.awt.event.ActionListener
import java.awt.event.ActionEvent


class GameController(val animalBoardPanel: AnimalBoardPanel, val scoreLabel: JLabel) {

    private var selectedPiece: AnimalPiece? = null
    private var currentAction: Action = Action.SELECT

    init {
        initializeListeners()
    }

    private fun initializeListeners() {
        for (y in 0 until animalBoardPanel.boardSquares[0].size) {
            for (x in 0 until animalBoardPanel.boardSquares.size) {
                animalBoardPanel.boardSquares[x][y]?.addActionListener(object : ActionListener {
                    override fun actionPerformed(e: ActionEvent) {
                        click(e)
                    }
                })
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
                        nextTurn()
                    }
                }
            }
        }
        animalBoardPanel.repaint()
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
}