package animal.chess.view

import animal.chess.controller.GameController
import java.awt.*
import javax.swing.*
import javax.swing.JFrame
import java.awt.Dimension
import javax.swing.SwingConstants
import jdk.nashorn.internal.codegen.ObjectClassGenerator.pack
import java.awt.BorderLayout
import java.awt.event.ActionListener
import com.sun.java.accessibility.util.AWTEventMonitor.addActionListener
import java.awt.event.ActionEvent
import javax.swing.JButton
import javax.swing.JPanel
import javax.swing.ImageIcon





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
        val rulesButton = JButton("Rules")
        rulesButton.addActionListener {
            showRules()
        }
        bottomPanel.add(rulesButton)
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

        val winFrame = JFrame("Congratulations!!")
        // add message label
        val winMessage = JLabel()
        winMessage.horizontalAlignment = SwingConstants.CENTER
        winMessage.preferredSize = Dimension(250, 20)
        winFrame.add(winMessage)
        winFrame.setLocation(400, 300)
        winFrame.pack()
        winFrame.defaultCloseOperation = JFrame.HIDE_ON_CLOSE
        winFrame.isVisible = false

        GameController(chessBoardPanel, scoreLabel, winFrame, winMessage, player1TextBox.text, player2TextBox.text)
    }

    private fun showRules() {
        val rules = JFrame("Rules")
        rules.layout = BorderLayout()
        rules.setLocation(400, 100)
        rules.isResizable = false
        val img = ImageIcon("images/rules.png")
        val instructionLabel = JLabel(img)
        instructionLabel.preferredSize = Dimension(954, 1226)
        rules.add(instructionLabel, BorderLayout.CENTER)
        // add button to close instructions frame
        val options = JPanel()
        val closeInstructions = JButton("Okay")
        closeInstructions.addActionListener { rules.isVisible = false }
        options.add(closeInstructions)
        rules.add(options, BorderLayout.SOUTH)
        // Set instructions frame invisible by default
        rules.pack()
        rules.defaultCloseOperation = JFrame.HIDE_ON_CLOSE
        rules.isVisible = true
    }
}