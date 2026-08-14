package p007cj.mobile.p013jt.common.oaid.interfaces;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.interfaces.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2238a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f3154a;

    public C2238a(IBinder iBinder) {
        this.f3154a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3154a;
    }
}
