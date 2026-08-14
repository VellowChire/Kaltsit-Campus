package com.smartdigimkt.p1375o;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.smartdigimkt.o.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18366f {
    /* JADX INFO: renamed from: a */
    public static String m77366a(IBinder iBinder) {
        InterfaceC18365e c18363c;
        int i = AbstractBinderC18364d.f68040a;
        if (iBinder == null) {
            c18363c = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            c18363c = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC18365e)) ? new C18363c(iBinder) : (InterfaceC18365e) iInterfaceQueryLocalInterface;
        }
        if (c18363c == null) {
            throw new RuntimeException("MsaIdInterface is null");
        }
        C18363c c18363c2 = (C18363c) c18363c;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
            c18363c2.f68039a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (!(parcelObtain2.readInt() != 0)) {
                throw new RuntimeException("MsaIdInterface#isSupported return false");
            }
            parcelObtain = Parcel.obtain();
            parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                c18363c2.f68039a.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
            }
        } finally {
        }
    }
}
