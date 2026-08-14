package org.commonmark.node;

/* JADX INFO: loaded from: classes8.dex */
public class FencedCodeBlock extends Block {
    public char fenceChar;
    public int fenceIndent;
    public int fenceLength;
    public String info;
    public String literal;

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public char getFenceChar() {
        return this.fenceChar;
    }

    public void setFenceChar(char c) {
        this.fenceChar = c;
    }

    public int getFenceLength() {
        return this.fenceLength;
    }

    public void setFenceLength(int i) {
        this.fenceLength = i;
    }

    public int getFenceIndent() {
        return this.fenceIndent;
    }

    public void setFenceIndent(int i) {
        this.fenceIndent = i;
    }

    public String getInfo() {
        return this.info;
    }

    public void setInfo(String str) {
        this.info = str;
    }

    public String getLiteral() {
        return this.literal;
    }

    public void setLiteral(String str) {
        this.literal = str;
    }
}
