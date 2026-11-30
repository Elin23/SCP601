package wepl.ast;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;
import wepl.parser.WePLParser;
import wepl.parser.WePLParserBaseVisitor;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends WePLParserBaseVisitor<AstNode> {

    public ProgramNode build(WePLParser.ProgramContext tree) {
        return visitProgram(tree);
    }

    @Override
    public ProgramNode visitProgram(WePLParser.ProgramContext ctx) {
        return visitApplication(ctx.application());
    }

    @Override
    public ProgramNode visitApplication(WePLParser.ApplicationContext ctx) {
        List<PageNode> pages = new ArrayList<>();
        List<ControllerNode> controllers = new ArrayList<>();
        List<ThemeNode> themes = new ArrayList<>();

        for (var member : ctx.applicationMember()) {
            if (member.pageDecl() != null) {
                pages.add(visitPageDecl(member.pageDecl()));
            } else if (member.controllerDecl() != null) {
                controllers.add(visitControllerDecl(member.controllerDecl()));
            } else {
                themes.add(visitThemeDecl(member.themeDecl()));
            }
        }

        return new ProgramNode(line(ctx), column(ctx), ctx.ID().getText(),
                ctx.startPage().ID().getText(), pages, controllers, themes);
    }

    @Override
    public PageNode visitPageDecl(WePLParser.PageDeclContext ctx) {
        String parentName = ctx.EXTENDS() == null ? null : ctx.ID(1).getText();
        String title = decodeString(ctx.header().STRING_LITERAL().getText());

        return new PageNode(line(ctx), column(ctx), ctx.ID(0).getText(),
                parentName, title, buildElements(ctx.body().element()));
    }

    @Override
    public ControllerNode visitControllerDecl(WePLParser.ControllerDeclContext ctx) {
        return new ControllerNode(line(ctx), column(ctx), ctx.ID(0).getText(),
                ctx.ID(1).getText(), buildStatements(ctx.statement()));
    }

    @Override
    public ThemeNode visitThemeDecl(WePLParser.ThemeDeclContext ctx) {
        return new ThemeNode(line(ctx), column(ctx), ctx.ID().getText(),
                buildStyleProperties(ctx.styleProperty()));
    }

    @Override
    public ElementNode visitElement(WePLParser.ElementContext ctx) {
        return (ElementNode) visit(ctx.getChild(0));
    }

    private List<ElementNode> buildElements(List<WePLParser.ElementContext> contexts) {
        List<ElementNode> elements = new ArrayList<>();
        for (var ctx : contexts) {
            elements.add(visitElement(ctx));
        }
        return elements;
    }

    @Override
    public InputNode visitInputDecl(WePLParser.InputDeclContext ctx) {
        List<ElementPropertyNode> properties = new ArrayList<>();
        List<EventNode> events = new ArrayList<>();
        List<StyleNode> styles = new ArrayList<>();

        for (var property : ctx.inputProperty()) {
            AstNode node = visitInputProperty(property);
            if (node instanceof EventNode event) {
                events.add(event);
            } else if (node instanceof StyleNode style) {
                styles.add(style);
            } else {
                properties.add((ElementPropertyNode) node);
            }
        }

        return new InputNode(line(ctx), column(ctx), ctx.inputType().getText(),
                ctx.ID().getText(), properties, events, styles);
    }

    @Override
    public AstNode visitInputProperty(WePLParser.InputPropertyContext ctx) {
        if (ctx.eventDecl() != null) {
            return visitEventDecl(ctx.eventDecl());
        }
        if (ctx.styleDecl() != null) {
            return visitStyleDecl(ctx.styleDecl());
        }

        // Keep all properties so duplicate checks can be done later.
        List<Expression> values = new ArrayList<>();
        if (ctx.OPTIONS() != null) {
            for (var literal : ctx.literal()) {
                values.add(visitLiteral(literal));
            }
        } else if (ctx.expression() != null) {
            values.add(visitExpression(ctx.expression()));
        } else if (ctx.numericLiteral() != null) {
            values.add(visitNumericLiteral(ctx.numericLiteral()));
        } else if (ctx.STRING_LITERAL() != null) {
            values.add(makeLiteral(ctx.STRING_LITERAL().getSymbol()));
        } else if (ctx.TRUE() != null) {
            values.add(makeLiteral(ctx.TRUE().getSymbol()));
        } else if (ctx.FALSE() != null) {
            values.add(makeLiteral(ctx.FALSE().getSymbol()));
        } else {
            values.add(makeLiteral(ctx.INT_LITERAL().getSymbol()));
        }
        return new ElementPropertyNode(line(ctx), column(ctx),
                ctx.getStart().getText(), values);
    }

    @Override
    public OutputNode visitOutputDecl(WePLParser.OutputDeclContext ctx) {
        List<ElementPropertyNode> properties = new ArrayList<>();
        List<StyleNode> styles = new ArrayList<>();

        for (var property : ctx.outputProperty()) {
            AstNode node = visitOutputProperty(property);
            if (node instanceof StyleNode style) {
                styles.add(style);
            } else {
                properties.add((ElementPropertyNode) node);
            }
        }
        return new OutputNode(line(ctx), column(ctx), ctx.outputType().getText(),
                ctx.ID().getText(), properties, styles);
    }

    @Override
    public AstNode visitOutputProperty(WePLParser.OutputPropertyContext ctx) {
        if (ctx.styleDecl() != null) {
            return visitStyleDecl(ctx.styleDecl());
        }
        Expression value;
        if (ctx.expression() != null) {
            value = visitExpression(ctx.expression());
        } else {
            value = makeLiteral(ctx.STRING_LITERAL().getSymbol());
        }
        return new ElementPropertyNode(line(ctx), column(ctx),
                ctx.getStart().getText(), List.of(value));
    }

    @Override
    public ButtonNode visitButtonDecl(WePLParser.ButtonDeclContext ctx) {
        List<ElementPropertyNode> properties = new ArrayList<>();
        List<EventNode> events = new ArrayList<>();
        List<StyleNode> styles = new ArrayList<>();

        for (var property : ctx.buttonProperty()) {
            AstNode node = visitButtonProperty(property);
            if (node instanceof EventNode event) {
                events.add(event);
            } else if (node instanceof StyleNode style) {
                styles.add(style);
            } else {
                properties.add((ElementPropertyNode) node);
            }
        }
        return new ButtonNode(line(ctx), column(ctx), ctx.ID().getText(),
                properties, events, styles);
    }

    @Override
    public AstNode visitButtonProperty(WePLParser.ButtonPropertyContext ctx) {
        if (ctx.eventDecl() != null) {
            return visitEventDecl(ctx.eventDecl());
        }
        if (ctx.styleDecl() != null) {
            return visitStyleDecl(ctx.styleDecl());
        }
        return new ElementPropertyNode(line(ctx), column(ctx), "label",
                List.of(makeLiteral(ctx.STRING_LITERAL().getSymbol())));
    }

    @Override
    public EventNode visitEventDecl(WePLParser.EventDeclContext ctx) {
        return new EventNode(line(ctx), column(ctx), ctx.eventType().getText(),
                ctx.ID().getText());
    }

    @Override
    public DataNode visitDataDecl(WePLParser.DataDeclContext ctx) {
        List<VariableDeclNode> variables = new ArrayList<>();
        for (var variable : ctx.variableDecl()) {
            variables.add(visitVariableDecl(variable));
        }
        return new DataNode(line(ctx), column(ctx), variables);
    }

    @Override
    public LinkNode visitLinkDecl(WePLParser.LinkDeclContext ctx) {
        StyleNode style = ctx.styleDecl() == null ? null : visitStyleDecl(ctx.styleDecl());
        return new LinkNode(line(ctx), column(ctx), ctx.ID(0).getText(),
                ctx.ID(1).getText(), decodeString(ctx.STRING_LITERAL().getText()), style);
    }

    @Override
    public StyleNode visitStyleDecl(WePLParser.StyleDeclContext ctx) {
        return new StyleNode(line(ctx), column(ctx), buildStyleProperties(ctx.styleProperty()));
    }

    private List<StylePropertyNode> buildStyleProperties(List<WePLParser.StylePropertyContext> contexts) {
        List<StylePropertyNode> properties = new ArrayList<>();
        for (var ctx : contexts) {
            properties.add(visitStyleProperty(ctx));
        }
        return properties;
    }

    @Override
    public StylePropertyNode visitStyleProperty(WePLParser.StylePropertyContext ctx) {
        var value = ctx.styleValue();
        String text;
        String type;

        if (value.numericLiteral() != null) {
            LiteralNode literal = visitNumericLiteral(value.numericLiteral());
            text = literal.getValue();
            type = literal.getType();
        } else if (value.ID() != null) {
            text = value.ID().getText();
            type = "keyword";
        } else {
            LiteralNode literal = makeLiteral(value.getStart());
            text = literal.getValue();
            type = literal.getType();
        }

        return new StylePropertyNode(line(ctx), column(ctx), ctx.ID().getText(), text, type);
    }

    @Override
    public ThemeUseNode visitThemeUse(WePLParser.ThemeUseContext ctx) {
        return new ThemeUseNode(line(ctx), column(ctx), ctx.ID().getText());
    }

    @Override
    public LayoutNode visitLayoutDecl(WePLParser.LayoutDeclContext ctx) {
        return new LayoutNode(line(ctx), column(ctx), ctx.ID().getText(),
                buildElements(ctx.element()));
    }

    @Override
    public CardNode visitCardDecl(WePLParser.CardDeclContext ctx) {
        return new CardNode(line(ctx), column(ctx), ctx.ID().getText(),
                buildElements(ctx.element()));
    }

    @Override
    public ContainerNode visitContainerDecl(WePLParser.ContainerDeclContext ctx) {
        return new ContainerNode(line(ctx), column(ctx), ctx.ID().getText(),
                buildElements(ctx.element()));
    }

    @Override
    public ResponsiveNode visitResponsiveDecl(WePLParser.ResponsiveDeclContext ctx) {
        List<LayoutSettingNode> layouts = new ArrayList<>();
        List<StyleNode> styles = new ArrayList<>();
        for (var property : ctx.responsiveProperty()) {
            if (property.styleDecl() != null) {
                styles.add(visitStyleDecl(property.styleDecl()));
            } else {
                layouts.add(new LayoutSettingNode(line(property), column(property),
                        property.ID().getText()));
            }
        }
        return new ResponsiveNode(line(ctx), column(ctx), ctx.INT_LITERAL().getText(), layouts, styles);
    }

    @Override
    public Statement visitStatement(WePLParser.StatementContext ctx) {
        return (Statement) visit(ctx.getChild(0));
    }

    private List<Statement> buildStatements(List<WePLParser.StatementContext> contexts) {
        List<Statement> statements = new ArrayList<>();
        for (var ctx : contexts) {
            statements.add(visitStatement(ctx));
        }
        return statements;
    }

    @Override
    public VariableDeclNode visitVariableDecl(WePLParser.VariableDeclContext ctx) {
        Expression initialValue = ctx.expression() == null ? null : visitExpression(ctx.expression());
        return new VariableDeclNode(line(ctx), column(ctx), ctx.dataType().getText(),
                ctx.ID().getText(), initialValue);
    }

    @Override
    public AssignmentNode visitAssignment(WePLParser.AssignmentContext ctx) {
        return new AssignmentNode(line(ctx), column(ctx), ctx.ID().getText(),
                visitExpression(ctx.expression()));
    }

    @Override
    public BlockNode visitBlock(WePLParser.BlockContext ctx) {
        return new BlockNode(line(ctx), column(ctx), buildStatements(ctx.statement()));
    }

    @Override
    public IfNode visitIfStatement(WePLParser.IfStatementContext ctx) {
        BlockNode thenBlock = visitBlock(ctx.block(0));
        Statement elseBranch = null;
        if (ctx.ifStatement() != null) {
            elseBranch = visitIfStatement(ctx.ifStatement());
        } else if (ctx.block().size() > 1) {
            elseBranch = visitBlock(ctx.block(1));
        }
        return new IfNode(line(ctx), column(ctx), visitExpression(ctx.expression()),
                thenBlock, elseBranch);
    }

    @Override
    public GoNode visitGoStatement(WePLParser.GoStatementContext ctx) {
        return new GoNode(line(ctx), column(ctx), ctx.ID().getText());
    }

    @Override
    public TransferNode visitTransferStatement(WePLParser.TransferStatementContext ctx) {
        return new TransferNode(line(ctx), column(ctx), ctx.getStart().getText(),
                ctx.ID(0).getText(), ctx.ID(1).getText(), visitExpression(ctx.expression()));
    }

    @Override
    public Expression visitExpression(WePLParser.ExpressionContext ctx) {
        return visitOrExpression(ctx.orExpression());
    }

    @Override
    public Expression visitOrExpression(WePLParser.OrExpressionContext ctx) {
        return buildBinary(ctx);
    }

    @Override
    public Expression visitAndExpression(WePLParser.AndExpressionContext ctx) {
        return buildBinary(ctx);
    }

    @Override
    public Expression visitEqualityExpression(WePLParser.EqualityExpressionContext ctx) {
        return buildBinary(ctx);
    }

    @Override
    public Expression visitComparisonExpression(WePLParser.ComparisonExpressionContext ctx) {
        return buildBinary(ctx);
    }

    @Override
    public Expression visitAdditiveExpression(WePLParser.AdditiveExpressionContext ctx) {
        return buildBinary(ctx);
    }

    @Override
    public Expression visitMultiplicativeExpression(WePLParser.MultiplicativeExpressionContext ctx) {
        return buildBinary(ctx);
    }

    // Build binary expressions from left to right at each precedence level.
    private Expression buildBinary(ParserRuleContext ctx) {
        Expression left = (Expression) visit(ctx.getChild(0));
        for (int i = 1; i < ctx.getChildCount(); i += 2) {
            Token operator = ((TerminalNode) ctx.getChild(i)).getSymbol();
            Expression right = (Expression) visit(ctx.getChild(i + 1));
            left = new BinaryExpression(operator.getLine(), operator.getCharPositionInLine(),
                    operator.getText(), left, right);
        }
        return left;
    }

    @Override
    public Expression visitUnaryExpression(WePLParser.UnaryExpressionContext ctx) {
        if (ctx.primaryExpression() != null) {
            return visitPrimaryExpression(ctx.primaryExpression());
        }
        return new UnaryExpression(line(ctx), column(ctx), ctx.getStart().getText(),
                visitUnaryExpression(ctx.unaryExpression()));
    }

    @Override
    public Expression visitPrimaryExpression(WePLParser.PrimaryExpressionContext ctx) {
        if (ctx.literal() != null) {
            return visitLiteral(ctx.literal());
        }
        if (ctx.ID() != null) {
            return new IdentifierNode(line(ctx), column(ctx), ctx.ID().getText());
        }
        // Parentheses affect the tree structure but are not AST nodes.
        return visitExpression(ctx.expression());
    }

    @Override
    public LiteralNode visitLiteral(WePLParser.LiteralContext ctx) {
        return makeLiteral(ctx.getStart());
    }

    @Override
    public LiteralNode visitNumericLiteral(WePLParser.NumericLiteralContext ctx) {
        String type = ctx.DOUBLE_LITERAL() != null ? "double" : "int";
        return new LiteralNode(line(ctx), column(ctx), type, ctx.getText());
    }

    private LiteralNode makeLiteral(Token token) {
        String type;
        String value = token.getText();

        switch (token.getType()) {
            case WePLParser.STRING_LITERAL:
                type = "string";
                value = decodeString(value);
                break;
            case WePLParser.INT_LITERAL:
                type = "int";
                break;
            case WePLParser.DOUBLE_LITERAL:
                type = "double";
                break;
            case WePLParser.TRUE:
            case WePLParser.FALSE:
                type = "boolean";
                break;
            default:
                throw new IllegalArgumentException("Unexpected literal: " + value);
        }

        return new LiteralNode(token.getLine(), token.getCharPositionInLine(), type, value);
    }

    // Remove the quotes and read the escape sequences.
    private String decodeString(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < text.length() - 1; i++) {
            char c = text.charAt(i);
            if (c == '\\') {
                char next = text.charAt(++i);
                switch (next) {
                    case 'n': result.append('\n'); break;
                    case 't': result.append('\t'); break;
                    case 'r': result.append('\r'); break;
                    case '"': result.append('"'); break;
                    case '\\': result.append('\\'); break;
                    default: throw new IllegalArgumentException("Invalid escape sequence");
                }
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    private int line(ParserRuleContext ctx) {
        return ctx.getStart().getLine();
    }

    private int column(ParserRuleContext ctx) {
        return ctx.getStart().getCharPositionInLine();
    }
}
