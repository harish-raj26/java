abstract class Questions {
    final int marks;
    String questionText;

    Questions(int marks, String questionText) {
        this.marks=marks;
        this.questionText = questionText;
    }
    abstract void displayQuestion();
}
class MultipleChoiceQuestion extends Questions {
    String[] options;
    int correctOptionIndex;

    MultipleChoiceQuestion(int marks, String questionText, String[] options, int correctOptionIndex) {
        super(marks, questionText);
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    void displayQuestion() {
        System.out.println("Multiple Choice Question: " + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.println("Marks: " + marks);
    }
}
class descriptiveQuestion extends Questions {
    String answer;

    descriptiveQuestion(int marks, String questionText, String answer) {
        super(marks, questionText);
        this.answer = answer;
    }

    void displayQuestion() {
        System.out.println("Descriptive Question: " + questionText);
        System.out.println("Answer: " + answer);
        System.out.println("Marks: " + marks);
    }
}
public class abstract3 {
    public static void main(String[] args) {
        String[] options = {"Option A", "Option B", "Option C", "Option D"};
        MultipleChoiceQuestion mcq = new MultipleChoiceQuestion(5, "What is the capital of France?", options, 1);
        descriptiveQuestion dq = new descriptiveQuestion(10, "Explain the theory of relativity.", "The theory of relativity is a scientific theory developed by Albert Einstein that describes the relationship between space, time, and gravity.");
        mcq.displayQuestion();
        dq.displayQuestion();
    }}