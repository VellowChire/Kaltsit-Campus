package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.xiaomi.push.az */
/* JADX INFO: loaded from: classes8.dex */
public class C24189az implements InterfaceC24182as {

    /* JADX INFO: renamed from: a */
    public static boolean f76115a;

    /* JADX INFO: renamed from: a */
    public Context f76117a;

    /* JADX INFO: renamed from: a */
    public ServiceConnection f76118a;

    /* JADX INFO: renamed from: a */
    public volatile int f76116a = 0;

    /* JADX INFO: renamed from: a */
    public volatile a f76119a = null;

    /* JADX INFO: renamed from: a */
    public final Object f76120a = new Object();

    /* JADX INFO: renamed from: com.xiaomi.push.az$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f76122a;

        /* JADX INFO: renamed from: b */
        public String f76123b;

        /* JADX INFO: renamed from: c */
        public String f76124c;

        /* JADX INFO: renamed from: d */
        public String f76125d;

        public a() {
            this.f76122a = null;
            this.f76123b = null;
            this.f76124c = null;
            this.f76125d = null;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.az$b */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (C24189az.this.f76119a != null) {
                return;
            }
            new Thread(new RunnableC24192bb(this, iBinder)).start();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.az$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static String m84106a(IBinder iBinder, String str, String str2, String str3) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str3);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public C24189az(Context context) {
        this.f76117a = context;
        m84100a();
    }

    /* JADX INFO: renamed from: a */
    private void m84100a() {
        this.f76118a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        int i = this.f76117a.bindService(intent, this.f76118a, 1) ? 1 : 2;
        this.f76116a = i;
    }

    /* JADX INFO: renamed from: a */
    private void m84102a(String str) {
        if (this.f76116a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f76120a) {
            try {
                AbstractC24090b.m83710a("oppo's " + str + " wait...");
                this.f76120a.wait(C3774b.f5560a);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84103a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                f76115a = longVersionCode >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m84104b() {
        ServiceConnection serviceConnection = this.f76118a;
        if (serviceConnection != null) {
            try {
                this.f76117a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public String mo84065a() {
        m84102a("getUDID");
        if (this.f76119a == null) {
            return null;
        }
        return this.f76119a.f76122a;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public boolean mo84068a() {
        return f76115a;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: b */
    public String mo84069b() {
        m84102a("getOAID");
        if (this.f76119a == null) {
            return null;
        }
        return this.f76119a.f76123b;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: c */
    public String mo84071c() {
        m84102a("getVAID");
        if (this.f76119a == null) {
            return null;
        }
        return this.f76119a.f76124c;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: d */
    public String mo84072d() {
        m84102a("getAAID");
        if (this.f76119a == null) {
            return null;
        }
        return this.f76119a.f76125d;
    }

    /* JADX INFO: renamed from: e */
    public final String m84105e() {
        try {
            Signature[] signatureArr = this.f76117a.getPackageManager().getPackageInfo(this.f76117a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
