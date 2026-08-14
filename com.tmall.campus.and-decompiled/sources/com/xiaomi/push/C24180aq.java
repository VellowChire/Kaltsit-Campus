package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.alipay.sdk.p048m.p053c.C3658b;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.push.aq */
/* JADX INFO: loaded from: classes8.dex */
public class C24180aq implements InterfaceC24182as {

    /* JADX INFO: renamed from: a */
    public static boolean f76073a;

    /* JADX INFO: renamed from: a */
    public Context f76075a;

    /* JADX INFO: renamed from: a */
    public ServiceConnection f76076a;

    /* JADX INFO: renamed from: a */
    public volatile int f76074a = 0;

    /* JADX INFO: renamed from: a */
    public volatile String f76078a = null;

    /* JADX INFO: renamed from: b */
    public volatile boolean f76080b = false;

    /* JADX INFO: renamed from: b */
    public volatile String f76079b = null;

    /* JADX INFO: renamed from: a */
    public final Object f76077a = new Object();

    /* JADX INFO: renamed from: com.xiaomi.push.aq$a */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                C24180aq.this.f76078a = b.m84073a(iBinder);
                C24180aq.this.f76080b = b.m84074a(iBinder);
                C24180aq.this.m84070b();
                C24180aq.this.f76074a = 2;
                synchronized (C24180aq.this.f76077a) {
                    try {
                        C24180aq.this.f76077a.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                C24180aq.this.m84070b();
                C24180aq.this.f76074a = 2;
                synchronized (C24180aq.this.f76077a) {
                    try {
                        C24180aq.this.f76077a.notifyAll();
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                C24180aq.this.m84070b();
                C24180aq.this.f76074a = 2;
                synchronized (C24180aq.this.f76077a) {
                    try {
                        C24180aq.this.f76077a.notifyAll();
                    } catch (Exception unused4) {
                    }
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.aq$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static String m84073a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C3658b.f4934a);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m84074a(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C3658b.f4934a);
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public C24180aq(Context context) {
        this.f76075a = context;
        m84066a();
    }

    /* JADX INFO: renamed from: a */
    public static String m84060a(Context context) {
        String string;
        String string2;
        String str = null;
        try {
            string2 = context.createDeviceProtectedStorageContext().getSharedPreferences("aaid", 0).getString("aaid", null);
        } catch (Exception unused) {
        }
        if (string2 != null) {
            return string2;
        }
        try {
            string = context.getSharedPreferences("aaid", 0).getString("aaid", null);
        } catch (Exception unused2) {
            str = string2;
            string = str;
        }
        return string == null ? "" : string;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84063a(Context context) {
        boolean z;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 128);
            z = (packageInfo.applicationInfo.flags & 1) != 0;
            f76073a = packageInfo.versionCode >= 20602000;
        } catch (Exception unused) {
        }
        return z;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public String mo84065a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m84066a() {
        this.f76076a = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        int i = this.f76075a.bindService(intent, this.f76076a, 1) ? 1 : 2;
        this.f76074a = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m84067a(String str) {
        if (this.f76074a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f76077a) {
            try {
                AbstractC24090b.m83710a("huawei's " + str + " wait...");
                this.f76077a.wait(C3774b.f5560a);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public boolean mo84068a() {
        return f76073a;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: b */
    public String mo84069b() {
        m84067a("getOAID");
        return this.f76078a;
    }

    /* JADX INFO: renamed from: b */
    public final void m84070b() {
        ServiceConnection serviceConnection = this.f76076a;
        if (serviceConnection != null) {
            try {
                this.f76075a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: c */
    public String mo84071c() {
        return null;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: d */
    public String mo84072d() {
        if (this.f76079b == null) {
            synchronized (this) {
                try {
                    if (this.f76079b == null) {
                        this.f76079b = m84060a(this.f76075a);
                    }
                } finally {
                }
            }
        }
        return this.f76079b;
    }
}
