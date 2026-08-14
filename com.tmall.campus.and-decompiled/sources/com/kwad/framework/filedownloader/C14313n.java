package com.kwad.framework.filedownloader;

import android.content.Context;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import com.kwad.framework.filedownloader.services.BinderC14323e;
import com.kwad.sdk.api.proxy.app.FileDownloadService;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C14313n implements InterfaceC14329u {
    private final InterfaceC14329u azY;

    public /* synthetic */ C14313n(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.n$a */
    public static final class a {
        private static final C14313n azZ = new C14313n(0);
    }

    /* JADX INFO: renamed from: By */
    public static C14313n m65991By() {
        return a.azZ;
    }

    /* JADX INFO: renamed from: Bz */
    public static BinderC14323e.a m65992Bz() {
        if (m65991By().azY instanceof C14314o) {
            return (BinderC14323e.a) m65991By().azY;
        }
        return null;
    }

    private C14313n() {
        InterfaceC14329u c14315p;
        if (C14293e.m65884Dz().aDv) {
            c14315p = new C14314o();
        } else {
            c14315p = new C14315p(FileDownloadService.SeparateProcessService.class);
        }
        this.azY = c14315p;
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: a */
    public final boolean mo65993a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3) {
        return this.azY.mo65993a(str, str2, z, i, i2, i3, z2, c14271b, z3);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cv */
    public final boolean mo65995cv(int i) {
        return this.azY.mo65995cv(i);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cw */
    public final byte mo65996cw(int i) {
        return this.azY.mo65996cw(i);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    public final boolean isConnected() {
        return this.azY.isConnected();
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: aW */
    public final void mo65994aW(Context context) {
        this.azY.mo65994aW(context);
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cx */
    public final boolean mo65997cx(int i) {
        return this.azY.mo65997cx(i);
    }
}
