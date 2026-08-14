package com.anythink.core.common.inner.p136ui.p142e;

import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4788b {

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.e.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m11224a();
    }

    /* JADX INFO: renamed from: a */
    private static void m11222a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = 0;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11223a(long j, C4682x c4682x) {
        AbstractC4683y abstractC4683y;
        if (c4682x != null && (abstractC4683y = c4682x.f13661t) != null && abstractC4683y.m10672U() < 0) {
            return true;
        }
        if (j <= 0) {
            return false;
        }
        return c4682x == null || c4682x.f13661t == null || System.currentTimeMillis() - j > c4682x.f13661t.m10672U();
    }
}
