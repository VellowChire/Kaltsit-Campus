package com.fluid.afm.styles;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes4.dex */
public class HorizonRuleStyle {
    private int height;
    private int paragraphSpacingBefore;
    private int color = 0;
    private final ParagraphStyle paragraph = new ParagraphStyle();

    public static HorizonRuleStyle create() {
        return new HorizonRuleStyle();
    }

    public static HorizonRuleStyle create(int i, int i2, int i3, int i4) {
        HorizonRuleStyle horizonRuleStyle = new HorizonRuleStyle();
        horizonRuleStyle.height = i;
        horizonRuleStyle.color = i2;
        horizonRuleStyle.paragraph.paragraphSpacing(i3);
        horizonRuleStyle.paragraphSpacingBefore = i4;
        return horizonRuleStyle;
    }

    public HorizonRuleStyle setHeight(int i) {
        this.height = Math.max(0, i);
        return this;
    }

    public HorizonRuleStyle setColor(int i) {
        this.color = i;
        return this;
    }

    public HorizonRuleStyle paragraphSpacing(int i) {
        this.paragraph.paragraphSpacing(i);
        return this;
    }

    public HorizonRuleStyle paragraphSpacingBefore(int i) {
        this.paragraphSpacingBefore = Math.max(0, i);
        return this;
    }

    public int paragraphSpacingBefore() {
        return this.paragraphSpacingBefore;
    }

    public int getHeight() {
        return this.height;
    }

    public int getColor() {
        return this.color;
    }

    public ParagraphStyle paragraph() {
        return this.paragraph;
    }

    public void apply(Paint paint) {
        int i = this.color;
        if (i != 0) {
            paint.setColor(i);
        } else {
            paint.setColor(-1118482);
        }
        paint.setStyle(Paint.Style.FILL);
        int i2 = this.height;
        if (i2 >= 0) {
            paint.setStrokeWidth(i2);
        }
    }
}
