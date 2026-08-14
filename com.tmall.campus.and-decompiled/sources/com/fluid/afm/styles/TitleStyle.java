package com.fluid.afm.styles;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes4.dex */
public class TitleStyle {
    public static final TitleStyle TITLE_DEFAULT;
    public static final TitleStyle[] TITLE_DEFAULT_SIZES;
    private String icon;
    private final ParagraphStyle paragraph;
    private int paragraphSpacingBefore;
    private int sizeType;
    private Typeface typeface;

    static {
        TitleStyle titleStyle = new TitleStyle(1.0f);
        TITLE_DEFAULT = titleStyle;
        TITLE_DEFAULT_SIZES = new TitleStyle[]{create(1.3f), create(1.2f), create(1.1f), titleStyle, titleStyle, titleStyle};
    }

    public static TitleStyle create(float f) {
        return new TitleStyle(f);
    }

    public TitleStyle() {
        this.paragraph = new ParagraphStyle();
    }

    public TitleStyle(float f) {
        ParagraphStyle paragraphStyle = new ParagraphStyle();
        this.paragraph = paragraphStyle;
        paragraphStyle.fontSize(f);
        this.sizeType = 0;
    }

    public TitleStyle fontSize(float f) {
        this.paragraph.fontSize(f);
        return this;
    }

    public TitleStyle icon(String str) {
        this.icon = str;
        return this;
    }

    public TitleStyle sizeType(int i) {
        this.sizeType = i;
        return this;
    }

    public TitleStyle paragraphSpacing(int i) {
        this.paragraph.paragraphSpacing(i);
        return this;
    }

    public TitleStyle paragraphSpacingBefore(int i) {
        this.paragraphSpacingBefore = Math.max(0, i);
        return this;
    }

    public int paragraphSpacingBefore() {
        return this.paragraphSpacingBefore;
    }

    public TitleStyle setTypeface(Typeface typeface) {
        this.typeface = typeface;
        return this;
    }

    public String icon() {
        return this.icon;
    }

    public ParagraphStyle paragraph() {
        return this.paragraph;
    }

    public void apply(TextPaint textPaint) {
        if (this.paragraph.fontColor() != 0) {
            textPaint.setColor(this.paragraph.fontColor());
        }
        float fFontSize = this.paragraph.fontSize();
        if (fFontSize > 0.0f) {
            if (this.sizeType == 0) {
                textPaint.setTextSize(textPaint.getTextSize() * fFontSize);
            } else {
                textPaint.setTextSize(fFontSize);
            }
        }
        Typeface typeface = this.typeface;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        } else {
            textPaint.setFakeBoldText(true);
        }
    }
}
