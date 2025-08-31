package AST;

public class ComponentNode extends ASTNode {
    private SelectorNode selector;
    private TemplateNode template;
    private StylesNode styles;
    private ImportsNode imports;

    public ComponentNode(SelectorNode selector, TemplateNode template, StylesNode styles, ImportsNode imports) {
        this.selector = selector;
        this.template = template;
        this.styles = styles;
        this.imports = imports;
    }

    public SelectorNode getSelector() {
        return selector;
    }

    public TemplateNode getTemplate() {
        return template;
    }

    public StylesNode getStyles() {
        return styles;
    }

    public ImportsNode getImports() {
        return imports;
    }

    @Override
    public String toString() {
        return "Component:\n" +
                "  Selector: " + selector + "\n" +
                "  Template:\n" + template + "\n" +
                "  Styles:\n" + styles + "\n" +
                "  Imports:\n" + imports;
    }
}
