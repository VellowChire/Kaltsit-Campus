package com.kwad.sdk.utils;

import android.os.Handler;
import android.os.Message;
import com.kwad.sdk.core.p1107d.C14994c;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.sdk.utils.cc */
/* JADX INFO: loaded from: classes5.dex */
public final class HandlerC15610cc extends Handler {
    private WeakReference<a> brA;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.cc$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo59165a(Message message);
    }

    public HandlerC15610cc(a aVar) {
        this.brA = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a aVar;
        try {
            WeakReference<a> weakReference = this.brA;
            if (weakReference == null || (aVar = weakReference.get()) == null) {
                return;
            } else {
                aVar.mo59165a(message);
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        super.handleMessage(message);
    }
}
