package com.kwad.framework.filedownloader;

import android.content.Context;
import android.content.Intent;
import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1068f.C14289a;
import com.kwad.framework.filedownloader.services.BinderC14323e;
import com.kwad.sdk.api.proxy.app.FileDownloadService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.o */
/* JADX INFO: loaded from: classes5.dex */
final class C14314o implements BinderC14323e.a, InterfaceC14329u {
    private static Class<?> aAa;
    private final ArrayList<Runnable> aAb = new ArrayList<>();
    private BinderC14323e aAc;

    /* JADX INFO: renamed from: BB */
    private static Class<?> m65999BB() {
        if (aAa == null) {
            aAa = FileDownloadService.SharedMainProcessService.class;
        }
        return aAa;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: a */
    public final boolean mo65993a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3) {
        if (!isConnected()) {
            return C14289a.m65861h(str, str2, z);
        }
        this.aAc.mo65680b(str, str2, z, i, i2, i3, z2, c14271b, z3);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cv */
    public final boolean mo65995cv(int i) {
        if (!isConnected()) {
            return C14289a.m65858cv(i);
        }
        return this.aAc.mo65684cv(i);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cw */
    public final byte mo65996cw(int i) {
        if (!isConnected()) {
            return C14289a.m65859cw(i);
        }
        return this.aAc.mo65685cw(i);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    public final boolean isConnected() {
        return this.aAc != null;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: aW */
    public final void mo65994aW(Context context) {
        m66000a(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m66000a(Context context, Runnable runnable) {
        context.startService(new Intent(context, m65999BB()));
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cx */
    public final boolean mo65997cx(int i) {
        if (!isConnected()) {
            return C14289a.m65860cx(i);
        }
        return this.aAc.mo65686cx(i);
    }

    @Override // com.kwad.framework.filedownloader.services.BinderC14323e.a
    /* JADX INFO: renamed from: a */
    public final void mo66001a(BinderC14323e binderC14323e) {
        this.aAc = binderC14323e;
        List list = (List) this.aAb.clone();
        this.aAb.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        C14288f.m65855Bl().m65854c(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, m65999BB()));
    }

    @Override // com.kwad.framework.filedownloader.services.BinderC14323e.a
    public final void onDisconnected() {
        this.aAc = null;
        C14288f.m65855Bl().m65854c(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, m65999BB()));
    }
}
