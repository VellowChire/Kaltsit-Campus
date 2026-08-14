package com.meishu.sdk.core.oaid.honor;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import com.anythink.odopt.p222a.p223a.InterfaceC5561j;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.honor.a */
/* JADX INFO: compiled from: HonorOaidUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15998a {

    /* JADX INFO: renamed from: a */
    public c f59980a;

    /* JADX INFO: renamed from: b */
    public ServiceConnection f59981b = new a();

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.honor.a$a */
    /* JADX INFO: compiled from: HonorOaidUtil.java */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                b bVar = C15998a.this.new b();
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC5561j.f20235a);
                    parcelObtain.writeStrongBinder(bVar);
                    iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                } catch (Exception unused) {
                    parcelObtain2.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
                parcelObtain.recycle();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.honor.a$b */
    /* JADX INFO: compiled from: HonorOaidUtil.java */
    public class b extends AbstractBinderC15999b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.oaid.honor.a$c */
    /* JADX INFO: compiled from: HonorOaidUtil.java */
    public interface c {
    }

    /* JADX INFO: renamed from: a */
    public void m71762a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.hihonor.id", 0);
            new Intent("com.hihonor.id.HnOaIdService").setPackage("com.hihonor.id");
            if (!r2.queryIntentServices(r4, 0).isEmpty()) {
                try {
                    Intent intent = new Intent();
                    intent.setAction("com.hihonor.id.HnOaIdService");
                    intent.setPackage("com.hihonor.id");
                    context.bindService(intent, this.f59981b, 1);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable unused) {
        }
    }
}
