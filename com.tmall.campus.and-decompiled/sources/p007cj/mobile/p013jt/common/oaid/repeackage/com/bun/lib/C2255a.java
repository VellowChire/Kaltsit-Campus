package p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.bun.lib.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2255a implements InterfaceC2257c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3167a;

    public C2255a(IBinder iBinder) {
        this.f3167a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3167a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib.InterfaceC2257c
    /* JADX INFO: renamed from: c */
    public final String mo1414c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            if (!this.f3167a.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2256b.f3168a;
            }
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.bun.lib.InterfaceC2257c
    /* JADX INFO: renamed from: e */
    public final boolean mo1415e() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            if (!this.f3167a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2256b.f3168a;
            }
            parcelObtain2.readException();
            boolean z = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return z;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }
}
