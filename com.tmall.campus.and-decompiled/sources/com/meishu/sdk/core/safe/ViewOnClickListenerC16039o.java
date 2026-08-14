package com.meishu.sdk.core.safe;

import android.view.View;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.o */
/* JADX INFO: compiled from: SafeViewOnClickListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnClickListenerC16039o implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            safeOnClick(view);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }

    public void safeOnClick(View view) {
    }
}
