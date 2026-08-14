package com.kwad.sdk.utils;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.utils.m */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15625m<T> {
    protected boolean boG = false;
    protected boolean enable;

    @Nullable
    /* JADX INFO: renamed from: cY */
    public abstract T mo71154cY(Context context);

    public AbstractC15625m(boolean z) {
        this.enable = z;
    }

    /* JADX INFO: renamed from: cs */
    public final void m71397cs(boolean z) {
        this.enable = z;
    }

    @Nullable
    /* JADX INFO: renamed from: cX */
    public final T m71396cX(Context context) {
        if (!this.enable || this.boG) {
            return null;
        }
        try {
            return mo71154cY(context);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }
}
