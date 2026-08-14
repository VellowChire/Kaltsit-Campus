package p007cj.mobile;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public enum _b5 {
    NOT_SET('0'),
    NO_CLIP('1'),
    MATRIX('2'),
    CENTER('3'),
    FIT_CENTER('4'),
    CENTER_CROP('5'),
    CENTER_INSIDE('6');


    /* JADX INFO: renamed from: _a */
    public final char f339_a;

    /* JADX INFO: renamed from: cj.mobile._b5$_a */
    public static /* synthetic */ class C1465_a {

        /* JADX INFO: renamed from: _a */
        public static final /* synthetic */ int[] f340_a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f340_a = iArr;
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f340_a[ImageView.ScaleType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f340_a[ImageView.ScaleType.FIT_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f340_a[ImageView.ScaleType.FIT_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f340_a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f340_a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    _b5(char c) {
        this.f339_a = c;
    }
}
