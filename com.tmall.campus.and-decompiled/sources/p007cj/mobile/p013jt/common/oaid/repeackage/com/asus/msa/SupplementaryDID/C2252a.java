package p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2252a implements InterfaceC2254c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3165a;

    public C2252a(IBinder iBinder) {
        this.f3165a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3165a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.InterfaceC2254c
    /* JADX INFO: renamed from: c */
    public final String mo1409c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            if (!this.f3165a.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2253b.f3166a;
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

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.InterfaceC2254c
    /* JADX INFO: renamed from: f */
    public final boolean mo1410f() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            if (!this.f3165a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2253b.f3166a;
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
