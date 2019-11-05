package animal.chess

import animal.chess.view.GUI
import animal.chess.view.MainMenu
import javax.swing.SwingUtilities
import javax.swing.JFrame

class Main : Runnable {
    override fun run() {
        // initialize frame and set location
        val frame = JFrame("Animal Chess")

        // set up location and size
        frame.setLocation(300, 100)
        frame.isResizable = true

        // add GUI
        val mainMenu = MainMenu()
        frame.add(mainMenu)

        // Put the frame on the screen
        frame.pack()
        frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        frame.isVisible = true
    }

}

fun main(args: Array<String>) {
    SwingUtilities.invokeLater(Main())
}