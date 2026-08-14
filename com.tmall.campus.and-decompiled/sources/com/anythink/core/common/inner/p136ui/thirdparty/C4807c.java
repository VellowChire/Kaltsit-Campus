package com.anythink.core.common.inner.p136ui.thirdparty;

import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5196j;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4807c {

    /* JADX INFO: renamed from: a */
    private static final String f14546a = "Y29tLmh1YXdlaS5vcGVuYWxsaWFuY2UuYWQudmlld3MuVmlkZW9WaWV3";

    /* JADX INFO: renamed from: b */
    private static void m11374b(View view) {
        m11373a(view, C5196j.m14472b(f14546a));
    }

    /* JADX INFO: renamed from: c */
    private static void m11375c(View view) {
        m11376d(view);
    }

    /* JADX INFO: renamed from: a */
    private static void m11373a(View view, String str) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null && childAt.getClass().getName().equals(str)) {
                    m11372a(childAt);
                    return;
                }
                m11373a(childAt, str);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m11376d(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                m11372a(childAt);
                m11376d(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m11372a(final View view) {
        if (view != null) {
            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.inner.ui.thirdparty.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    if (view2 != null) {
                        view2.setClickable(false);
                        view.setEnabled(false);
                    }
                }
            });
        }
    }
}
