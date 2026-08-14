package com.meishu.sdk.core.safe;

import android.text.style.ClickableSpan;
import android.view.View;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.a */
/* JADX INFO: compiled from: SafeClickableSpan.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16025a extends ClickableSpan {
    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        try {
            safeOnClick(view);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }

    public abstract void safeOnClick(View view);
}
