package com.fluid.afm.styles;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class FootnoteStyle {
    public static final int STYLE_CIRCLE = 0;
    public static final int STYLE_RECTANGLE = 1;
    private float radius;
    private float size;
    private int style;
    private int backgroundColor = 504788991;
    private int textColor = -15841126;
    private boolean bold = false;
    private float fontSize = 20.0f;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    public static FootnoteStyle create() {
        return new FootnoteStyle();
    }

    public static FootnoteStyle create(int i, int i2) {
        return new FootnoteStyle().textColor(i).backgroundColor(i2);
    }

    public FootnoteStyle backgroundColor(int i) {
        this.backgroundColor = i;
        return this;
    }

    public int backgroundColor() {
        return this.backgroundColor;
    }

    public float fontSize() {
        return this.fontSize;
    }

    public FootnoteStyle size(float f) {
        this.size = Math.max(0.0f, f);
        return this;
    }

    public float size() {
        return this.size;
    }

    public FootnoteStyle fontSize(float f) {
        this.fontSize = Math.max(0.0f, f);
        return this;
    }

    public FootnoteStyle textColor(int i) {
        this.textColor = i;
        return this;
    }

    public int textColor() {
        return this.textColor;
    }

    public FootnoteStyle isBold(boolean z) {
        this.bold = z;
        return this;
    }

    public boolean isBold() {
        return this.bold;
    }

    public FootnoteStyle style(int i) {
        this.style = i;
        return this;
    }

    public int style() {
        return this.style;
    }

    public FootnoteStyle radius(float f) {
        this.radius = Math.max(0.0f, f);
        return this;
    }

    public float radius() {
        return this.radius;
    }
}
