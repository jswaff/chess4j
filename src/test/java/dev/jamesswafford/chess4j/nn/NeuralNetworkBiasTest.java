package dev.jamesswafford.chess4j.nn;

import dev.jamesswafford.chess4j.board.Board;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class NeuralNetworkBiasTest {

    // With all weights set to zero the score comes from the output biases alone.  A quantized bias of 64 represents
    // 1.0, which is one pawn for the first output, and a certain win (1000) for the second.  Each output is half of
    // the score.
    @Test
    public void outputBiasScale() {
        NeuralNetwork nn = new NeuralNetwork();
        Board board = new Board();
        assertEquals(0, nn.eval(board));

        nn.B1[0] = 64;
        assertEquals(50, nn.eval(board));

        nn.B1[0] = -64;
        assertEquals(-50, nn.eval(board));

        nn.B1[0] = 0;
        nn.B1[1] = 64;
        assertEquals(500, nn.eval(board));
    }
}
