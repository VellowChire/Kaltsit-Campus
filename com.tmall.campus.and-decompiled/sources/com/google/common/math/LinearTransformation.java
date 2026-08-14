package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.taobao.android.weex_framework.util.AtomString;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LinearTransformation {
    public static LinearTransformationBuilder mapping(double d, double d2) {
        Preconditions.checkArgument(DoubleUtils.isFinite(d) && DoubleUtils.isFinite(d2));
        return new LinearTransformationBuilder(d, d2);
    }

    public static final class LinearTransformationBuilder {

        /* JADX INFO: renamed from: x1 */
        public final double f52565x1;

        /* JADX INFO: renamed from: y1 */
        public final double f52566y1;

        public LinearTransformationBuilder(double d, double d2) {
            this.f52565x1 = d;
            this.f52566y1 = d2;
        }

        public LinearTransformation withSlope(double d) {
            Preconditions.checkArgument(!Double.isNaN(d));
            if (DoubleUtils.isFinite(d)) {
                return new RegularLinearTransformation(d, this.f52566y1 - (this.f52565x1 * d));
            }
            return new VerticalLinearTransformation(this.f52565x1);
        }
    }

    public static LinearTransformation vertical(double d) {
        Preconditions.checkArgument(DoubleUtils.isFinite(d));
        return new VerticalLinearTransformation(d);
    }

    public static LinearTransformation horizontal(double d) {
        Preconditions.checkArgument(DoubleUtils.isFinite(d));
        return new RegularLinearTransformation(0.0d, d);
    }

    public static LinearTransformation forNaN() {
        return NaNLinearTransformation.INSTANCE;
    }

    public static final class RegularLinearTransformation extends LinearTransformation {

        @CheckForNull
        @LazyInit
        public LinearTransformation inverse = null;
        public final double slope;
        public final double yIntercept;

        public RegularLinearTransformation(double d, double d2) {
            this.slope = d;
            this.yIntercept = d2;
        }

        public String toString() {
            return String.format("y = %g * x + %g", Double.valueOf(this.slope), Double.valueOf(this.yIntercept));
        }
    }

    public static final class VerticalLinearTransformation extends LinearTransformation {

        @CheckForNull
        @LazyInit
        public LinearTransformation inverse = null;

        /* JADX INFO: renamed from: x */
        public final double f52567x;

        public VerticalLinearTransformation(double d) {
            this.f52567x = d;
        }

        public String toString() {
            return String.format("x = %g", Double.valueOf(this.f52567x));
        }
    }

    public static final class NaNLinearTransformation extends LinearTransformation {
        public static final NaNLinearTransformation INSTANCE = new NaNLinearTransformation();

        public String toString() {
            return AtomString.ATOM_EXT_NaN;
        }
    }
}
