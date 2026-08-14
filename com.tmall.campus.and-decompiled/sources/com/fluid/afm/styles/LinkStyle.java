package com.fluid.afm.styles;

/* JADX INFO: loaded from: classes4.dex */
public class LinkStyle {
    private int fontColor;
    private String icon;
    private boolean isBold;
    private int space;
    private boolean underline = true;

    public static LinkStyle create() {
        return new LinkStyle();
    }

    public static LinkStyle create(int i, int i2, String str, boolean z, boolean z2) {
        LinkStyle linkStyle = new LinkStyle();
        linkStyle.fontColor = i;
        linkStyle.space = i2;
        linkStyle.icon = str;
        linkStyle.underline = z;
        linkStyle.isBold = z2;
        return linkStyle;
    }

    public LinkStyle fontColor(int i) {
        this.fontColor = i;
        return this;
    }

    public int fontColor() {
        return this.fontColor;
    }

    public LinkStyle space(int i) {
        this.space = Math.max(0, i);
        return this;
    }

    public int space() {
        return this.space;
    }

    public LinkStyle icon(String str) {
        this.icon = str;
        return this;
    }

    public String icon() {
        return this.icon;
    }

    public LinkStyle underline(boolean z) {
        this.underline = z;
        return this;
    }

    public boolean underline() {
        return this.underline;
    }

    public LinkStyle isBold(boolean z) {
        this.isBold = z;
        return this;
    }

    public boolean isBold() {
        return this.isBold;
    }
}
