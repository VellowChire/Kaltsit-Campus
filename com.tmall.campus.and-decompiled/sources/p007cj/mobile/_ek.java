package p007cj.mobile;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: loaded from: classes.dex */
public abstract class _ek extends Binder implements IInterface {
    public _ek() {
        attachInterface(this, InterfaceC5560i.f20233a);
    }

    /* JADX INFO: renamed from: _a */
    public abstract void mo595_a(int i, Bundle bundle);

    /* JADX INFO: renamed from: _c */
    public abstract void mo596_c();

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        try {
            if (i != 1) {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(InterfaceC5560i.f20233a);
                    return true;
                }
                parcel.enforceInterface(InterfaceC5560i.f20233a);
                mo595_a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface(InterfaceC5560i.f20233a);
            parcel.readInt();
            parcel.readLong();
            parcel.readInt();
            parcel.readFloat();
            parcel.readDouble();
            parcel.readString();
            mo596_c();
            parcel2.writeNoException();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
