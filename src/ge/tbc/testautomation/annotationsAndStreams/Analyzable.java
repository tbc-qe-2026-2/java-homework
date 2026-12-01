package ge.tbc.testautomation.annotationsAndStreams;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@SuppressWarnings("unused")
public class Analyzable {

    @VariableNameAnnotation(name = "Id")
    private int id;

    @VariableNameAnnotation(name = "Title")
    private String title;

    @VariableNameAnnotation(name = "Price")
    private double price;

    @VariableNameAnnotation(name = "Active")
    private boolean active;

    @VariableNameAnnotation(name = "Grade")
    private char grade;

    @VariableNameAnnotation(name = "Count")
    private long count;

    @VariableNameAnnotation(name = "Ratio")
    private float ratio;

    @VariableNameAnnotation(name = "Tags")
    private List<String> tags;

    @VariableNameAnnotation(name = "Scores")
    private Map<String, Integer> scores;

    @VariableNameAnnotation(name = "CreatedAt")
    private LocalDate createdAt;

    // name არ გადაცემულა -> იქნება "Default Value"
    @VariableNameAnnotation
    private short level;

    // name განსხვავდება ცვლადის სახელისგან
    @VariableNameAnnotation(name = "SomethingElse")
    private byte code;
}
