package aoc.utils;

public class ColorTablePrinter {

    /**
     * Main class only works in the java source folder.
     * If a main class is created in the kotlin src folder, it complaints about not being able to find some package in the module.
     */
    void main() {
        ColorsKt.printTable(Colors.getColorTable16Bit$org_hzt_quizzes_aoc_utils());
    }
}
