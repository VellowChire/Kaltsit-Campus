package com.kwad.framework.filedownloader.services;

import android.app.Notification;
import android.os.IBinder;
import com.kwad.framework.filedownloader.C14313n;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14267a;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14268b;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.e */
/* JADX INFO: loaded from: classes5.dex */
public final class BinderC14323e extends InterfaceC14268b.a implements InterfaceC14327i {
    private final C14325g aDe;
    private final WeakReference<FileDownloadServiceProxy> aDf;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo66001a(BinderC14323e binderC14323e);

        void onDisconnected();
    }

    @Override // com.kwad.framework.filedownloader.services.InterfaceC14327i
    /* JADX INFO: renamed from: Do */
    public final IBinder mo66046Do() {
        return null;
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: a */
    public final void mo65678a(InterfaceC14267a interfaceC14267a) {
    }

    @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14268b
    /* JADX INFO: renamed from: b */
    public final void mo65679b(InterfaceC14267a interfaceC14267a) {
    }

    public BinderC14323e(WeakReference<FileDownloadServiceProxy> weakReference, C14325g c14325g) {
        this.aDf = weakReference;
        this.aDe = c14325g;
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
    /* JADX INFO: renamed from: Dn */
    public final void mo66045Dn() {
        C14313n.m65992Bz().mo66001a(this);
    }

    @Override // com.kwad.framework.filedownloader.services.InterfaceC14327i
    public final void onDestroy() {
        C14313n.m65992Bz().onDisconnected();
    }
}
