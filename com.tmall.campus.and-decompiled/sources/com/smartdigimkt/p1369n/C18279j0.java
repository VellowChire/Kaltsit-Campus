package com.smartdigimkt.p1369n;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import com.alipay.sdk.p048m.p070k0.InterfaceC3720a;
import com.smartdigimkt.p1363m.C18195b;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.smartdigimkt.n.j0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18279j0 {

    /* JADX INFO: renamed from: a */
    public final Context f67841a;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f67842b = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: c */
    public final ServiceConnectionC18277i0 f67843c = new ServiceConnectionC18277i0(this);

    public C18279j0(Context context) {
        this.f67841a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77322a(C18195b c18195b) {
        String string;
        try {
            Intent intent = new Intent();
            intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
            if (!this.f67841a.bindService(intent, this.f67843c, 1)) {
                c18195b.mo77269a("Service unbind.");
                return;
            }
            try {
                IBinder iBinder = (IBinder) this.f67842b.take();
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3720a.a.f5171a);
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    string = parcelObtain2.readString();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    th.printStackTrace();
                    string = null;
                }
                parcelObtain2.recycle();
                parcelObtain.recycle();
                c18195b.mo77270a(string, false);
            } catch (Throwable th2) {
                th2.printStackTrace();
                c18195b.mo77269a(th2.getMessage());
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
