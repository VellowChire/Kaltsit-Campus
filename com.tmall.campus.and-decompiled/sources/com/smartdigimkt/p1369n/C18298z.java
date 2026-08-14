package com.smartdigimkt.p1369n;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.Parcel;
import android.text.TextUtils;
import com.smartdigimkt.p1363m.C18195b;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.smartdigimkt.n.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C18298z {

    /* JADX INFO: renamed from: a */
    public final Context f67868a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18194a f67869b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18265c0 f67870c;

    /* JADX INFO: renamed from: d */
    public final ServiceConnectionC18297y f67871d = new ServiceConnectionC18297y(this);

    public C18298z(Context context) {
        this.f67868a = context;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77334a(C18195b c18195b) {
        if (this.f67868a == null) {
            return false;
        }
        this.f67869b = c18195b;
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
            return this.f67868a.bindService(intent, this.f67871d, 1);
        } catch (Throwable th) {
            m77333a("", "bindService failed: " + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77333a(String str, String str2) {
        if (this.f67869b != null) {
            if (!TextUtils.isEmpty(str)) {
                this.f67869b.mo77270a(str, false);
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "oaid is null or empty.";
            }
            this.f67869b.mo77269a(str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m77332a() {
        Signature[] signatureArr;
        String packageName = this.f67868a.getPackageName();
        String string = null;
        try {
            signatureArr = this.f67868a.getPackageManager().getPackageInfo(packageName, 64).signatures;
        } catch (Exception e) {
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
                    for (byte b : bArrDigest) {
                        sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                    }
                    string = sb.toString();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        C18261a0 c18261a0 = (C18261a0) this.f67870c;
        c18261a0.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                parcelObtain.writeString(packageName);
                parcelObtain.writeString(string);
                parcelObtain.writeString("OUID");
                c18261a0.f67817a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } catch (Exception e3) {
                e3.printStackTrace();
                parcelObtain.recycle();
                parcelObtain2.recycle();
                return "";
            }
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
