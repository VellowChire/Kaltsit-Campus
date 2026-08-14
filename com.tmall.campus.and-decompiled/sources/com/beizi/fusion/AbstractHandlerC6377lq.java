package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.beizi.fusion.lq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC6377lq extends Handler {

    /* JADX INFO: renamed from: a */
    private final WeakReference f25080a;

    public AbstractHandlerC6377lq(Context context) {
        super(Looper.getMainLooper());
        this.f25080a = new WeakReference(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public Context m22873a() {
        WeakReference weakReference = this.f25080a;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (Context) this.f25080a.get();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo22121a(Message message);

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        if (this.f25080a.get() != null) {
            mo22121a(message);
        }
    }
}
