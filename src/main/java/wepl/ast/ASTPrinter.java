package wepl.ast;

import java.util.List;

public class ASTPrinter {

    public String print(ProgramNode program) {
        StringBuilder output = new StringBuilder();
        printNode(program, 0, output);
        return output.toString();
    }

    private void printNode(AstNode node, int depth, StringBuilder output) {
        if (node instanceof ProgramNode program) {
            line(output, depth, "Program: " + program.getName());
            line(output, depth + 1, "Start page: " + program.getStartPage());
            printChildren(program.getThemes(), depth + 1, output);
            printChildren(program.getPages(), depth + 1, output);
            printChildren(program.getControllers(), depth + 1, output);

        } else if (node instanceof PageNode page) {
            String name = page.getName();

            if (page.getParentName() != null) {
                name += " extends " + page.getParentName();
            }

            line(output, depth, "Page: " + name);
            line(output, depth + 1, "Title: " + quote(page.getTitle()));
            printChildren(page.getElements(), depth + 1, output);

        } else if (node instanceof ControllerNode controller) {
            line(output, depth, "Controller: " + controller.getName()
                    + " controls " + controller.getPageName());
            printChildren(controller.getStatements(), depth + 1, output);

        } else if (node instanceof ThemeNode theme) {
            line(output, depth, "Theme: " + theme.getName());
            printChildren(theme.getProperties(), depth + 1, output);

        } else if (node instanceof InputNode input) {
            line(output, depth, "Input: " + input.getType() + " " + input.getName());
            printChildren(input.getProperties(), depth + 1, output);
            printChildren(input.getEvents(), depth + 1, output);
            printChildren(input.getStyles(), depth + 1, output);

        } else if (node instanceof OutputNode pageOutput) {
            line(output, depth, "Output: " + pageOutput.getType() + " " + pageOutput.getName());
            printChildren(pageOutput.getProperties(), depth + 1, output);
            printChildren(pageOutput.getStyles(), depth + 1, output);

        } else if (node instanceof ButtonNode button) {
            line(output, depth, "Button: " + button.getName());
            printChildren(button.getProperties(), depth + 1, output);
            printChildren(button.getEvents(), depth + 1, output);
            printChildren(button.getStyles(), depth + 1, output);

        } else if (node instanceof ElementPropertyNode property) {
            line(output, depth, "Property: " + property.getName());
            printChildren(property.getValues(), depth + 1, output);

        } else if (node instanceof EventNode event) {
            line(output, depth, "Event: " + event.getType() + " -> " + event.getControllerName());

        } else if (node instanceof DataNode data) {
            line(output, depth, "Data");
            printChildren(data.getVariables(), depth + 1, output);

        } else if (node instanceof LinkNode link) {
            line(output, depth, "Link: " + link.getName() + " -> " + link.getPageName());
            line(output, depth + 1, "Label: " + quote(link.getLabel()));

            if (link.getStyle() != null) {
                printNode(link.getStyle(), depth + 1, output);
            }

        } else if (node instanceof StyleNode style) {
            line(output, depth, "Style");
            printChildren(style.getProperties(), depth + 1, output);

        } else if (node instanceof StylePropertyNode property) {
            String value = property.getValue();

            if ("string".equals(property.getValueType())) {
                value = quote(value);
            }

            line(output, depth, "Style property: " + property.getName() + " = "
                    + value + " (" + property.getValueType() + ")");

        } else if (node instanceof ThemeUseNode theme) {
            line(output, depth, "Use theme: " + theme.getThemeName());

        } else if (node instanceof LayoutNode layout) {
            line(output, depth, "Layout: " + layout.getLayoutType());
            printChildren(layout.getElements(), depth + 1, output);

        } else if (node instanceof CardNode card) {
            line(output, depth, "Card: " + card.getName());
            printChildren(card.getElements(), depth + 1, output);

        } else if (node instanceof ContainerNode container) {
            line(output, depth, "Container: " + container.getName());
            printChildren(container.getElements(), depth + 1, output);

        } else if (node instanceof ResponsiveNode responsive) {
            line(output, depth, "Responsive: " + responsive.getBreakpoint());
            printChildren(responsive.getLayouts(), depth + 1, output);
            printChildren(responsive.getStyles(), depth + 1, output);

        } else if (node instanceof LayoutSettingNode layout) {
            line(output, depth, "Layout setting: " + layout.getLayoutType());

        } else if (node instanceof VariableDeclNode variable) {
            line(output, depth, "Variable: " + variable.getType() + " " + variable.getName());

            if (variable.getInitialValue() != null) {
                printNode(variable.getInitialValue(), depth + 1, output);
            }

        } else if (node instanceof AssignmentNode assignment) {
            line(output, depth, "Assignment: " + assignment.getName());
            printNode(assignment.getValue(), depth + 1, output);

        } else if (node instanceof BlockNode block) {
            line(output, depth, "Block");
            printChildren(block.getStatements(), depth + 1, output);

        } else if (node instanceof IfNode condition) {
            line(output, depth, "If");
            line(output, depth + 1, "Condition:");
            printNode(condition.getCondition(), depth + 2, output);

            line(output, depth + 1, "Then:");
            printNode(condition.getThenBlock(), depth + 2, output);

            if (condition.getElseBranch() != null) {
                line(output, depth + 1, "Else:");
                printNode(condition.getElseBranch(), depth + 2, output);
            }

        } else if (node instanceof GoNode go) {
            line(output, depth, "Go: " + go.getPageName());

        } else if (node instanceof TransferNode transfer) {
            line(output, depth, transfer.getKind() + ": " + transfer.getPageName()
                    + "." + transfer.getVariableName());
            printNode(transfer.getValue(), depth + 1, output);

        } else if (node instanceof BinaryExpression expression) {
            line(output, depth, "Binary: " + expression.getOperator());
            printNode(expression.getLeft(), depth + 1, output);
            printNode(expression.getRight(), depth + 1, output);

        } else if (node instanceof UnaryExpression expression) {
            line(output, depth, "Unary: " + expression.getOperator());
            printNode(expression.getOperand(), depth + 1, output);

        } else if (node instanceof IdentifierNode identifier) {
            line(output, depth, "Identifier: " + identifier.getName());

        } else if (node instanceof LiteralNode literal) {
            String value = literal.getValue();

            if ("string".equals(literal.getType())) {
                value = quote(value);
            }

            line(output, depth, "Literal: " + value + " (" + literal.getType() + ")");

        } else {
            throw new IllegalArgumentException("Unknown AST node: " + node.getClass().getSimpleName());
        }
    }

    // Print child nodes one level below their parent.
    private void printChildren(List<? extends AstNode> nodes, int depth, StringBuilder output) {
        for (AstNode node : nodes) {
            printNode(node, depth, output);
        }
    }

    private void line(StringBuilder output, int depth, String text) {
        output.append("    ".repeat(depth)).append(text).append('\n');
    }

    // Keep strings on a single line in the printed tree.
    private String quote(String text) {
        return "\"" + text.replace("\\", "\\\\").replace("\n", "\\n")
                .replace("\r", "\\r").replace("\t", "\\t")
                .replace("\"", "\\\"") + "\"";
    }
}