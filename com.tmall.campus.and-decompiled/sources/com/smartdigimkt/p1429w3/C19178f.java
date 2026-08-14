package com.smartdigimkt.p1429w3;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.w3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C19178f {

    /* JADX INFO: renamed from: a */
    public final Rect f70616a = new Rect();

    /* JADX INFO: renamed from: b */
    public final int f70617b;

    public C19178f(int i) {
        this.f70617b = i;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m78110a(View view, View view2, int i, Integer num) {
        if (view2 != null && view != null) {
            try {
                if (view.getParent() != null && view2.getWindowVisibility() == 0) {
                    if ((this.f70617b == 1 && !view2.hasWindowFocus()) || !view2.getGlobalVisibleRect(this.f70616a)) {
                        return false;
                    }
                    long jHeight = ((long) this.f70616a.height()) * ((long) this.f70616a.width());
                    long height = ((long) view2.getHeight()) * ((long) view2.getWidth());
                    if (height <= 0) {
                        return false;
                    }
                    if ((num == null || num.intValue() <= 0 || jHeight >= num.intValue()) && jHeight * 100 >= ((long) i) * height) {
                        return view2.isShown();
                    }
                    return false;
                }
            } catch (Throwable th) {
                Log.e("f", "checkVisibilityPercent error: " + th.getMessage());
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m78109a(View view) {
        try {
            view.getGlobalVisibleRect(new Rect());
            return (int) ((((((long) r0.height()) * ((long) r0.width())) * 1.0d) / (((long) view.getHeight()) * ((long) view.getWidth()))) * 100.0d);
        } catch (Throwable unused) {
            return 100;
        }
    }
}
