package p007cj.mobile.p013jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.asus.msa.SupplementaryDID.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2253b extends Binder implements InterfaceC2254c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3166a = 0;

    public AbstractBinderC2253b() {
        attachInterface(this, "com.asus.msa.SupplementaryDID.IDidAidlInterface");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.writeString("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            return true;
        }
        if (i == 1) {
            parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            boolean zMo1410f = mo1410f();
            parcel2.writeNoException();
            parcel2.writeInt(zMo1410f ? 1 : 0);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            String strM1413d = m1413d();
            parcel2.writeNoException();
            parcel2.writeString(strM1413d);
            return true;
        }
        if (i == 3) {
            parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            String strMo1409c = mo1409c();
            parcel2.writeNoException();
            parcel2.writeString(strMo1409c);
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            String strM1412b = m1412b();
            parcel2.writeNoException();
            parcel2.writeString(strM1412b);
            return true;
        }
        if (i != 5) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
        String strM1411a = m1411a();
        parcel2.writeNoException();
        parcel2.writeString(strM1411a);
        return true;
    }
}
