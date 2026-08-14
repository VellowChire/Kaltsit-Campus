package com.meishu.sdk.core.utils;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.t1 */
/* JADX INFO: compiled from: ViewClickChecker.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16122t1 {

    /* JADX INFO: renamed from: a */
    public final int[] f60321a = new int[2];

    /* JADX INFO: renamed from: b */
    public int f60322b;

    /* JADX INFO: renamed from: c */
    public int f60323c;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.t1$a */
    /* JADX INFO: compiled from: ViewClickChecker.java */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SoftReference f60324a;

        public a(SoftReference softReference) {
            this.f60324a = softReference;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                C16122t1.this.f60322b = ((View) this.f60324a.get()).getWidth();
                C16122t1.this.f60323c = ((View) this.f60324a.get()).getHeight();
                ((View) this.f60324a.get()).getLocationOnScreen(C16122t1.this.f60321a);
                ((View) this.f60324a.get()).getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public C16122t1(View view) {
        if (view == null) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new a(new SoftReference(view)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m71986a(float f, float f2) {
        try {
            int[] iArr = this.f60321a;
            if (f <= iArr[0] || f >= r2 + this.f60322b) {
                return false;
            }
            int i = iArr[1];
            if (f2 > i) {
                return f2 < ((float) (i + this.f60323c));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71985a(View view, float f, float f2) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            return f >= ((float) i) && f <= ((float) (view.getWidth() + i)) && f2 >= ((float) i2) && f2 <= ((float) (view.getHeight() + i2));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
