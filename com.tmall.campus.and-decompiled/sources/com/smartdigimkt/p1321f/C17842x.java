package com.smartdigimkt.p1321f;

import android.os.SystemClock;
import com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener;
import com.smartdigimkt.dlopt.api.SDMAppDownloadListener;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.SDMEventInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.f.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C17842x implements CustomAdapterDownloadListener {

    /* JADX INFO: renamed from: a */
    public final WeakReference f66002a;

    /* JADX INFO: renamed from: b */
    public long f66003b;

    /* JADX INFO: renamed from: c */
    public boolean f66004c;

    /* JADX INFO: renamed from: d */
    public boolean f66005d;

    public C17842x(SDMEventInterface sDMEventInterface) {
        if (sDMEventInterface == null || !(sDMEventInterface instanceof SDMAppDownloadListener)) {
            return;
        }
        this.f66002a = new WeakReference((SDMAppDownloadListener) sDMEventInterface);
    }

    @Override // com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener
    public final void onDownloadFail(long j, long j2, String str, String str2) {
        WeakReference weakReference = this.f66002a;
        SDMAppDownloadListener sDMAppDownloadListener = weakReference != null ? (SDMAppDownloadListener) weakReference.get() : null;
        if (sDMAppDownloadListener != null) {
            sDMAppDownloadListener.onDownloadFail(j, j2, str, str2);
        }
    }

    @Override // com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener
    public final void onDownloadFinish(long j, String str, String str2) {
        if (this.f66003b != 0 && !this.f66005d) {
            this.f66005d = true;
            SystemClock.elapsedRealtime();
            C19202e.m78157a().m78165c(new RunnableC17841w());
        }
        WeakReference weakReference = this.f66002a;
        SDMAppDownloadListener sDMAppDownloadListener = weakReference != null ? (SDMAppDownloadListener) weakReference.get() : null;
        if (sDMAppDownloadListener != null) {
            sDMAppDownloadListener.onDownloadFinish(j, str, str2);
        }
    }

    @Override // com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener
    public final void onDownloadPause(long j, long j2, String str, String str2) {
        WeakReference weakReference = this.f66002a;
        SDMAppDownloadListener sDMAppDownloadListener = weakReference != null ? (SDMAppDownloadListener) weakReference.get() : null;
        if (sDMAppDownloadListener != null) {
            sDMAppDownloadListener.onDownloadPause(j, j2, str, str2);
        }
    }

    @Override // com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener
    public final void onDownloadStart(long j, long j2, String str, String str2) {
        this.f66003b = SystemClock.elapsedRealtime();
        C19202e.m78157a().m78165c(new RunnableC17841w());
        WeakReference weakReference = this.f66002a;
        SDMAppDownloadListener sDMAppDownloadListener = weakReference != null ? (SDMAppDownloadListener) weakReference.get() : null;
        if (sDMAppDownloadListener != null) {
            sDMAppDownloadListener.onDownloadStart(j, j2, str, str2);
        }
    }

    @Override // com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener
    public final void onDownloadUpdate(long j, long j2, String str, String str2) {
        WeakReference weakReference = this.f66002a;
        SDMAppDownloadListener sDMAppDownloadListener = weakReference != null ? (SDMAppDownloadListener) weakReference.get() : null;
        if (sDMAppDownloadListener != null) {
            sDMAppDownloadListener.onDownloadUpdate(j, j2, str, str2);
        }
    }

    @Override // com.smartdigimkt.dlopt.api.CustomAdapterDownloadListener
    public final void onInstalled(String str, String str2) {
        if (!this.f66004c) {
            this.f66004c = true;
            C19202e.m78157a().m78165c(new RunnableC17841w());
        }
        WeakReference weakReference = this.f66002a;
        SDMAppDownloadListener sDMAppDownloadListener = weakReference != null ? (SDMAppDownloadListener) weakReference.get() : null;
        if (sDMAppDownloadListener != null) {
            sDMAppDownloadListener.onInstalled(str, str2);
        }
    }
}
