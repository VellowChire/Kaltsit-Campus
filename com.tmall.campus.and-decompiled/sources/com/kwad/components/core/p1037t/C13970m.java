package com.kwad.components.core.p1037t;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.InterfaceC14208d;

/* JADX INFO: renamed from: com.kwad.components.core.t.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13970m {
    /* JADX INFO: renamed from: a */
    public static void m64723a(C14209e c14209e, ViewGroup viewGroup) {
        if (c14209e == null || viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            KeyEvent.Callback childAt = viewGroup.getChildAt(i);
            if (childAt instanceof InterfaceC14208d) {
                ((InterfaceC14208d) childAt).mo62171a(c14209e);
            } else if (childAt instanceof ViewGroup) {
                m64723a(c14209e, (ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64724b(C14209e c14209e, Drawable drawable) {
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(c14209e.m65483zX());
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(c14209e.m65483zX());
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(c14209e.m65483zX());
        }
    }
}
