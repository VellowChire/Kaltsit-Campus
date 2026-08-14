package com.kwad.components.core.innerEc.live.widget;

import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15547ab;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13751p {
    /* JADX INFO: renamed from: b */
    public static void m63895b(ViewGroup viewGroup, View view) {
        try {
            Object objM70809i = C15547ab.m70809i(C15547ab.m70791a("com.kwad.yoga.YogaNodeJNIFinalizer", viewGroup.getClass().getClassLoader()));
            C15547ab.callMethodOrThrow(objM70809i, "setFlexGrow", Float.valueOf(1.0f));
            C15547ab.callMethodOrThrow(objM70809i, "setFlexShrink", Float.valueOf(1.0f));
            C15547ab.callMethodOrThrow(viewGroup, "addView", view, objM70809i);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }
}
