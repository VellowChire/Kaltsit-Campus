package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.beizi.fusion.u */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC6617u extends Handler {

    /* JADX INFO: renamed from: a */
    private final WeakReference f26533a;

    public AbstractHandlerC6617u(Context context) {
        super(Looper.getMainLooper());
        this.f26533a = new WeakReference(context != null ? context.getApplicationContext() : null);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo24683a(Message message);

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (this.f26533a.get() != null) {
            mo24683a(message);
        }
    }
}
