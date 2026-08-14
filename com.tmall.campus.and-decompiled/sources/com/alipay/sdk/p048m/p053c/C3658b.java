package com.alipay.sdk.p048m.p053c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3658b implements InterfaceC3649b {

    /* JADX INFO: renamed from: a */
    public static final String f4934a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

    /* JADX INFO: renamed from: b */
    public static final int f4935b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f4936c = 2;

    /* JADX INFO: renamed from: com.alipay.sdk.m.c.b$b */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public boolean f4937a;

        /* JADX INFO: renamed from: b */
        public final LinkedBlockingQueue<IBinder> f4938b;

        public b() {
            this.f4937a = false;
            this.f4938b = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public IBinder m2476a() throws InterruptedException {
            if (this.f4937a) {
                throw new IllegalStateException();
            }
            this.f4937a = true;
            return this.f4938b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f4938b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.c.b$c */
    public static final class c implements IInterface {

        /* JADX INFO: renamed from: a */
        public IBinder f4939a;

        public c(IBinder iBinder) {
            this.f4939a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f4939a;
        }

        /* JADX INFO: renamed from: d */
        public String m2477d() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C3658b.f4934a);
                this.f4939a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: e */
        public boolean m2478e() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C3658b.f4934a);
                this.f4939a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        b bVar = new b();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, bVar, 1)) {
            try {
                return new c(bVar.m2476a()).m2477d();
            } catch (Exception unused) {
            } finally {
                context.unbindService(bVar);
            }
        }
        return null;
    }
}
