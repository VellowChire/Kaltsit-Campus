package com.smartdigimkt.p1369n;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.anythink.odopt.p222a.p223a.InterfaceC5560i;

/* JADX INFO: renamed from: com.smartdigimkt.n.q */
/* JADX INFO: loaded from: classes6.dex */
public final class BinderC18289q extends Binder implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18291s f67856a;

    public BinderC18289q(C18291s c18291s) {
        this.f67856a = c18291s;
        attachInterface(this, InterfaceC5560i.f20233a);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(InterfaceC5560i.f20233a);
            parcel.readInt();
            parcel.readLong();
            parcel.readInt();
            parcel.readFloat();
            parcel.readDouble();
            parcel.readString();
            parcel2.writeNoException();
            return true;
        }
        if (i != 2) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(InterfaceC5560i.f20233a);
            return true;
        }
        parcel.enforceInterface(InterfaceC5560i.f20233a);
        int i3 = parcel.readInt();
        Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
        if (i3 == 0 && bundle != null) {
            String string = bundle.getString("oa_id_flag");
            if (this.f67856a.f67862d != null) {
                if (TextUtils.isEmpty(string)) {
                    this.f67856a.f67862d.mo77269a("oaid is empty.");
                } else {
                    this.f67856a.f67862d.mo77270a(string, false);
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
