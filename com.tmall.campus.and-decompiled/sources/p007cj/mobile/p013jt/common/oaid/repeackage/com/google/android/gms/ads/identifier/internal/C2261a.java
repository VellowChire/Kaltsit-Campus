package p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2261a implements InterfaceC2263c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3171a;

    public C2261a(IBinder iBinder) {
        this.f3171a = iBinder;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.InterfaceC2263c
    /* JADX INFO: renamed from: a */
    public final boolean mo1427a(boolean z) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            parcelObtain.writeInt(z ? 1 : 0);
            if (!this.f3171a.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2262b.f3172a;
            }
            parcelObtain2.readException();
            boolean z2 = parcelObtain2.readInt() != 0;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return z2;
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3171a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.InterfaceC2263c
    /* JADX INFO: renamed from: i */
    public final String mo1428i() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            if (!this.f3171a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2262b.f3172a;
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
}
