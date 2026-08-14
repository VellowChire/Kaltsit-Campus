package p007cj.mobile.p013jt.common.oaid.repeackage.com.android.creator;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.android.creator.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2250b extends Binder implements InterfaceC2251c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3164a = 0;

    public AbstractBinderC2250b() {
        attachInterface(this, "com.android.creator.IdsSupplier");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.writeString("com.android.creator.IdsSupplier");
            return true;
        }
        if (i == 1) {
            parcel.enforceInterface("com.android.creator.IdsSupplier");
            boolean zM1408e = m1408e();
            parcel2.writeNoException();
            parcel2.writeInt(zM1408e ? 1 : 0);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface("com.android.creator.IdsSupplier");
            parcel.readString();
            String strM1407d = m1407d();
            parcel2.writeNoException();
            parcel2.writeString(strM1407d);
            return true;
        }
        if (i == 3) {
            parcel.enforceInterface("com.android.creator.IdsSupplier");
            String strMo1404c = mo1404c();
            parcel2.writeNoException();
            parcel2.writeString(strMo1404c);
            return true;
        }
        if (i == 4) {
            parcel.enforceInterface("com.android.creator.IdsSupplier");
            String strM1406b = m1406b();
            parcel2.writeNoException();
            parcel2.writeString(strM1406b);
            return true;
        }
        if (i != 5) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface("com.android.creator.IdsSupplier");
        parcel.readString();
        String strM1405a = m1405a();
        parcel2.writeNoException();
        parcel2.writeString(strM1405a);
        return true;
    }
}
