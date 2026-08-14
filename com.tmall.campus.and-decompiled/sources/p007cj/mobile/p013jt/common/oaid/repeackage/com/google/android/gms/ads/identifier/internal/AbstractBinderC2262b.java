package p007cj.mobile.p013jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.repeackage.com.google.android.gms.ads.identifier.internal.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2262b extends Binder implements InterfaceC2263c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f3172a = 0;

    public AbstractBinderC2262b() {
        attachInterface(this, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            String strMo1428i = mo1428i();
            parcel2.writeNoException();
            parcel2.writeString(strMo1428i);
            return true;
        }
        if (i != 2) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            return true;
        }
        parcel.enforceInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        boolean zMo1427a = mo1427a(parcel.readInt() != 0);
        parcel2.writeNoException();
        parcel2.writeInt(zMo1427a ? 1 : 0);
        return true;
    }
}
