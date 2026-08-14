package p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl;

import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.uodis.opendevice.aidl.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2270a implements InterfaceC2272c {

    /* JADX INFO: renamed from: a */
    public final IBinder f3177a;

    public C2270a(IBinder iBinder) {
        this.f3177a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3177a;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl.InterfaceC2272c
    /* JADX INFO: renamed from: g */
    public final boolean mo1433g() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            if (!this.f3177a.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2271b.f3178a;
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

    @Override // p007cj.mobile.p013jt.common.oaid.repeackage.com.uodis.opendevice.aidl.InterfaceC2272c
    /* JADX INFO: renamed from: l */
    public final String mo1434l() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            if (!this.f3177a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i = AbstractBinderC2271b.f3178a;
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
