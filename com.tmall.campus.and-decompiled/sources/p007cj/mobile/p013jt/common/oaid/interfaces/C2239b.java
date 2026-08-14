package p007cj.mobile.p013jt.common.oaid.interfaces;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.interfaces.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2239b implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f3155a;

    public C2239b(IBinder iBinder, Context context) {
        this.f3155a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3155a;
    }

    /* JADX INFO: renamed from: p */
    public final String m1400p() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            this.f3155a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            th.printStackTrace();
            string = null;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }
}
