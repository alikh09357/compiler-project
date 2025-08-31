import AST.*;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import sympolTable.*;
import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.Token;

public class BaseVisitors extends TSParserBaseVisitor<ASTNode> {


    @Override
    public ASTNode visitProgram(TSParser.ProgramContext ctx) {
        ProgramNode program = new ProgramNode();
        for (TSParser.StatementContext sctx : ctx.statement()) {
            ASTNode stmt = visit(sctx);   // سيستدعي visitImportStat إلخ
            program.addStatement(stmt);
        }
        return program;
    }



    // statement: importStatement #ImportStat | ... ;
    @Override
    public ASTNode visitImportStat(TSParser.ImportStatContext ctx) {
        TSParser.ImportStatementContext sctx = ctx.importStatement();

        // المكتبات داخل { ... }
        List<LibraryNode> libs = new ArrayList<>();
        for (TSParser.LibraryContext lctx : sctx.library()) {
            LibraryNode lib = (LibraryNode) visit(lctx); // يستدعي visitLibXXX تلقائيًا حسب الليبل
            libs.add(lib);
        }

        // المصدر بعد FROM (العنصر قبل ';')
        String source = "";
        int n = sctx.getChildCount();
        if (n >= 2) {
            source = sctx.getChild(n - 2).getText();
        }

        return new ImportStatementNode(libs, source);
    }



    @Override
    public ASTNode visitLibComponent(TSParser.LibComponentContext ctx) {
        return new LibraryNode("Component");
    }

    @Override
    public ASTNode visitLibInjectable(TSParser.LibInjectableContext ctx) {
        return new LibraryNode("Injectable");
    }

    @Override
    public ASTNode visitLibCommonModule(TSParser.LibCommonModuleContext ctx) {
        return new LibraryNode("CommonModule");
    }

    @Override
    public ASTNode visitLibInput(TSParser.LibInputContext ctx) {
        return new LibraryNode("Input");
    }

    @Override
    public ASTNode visitLibOutput(TSParser.LibOutputContext ctx) {
        return new LibraryNode("Output");
    }

    @Override
    public ASTNode visitLibEventEmitter(TSParser.LibEventEmitterContext ctx) {
        return new LibraryNode("EventEmitter");
    }

    @Override
    public ASTNode visitLibIdentifier(TSParser.LibIdentifierContext ctx) {
        return new LibraryNode(ctx.IDENTIFIER().getText());
    }

    @Override
    public ASTNode visitLipImportProvidersFrom(TSParser.LipImportProvidersFromContext ctx) {
        return new LibraryNode("ImportProvidersFrom");
    }

    @Override
    public ASTNode visitLipBootstrapApplication(TSParser.LipBootstrapApplicationContext ctx) {
        return new LibraryNode("BootstrapApplication");
    }

    @Override
    public ASTNode visitLipRoutes(TSParser.LipRoutesContext ctx) {
        return new LibraryNode("Routes");
    }

    @Override
    public ASTNode visitLipRouter(TSParser.LipRouterContext ctx) {
        return new LibraryNode("Router");
    }

    @Override
    public ASTNode visitLipRouterModule(TSParser.LipRouterModuleContext ctx) {
        return new LibraryNode("RouterModule");
    }

    @Override
    public ASTNode visitLibFormsModule(TSParser.LibFormsModuleContext ctx) {
        return new LibraryNode("FormsModule");
    }

    @Override
    public ASTNode visitLibBehaviorSubject(TSParser.LibBehaviorSubjectContext ctx) {
        return new LibraryNode("BehaviorSubject");
    }

    // statement: importStatement #ImportStat | ... ;

