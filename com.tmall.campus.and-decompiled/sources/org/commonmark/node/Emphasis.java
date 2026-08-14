package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public class Emphasis extends Node {
    public String delimiter;

    public Emphasis() {
    }

    public Emphasis(String str) {
        this.delimiter = str;
    }

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
