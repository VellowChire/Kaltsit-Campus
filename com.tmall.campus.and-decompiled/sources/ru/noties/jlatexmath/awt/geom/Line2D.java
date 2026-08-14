package ru.noties.jlatexmath.awt.geom;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes9.dex */
public class Line2D {

    public static class Float {

        /* JADX INFO: renamed from: x1 */
        public double f79052x1;

        /* JADX INFO: renamed from: x2 */
        public double f79053x2;

        /* JADX INFO: renamed from: y1 */
        public double f79054y1;

        /* JADX INFO: renamed from: y2 */
        public double f79055y2;

        public Float() {
        }

        public Float(float f, float f2, float f3, float f4) {
            setLine(f, f2, f3, f4);
        }

        public void setLine(double d, double d2, double d3, double d4) {
            this.f79052x1 = d;
            this.f79054y1 = d2;
            this.f79053x2 = d3;
            this.f79055y2 = d4;
        }

        public String toString() {
            return "Float{x1=" + this.f79052x1 + ", y1=" + this.f79054y1 + ", x2=" + this.f79053x2 + ", y2=" + this.f79055y2 + DinamicTokenizer.TokenRBR;
        }
    }
}
