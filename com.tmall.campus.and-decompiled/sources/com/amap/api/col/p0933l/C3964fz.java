package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.fz */
/* JADX INFO: compiled from: AdvertisingId.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3964fz {

    /* JADX INFO: renamed from: com.amap.api.col.3l.fz$a */
    /* JADX INFO: compiled from: AdvertisingId.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f6953a;

        /* JADX INFO: renamed from: b */
        public final boolean f6954b;

        public a(String str, boolean z) {
            this.f6953a = str;
            this.f6954b = z;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m4607a() {
            return this.f6954b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4604a(Context context) {
        try {
            a aVarM4605b = m4605b(context);
            if (aVarM4605b != null && !aVarM4605b.m4607a()) {
                return aVarM4605b.f6953a;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static a m4605b(Context context) throws Exception {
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
                    c cVar = new c(bVar.m4608a());
                    boolean zM4610b = cVar.m4610b();
                    String strM4609a = "";
                    if (!zM4610b) {
                        strM4609a = cVar.m4609a();
                    }
                    a aVar = new a(strM4609a, zM4610b);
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

    /* JADX INFO: renamed from: com.amap.api.col.3l.fz$b */
    /* JADX INFO: compiled from: AdvertisingId.java */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public boolean f6955a;

        /* JADX INFO: renamed from: b */
        public final LinkedBlockingQueue<IBinder> f6956b;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        public b() {
            this.f6955a = false;
            this.f6956b = new LinkedBlockingQueue<>(1);
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f6956b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final IBinder m4608a() throws InterruptedException {
            if (this.f6955a) {
                throw new IllegalStateException();
            }
            this.f6955a = true;
            return this.f6956b.take();
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fz$c */
    /* JADX INFO: compiled from: AdvertisingId.java */
    public static final class c implements IInterface {

        /* JADX INFO: renamed from: a */
        public IBinder f6957a;

        public c(IBinder iBinder) {
            this.f6957a = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f6957a;
        }

        /* JADX INFO: renamed from: a */
        public final String m4609a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f6957a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m4610b() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f6957a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
