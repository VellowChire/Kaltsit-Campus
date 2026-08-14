package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public abstract class CustomNode extends Node {
    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
