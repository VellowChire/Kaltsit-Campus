package com.beizi.fusion;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;

/* JADX INFO: renamed from: com.beizi.fusion.c9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6109c9 implements IInterface {

    /* JADX INFO: renamed from: a */
    private IBinder f23356a;

    public C6109c9(IBinder iBinder) {
        this.f23356a = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f23356a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m20434b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        boolean z = false;
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            this.f23356a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() == 0) {
                z = true;
            }
        } catch (Throwable unused) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return z;
    }

    /* JADX INFO: renamed from: c */
    public String m20435c() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(C3658b.f4934a);
            this.f23356a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            AbstractC6556rm.m24193a(th);
            string = null;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
        return string;
    }
}
