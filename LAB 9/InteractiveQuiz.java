import javax.swing.*;
import java.awt.*;

public class InteractiveQuiz extends JFrame {

    private JRadioButton[][] options;
    private ButtonGroup[] groups;

    private String[] questions = {
        "1. Which keyword is used to inherit a class in Java?",
        "2. Which method is the entry point of a Java program?",
        "3. Which package contains Swing components?"
    };

    private String[][] choices = {
        {"implements", "extends", "import", "this"},
        {"start()", "run()", "main()", "execute()"},
        {"java.io", "java.net", "javax.swing", "java.sql"}
    };

    // Correct option index for each question
    private int[] answers = {1, 2, 2};

    public InteractiveQuiz() {
        setTitle("Java Interactive Quiz");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel quizPanel = new JPanel();
        quizPanel.setLayout(
            new BoxLayout(quizPanel, BoxLayout.Y_AXIS)
        );

        options = new JRadioButton[questions.length][4];
        groups = new ButtonGroup[questions.length];

        for (int i = 0; i < questions.length; i++) {

            JPanel questionPanel = new JPanel();
            questionPanel.setLayout(
                new BoxLayout(questionPanel, BoxLayout.Y_AXIS)
            );

            questionPanel.setBorder(
                BorderFactory.createTitledBorder(questions[i])
            );

            groups[i] = new ButtonGroup();

            for (int j = 0; j < 4; j++) {
                options[i][j] =
                    new JRadioButton(choices[i][j]);

                groups[i].add(options[i][j]);
                questionPanel.add(options[i][j]);
            }

            quizPanel.add(questionPanel);
        }

        add(new JScrollPane(quizPanel), BorderLayout.CENTER);

        JButton submitButton = new JButton("Submit Answers");
        add(submitButton, BorderLayout.SOUTH);

        submitButton.addActionListener(e -> calculateScore());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void calculateScore() {
        int score = 0;
        int unanswered = 0;

        for (int i = 0; i < questions.length; i++) {

            int selected = -1;

            for (int j = 0; j < 4; j++) {
                if (options[i][j].isSelected()) {
                    selected = j;
                    break;
                }
            }

            if (selected == -1) {
                unanswered++;
            } else if (selected == answers[i]) {
                score++;
            }
        }

        String feedback;

        if (score == 3) {
            feedback = "Excellent! All answers are correct.";
        } else if (score >= 2) {
            feedback = "Good job! Keep practising.";
        } else {
            feedback = "Keep learning and try again.";
        }

        JOptionPane.showMessageDialog(
            this,
            "Your Score: " + score + " / " + questions.length
            + "\nUnanswered Questions: " + unanswered
            + "\n" + feedback,
            "Quiz Result",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InteractiveQuiz());
    }
}