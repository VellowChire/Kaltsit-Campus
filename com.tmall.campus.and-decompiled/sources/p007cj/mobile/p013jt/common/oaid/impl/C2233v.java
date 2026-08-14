package p007cj.mobile.p013jt.common.oaid.impl;

import android.os.IBinder;
import android.os.RemoteException;
import p007cj.mobile.p013jt.common.oaid.C2188c;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.v */
/* JADX INFO: loaded from: classes.dex */
public final class C2233v implements InterfaceC2231t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2234w f3149a;

    public C2233v(C2234w c2234w) {
        this.f3149a = c2234w;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.impl.InterfaceC2231t
    /* JADX INFO: renamed from: a */
    public final String mo1396a(IBinder iBinder) throws RemoteException {
        try {
            return this.f3149a.m1399a(iBinder);
        } catch (RemoteException e) {
            throw e;
        } catch (C2188c e2) {
            throw e2;
        } catch (Exception e3) {
            throw new C2188c(e3);
        }
    }
}
