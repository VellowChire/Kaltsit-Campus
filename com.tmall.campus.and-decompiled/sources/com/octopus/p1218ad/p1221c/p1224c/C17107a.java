package com.octopus.p1218ad.p1221c.p1224c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.alipay.sdk.p048m.p053c.C3658b;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.octopus.ad.c.c.a */
/* JADX INFO: compiled from: HuaweiDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17107a implements InterfaceC17106c {
    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        a aVar = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, aVar, 1)) {
            try {
                return new b(aVar.m74155a()).m74156a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.octopus.ad.c.c.a$a */
    /* JADX INFO: compiled from: HuaweiDeviceIdSupplier.java */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f62855a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f62856b;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f62856b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public IBinder m74155a() throws InterruptedException {
            if (this.f62855a) {
                throw new IllegalStateException();
            }
            this.f62855a = true;
            return this.f62856b.poll(5L, TimeUnit.SECONDS);
        }

        private a() {
            this.f62855a = false;
            this.f62856b = new LinkedBlockingQueue<>();
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.c.c.a$b */
    /* JADX INFO: compiled from: HuaweiDeviceIdSupplier.java */
    public static final class b implements IInterface {

        /* JADX INFO: renamed from: a */
        private IBinder f62857a;

        public b(IBinder iBinder) {
            this.f62857a = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f62857a;
        }

        /* JADX INFO: renamed from: a */
        public String m74156a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C3658b.f4934a);
                this.f62857a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
