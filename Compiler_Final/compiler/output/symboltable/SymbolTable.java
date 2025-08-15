package symboltable;

import java.util.*;

public class SymbolTable {
    private final LinkedList<Map<String, Symbol>> scopes;

    public SymbolTable() {
        scopes = new LinkedList<>();
        enterScope();
    }


    public void enterScope() {
        scopes.addFirst(new HashMap<>());
    }


    public void exitScope() {
        if (!scopes.isEmpty()) {
            scopes.removeFirst(); // Remove the current scope
        }
    }


    public void addSymbol(String name, Symbol symbol) {
        if (!scopes.isEmpty()) {
            scopes.getFirst().put(name, symbol);
        } else {
            throw new IllegalStateException("No active scope to add symbol.");
        }
    }

    // Look up a symbol in the current scope and outer scopes
    public Symbol lookup(String name) {
        for (Map<String, Symbol> scope : scopes) {
            if (scope.containsKey(name)) {
                return scope.get(name);
            }
        }
        return null;
    }

    public boolean existsInCurrentScope(String name) {
        if (!scopes.isEmpty()) {
            return scopes.getFirst().containsKey(name);
        }
        return false;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Symbol Table:\n");
        sb.append("-------------\n");
        for (int i = 0; i < scopes.size(); i++) {
            sb.append("Scope ").append(i).append(":\n");
            for (Map.Entry<String, Symbol> entry : scopes.get(i).entrySet()) {
                sb.append("  ").append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n");
            }
        }
        return sb.toString();
    }


    public static class Symbol {
        private String name;
        private String type;
        private Object value;

        public Symbol(String name, String type, Object value) {
            this.name = name;
            this.type = type;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public Object getValue() {
            return value;
        }

        public void setValue(Object value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return "Symbol{name='" + name + "', type='" + type + "', value=" + value + "}";

        }
    }

    private final List<SemanticError> semanticErrors = new ArrayList<>();


    public void addSemanticError(String message, String location, String relatedName) {
        semanticErrors.add(new SemanticError(message, location, relatedName));
    }

    public List<SemanticError> getSemanticErrors() {
        return semanticErrors;
    }


    public static class SemanticError {
        private final String message;
        private final String location;
        private final String relatedName;

        public SemanticError(String message, String location, String relatedName) {
            this.message = message;
            this.location = location;
            this.relatedName = relatedName;
        }

        public String getMessage() {
            return message;
        }

        public String getLocation() {
            return location;
        }

        public String getRelatedName() {
            return relatedName;
        }

        @Override
        public String toString() {
            return String.format("%-10s | %-40s | %-15s", location, message, relatedName);
        }
    }


}