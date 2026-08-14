package p007cj.mobile.p013jt.common.oaid.interfaces;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.interfaces.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2248k implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f3162a;

    public C2248k(IBinder iBinder) {
        this.f3162a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3162a;
    }

    /* JADX INFO: renamed from: c */
    public final String m1402c() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f3162a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable unused) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            string = null;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1403e() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            this.f3162a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } catch (Exception unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return false;
        }
    }
}
