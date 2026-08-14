package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.beizi.fusion.t4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractHandlerC6594t4 extends Handler {

    /* JADX INFO: renamed from: a */
    private WeakReference f26421a;

    public AbstractHandlerC6594t4(Context context) {
        super(Looper.getMainLooper());
        this.f26421a = new WeakReference(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public Context m24563a() {
        WeakReference weakReference = this.f26421a;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (Context) this.f26421a.get();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo24564a(Message message);

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        WeakReference weakReference = this.f26421a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        mo24564a(message);
    }
}
