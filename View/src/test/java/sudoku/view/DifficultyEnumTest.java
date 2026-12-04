package sudoku.view;

import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

import static org.junit.jupiter.api.Assertions.assertEquals;

//characterization test that checks if exactly 30 cells in the board were cleared in the easy mode.
public class DifficultyEnumTest {

    @Test
    public void testEasyClearsThirtyFields() throws Exception{
        //arrange
        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();

        //act
        DifficultyEnum.EASY.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(sudokuBoard);

        //assert
        int numEmptyFields = 0;
        for(int x = 0; x < 9; x++){
            for(int y = 0; y < 9; y++){
                if(sudokuBoard.getField(x,y).getValue() == 0){
                    numEmptyFields++;
                }
            }
        }

        assertEquals(30, numEmptyFields);

    }

}
