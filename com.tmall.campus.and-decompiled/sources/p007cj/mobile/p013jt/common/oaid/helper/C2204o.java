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
import p007cj.mobile.p013jt.common.oaid.interfaces.C2244g;
import p007cj.mobile.p013jt.common.oaid.interfaces.InterfaceC2246i;
import p007cj.mobile.p013jt.common.utils.C2353v0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2204o {

    /* JADX INFO: renamed from: a */
    public final Context f3109a;

    /* JADX INFO: renamed from: b */
    public String f3110b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2246i f3111c;

    /* JADX INFO: renamed from: d */
    public final ServiceConnectionC2203n f3112d = new ServiceConnectionC2203n(this);

    public C2204o(Context context) {
        this.f3109a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1391a(InterfaceC2193d interfaceC2193d) {
        Signature[] signatureArr;
        String string;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot run on MainThread");
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            if (this.f3109a.bindService(intent, this.f3112d, 1)) {
                try {
                    SystemClock.sleep(C3774b.f5560a);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (this.f3111c != null) {
                    String packageName = this.f3109a.getPackageName();
                    String string2 = null;
                    if (this.f3110b == null) {
                        try {
                            signatureArr = this.f3109a.getPackageManager().getPackageInfo(packageName, 64).signatures;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            signatureArr = null;
                        }
                        if (signatureArr == null || signatureArr.length <= 0) {
                            string = null;
                            this.f3110b = string;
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
                            this.f3110b = string;
                        }
                    }
                    C2244g c2244g = (C2244g) this.f3111c;
                    String str = this.f3110b;
                    c2244g.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                        parcelObtain.writeString(packageName);
                        parcelObtain.writeString(str);
                        parcelObtain.writeString("OUID");
                        c2244g.f3159a.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        string2 = parcelObtain2.readString();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    } finally {
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                    }
                    try {
                        PackageInfo packageInfo = this.f3109a.getPackageManager().getPackageInfo("com.heytap.openid", 0);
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
