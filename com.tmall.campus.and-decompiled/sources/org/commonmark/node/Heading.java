package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public class Heading extends Block {
    public int level;

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }
}
