package com.kwad.framework.filedownloader;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14267a;
import com.kwad.framework.filedownloader.p1065c.InterfaceC14268b;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1068f.C14289a;
import com.kwad.framework.filedownloader.services.AbstractServiceConnectionC14319a;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.p */
/* JADX INFO: loaded from: classes5.dex */
final class C14315p extends AbstractServiceConnectionC14319a<a, InterfaceC14268b> {
    @Override // com.kwad.framework.filedownloader.services.AbstractServiceConnectionC14319a
    /* JADX INFO: renamed from: BD */
    public final /* synthetic */ Binder mo66005BD() {
        return m66002BC();
    }

    @Override // com.kwad.framework.filedownloader.services.AbstractServiceConnectionC14319a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo66006a(IInterface iInterface, Binder binder) {
        m66004a((InterfaceC14268b) iInterface, (a) binder);
    }

    @Override // com.kwad.framework.filedownloader.services.AbstractServiceConnectionC14319a
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IInterface mo66007b(IBinder iBinder) {
        return m66003a(iBinder);
    }

    public C14315p(Class<?> cls) {
        super(cls);
    }

    /* JADX INFO: renamed from: BC */
    private static a m66002BC() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC14268b m66003a(IBinder iBinder) {
        return InterfaceC14268b.a.m65689a(iBinder);
    }

    /* JADX INFO: renamed from: a */
    private static void m66004a(InterfaceC14268b interfaceC14268b, a aVar) {
        interfaceC14268b.mo65678a(aVar);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.p$a */
    public static class a extends InterfaceC14267a.a {
        @Override // com.kwad.framework.filedownloader.p1065c.InterfaceC14267a
        /* JADX INFO: renamed from: q */
        public final void mo65674q(MessageSnapshot messageSnapshot) {
            C14309e.m65976CR().m65978s(messageSnapshot);
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: a */
    public final boolean mo65993a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, C14271b c14271b, boolean z3) {
        if (!isConnected()) {
            return C14289a.m65861h(str, str2, z);
        }
        try {
            m66028Dc().mo65680b(str, str2, z, i, i2, i3, z2, c14271b, z3);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cv */
    public final boolean mo65995cv(int i) {
        if (!isConnected()) {
            return C14289a.m65858cv(i);
        }
        try {
            return m66028Dc().mo65684cv(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cw */
    public final byte mo65996cw(int i) {
        if (!isConnected()) {
            return C14289a.m65859cw(i);
        }
        try {
            return m66028Dc().mo65685cw(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return (byte) 0;
        }
    }

    @Override // com.kwad.framework.filedownloader.InterfaceC14329u
    /* JADX INFO: renamed from: cx */
    public final boolean mo65997cx(int i) {
        if (!isConnected()) {
            return C14289a.m65860cx(i);
        }
        try {
            return m66028Dc().mo65686cx(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }
}
