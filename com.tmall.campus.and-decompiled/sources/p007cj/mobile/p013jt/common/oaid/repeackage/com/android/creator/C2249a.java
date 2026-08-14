package p007cj.mobile.p013jt.common.oaid.repeackage.com.android.creator;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.android.creator.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2249a implements InterfaceC2251c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3163a;

    public C2249a(IBinder iBinder) {
        this.f3163a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3163a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.android.creator.InterfaceC2251c
    /* JADX INFO: renamed from: c */
    public final String mo1404c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
            if (!this.f3163a.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2250b.f3164a;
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
