package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public class HtmlInline extends Node {
    public String literal;

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String getLiteral() {
        return this.literal;
    }

    public void setLiteral(String str) {
        this.literal = str;
    }
}
