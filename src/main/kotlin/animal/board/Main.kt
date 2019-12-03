package animal.board

import animal.board.view.MainMenu
import javax.swing.JFrame
import javax.swing.SwingUtilities

class Main : Runnable {
    override fun run() {
        // initialize frame and set location
        val frame = JFrame("Animal Board")

        // set up location and size
        frame.setLocation(300, 100)
        frame.isResizable = false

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