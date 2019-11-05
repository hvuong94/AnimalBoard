package animal.chess.view

import javax.swing.JPanel
import java.awt.BorderLayout
import java.awt.FlowLayout
import javax.swing.JLabel

class GUI(team1Name: String, team2Name: String): JPanel() {

    init {
        layout = BorderLayout()
        add(ChessBoardPanel(), BorderLayout.CENTER)

        val toolbar = JPanel()
        toolbar.layout = FlowLayout()
        toolbar.add(JLabel("$team1Name: 0 $team2Name: 0"))

        add(toolbar, BorderLayout.NORTH)
    }
}