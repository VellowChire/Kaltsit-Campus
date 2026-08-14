package com.anythink.core.common.p117d;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.anythink.core.common.d.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4555e {

    /* JADX INFO: renamed from: com.anythink.core.common.d.e$a */
    public final class a {

        /* JADX INFO: renamed from: b */
        private final String f11226b;

        /* JADX INFO: renamed from: c */
        private final boolean f11227c;

        public a(String str, boolean z) {
            this.f11226b = str;
            this.f11227c = z;
        }

        /* JADX INFO: renamed from: a */
        public final String m8108a() {
            return this.f11226b;
        }

        /* JADX INFO: renamed from: b */
        private boolean m8107b() {
            return this.f11227c;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m8106a(Context context) throws IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        b bVar = new b(this, (byte) 0);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0 && context.bindService(intent, bVar, 1)) {
            try {
                c cVar = new c(bVar.m8109a());
                return new a(cVar.m8110a(), cVar.m8111b());
            } finally {
            }
        } else {
            throw new IOException("Google Play connection failed");
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.e$b */
    public final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f11228a;

        /* JADX INFO: renamed from: c */
        private final LinkedBlockingQueue<IBinder> f11230c;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        private b() {
            this.f11228a = false;
            this.f11230c = new LinkedBlockingQueue<>(1);
        }

        public /* synthetic */ b(C4555e c4555e, byte b) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f11230c.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final IBinder m8109a() {
            if (this.f11228a) {
                throw new IllegalStateException();
            }
            this.f11228a = true;
            return this.f11230c.take();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.e$c */
    public final class c implements IInterface {

        /* JADX INFO: renamed from: b */
        private IBinder f11232b;

        public c(IBinder iBinder) {
            this.f11232b = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.f11232b;
        }

        /* JADX INFO: renamed from: a */
        public final String m8110a() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f11232b.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m8111b() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f11232b.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
