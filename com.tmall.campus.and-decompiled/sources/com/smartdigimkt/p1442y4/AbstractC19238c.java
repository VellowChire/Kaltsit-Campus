package com.smartdigimkt.p1442y4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.y4.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19238c {
    /* JADX INFO: renamed from: a */
    public static C19234a m78245a(Context context) throws IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        ServiceConnectionC19236b serviceConnectionC19236b = new ServiceConnectionC19236b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0 || !context.bindService(intent, serviceConnectionC19236b, 1)) {
            throw new IOException("Google Play connection failed");
        }
        try {
            if (serviceConnectionC19236b.f70915a) {
                throw new IllegalStateException();
            }
            serviceConnectionC19236b.f70915a = true;
            IBinder iBinder = (IBinder) serviceConnectionC19236b.f70916b.take();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                String string = parcelObtain2.readString();
                parcelObtain2.recycle();
                parcelObtain.recycle();
                parcelObtain = Parcel.obtain();
                parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(1);
                    iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return new C19234a(string);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}