    // visit ServiceDecl: statement -> serviceDeclaration #ServiceDecl
    @Override
    public ASTNode visitServiceDecl(TSParser.ServiceDeclContext ctx) {
        TSParser.ServiceDeclarationContext serviceCtx = ctx.serviceDeclaration();
        ServiceBodyNode body = (ServiceBodyNode) visit(serviceCtx.serviceBody()); // visit child
        return new ServiceDeclarationNode(body);
    }
    @Override
    public ASTNode visitServiceBod(TSParser.ServiceBodContext ctx) {
        ServicePropertyNode property = (ServicePropertyNode) visit(ctx.serviceProperty());
        return new ServiceBodyNode(property);
    }
    @Override
    public ASTNode visitServiceProp(TSParser.ServicePropContext ctx) {
        String stringValue = ctx.STRING_LITERAL().getText(); // raw string with quotes
        return new ServicePropertyNode(stringValue); // سيتم إزالة علامات الاقتباس في الكلاس نفسه
    }
    // visit ServiceDecl: statement -> serviceDeclaration #ServiceDecl
    @Override
    public ASTNode visitEnumDecl(TSParser.EnumDeclContext ctx) {
        TSParser.EnumDeclarationContext sctx = ctx.enumDeclaration();

        String name = sctx.IDENTIFIER().getText();
        List<EnumMemberNode> members = new ArrayList<>();

        for (TSParser.EnumMemberContext mctx : sctx.enumBody().enumMember()) {
            EnumMemberNode member = (EnumMemberNode) visit(mctx);
            members.add(member);
        }

        return new EnumDeclarationNode(name, members);
    }
    @Override
    public ASTNode visitEnumValue(TSParser.EnumValueContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String number = ctx.NUMBER() != null ? ctx.NUMBER().getText() : null;
        return new EnumMemberNode(name, number);
    }

    /// /////////////
    @Override
    public ASTNode visitExprIdentifier(TSParser.ExprIdentifierContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        ExpressionNode index = null;

        if (ctx.expression() != null) {
            ASTNode indexNode = visit(ctx.expression());
            if (indexNode instanceof ExpressionNode) {
                index = (ExpressionNode) indexNode;
            }
        }

        return new IdentifierExpressionNode(name, index);
    }




    @Override
    public ASTNode visitExprNumber(TSParser.ExprNumberContext ctx) {
        return new NumberExpressionNode(ctx.NUMBER().getText());

    }


    @Override
    public ASTNode visitExprString(TSParser.ExprStringContext ctx) {
        return new StringExpressionNode(ctx.STRING_LITERAL().getText());
    }

    @Override
    public ASTNode visitExprAddSub(TSParser.ExprAddSubContext ctx) {
        ASTNode leftNode = visit(ctx.expression(0));
        ASTNode rightNode = visit(ctx.expression(1));
        String op = ctx.getChild(1).getText();

        if (leftNode instanceof ExpressionNode && rightNode instanceof ExpressionNode) {
            ExpressionNode left = (ExpressionNode) leftNode;
            ExpressionNode right = (ExpressionNode) rightNode;
            return new BinaryExpressionNode(op, left, right);

        }

        System.err.println("Error: visitExprAddSub expected ExpressionNode children");
        return null;
    }


    @Override
    public ASTNode visitExprMulDiv(TSParser.ExprMulDivContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.expression(0));
        ExpressionNode right = (ExpressionNode) visit(ctx.expression(1));

