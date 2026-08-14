package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public class StrongEmphasis extends Node {
    public String delimiter;

    public StrongEmphasis() {
    }

    public StrongEmphasis(String str) {
        this.delimiter = str;
    }

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
