package animal.chess.view

import java.awt.*
import javax.swing.*

class MainMenu : JPanel() {

    private val team1TextBox = TextField("Team 1", 50)
    private val team2TextBox = TextField("Team 2", 50)

    init {
        layout = BorderLayout()

        add(ChessBoardPanel(), BorderLayout.CENTER)

        val toolbar = JPanel()
        toolbar.layout = FlowLayout()
        toolbar.add(JLabel("${team1TextBox.text}: 0 ${team2TextBox.text}: 0"))

        add(toolbar, BorderLayout.NORTH)

        preferredSize = Dimension(500,650)

//        val gameTitle = JLabel("Animal Chess")
//        val gameTitlePanel = JPanel()
//        gameTitlePanel.layout = FlowLayout()
//        gameTitlePanel.add(gameTitle)
//        add(gameTitlePanel, BorderLayout.NORTH)
//
//        val team1Text = JLabel("Team 1 Name: ")
//        val team2Text = JLabel("Team 2 Name: ")
//
//
//        val team1NamePanel = JPanel()
//        team1NamePanel.layout = BorderLayout()
//        team1NamePanel.add(team1Text, BorderLayout.WEST)
//        team1NamePanel.add(team1TextBox, BorderLayout.EAST)
//
//        val team2NamePanel = JPanel()
//        team2NamePanel.layout = BorderLayout()
//        team2NamePanel.add(team2Text, BorderLayout.WEST)
//        team2NamePanel.add(team2TextBox, BorderLayout.EAST)
//
//        val teamNamesPanel = JPanel()
//        teamNamesPanel.layout = BorderLayout()
//        teamNamesPanel.add(team1NamePanel, BorderLayout.NORTH)
//        teamNamesPanel.add(team2NamePanel, BorderLayout.SOUTH)
//
//        add(teamNamesPanel, BorderLayout.CENTER)
//
//        val bottomPanel = JPanel()
//        bottomPanel.layout = FlowLayout()
//        val startButton = JButton("Start")
//        startButton.addActionListener {
//            startGame()
//        }
//        bottomPanel.add(startButton)
//
//        add(bottomPanel, BorderLayout.SOUTH)
    }

    private fun startGame() {
        removeAll()

        layout = BorderLayout()
        add(ChessBoardPanel(), BorderLayout.CENTER)

        val toolbar = JPanel()
        toolbar.layout = FlowLayout()
        toolbar.add(JLabel("${team1TextBox.text}: 0 ${team2TextBox.text}: 0"))

        add(toolbar, BorderLayout.NORTH)

        validate()
        repaint()
    }
}