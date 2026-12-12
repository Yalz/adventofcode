package day_1;

import common.FileReader;

import java.io.IOException;
import java.util.stream.Stream;

public class InventorySearcherDemo {
    public static void main(String[] args) throws IOException {
        var input = FileReader.getFileInput("day_1/input.txt");

        System.out.println(InventorySearcher.productOfCommonIDs(input.stream()));
        System.out.println(InventorySearcher.productOfLeastCommonIDs(input.stream()));
    }
}
