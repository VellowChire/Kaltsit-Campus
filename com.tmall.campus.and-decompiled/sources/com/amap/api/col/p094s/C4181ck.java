package com.amap.api.col.p094s;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.anythink.core.common.p202v.C5201o;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.amap.api.col.s.ck */
/* JADX INFO: compiled from: AdvertisingId.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4181ck {

    /* JADX INFO: renamed from: com.amap.api.col.s.ck$a */
    /* JADX INFO: compiled from: AdvertisingId.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f8593a;

        /* JADX INFO: renamed from: b */
        public final boolean f8594b;

        public a(String str, boolean z) {
            this.f8593a = str;
            this.f8594b = z;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m6230a() {
            return this.f8594b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6227a(Context context) {
        try {
            a aVarM6228b = m6228b(context);
            if (aVarM6228b != null && !aVarM6228b.m6230a()) {
                return aVarM6228b.f8593a;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static a m6228b(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return null;
        }
        context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0);
        b bVar = new b((byte) 0);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (context.bindService(intent, bVar, 1)) {
                try {
                    c cVar = new c(bVar.m6231a());
                    boolean zM6233b = cVar.m6233b();
                    String strM6232a = "";
                    if (!zM6233b) {
                        strM6232a = cVar.m6232a();
                    }
                    a aVar = new a(strM6232a, zM6233b);
                    context.unbindService(bVar);
                    return aVar;
                } catch (Exception e) {
                    throw e;
                }
            }
            throw new IOException("Google Play connection failed");
        } catch (Throwable th) {
            context.unbindService(bVar);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ck$b */
    /* JADX INFO: compiled from: AdvertisingId.java */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public boolean f8595a;

        /* JADX INFO: renamed from: b */
        public final LinkedBlockingQueue<IBinder> f8596b;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        public b() {
            this.f8595a = false;
            this.f8596b = new LinkedBlockingQueue<>(1);
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f8596b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final IBinder m6231a() throws InterruptedException {
            if (this.f8595a) {
                throw new IllegalStateException();
            }
            this.f8595a = true;
            return this.f8596b.take();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.ck$c */
    /* JADX INFO: compiled from: AdvertisingId.java */
    public static final class c implements IInterface {

        /* JADX INFO: renamed from: a */
        public IBinder f8597a;

        public c(IBinder iBinder) {
            this.f8597a = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f8597a;
        }

        /* JADX INFO: renamed from: a */
        public final String m6232a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f8597a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m6233b() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f8597a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
