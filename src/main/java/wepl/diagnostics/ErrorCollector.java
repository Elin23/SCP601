package wepl.diagnostics;

import java.util.ArrayList;
import java.util.List;

// Collects errors and warnings from the compiler.
public class ErrorCollector {
    private final List<Diagnostic> diagnostics = new ArrayList<>();
    // Add a new diagnostic to the list.
    public void add(Diagnostic diagnostic) {
        diagnostics.add(diagnostic);
    }
    // Return a read-only copy of the diagnostics.
    public List<Diagnostic> getDiagnostics() {
        return List.copyOf(diagnostics);
    }

    // Check if there is at least one error.
    public boolean hasErrors() {
        for (Diagnostic diagnostic : diagnostics) {
            if ("ERROR".equals(diagnostic.getSeverity())) {
                return true;
            }
        }

        return false;
    }

    // Count errors without counting warnings.
    public int getErrorCount() {
        int count = 0;
        for (Diagnostic diagnostic : diagnostics) {
            if ("ERROR".equals(diagnostic.getSeverity())) {
                count++;
            }
        }

        return count;
    }
    // Remove old diagnostics before a new compilation.
    public void clear() {
        diagnostics.clear();
    }
}