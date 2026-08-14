package com.amap.api.col.p0933l;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.amap.api.col.3l.do */
/* JADX INFO: compiled from: PureScreenCheckTool.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3899do {

    /* JADX INFO: renamed from: a */
    public static boolean f6295a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f6296b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f6297c = false;

    /* JADX INFO: renamed from: d */
    public boolean f6298d = false;

    /* JADX INFO: renamed from: e */
    public int f6299e = 0;

    /* JADX INFO: renamed from: f */
    public int f6300f = 20;

    /* JADX INFO: renamed from: a */
    public static void m3867a(boolean z) {
        f6295a = z;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3868a() {
        return f6295a;
    }

    /* JADX INFO: renamed from: b */
    public static void m3869b(boolean z) {
        f6296b = z;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3870b() {
        return f6296b;
    }

    /* JADX INFO: renamed from: c */
    public static void m3871c(boolean z) {
        f6297c = z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3872c() {
        return f6297c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3875d() {
        return this.f6298d;
    }

    /* JADX INFO: renamed from: e */
    public final void m3876e() {
        this.f6299e++;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m3877f() {
        return this.f6299e >= this.f6300f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3874a(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i = -1;
                for (int i2 = (int) (width / 4.0f); i2 < (width * 3) / 4.0f; i2++) {
                    for (int i3 = (int) (height / 4.0f); i3 < (height * 3) / 4.0f; i3++) {
                        int pixel = bitmap.getPixel(i2, i3);
                        if (i == -1) {
                            i = pixel;
                        }
                        if (pixel != i) {
                            return false;
                        }
                        if (pixel != -16777216) {
                            return false;
                        }
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static void m3873g() {
        C3987gv.m4789b(new Exception("BlackScreen"), "PureScreenCheckTool", "uploadInfo");
    }
}
