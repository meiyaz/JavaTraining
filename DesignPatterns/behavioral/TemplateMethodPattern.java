package behavioral;

abstract class LessonTemplate {
    public final void runLesson() {
        intro();
        teachConcept();
        practice();
        summary();
    }

    protected void intro() {
        System.out.println("Welcome students");
    }

    protected abstract void teachConcept();

    protected abstract void practice();

    protected void summary() {
        System.out.println("Lesson complete");
    }
}

class DsaLesson extends LessonTemplate {
    @Override
    protected void teachConcept() {
        System.out.println("Teaching Two Pointers");
    }

    @Override
    protected void practice() {
        System.out.println("Solving pair sum problem");
    }
}

public class TemplateMethodPattern {
    public static void main(String[] args) {
        LessonTemplate lesson = new DsaLesson();
        lesson.runLesson();
    }
}
