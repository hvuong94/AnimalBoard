package animal.chess.view

import animal.chess.controller.GameController
import java.awt.*
import javax.swing.*

class MainMenu : JPanel() {

    private val player1TextBox = TextField("Player 1", 50)
    private val player2TextBox = TextField("Player 2", 50)

    init {
        layout = BorderLayout()

        val gameTitle = JLabel("Animal Chess")
        val gameTitlePanel = JPanel()
        gameTitlePanel.layout = FlowLayout()
        gameTitlePanel.add(gameTitle)
        add(gameTitlePanel, BorderLayout.NORTH)

        val player1Text = JLabel("Player 1 Name: ")
        val player2Text = JLabel("Player 2 Name: ")


        val player1NamePanel = JPanel()
        player1NamePanel.layout = BorderLayout()
        player1NamePanel.add(player1Text, BorderLayout.WEST)
        player1NamePanel.add(player1TextBox, BorderLayout.EAST)

        val player2NamePanel = JPanel()
        player2NamePanel.layout = BorderLayout()
        player2NamePanel.add(player2Text, BorderLayout.WEST)
        player2NamePanel.add(player2TextBox, BorderLayout.EAST)

        val playerNamesPanel = JPanel()
        playerNamesPanel.layout = BorderLayout()
        playerNamesPanel.add(player1NamePanel, BorderLayout.NORTH)
        playerNamesPanel.add(player2NamePanel, BorderLayout.SOUTH)

        add(playerNamesPanel, BorderLayout.CENTER)

        val bottomPanel = JPanel()
        bottomPanel.layout = FlowLayout()
        val startButton = JButton("Start")
        startButton.addActionListener {
            startGame()
        }
        bottomPanel.add(startButton)

        add(bottomPanel, BorderLayout.SOUTH)
    }

    private fun startGame() {
        removeAll()

        layout = BorderLayout()
        val chessBoardPanel = AnimalBoardPanel()
        add(chessBoardPanel, BorderLayout.CENTER)

        val toolbar = JPanel()
        toolbar.layout = FlowLayout()
        var scoreLabel = JLabel("${player1TextBox.text}: 0 ${player2TextBox.text}: 0")
        toolbar.add(scoreLabel)

        val frame = SwingUtilities.getWindowAncestor(this) as JFrame
        frame.preferredSize = Dimension(
            chessBoardPanel.preferredSize.width,
            chessBoardPanel.preferredSize.height + toolbar.preferredSize.height)
        frame.pack()

        add(toolbar, BorderLayout.NORTH)

        validate()
        repaint()

        GameController(chessBoardPanel, scoreLabel)
    }
}