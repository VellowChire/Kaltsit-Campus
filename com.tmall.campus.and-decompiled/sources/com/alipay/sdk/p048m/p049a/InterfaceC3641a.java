package com.alipay.sdk.p048m.p049a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.alipay.sdk.m.a.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3641a extends IInterface {

    /* JADX INFO: renamed from: com.alipay.sdk.m.a.a$a */
    public static abstract class a extends Binder implements InterfaceC3641a {

        /* JADX INFO: renamed from: com.alipay.sdk.m.a.a$a$a, reason: collision with other inner class name */
        public static class C25880a implements InterfaceC3641a {

            /* JADX INFO: renamed from: a */
            public IBinder f4905a;

            public C25880a(IBinder iBinder) {
                this.f4905a = iBinder;
            }

            /* JADX INFO: renamed from: a */
            public String m2396a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f4905a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4905a;
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC3641a m2395a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3641a)) ? new C25880a(iBinder) : (InterfaceC3641a) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.a.a$b */
    public class b {

        /* JADX INFO: renamed from: a */
        public static boolean f4906a = false;

        /* JADX INFO: renamed from: b */
        public static boolean f4907b = false;
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.a.a$c */
    public class c {

        /* JADX INFO: renamed from: a */
        public InterfaceC3641a f4908a = null;

        /* JADX INFO: renamed from: b */
        public String f4909b = null;

        /* JADX INFO: renamed from: c */
        public String f4910c = null;

        /* JADX INFO: renamed from: d */
        public final Object f4911d = new Object();

        /* JADX INFO: renamed from: e */
        public ServiceConnection f4912e = new a();

        /* JADX INFO: renamed from: com.alipay.sdk.m.a.a$c$a */
        public class a implements ServiceConnection {
            public a() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                c.this.f4908a = a.m2395a(iBinder);
                synchronized (c.this.f4911d) {
                    c.this.f4911d.notify();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                c.this.f4908a = null;
            }
        }

        /* JADX INFO: renamed from: com.alipay.sdk.m.a.a$c$b */
        public static class b {

            /* JADX INFO: renamed from: a */
            public static final c f4914a = new c(null);
        }

        public /* synthetic */ c(a aVar) {
        }

        /* JADX INFO: renamed from: a */
        public boolean m2398a(Context context) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
                return Build.VERSION.SDK_INT >= 28 ? packageInfo != null && packageInfo.getLongVersionCode() >= 1 : packageInfo != null && packageInfo.versionCode >= 1;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m2399b(Context context, String str) {
            Signature[] signatureArr;
            if (TextUtils.isEmpty(this.f4909b)) {
                this.f4909b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.f4910c)) {
                String string = null;
                try {
                    signatureArr = context.getPackageManager().getPackageInfo(this.f4909b, 64).signatures;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    signatureArr = null;
                }
                if (signatureArr != null && signatureArr.length > 0) {
                    byte[] byteArray = signatureArr[0].toByteArray();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                        if (messageDigest != null) {
                            byte[] bArrDigest = messageDigest.digest(byteArray);
                            StringBuilder sb = new StringBuilder();
                            for (byte b2 : bArrDigest) {
                                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                            }
                            string = sb.toString();
                        }
                    } catch (NoSuchAlgorithmException e2) {
                        e2.printStackTrace();
                    }
                }
                this.f4910c = string;
            }
            String strM2396a = ((a.C25880a) this.f4908a).m2396a(this.f4909b, this.f4910c, str);
            return TextUtils.isEmpty(strM2396a) ? "" : strM2396a;
        }

        /* JADX INFO: renamed from: a */
        public synchronized String m2397a(Context context, String str) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                if (this.f4908a == null) {
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                    intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                    if (context.bindService(intent, this.f4912e, 1)) {
                        synchronized (this.f4911d) {
                            try {
                                this.f4911d.wait(C3774b.f5560a);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    if (this.f4908a == null) {
                        return "";
                    }
                    try {
                        return m2399b(context, str);
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                        return "";
                    }
                }
                try {
                    return m2399b(context, str);
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                    return "";
                }
                throw th;
            }
            throw new IllegalStateException("Cannot run on MainThread");
        }
    }
}