        String op = ctx.getChild(1).getText();
        return new BinaryExpressionNode(op, left, right);
    }


    @Override
    public ASTNode visitExprComparison(TSParser.ExprComparisonContext ctx) {
        ExpressionNode left = (ExpressionNode) visit(ctx.expression(0));
        ExpressionNode right = (ExpressionNode) visit(ctx.expression(1));

        String op = ctx.OPERATOR().getText();
        return new BinaryExpressionNode(op, left, right);
    }


    @Override
    public ASTNode visitExprInlineIf(TSParser.ExprInlineIfContext ctx) {
        ExpressionNode condition =(ExpressionNode) visit(ctx.expression(0));
        ExpressionNode thenExpr =(ExpressionNode) visit(ctx.expression(1));
        ExpressionNode elseExpr = (ExpressionNode)visit(ctx.expression(2));
        return new InlineIfExpressionNode(condition, thenExpr, elseExpr);
    }


    @Override
    public ASTNode visitExprThisAccess(TSParser.ExprThisAccessContext ctx) {
        List<String> chain = new ArrayList<>();

        for (ParseTree child : ctx.children) {
            String text = child.getText();

            // تجاهل "this" والنقاط
            if (text.equals("this") || text.equals(".")) {
                continue;
            }

            if (child instanceof TerminalNode terminal) {
                if (terminal.getSymbol().getType() == TSParser.IDENTIFIER) {
                    chain.add(terminal.getText());
                }
            } else if (child instanceof TSParser.FunctionCallContext functionCallCtx) {
                // يمكنك لاحقاً زيارته بـ visit(functionCallCtx) بدلاً من getText()
                chain.add(functionCallCtx.getText());
            } else if (child instanceof TSParser.ExpressionContext exprCtx) {
                // مستقبلاً: استدعاء visit() وتحليل الناتج لتحديد ما إذا كان IndexAccess مثلاً
                chain.add(exprCtx.getText());
            }
        }

        return new ThisAccessExpressionNode("this", chain);
    }



    @Override
    public ASTNode visitFunctionCall(TSParser.FunctionCallContext ctx) {
        // 👇 لتجميع اسم الدالة بالكامل مع التسلسل مثل: RouterModule.forRoot
        StringBuilder functionNameBuilder = new StringBuilder();

        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);

            if (child.getText().equals("(")) break; // نتوقف عند بداية الأقواس
            functionNameBuilder.append(child.getText());
        }

        String functionName = functionNameBuilder.toString();

        // 👇 زيارة المعاملات داخل الأقواس
        List<ExpressionNode> args = new ArrayList<>();
        if (ctx.argumentList() != null) {
            for (ParseTree child : ctx.argumentList().children) {
                if (child instanceof TSParser.ExpressionContext exprCtx) {
                    ASTNode argNode = visit(exprCtx);
                    if (argNode instanceof ExpressionNode exprNode) {
                        args.add(exprNode);
                    } else {
                        throw new RuntimeException("Unexpected argument type: " + argNode.getClass().getSimpleName());
                    }
                }
            }

        }

        return new FunctionCallExpressionNode(functionName, args);
    }

    private List<ExpressionNode> visitArguments(TSParser.ArgumentListContext ctx) {
        List<ExpressionNode> args = new ArrayList<>();
        for (TSParser.ArgumentContext argCtx : ctx.argument()) {
            args.add((ExpressionNode) visit(argCtx));
        }
        return args;
    }

    @Override
    public ASTNode visitExprArrowFunc(TSParser.ExprArrowFuncContext ctx) {
        TSParser.ArrowFunctionContext arrowFunc = ctx.arrowFunction();
        List<ParameterNode> parameters = new ArrayList<>();

        // قراءة الباراميترات من parameterListOrSingle
        TSParser.ParameterListOrSingleContext paramCtx = arrowFunc.parameterListOrSingle();
        if (paramCtx instanceof TSParser.ParamListContext paramListCtx) {
            if (paramListCtx.parameterList() != null) {
                for (TSParser.ParameterContext p : paramListCtx.parameterList().parameter()) {
                    parameters.add(new ParameterNode(p.IDENTIFIER().getText(), null));
                }
            }
        } else if (paramCtx instanceof TSParser.SingleParamContext singleParamCtx) {
            parameters.add(new ParameterNode(singleParamCtx.IDENTIFIER().getText(), null));
        }

        // بناء الجسم body
        ASTNode bodyNode = visit(arrowFunc.functionBody());
        BlockNode body;


        if (bodyNode instanceof BlockNode) {
            body = (BlockNode) bodyNode;
        } else if (bodyNode instanceof ExpressionNode expr) {
            List<StatementNode> stmts = new ArrayList<>();
            stmts.add(new ExpressionStatementNode(expr));
            body = new BlockNode(stmts);
        } else {
            throw new RuntimeException("Unexpected arrow function body type: " + bodyNode.getClass().getSimpleName());
        }

        return new ArrowFunctionExpressionNode(parameters, body);
    }



    @Override
    public ASTNode visitExprArray(TSParser.ExprArrayContext ctx) {
        List<ExpressionNode> elements = new ArrayList<>();

        TSParser.ParsedArrayContext arrayCtx = (TSParser.ParsedArrayContext) ctx.children.get(0);
        List<TSParser.ArrayElementContext> elementContexts = arrayCtx.arrayElement();

        for (TSParser.ArrayElementContext elementCtx : elementContexts) {
            elements.add((ExpressionNode) visit(elementCtx));
        }


        return new ArrayExpressionNode(elements);
    }


