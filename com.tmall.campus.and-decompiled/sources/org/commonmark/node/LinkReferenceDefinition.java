package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public class LinkReferenceDefinition extends Node {
    public String destination;
    public String label;
    public String title;

    public LinkReferenceDefinition() {
    }

    public LinkReferenceDefinition(String str, String str2, String str3) {
        this.label = str;
        this.destination = str2;
        this.title = str3;
    }

    public String getLabel() {
        return this.label;
    }

    public String getDestination() {
        return this.destination;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
