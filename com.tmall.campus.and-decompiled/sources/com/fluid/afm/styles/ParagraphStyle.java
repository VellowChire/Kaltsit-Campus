package com.fluid.afm.styles;

/* JADX INFO: loaded from: classes4.dex */
public class ParagraphStyle {
    private int fontColor;
    private float fontSize;
    private int lineHeight;
    private int paragraphSpacing = -1;

    public static ParagraphStyle create() {
        return new ParagraphStyle();
    }

    public ParagraphStyle fontSize(float f) {
        this.fontSize = Math.max(0.0f, f);
        return this;
    }

    public float fontSize() {
        return this.fontSize;
    }

    public ParagraphStyle fontColor(int i) {
        this.fontColor = i;
        return this;
    }

    public int fontColor() {
        return this.fontColor;
    }

    public ParagraphStyle lineHeight(int i) {
        this.lineHeight = Math.max(0, i);
        return this;
    }

    public int lineHeight() {
        return this.lineHeight;
    }

    public ParagraphStyle paragraphSpacing(int i) {
        this.paragraphSpacing = Math.max(0, i);
        return this;
    }

    public int paragraphSpacing() {
        return this.paragraphSpacing;
    }
}
