import java.util.List;
import java.util.Scanner;

/**
 * Startpunkt des Programms: stellt alle Fragen nacheinander
 * und zählt die richtigen Antworten.
 */
public class Main {

    public static void main(String[] args) {
        Quiz quiz = createQuiz();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== " + quiz.getTitle() + " ===");
        System.out.println("Es gibt " + quiz.getQuestionCount() + " Fragen.");

        int points = 0;
        int number = 1;

        for (Question question : quiz.getQuestions()) {
            System.out.println();
            System.out.println("Frage " + number + ": " + question.getText());

            List<String> answers = question.getAnswers();
            for (int i = 0; i < answers.size(); i++) {
                System.out.println("  " + (i + 1) + ") " + answers.get(i));
            }

            System.out.print("Antwort (Nummer eingeben): ");
            int input = scanner.nextInt();

            // Die Nummern beginnen bei 1, die Positionen in der Liste bei 0.
            if (question.isCorrect(input - 1)) {
                System.out.println("Richtig!");
                points++;
            } else {
                System.out.println("Leider falsch. Richtig ist: " + question.getCorrectAnswerText());
            }
            number++;
        }

        System.out.println();
        System.out.println("Ergebnis: " + points + " von " + quiz.getQuestionCount() + " Punkten.");
        scanner.close();
    }

    /**
     * Erstellt das Quiz mit allen Fragen.
     */
    private static Quiz createQuiz() {
        Quiz quiz = new Quiz("Quizmaster: Git-Grundlagen");

        quiz.addQuestion(new Question(
                "Welcher Befehl zeigt, welche Dateien geändert wurden?",
                List.of("git log", "git status", "git push"),
                1));

        quiz.addQuestion(new Question(
                "Was ist ein Branch in Git?",
                List.of("Ein Ordner mit einer Kopie aller Dateien",
                        "Ein beweglicher Zeiger auf einen Commit",
                        "Eine Sicherungskopie auf GitHub"),
                1));

        quiz.addQuestion(new Question(
                "Welcher Befehl schickt lokale Commits zu GitHub?",
                List.of("git pull", "git fetch", "git push"),
                2));

        quiz.addQuestion(new Question(
                "Wo liegt ein Fork?",
                List.of("Auf dem eigenen Rechner",
                        "Im eigenen Account auf GitHub",
                        "Im Original-Repository"),
                1));

        quiz.addQuestion(new Question(
                "Welche Datei wird bei GitHub hinterlegt?",
                List.of("id_ed25519", "id_ed25519.pub", "known_hosts"),
                1));

        quiz.addQuestion(new Question(
                "Du hast ein Projekt von GitHub auf deinen Computer geklont und Änderungen am Code vorgenommen.Was macht der Befehlt git push",
                List.of("Er lädt die neuesten Änderungen von GitHub herunter.", "Er überträgt deine lokalen Commits auf GitHub.", "Er speichert deine Änderungen lokal?"),
                2));

        return quiz;
    }
}
