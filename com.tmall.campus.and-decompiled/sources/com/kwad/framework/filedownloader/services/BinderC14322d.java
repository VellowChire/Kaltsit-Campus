package com.kwad.framework.filedownloader.services;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14267a;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14268b;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.d */
/* JADX INFO: loaded from: classes5.dex */
public final class BinderC14322d extends InterfaceC14268b.a implements C14309e.b, InterfaceC14327i {
    private final RemoteCallbackList<InterfaceC14267a> aDd = new RemoteCallbackList<>();
    private final C14325g aDe;
    private final WeakReference<FileDownloadServiceProxy> aDf;

    @Override // com.kwad.framework.filedownloader.services.InterfaceC14327i
    /* JADX INFO: renamed from: Dn */
    public final void mo66045Dn() {
    }

    @Override // com.kwad.framework.filedownloader.services.InterfaceC14327i
    /* JADX INFO: renamed from: Do */
    public final IBinder mo66046Do() {
        return this;
    }

    /* JADX INFO: renamed from: v */
    private synchronized int m66044v(MessageSnapshot messageSnapshot) {
        int iBeginBroadcast;
        RemoteCallbackList<InterfaceC14267a> remoteCallbackList;
        try {
            iBeginBroadcast = this.aDd.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                try {
                    try {
                        ((InterfaceC14267a) this.aDd.getBroadcastItem(i)).mo65674q(messageSnapshot);
                    } catch (Throwable th) {
                        this.aDd.finishBroadcast();
                        throw th;
                    }
                } catch (RemoteException e) {
                    C14292d.m65878a(this, e, "callback error", new Object[0]);
                    remoteCallbackList = this.aDd;
                    remoteCallbackList.finishBroadcast();
                    return iBeginBroadcast;
                }
            }
            remoteCallbackList = this.aDd;
            remoteCallbackList.finishBroadcast();
        } catch (Throwable th2) {
            throw th2;
        }
        return iBeginBroadcast;
    }

    public BinderC14322d(WeakReference<FileDownloadServiceProxy> weakReference, C14325g c14325g) {
        this.aDf = weakReference;
        this.aDe = c14325g;
        C14309e.m65976CR().m65977a(this);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: a */
    public final void mo65678a(InterfaceC14267a interfaceC14267a) {
        this.aDd.register(interfaceC14267a);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: b */
    public final void mo65679b(InterfaceC14267a interfaceC14267a) {
        this.aDd.unregister(interfaceC14267a);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: z */
    public final boolean mo65687z(String str, String str2) {
        return this.aDe.m66050B(str, str2);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: b */
    public final void mo65680b(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3) {
        this.aDe.m66054b(str, str2, z, i, i2, i3, z2, c14271b, z3);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: cv */
    public final boolean mo65684cv(int i) {
        return this.aDe.m66057cv(i);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    public final void pauseAllTasks() {
        this.aDe.m66052Dq();
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: cP */
    public final boolean mo65681cP(int i) {
        return this.aDe.m66055cP(i);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: cQ */
    public final long mo65682cQ(int i) {
        return this.aDe.m66060db(i);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: cR */
    public final long mo65683cR(int i) {
        return this.aDe.m66056cR(i);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: cw */
    public final byte mo65685cw(int i) {
        return this.aDe.m66058cw(i);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    public final boolean isIdle() {
        return this.aDe.isIdle();
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    public final void startForeground(int i, Notification notification) {
        WeakReference<FileDownloadServiceProxy> weakReference = this.aDf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.aDf.get().context.startForeground(i, notification);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    public final void stopForeground(boolean z) {
        WeakReference<FileDownloadServiceProxy> weakReference = this.aDf;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.aDf.get().context.stopForeground(z);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: cx */
    public final boolean mo65686cx(int i) {
        return this.aDe.m66059cx(i);
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: CH */
    public final void mo65677CH() {
        this.aDe.m66051CH();
    }

    @Override // com.kwad.framework.filedownloader.services.InterfaceC14327i
    public final void onDestroy() {
        C14309e.m65976CR().m65977a(null);
    }

    @Override // com.kwad.framework.filedownloader.message.C14309e.b
    /* JADX INFO: renamed from: r */
    public final void mo65615r(MessageSnapshot messageSnapshot) {
        m66044v(messageSnapshot);
    }
}