/// ////////////////////////class decl and related/////////////////////////////////////////
@Override
public ASTNode visitClassDecl(TSParser.ClassDeclContext ctx) {
    TSParser.ClassDeclarationContext classCtx = ctx.classDeclaration();

    // استخراج اسم الكلاس
    String className = classCtx.IDENTIFIER(0).getText();

    // التحقق مما إذا كان الكلاس مصدّرًا بـ EXPORT
    boolean isExported = classCtx.EXPORT() != null;

    // استخراج اسم السوبر كلاس إن وُجد
    String superClass = null;
    List<TerminalNode> ids = classCtx.IDENTIFIER();
    if (classCtx.EXTENDS() != null && ids.size() >= 2) {
        superClass = ids.get(1).getText(); // الثاني هو السوبر كلاس
    }

    // استخراج الواجهات إن وُجدت
    List<String> interfaces = new ArrayList<>();
    if (classCtx.IMPLEMENTS() != null) {
        int startIndex = (superClass != null) ? 2 : 1;
        for (int i = startIndex; i < ids.size(); i++) {
            interfaces.add(ids.get(i).getText());
        }
    }

    // زيارة أعضاء الكلاس
    List<ClassMemberNode> members = new ArrayList<>();
    for (TSParser.ClassBodyContext bodyCtx : classCtx.classBody()) {
        ASTNode member = visit(bodyCtx);
        if (member instanceof ClassMemberNode classMember) {
            members.add(classMember);
        }
    }

    // إرجاع عقدة ClassDeclarationNode
    return new ClassDeclarationNode(className, superClass, interfaces, members, isExported);
}
    @Override
    public ASTNode visitConstructorDecl(TSParser.ConstructorDeclContext ctx) {
        List<ParameterNode> parameters = new ArrayList<>();

        // استخراج قائمة المعاملات من children
        TSParser.ParameterListContext paramListCtx = null;
        for (ParseTree child : ctx.children) {
            if (child instanceof TSParser.ParameterListContext) {
                paramListCtx = (TSParser.ParameterListContext) child;
                break;
            }
        }

        if (paramListCtx != null) {
            for (TSParser.ParameterContext p : paramListCtx.parameter()) {
                String paramName = p.IDENTIFIER().getText();
                String paramType = (p.type() != null) ? p.type().getText() : null;
                parameters.add(new ParameterNode(paramName, paramType));
            }
        }


        // استخراج جسم الدالة
        List<ASTNode> bodyStatements = new ArrayList<>();
        TSParser.MethodBodyContext bodyCtx = null;

        for (ParseTree child : ctx.children) {
            if (child instanceof TSParser.MethodBodyContext) {
                bodyCtx = (TSParser.MethodBodyContext) child;
                break;
            }
        }

        if (bodyCtx != null) {
            bodyStatements = buildStatementsFromMethodBody(bodyCtx);
        }

        return new ConstructorNode(parameters, bodyStatements);
    }

    // أضف هذا التابع داخل نفس الكلاس
    private List<ASTNode> buildStatementsFromMethodBody(TSParser.MethodBodyContext ctx) {
        List<ASTNode> statements = new ArrayList<>();
        if (ctx != null) {
            for (TSParser.StatementContext stmtCtx : ctx.statement()) {
                ASTNode stmt = visit(stmtCtx);
                if (stmt != null) {
                    statements.add(stmt);
                }
            }
        }
        return statements;
    }


    @Override
    public ASTNode visitMethodDecl(TSParser.MethodDeclContext ctx) {
        String name = null;
        List<ParameterNode> parameters = new ArrayList<>();
        String returnType = null;
        String modifier = null;
        TSParser.MethodBodyContext bodyCtx = null;

        for (ParseTree child : ctx.children) {
            if (child instanceof TerminalNode terminal && terminal.getSymbol().getType() == TSLexer.IDENTIFIER) {
                name = terminal.getText();
            } else if (child instanceof TSParser.ParameterContext param) {
                String paramName = param.IDENTIFIER().getText();
                String paramType = (param.type() != null) ? param.type().getText() : null;
                parameters.add(new ParameterNode(paramName, paramType));
            } else if (child instanceof TSParser.TypeContext t) {
                returnType = t.getText();
            } else if (child instanceof TSParser.MethodBodyContext b) {
                bodyCtx = b;
            }
        }

//        if (ctx.getParent().getChildCount() > 0) {
//            String maybeModifier = ctx.getParent().getChild(0).getText();
//            if ("public".equals(maybeModifier) || "private".equals(maybeModifier)) {
//                modifier = maybeModifier;
//            }
//        }

        List<ASTNode> bodyStatements = bodyCtx != null
                ? buildStatementsFromMethodBody(bodyCtx)
                : new ArrayList<>();

        return new MethodNode(name, parameters, returnType, bodyStatements);
    }
    @Override
    public ASTNode visitPropertyDeclaration(TSParser.PropertyDeclarationContext ctx) {
        // استخراج modifier من parent
        String modifier = null;
        ParserRuleContext parent = ctx.getParent();
        if (parent != null && parent.getChildCount() > 0) {
            String firstToken = parent.getChild(0).getText();
            if ("public".equals(firstToken) || "private".equals(firstToken)) {
                modifier = firstToken;
            }
        }

        // الاسم
        String name = ctx.IDENTIFIER().getText();

        TypeNode type = null;
        ParseTree typeCtx = ctx.type();
        if (typeCtx != null) {
            ASTNode node = (ASTNode) visit(typeCtx);
            if (node instanceof TypeNode) {
                type = (TypeNode) node;
            }
        }


        // هل مصفوفة؟
        boolean isArray = ctx.LBRACKET() != null && ctx.RBRACKET() != null;

        // القيمة الابتدائية
        ASTNode value = null;
        if (ctx.expression() != null) {
            value = visit(ctx.expression());
        }

        return new PropertyNode(name, type, value, isArray, modifier);
    }

    @Override
    public ASTNode visitNumberType(TSParser.NumberTypeContext ctx) {
        return new NumberTypeNode();
    }

    @Override
    public ASTNode visitStringType(TSParser.StringTypeContext ctx) {
        return new StringTypeNode();
    }

    @Override
    public ASTNode visitBooleanType(TSParser.BooleanTypeContext ctx) {
        return new BooleanTypeNode();
    }

    @Override
    public ASTNode visitVoidType(TSParser.VoidTypeContext ctx) {
        return new VoidTypeNode();
    }

    @Override
    public ASTNode visitAnyType(TSParser.AnyTypeContext ctx) {
        return new AnyTypeNode();
    }

    @Override
    public ASTNode visitObjectType(TSParser.ObjectTypeContext ctx) {
        return new CustomTypeNode("object");
    }

    @Override
    public ASTNode visitRouterType(TSParser.RouterTypeContext ctx) {
        return new CustomTypeNode("Router");
    }

    @Override
    public ASTNode visitRoutesType(TSParser.RoutesTypeContext ctx) {
        return new CustomTypeNode("Routes");
    }

    @Override
    public ASTNode visitIdentifierType(TSParser.IdentifierTypeContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        return new CustomTypeNode(name);
    }
    @Override
    public ASTNode visitGenericType(TSParser.GenericTypeContext ctx) {
        String baseType = null;

        if (ctx.BehaviorSubject() != null) {
            baseType = ctx.BehaviorSubject().getText();
        } else if (ctx.ReplaySubject() != null) {
            baseType = ctx.ReplaySubject().getText();
        } else if (ctx.Subject() != null) {
            baseType = ctx.Subject().getText();
        } else if (ctx.AsyncSubject() != null) {
            baseType = ctx.AsyncSubject().getText();
        }

        List<TypeNode> typeArgs = new ArrayList<>();
        if (ctx.type() != null && !ctx.type().isEmpty()) {
            for (TSParser.TypeContext t : ctx.type()) {
                TypeNode node = (TypeNode) visit(t);
                typeArgs.add(node);
            }
        }
        boolean isArray = ctx.LBRACKET() != null && ctx.RBRACKET() != null;

        return new GenericTypeNode(baseType, typeArgs, isArray);
    }
    @Override
    public ASTNode visitValString(TSParser.ValStringContext ctx) {
        String text = ctx.STRING_LITERAL().getText();
        return new StringValueNode(text.substring(1, text.length() - 1)); // لإزالة علامات ""
    }

    @Override
    public ASTNode visitValNumber(TSParser.ValNumberContext ctx) {
        return new NumberValueNode(ctx.NUMBER().getText());
    }

    @Override
    public ASTNode visitValIdentifier(TSParser.ValIdentifierContext ctx) {
        return new IdentifierValueNode(ctx.IDENTIFIER().getText());
    }

    @Override
    public ASTNode visitValTrue(TSParser.ValTrueContext ctx) {
        return new BooleanValueNode(true);
    }

    @Override
    public ASTNode visitValFalse(TSParser.ValFalseContext ctx) {
        return new BooleanValueNode(false);
    }

    @Override
    public ASTNode visitValNull(TSParser.ValNullContext ctx) {
        return new NullValueNode();
    }

