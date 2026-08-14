package p007cj.mobile;

import p007cj.mobile.adsdk.lib.constants.AdConstant;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class _ij {
    /* JADX INFO: renamed from: _a */
    public static /* synthetic */ String m789_a(int i) {
        if (i == 1) {
            return AdConstant.NATIVE_TYPE.TOP_TEXT;
        }
        if (i == 2) {
            return AdConstant.NATIVE_TYPE.TOP_IMAGE;
        }
        if (i == 3) {
            return AdConstant.NATIVE_TYPE.TEXT_FLOAT;
        }
        if (i == 4) {
            return AdConstant.NATIVE_TYPE.LEFT_IMAGE;
        }
        if (i == 5) {
            return AdConstant.NATIVE_TYPE.LEFT_TEXT;
        }
        if (i == 6) {
            return AdConstant.NATIVE_TYPE.THREE_IMAGES;
        }
        throw null;
    }

    /* JADX INFO: renamed from: _b */
    public static /* synthetic */ boolean m790_b(int i) {
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 6) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: _c */
    public static /* synthetic */ boolean m791_c(int i) {
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        if (i == 4 || i == 5 || i == 6) {
            return false;
        }
        throw null;
    }
}
