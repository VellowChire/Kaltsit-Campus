package com.anythink.core.common.inner.mixad.p135f;

import android.content.Context;
import android.widget.FrameLayout;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.f.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4726a {
    /* JADX INFO: renamed from: a */
    private static FrameLayout.LayoutParams m11010a(int i) {
        return m11011a(i, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public static FrameLayout.LayoutParams m11011a(int i, int i2, int i3) {
        Context contextM8317g = C4569s.m8182b().m8317g();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (i == 1) {
            layoutParams.gravity = 83;
            layoutParams.leftMargin = C5202p.m14640a(contextM8317g, 2.0f);
            layoutParams.bottomMargin = C5202p.m14640a(contextM8317g, 2.0f);
        } else {
            if (i2 > 0) {
                layoutParams.width = i2;
            }
            if (i3 > 0) {
                layoutParams.height = i3;
            }
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = C5202p.m14640a(contextM8317g, 2.0f);
            layoutParams.rightMargin = C5202p.m14640a(contextM8317g, 2.0f);
        }
        return layoutParams;
    }
}
