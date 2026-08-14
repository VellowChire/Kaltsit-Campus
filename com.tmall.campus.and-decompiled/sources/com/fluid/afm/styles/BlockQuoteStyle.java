package com.fluid.afm.styles;

import com.fluid.afm.utils.Utils;

/* JADX INFO: loaded from: classes4.dex */
public class BlockQuoteStyle {
    private int leftMargin;
    private int lineColor;
    private static final int LINE_WIDTH = Utils.dpToPx(4.0f);
    private static final int LINE_MARGIN = Utils.dpToPx(24.0f);
    private static final int BOTTOM_MARGIN = Utils.dpToPx(8.0f);
    private int lineWidth = LINE_WIDTH;
    private int lineCornerRadius = -1;
    private int lineMargin = LINE_MARGIN;
    private int bottomMargin = BOTTOM_MARGIN;
    private final ParagraphStyle paragraph = new ParagraphStyle();

    public static BlockQuoteStyle create() {
        return new BlockQuoteStyle();
    }

    public static BlockQuoteStyle create(int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, int i8) {
        return create().lineWidth(i).lineColor(i2).lineCornerRadius(i3).lineMargin(i4).leftMargin(i6).bottomMargin(i5).fontSize(f).fontColor(i7).paragraphSpacing(i8);
    }

    public BlockQuoteStyle lineWidth(int i) {
        this.lineWidth = Math.max(0, i);
        return this;
    }

    public int lineWidth() {
        return this.lineWidth;
    }

    public BlockQuoteStyle lineColor(int i) {
        this.lineColor = i;
        return this;
    }

    public int lineColor() {
        return this.lineColor;
    }

    public BlockQuoteStyle lineCornerRadius(int i) {
        this.lineCornerRadius = Math.max(0, i);
        return this;
    }

    public int lineCornerRadius() {
        return this.lineCornerRadius;
    }

    public BlockQuoteStyle lineMargin(int i) {
        this.lineMargin = Math.max(0, i);
        return this;
    }

    public int lineMargin() {
        return this.lineMargin;
    }

    public BlockQuoteStyle bottomMargin(int i) {
        this.bottomMargin = Math.max(0, i);
        return this;
    }

    public int bottomMargin() {
        return this.bottomMargin;
    }

    public BlockQuoteStyle leftMargin(int i) {
        this.leftMargin = Math.max(0, i);
        return this;
    }

    public int leftMargin() {
        return this.leftMargin;
    }

    public BlockQuoteStyle fontSize(float f) {
        this.paragraph.fontSize(f);
        return this;
    }

    public float fontSize() {
        return this.paragraph.fontSize();
    }

    public BlockQuoteStyle fontColor(int i) {
        this.paragraph.fontColor(i);
        return this;
    }

    public int fontColor() {
        return this.paragraph.fontColor();
    }

    public BlockQuoteStyle paragraphSpacing(int i) {
        this.paragraph.paragraphSpacing(i);
        return this;
    }

    public int paragraphSpacing() {
        return this.paragraph.paragraphSpacing();
    }
}
