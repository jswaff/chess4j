package dev.jamesswafford.chess4j.nn;

import dev.jamesswafford.chess4j.Globals;
import dev.jamesswafford.chess4j.board.Board;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class NeuralNetworkEvalTest {

    private NeuralNetwork origNn;
    private NeuralNetwork nn;

    @Before
    public void setUp() {
        origNn = Globals.getNeuralNetwork().orElse(null);
        nn = new NeuralNetwork(new File(getClass().getResource("/nn.txt").getFile()));
        Globals.setNeuralNetwork(nn);
    }

    @After
    public void tearDown() {
        Globals.setNeuralNetwork(origNn);
    }

    // A position and its color flipped mirror are the same position from the point of view of the player to move, so
    // the scores should be identical.
    @Test
    public void symmetry() {
        testCaseSymmetry("rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq -",
                "rnbqkbnr/pppp1ppp/8/4p3/8/8/PPPPPPPP/RNBQKBNR w KQkq -");
        testCaseSymmetry("7r/R6p/2K4P/5k1P/2p4n/5p2/8/8 w - -",
                "8/8/5P2/2P4N/5K1p/2k4p/r6P/7R b - -");
        testCaseSymmetry("6k1/1b4p1/5p1p/pq3P2/1p1BP3/1P2QR1P/P1r3PK/8 w - -",
                "8/p1R3pk/1p2qr1p/1P1bp3/PQ3p2/5P1P/1B4P1/6K1 b - -");
    }

    // The network should know whose turn it is.  If it doesn't, then changing the player to move just negates the score.
    @Test
    public void playerToMoveIsAnInput() {
        int whiteToMove = nn.eval(new Board("r4rk1/1ppqbppp/p2p1n2/8/1n1PP3/1Q3N2/PP1N1PPP/R1B1R1K1 w - -"));
        int blackToMove = nn.eval(new Board("r4rk1/1ppqbppp/p2p1n2/8/1n1PP3/1Q3N2/PP1N1PPP/R1B1R1K1 b - -"));

        assertNotEquals(whiteToMove, -blackToMove);
    }

    private void testCaseSymmetry(String fen, String flippedFen) {
        assertEquals(fen, nn.eval(new Board(fen)), nn.eval(new Board(flippedFen)));
    }
}
