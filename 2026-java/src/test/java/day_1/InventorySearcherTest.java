package day_1;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static common.FileReader.getFileInput;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class InventorySearcherTest {

    @Test
    void testExample() throws IOException {
        int product = InventorySearcher.productOfCommonIDs(getFileInput("day_1/example.txt").stream());

        assertEquals(186276, product);
    }
}
