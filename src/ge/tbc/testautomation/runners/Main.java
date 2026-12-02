package ge.tbc.testautomation.runners;

import ge.tbc.testautomation.abstractClassesInterfaces.Circle;
import ge.tbc.testautomation.figures.Rectangle;
import ge.tbc.testautomation.generics.AnyPair;
import ge.tbc.testautomation.generics.FigurePair;

import java.lang.reflect.Field;
import java.util.Arrays;

public class Main {

    private static <K, D> AnyPair<Field[], Field[]> getDeclaredFields(K objOne, D objTwo) {
        Field[] fieldsOne = objOne.getClass().getDeclaredFields();
        Field[] fieldsTwo = objTwo.getClass().getDeclaredFields();
        return new AnyPair<>(fieldsOne, fieldsTwo);
    }

    public static void main(String[] args) {
        // 5) Integer და String კლასების ველები
        AnyPair<Field[], Field[]> fields = getDeclaredFields(Integer.valueOf(10), "Hello");

        System.out.println("Integer fields:");
        System.out.println(Arrays.asList(fields.getElementOne()));

        System.out.println("String fields:");
        System.out.println(Arrays.asList(fields.getElementTwo()));

        // 6) Circle და Rectangle
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(4, 6);
        FigurePair<Circle, Rectangle> figurePair = new FigurePair<>(circle, rectangle);

        // 7) პირდაპირ დაბეჭდვა
        System.out.println(figurePair);
    }
}
