// Generated from C:/Users/Dell/Desktop/AngularCompiler-main/src/TSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link TSParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface TSParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link TSParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(TSParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportStat}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStat(TSParser.ImportStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDecl(TSParser.ClassDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComponentDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDecl(TSParser.ComponentDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDecl(TSParser.FunctionDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowFun}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFun(TSParser.ArrowFunContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDecl(TSParser.VariableDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayDecl(TSParser.ArrayDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TupleDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleDecl(TSParser.TupleDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EnumDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumDecl(TSParser.EnumDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionCallStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallStatement(TSParser.FunctionCallStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(TSParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InterfaceDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDecl(TSParser.InterfaceDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDecl(TSParser.ObjectDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ServiceDecl}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceDecl(TSParser.ServiceDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignmentStat}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentStat(TSParser.AssignmentStatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NavigateStatement}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNavigateStatement(TSParser.NavigateStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStat}
	 * labeled alternative in {@link TSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStat(TSParser.IfStatContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(TSParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(TSParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NavigateCal}
	 * labeled alternative in {@link TSParser#navigateCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNavigateCal(TSParser.NavigateCalContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#assignmentStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentStatement(TSParser.AssignmentStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#serviceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceDeclaration(TSParser.ServiceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ServiceBod}
	 * labeled alternative in {@link TSParser#serviceBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceBod(TSParser.ServiceBodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ServiceProp}
	 * labeled alternative in {@link TSParser#serviceProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceProp(TSParser.ServicePropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarTypedDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarTypedDecl(TSParser.VarTypedDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarArrowFuncDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarArrowFuncDecl(TSParser.VarArrowFuncDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarExpression}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarExpression(TSParser.VarExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarFuncDecl}
	 * labeled alternative in {@link TSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarFuncDecl(TSParser.VarFuncDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#arrayDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayDeclaration(TSParser.ArrayDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#arrayValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayValue(TSParser.ArrayValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#tupleDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleDeclaration(TSParser.TupleDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#tupleType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleType(TSParser.TupleTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#tupleValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleValue(TSParser.TupleValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(TSParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(TSParser.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParamList}
	 * labeled alternative in {@link TSParser#parameterListOrSingle}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(TSParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SingleParam}
	 * labeled alternative in {@link TSParser#parameterListOrSingle}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSingleParam(TSParser.SingleParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(TSParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(TSParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#returnType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnType(TSParser.ReturnTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#functionBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBody(TSParser.FunctionBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(TSParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#argumentList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentList(TSParser.ArgumentListContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(TSParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprComparison}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprComparison(TSParser.ExprComparisonContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprIdentifier}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprIdentifier(TSParser.ExprIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprString}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprString(TSParser.ExprStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprArrowFunc}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprArrowFunc(TSParser.ExprArrowFuncContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprFalse}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprFalse(TSParser.ExprFalseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprTrue}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprTrue(TSParser.ExprTrueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprThisAccess}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprThisAccess(TSParser.ExprThisAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprArray}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprArray(TSParser.ExprArrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAddSub}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAddSub(TSParser.ExprAddSubContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprInlineIf}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprInlineIf(TSParser.ExprInlineIfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprFunctionCall}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprFunctionCall(TSParser.ExprFunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMulDiv}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMulDiv(TSParser.ExprMulDivContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprNumber}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprNumber(TSParser.ExprNumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprNull}
	 * labeled alternative in {@link TSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprNull(TSParser.ExprNullContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDeclaration(TSParser.InterfaceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#interfaceBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceBody(TSParser.InterfaceBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyMember}
	 * labeled alternative in {@link TSParser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyMember(TSParser.PropertyMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodMember}
	 * labeled alternative in {@link TSParser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodMember(TSParser.MethodMemberContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#propertySignature}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertySignature(TSParser.PropertySignatureContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#methodSignature}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodSignature(TSParser.MethodSignatureContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#enumDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumDeclaration(TSParser.EnumDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#enumBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumBody(TSParser.EnumBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EnumValue}
	 * labeled alternative in {@link TSParser#enumMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumValue(TSParser.EnumValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(TSParser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibComponent}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibComponent(TSParser.LibComponentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibInjectable}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibInjectable(TSParser.LibInjectableContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibCommonModule}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibCommonModule(TSParser.LibCommonModuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibInput}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibInput(TSParser.LibInputContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibOutput}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibOutput(TSParser.LibOutputContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibEventEmitter}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibEventEmitter(TSParser.LibEventEmitterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibIdentifier}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibIdentifier(TSParser.LibIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LipImportProvidersFrom}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLipImportProvidersFrom(TSParser.LipImportProvidersFromContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LipBootstrapApplication}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLipBootstrapApplication(TSParser.LipBootstrapApplicationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LipRoutes}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLipRoutes(TSParser.LipRoutesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LipRouter}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLipRouter(TSParser.LipRouterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LipRouterModule}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLipRouterModule(TSParser.LipRouterModuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibFormsModule}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibFormsModule(TSParser.LibFormsModuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LibBehaviorSubject}
	 * labeled alternative in {@link TSParser#library}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLibBehaviorSubject(TSParser.LibBehaviorSubjectContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(TSParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link TSParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDecl(TSParser.PropertyDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodDecl}
	 * labeled alternative in {@link TSParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDecl(TSParser.MethodDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstructorDecl}
	 * labeled alternative in {@link TSParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDecl(TSParser.ConstructorDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(TSParser.ConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDeclaration(TSParser.PropertyDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#objectDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDeclaration(TSParser.ObjectDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(TSParser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#arrayInline}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayInline(TSParser.ArrayInlineContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodBody(TSParser.MethodBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#componentDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDeclaration(TSParser.ComponentDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentBody(TSParser.ComponentBodyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SelectorProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorProp(TSParser.SelectorPropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StandaloneProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStandaloneProp(TSParser.StandalonePropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TemplateProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateProp(TSParser.TemplatePropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StylesProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesProp(TSParser.StylesPropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportsProp}
	 * labeled alternative in {@link TSParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportsProp(TSParser.ImportsPropContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValString}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValString(TSParser.ValStringContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValIdentifier}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValIdentifier(TSParser.ValIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValNumber}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValNumber(TSParser.ValNumberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValTrue}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValTrue(TSParser.ValTrueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Valobject}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValobject(TSParser.ValobjectContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Func}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc(TSParser.FuncContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValFalse}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValFalse(TSParser.ValFalseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValNull}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValNull(TSParser.ValNullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValArray}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValArray(TSParser.ValArrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValCommonModule}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValCommonModule(TSParser.ValCommonModuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValRouterModule}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValRouterModule(TSParser.ValRouterModuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValFormsModule}
	 * labeled alternative in {@link TSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValFormsModule(TSParser.ValFormsModuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParsedArray}
	 * labeled alternative in {@link TSParser#array}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParsedArray(TSParser.ParsedArrayContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParsedArr}
	 * labeled alternative in {@link TSParser#array}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParsedArr(TSParser.ParsedArrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArryValue}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArryValue(TSParser.ArryValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArryExpression}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArryExpression(TSParser.ArryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayObject}
	 * labeled alternative in {@link TSParser#arrayElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayObject(TSParser.ArrayObjectContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParsedObject}
	 * labeled alternative in {@link TSParser#object}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParsedObject(TSParser.ParsedObjectContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjField}
	 * labeled alternative in {@link TSParser#objectField}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjField(TSParser.ObjFieldContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#genericType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericType(TSParser.GenericTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumberType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberType(TSParser.NumberTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringType(TSParser.StringTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AnyType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnyType(TSParser.AnyTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectType(TSParser.ObjectTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BooleanType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanType(TSParser.BooleanTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VoidType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVoidType(TSParser.VoidTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RouterType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRouterType(TSParser.RouterTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RoutesType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRoutesType(TSParser.RoutesTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierType}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierType(TSParser.IdentifierTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GenericTypeg}
	 * labeled alternative in {@link TSParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericTypeg(TSParser.GenericTypegContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#templateContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateContent(TSParser.TemplateContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlRules}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlRules(TSParser.HtmlRulesContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlElements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElements(TSParser.HtmlElementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(TSParser.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContent(TSParser.HtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BasicAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBasicAttribute(TSParser.BasicAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BracketAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBracketAttribute(TSParser.BracketAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionAttribute(TSParser.FunctionAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgForAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgForAttribute(TSParser.NgForAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgModelAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgModelAttribute(TSParser.NgModelAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgIfAttribute}
	 * labeled alternative in {@link TSParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgIfAttribute(TSParser.NgIfAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlChardata}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlChardata(TSParser.HtmlChardataContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlMisc}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlMisc(TSParser.HtmlMiscContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#htmlComment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlComment(TSParser.HtmlCommentContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#stylesContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesContent(TSParser.StylesContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#cssBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssBlock(TSParser.CssBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#selectorGroup}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorGroup(TSParser.SelectorGroupContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(TSParser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(TSParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CssRgbaVal}
	 * labeled alternative in {@link TSParser#cssvalue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssRgbaVal(TSParser.CssRgbaValContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CssHexVal}
	 * labeled alternative in {@link TSParser#cssvalue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssHexVal(TSParser.CssHexValContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CssFloatVal}
	 * labeled alternative in {@link TSParser#cssvalue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssFloatVal(TSParser.CssFloatValContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CssNumberVal}
	 * labeled alternative in {@link TSParser#cssvalue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssNumberVal(TSParser.CssNumberValContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CssIdentList}
	 * labeled alternative in {@link TSParser#cssvalue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssIdentList(TSParser.CssIdentListContext ctx);
}