//    @Override
//    public ASTNode visitValobject(TSParser.ValobjectContext ctx) {
//        ObjectNode object = (ObjectNode) visit(ctx.object());
//        return new ObjectValueNode(object);
//    }
//
//    @Override
//    public ASTNode visitValArray(TSParser.ValArrayContext ctx) {
//        ArrayNode array = (ArrayNode) visit(ctx.array());
//        return new ArrayValueNode(array);
//    }



        @Override
        public ASTNode visitValobject(TSParser.ValobjectContext ctx) {
            ObjectDeclarationNode objNode = (ObjectDeclarationNode) visit(ctx.object());
            return new ObjectValueNode(objNode);
        }

    @Override
    public ASTNode visitArrayObject(TSParser.ArrayObjectContext ctx) {
        ObjectDeclarationNode objNode = (ObjectDeclarationNode) visit(ctx.object());
        return new ObjectValueNode(objNode);
    }


    // تأكد من أن لديك زائرًا لـ objectDeclaration
    @Override
    public ASTNode visitObjectDeclaration(TSParser.ObjectDeclarationContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String className = ctx.genericType() != null ? ctx.genericType().getText() : null;


        List<ValueNode> args = new ArrayList<>();
        if (ctx.value() != null) {
            for (TSParser.ValueContext valCtx : ctx.value()) {
                ASTNode valNode = visit(valCtx);
                if (valNode instanceof ValueNode) {
                    args.add((ValueNode) valNode);
                }
            }
        }


        return new ObjectDeclarationNode(name, className, null, args);

    }
    @Override
    public ASTNode visitComponentDecl(TSParser.ComponentDeclContext ctx) {
        SelectorNode selector = null;
        TemplateNode template = null;
        StylesNode styles = null;
        ImportsNode imports = null;

        for (ParseTree child : ctx.children) {
            if (child instanceof TSParser.SelectorPropContext selectorProp) {
                selector = (SelectorNode) visitSelectorProp(selectorProp);
            } else if (child instanceof TSParser.TemplatePropContext templateProp) {
                template = (TemplateNode) visitTemplateProp(templateProp);
            } else if (child instanceof TSParser.StylesPropContext stylesProp) {
                styles = (StylesNode) visitStylesProp(stylesProp);
            } else if (child instanceof TSParser.ImportsPropContext importsProp) {
                imports = (ImportsNode) visitImportsProp(importsProp);
            }
        }

        return new ComponentNode(selector, template, styles, imports);
    }


    @Override
    public ASTNode visitSelectorProp(TSParser.SelectorPropContext ctx) {
        System.out.println("Visiting Selector: " + ctx.getText());
        return new SelectorNode(ctx.STRING_LITERAL().getText());
    }



    @Override
    public ASTNode visitTemplateProp(TSParser.TemplatePropContext ctx) {
        List<HtmlNode> htmlNodes = new ArrayList<>();
        for (TSParser.HtmlElementContext html : ctx.templateContent().htmlElement()) {
            ASTNode node = visit(html);
            if (node instanceof HtmlNode) {
                htmlNodes.add((HtmlNode) node);
            }
        }
        return new TemplateNode(htmlNodes);
    }
    @Override
    public ASTNode visitStylesProp(TSParser.StylesPropContext ctx) {
        List<CssBlockNode> blocks = new ArrayList<>();
        for (TSParser.CssBlockContext cssCtx : ctx.stylesContent().cssBlock()) {
            ASTNode node = visit(cssCtx);
            if (node instanceof CssBlockNode) {
                blocks.add((CssBlockNode) node);
            }
        }
        return new StylesNode(blocks);
    }
//    @Override
//    public ASTNode visitImportsProp(TSParser.ImportsPropContext ctx) {
//        List<ASTNode> elements = new ArrayList<>();
//        for (TSParser.ArrayElementContext elCtx : ctx.array().arrayElement()) {
//            ASTNode node = visit(elCtx);
//            elements.add(node); // يمكن أن تكون ValueNode أو ObjectNode
//        }
//        return new ImportsNode(elements);
//    }

}



