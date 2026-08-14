package p007cj.mobile.p013jt.common.oaid.interfaces;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.interfaces.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2247j implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f3161a;

    public C2247j(IBinder iBinder) {
        this.f3161a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3161a;
    }

    /* JADX INFO: renamed from: p */
    public final String m1401p() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
            this.f3161a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            th.printStackTrace();
            string = null;
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
        return string;
    }
}
