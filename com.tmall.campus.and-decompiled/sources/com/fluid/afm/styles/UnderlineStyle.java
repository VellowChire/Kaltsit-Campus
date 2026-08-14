package com.fluid.afm.styles;

import com.fluid.afm.utils.Utils;

/* JADX INFO: loaded from: classes4.dex */
public class UnderlineStyle {
    private int height = Utils.dpToPx(6.0f);
    private int color = 2048292863;

    public static UnderlineStyle create(int i, int i2) {
        return new UnderlineStyle().setColor(i2).setHeight(i);
    }

    public int getHeight() {
        return this.height;
    }

    public int getColor() {
        return this.color;
    }

    public UnderlineStyle setHeight(int i) {
        this.height = Math.max(0, i);
        return this;
    }

    public UnderlineStyle setColor(int i) {
        this.color = i;
        return this;
    }
}
