package com.fluid.afm.styles;

import com.fluid.afm.utils.ParseUtil;

/* JADX INFO: loaded from: classes4.dex */
public class OrderStyle {
    private boolean bold = true;
    private int fontColor;
    private float fontSize;
    private int leading;
    private int leadingSpacing;
    private Shape shape;

    public static OrderStyle create() {
        return new OrderStyle().leading(ParseUtil.parseDp("12px")).isBold(true).leadingSpacing(ParseUtil.parseDp("12px"));
    }

    public OrderStyle orderFontColor(int i) {
        this.fontColor = i;
        return this;
    }

    public int orderFontColor() {
        return this.fontColor;
    }

    public OrderStyle orderFontSize(float f) {
        this.fontSize = Math.max(0.0f, f);
        return this;
    }

    public float orderFontSize() {
        return this.fontSize;
    }

    public OrderStyle setShape(Shape shape) {
        this.shape = shape;
        return this;
    }

    public Shape shape() {
        return this.shape;
    }

    public OrderStyle leading(int i) {
        this.leading = Math.max(0, i);
        return this;
    }

    public int leading() {
        return this.leading;
    }

    public OrderStyle leadingSpacing(int i) {
        this.leadingSpacing = Math.max(0, i);
        return this;
    }

    public int leadingSpacing() {
        return this.leadingSpacing;
    }

    public OrderStyle isBold(boolean z) {
        this.bold = z;
        return this;
    }

    public boolean isBold() {
        return this.bold;
    }
}
