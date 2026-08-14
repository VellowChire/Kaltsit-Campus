package com.anythink.core.common.p117d;

import android.util.Log;
import com.anythink.core.api.ATAdSourceStatusListener;
import com.anythink.core.api.AdError;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p121h.C4672n;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.anythink.core.common.d.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4553c {
    WeakReference<ATAdSourceStatusListener> adSourceEventListenerRef;

    public void setAdSourceStatusListener(ATAdSourceStatusListener aTAdSourceStatusListener) {
        if (aTAdSourceStatusListener == null) {
            return;
        }
        this.adSourceEventListenerRef = new WeakReference<>(aTAdSourceStatusListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ATAdSourceStatusListener getAdSourceStatusListener() {
        WeakReference<ATAdSourceStatusListener> weakReference = this.adSourceEventListenerRef;
        if (weakReference == null) {
            return null;
        }
        ATAdSourceStatusListener aTAdSourceStatusListener = weakReference.get();
        if (aTAdSourceStatusListener == null) {
            Log.e("anythink", "ATAdSourceStatusListener had been released.");
        }
        return aTAdSourceStatusListener;
    }

    public void onAdSourceBiddingAttempt(C4672n c4672n) {
        final C4561k c4561kM8135a = C4561k.m8135a(c4672n, (ATBaseAdAdapter) null);
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.c.1
            @Override // java.lang.Runnable
            public final void run() {
                ATAdSourceStatusListener adSourceStatusListener = C4553c.this.getAdSourceStatusListener();
                if (adSourceStatusListener != null) {
                    adSourceStatusListener.onAdSourceBiddingAttempt(c4561kM8135a);
                }
            }
        });
    }

    public void onAdSourceBiddingFilled(C4672n c4672n) {
        final C4561k c4561kM8136a = C4561k.m8136a(c4672n, (ATBaseAdAdapter) null, 1);
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.c.2
            @Override // java.lang.Runnable
            public final void run() {
                ATAdSourceStatusListener adSourceStatusListener = C4553c.this.getAdSourceStatusListener();
                if (adSourceStatusListener != null) {
                    adSourceStatusListener.onAdSourceBiddingFilled(c4561kM8136a);
                }
            }
        });
    }

    public void onAdSourceBiddingFail(C4672n c4672n, final AdError adError) {
        final C4561k c4561kM8135a = C4561k.m8135a(c4672n, (ATBaseAdAdapter) null);
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.c.3
            @Override // java.lang.Runnable
            public final void run() {
                ATAdSourceStatusListener adSourceStatusListener = C4553c.this.getAdSourceStatusListener();
                if (adSourceStatusListener != null) {
                    adSourceStatusListener.onAdSourceBiddingFail(c4561kM8135a, adError);
                }
            }
        });
    }

    public void onAdSourceAttempt(C4672n c4672n) {
        final C4561k c4561kM8136a = C4561k.m8136a(c4672n, (ATBaseAdAdapter) null, 2);
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.c.4
            @Override // java.lang.Runnable
            public final void run() {
                ATAdSourceStatusListener adSourceStatusListener = C4553c.this.getAdSourceStatusListener();
                if (adSourceStatusListener != null) {
                    adSourceStatusListener.onAdSourceAttempt(c4561kM8136a);
                }
            }
        });
    }

    public void onAdSourceLoadFilled(C4672n c4672n) {
        final C4561k c4561kM8136a = C4561k.m8136a(c4672n, (ATBaseAdAdapter) null, 3);
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.c.5
            @Override // java.lang.Runnable
            public final void run() {
                ATAdSourceStatusListener adSourceStatusListener = C4553c.this.getAdSourceStatusListener();
                if (adSourceStatusListener != null) {
                    adSourceStatusListener.onAdSourceLoadFilled(c4561kM8136a);
                }
            }
        });
    }

    public void onAdSourceLoadFail(C4672n c4672n, final AdError adError) {
        final C4561k c4561kM8136a = C4561k.m8136a(c4672n, (ATBaseAdAdapter) null, 3);
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.d.c.6
            @Override // java.lang.Runnable
            public final void run() {
                ATAdSourceStatusListener adSourceStatusListener = C4553c.this.getAdSourceStatusListener();
                if (adSourceStatusListener != null) {
                    adSourceStatusListener.onAdSourceLoadFail(c4561kM8136a, adError);
                }
            }
        });
    }
}
