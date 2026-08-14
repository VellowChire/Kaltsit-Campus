package ru.noties.jlatexmath.awt.geom;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes9.dex */
public class RoundRectangle2D {

    public static class Float {
        public float archeight;
        public float arcwidth;
        public float height;
        public float width;

        /* JADX INFO: renamed from: x */
        public float f79062x;

        /* JADX INFO: renamed from: y */
        public float f79063y;

        public Float(float f, float f2, float f3, float f4, float f5, float f6) {
            this.f79062x = f;
            this.f79063y = f2;
            this.width = f3;
            this.height = f4;
            this.arcwidth = f5;
            this.archeight = f6;
        }

        public String toString() {
            return "Float{x=" + this.f79062x + ", y=" + this.f79063y + ", width=" + this.width + ", height=" + this.height + ", arcwidth=" + this.arcwidth + ", archeight=" + this.archeight + DinamicTokenizer.TokenRBR;
        }
    }
}
