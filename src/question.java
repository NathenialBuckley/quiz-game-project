public class question {
    String type;
    String text;
    String[] options;
    String correctAnswer;

    public question(String type, String text, String[] options, String correctAnswer) {
        this.type = type;
        this.text = text;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getType() {
        return type;
    }
    public String getText() {
        return text;
    }
    public String[] getOptions(){
        return options;
    }
    public String getCorrectAnswer() {
        return correctAnswer;
    }

}
