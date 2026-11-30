package wepl.diagnostics;

//stores information about a compiler error or warning.
public class Diagnostic {

    private final String stage;
    private final String code;
    private final String severity;
    private final String message;
    private final String file;
    private final int line;
    private final int column;

    // Initialize the diagnostic information.
    public Diagnostic(String stage, String code, String severity, String message, String file, int line, int column) {
        this.stage = stage;
        this.code = code;
        this.severity = severity;
        this.message = message;
        this.file = file;
        this.line = line;
        this.column = column;
    }

    // Getters for reading the diagnostic information.
    public String getStage() {
        return stage;
    }

    public String getCode() {
        return code;
    }

    public String getSeverity() {
        return severity;
    }

    public String getMessage() {
        return message;
    }

    public String getFile() {
        return file;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    // Return the diagnostic as a readable message.
    @Override
    public String toString() {
        return "[" + code + "] " + severity + " | " + stage + " | " + message + " | File: " + file + " | Line: "
                + line + " | Column: " + column;
    }
}