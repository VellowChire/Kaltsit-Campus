package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import com.smartdigimkt.p1363m.C18195b;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.smartdigimkt.n.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18262b {

    /* JADX INFO: renamed from: a */
    public final Context f67818a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f67819b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC18260a f67820c = new ServiceConnectionC18260a(this);

    public C18262b(Context context) {
        this.f67818a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77313a(C18195b c18195b) {
        String string;
        try {
            Intent intent = new Intent();
            intent.setAction("com.asus.msa.action.ACCESS_DID");
            intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
            if (!this.f67818a.bindService(intent, this.f67820c, 1)) {
                c18195b.mo77269a("Empty");
                return;
            }
            try {
                try {
                    IBinder iBinder = (IBinder) this.f67819b.take();
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                        iBinder.transact(3, parcelObtain, parcelObtain2, 0);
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
                    c18195b.mo77270a(string, false);
                } catch (Exception e) {
                    c18195b.mo77269a(e.getMessage());
                }
            } catch (Throwable th2) {
                c18195b.mo77269a(th2.getMessage());
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
