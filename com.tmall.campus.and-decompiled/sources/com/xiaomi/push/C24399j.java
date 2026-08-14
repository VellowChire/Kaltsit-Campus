package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.anythink.core.common.p202v.C5201o;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.xiaomi.push.j */
/* JADX INFO: loaded from: classes8.dex */
public final class C24399j {

    /* JADX INFO: renamed from: com.xiaomi.push.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f77758a;

        /* JADX INFO: renamed from: a */
        public final boolean f77759a;

        public a(String str, boolean z) {
            this.f77758a = str;
            this.f77759a = z;
        }

        /* JADX INFO: renamed from: a */
        public String m85828a() {
            return this.f77758a;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.j$b */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public final LinkedBlockingQueue<IBinder> f77760a;

        /* JADX INFO: renamed from: a */
        public boolean f77761a;

        public b() {
            this.f77761a = false;
            this.f77760a = new LinkedBlockingQueue<>(1);
        }

        /* JADX INFO: renamed from: a */
        public IBinder m85829a() {
            if (this.f77761a) {
                throw new IllegalStateException();
            }
            this.f77761a = true;
            return this.f77760a.poll(30000L, TimeUnit.MILLISECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f77760a.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.j$c */
    public static final class c implements IInterface {

        /* JADX INFO: renamed from: a */
        public IBinder f77762a;

        public c(IBinder iBinder) {
            this.f77762a = iBinder;
        }

        /* JADX INFO: renamed from: a */
        public String m85830a() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f77762a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f77762a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m85827a(Context context) throws PackageManager.NameNotFoundException, IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo(C5201o.a.f17775a, 0);
        b bVar = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (context.bindService(intent, bVar, 1)) {
                try {
                    IBinder iBinderM85829a = bVar.m85829a();
                    if (iBinderM85829a != null) {
                        return new a(new c(iBinderM85829a).m85830a(), false);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            throw new IOException("Google Play connection failed");
        } finally {
            context.unbindService(bVar);
        }
    }
}
