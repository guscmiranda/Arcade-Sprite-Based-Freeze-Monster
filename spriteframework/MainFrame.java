package spriteframework;

import javax.swing.JFrame;

public abstract class MainFrame extends JFrame  {

    // hotspot
    protected abstract AbstractBoard createBoard();

	public MainFrame(String t) {
		//Commons.setInstance(commons); // Define o singleton usado por esta execução
        add(createBoard());
		pack();
		
		setTitle(t);
		setSize(CommonsManager.getInstance().getBoardWidth(), CommonsManager.getInstance().getBoardHeight());
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);
		setLocationRelativeTo(null);
		setVisible(true);
    }


//    public static void main(String[] args) {
//
//        EventQueue.invokeLater(() -> {
//
//            MainFrameExtended ex = new MainFrameExtended();
//        });
//    }
    
}
