package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.security.MessageDigest;
import p007cj.mobile.p013jt.common.oaid.interfaces.C2241d;
import p007cj.mobile.p013jt.common.oaid.interfaces.InterfaceC2243f;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2202m {

    /* JADX INFO: renamed from: a */
    public final Context f3104a;

    /* JADX INFO: renamed from: b */
    public String f3105b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2243f f3106c;

    /* JADX INFO: renamed from: d */
    public final ServiceConnectionC2201l f3107d = new ServiceConnectionC2201l(this);

    public C2202m(Context context) {
        this.f3104a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1390a(InterfaceC2193d interfaceC2193d) {
        Signature[] signatureArr;
        String string;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            if (this.f3104a.bindService(intent, this.f3107d, 1)) {
                try {
                    SystemClock.sleep(C3774b.f5560a);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (this.f3106c != null) {
                    String packageName = this.f3104a.getPackageName();
                    String string2 = null;
                    if (this.f3105b == null) {
                        try {
                            signatureArr = this.f3104a.getPackageManager().getPackageInfo(packageName, 64).signatures;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            signatureArr = null;
                        }
                        if (signatureArr == null || signatureArr.length <= 0) {
                            string = null;
                            this.f3105b = string;
                        } else {
                            byte[] byteArray = signatureArr[0].toByteArray();
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                                if (messageDigest != null) {
                                    byte[] bArrDigest = messageDigest.digest(byteArray);
                                    StringBuilder sb = new StringBuilder();
                                    for (byte b : bArrDigest) {
                                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                                    }
                                    string = sb.toString();
                                }
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            this.f3105b = string;
                        }
                    }
                    C2241d c2241d = (C2241d) this.f3106c;
                    String str = this.f3105b;
                    c2241d.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                        parcelObtain.writeString(packageName);
                        parcelObtain.writeString(str);
                        parcelObtain.writeString("OUID");
                        c2241d.f3157a.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        string2 = parcelObtain2.readString();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    } finally {
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                    }
                    try {
                        PackageInfo packageInfo = this.f3104a.getPackageManager().getPackageInfo("com.heytap.openid", 0);
                        if (Build.VERSION.SDK_INT >= 28) {
                            packageInfo.getLongVersionCode();
                        } else {
                            int i = packageInfo.versionCode;
                        }
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    if (interfaceC2193d != null) {
                        ((C2353v0) interfaceC2193d).m1549a(string2);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
