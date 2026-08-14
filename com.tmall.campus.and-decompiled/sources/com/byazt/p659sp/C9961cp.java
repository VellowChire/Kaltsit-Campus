package com.byazt.p659sp;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.byazt.p286bp.InterfaceC7264i;
import com.byazt.p600qa.C9549fo;
import com.byazt.p659sp.C9976pw;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p675tg.InterfaceC10114vf;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.byazt.sp.cp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 193})
public final class C9961cp implements InterfaceC9962cz {

    /* JADX INFO: renamed from: a */
    public AbstractC9959a<Boolean> f44841a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9962cz f44842vf;

    public C9961cp() {
        this(null);
    }

    public C9961cp(InterfaceC9962cz interfaceC9962cz) {
        this.f44841a = new AbstractC9959a<Boolean>() { // from class: com.byazt.sp.cp.1
            @Override // com.byazt.p659sp.AbstractC9959a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public Boolean mo48095vf(Object... objArr) {
                long longVersionCode;
                try {
                    PackageInfo packageInfo = ((Context) objArr[0]).getPackageManager().getPackageInfo("com.heytap.openid", 0);
                    if (packageInfo == null) {
                        return Boolean.FALSE;
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        longVersionCode = packageInfo.getLongVersionCode();
                    } else {
                        longVersionCode = packageInfo.versionCode;
                    }
                    return Boolean.valueOf(longVersionCode >= 1);
                } catch (PackageManager.NameNotFoundException unused) {
                    return Boolean.FALSE;
                } catch (Throwable th) {
                    C9549fo.m45788vf(th);
                    return Boolean.FALSE;
                }
            }
        };
        this.f44842vf = interfaceC9962cz;
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public boolean mo48100a(Context context) {
        if (context == null) {
            return false;
        }
        Boolean boolM48094a = this.f44841a.m48094a(context);
        if (this.f44842vf != null && !boolM48094a.booleanValue()) {
            return this.f44842vf.mo48100a(context);
        }
        return boolM48094a.booleanValue();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: t */
    public InterfaceC9962cz.vf mo48101t(final Context context) {
        if (this.f44842vf != null && !this.f44841a.m48094a(new Object[0]).booleanValue()) {
            return this.f44842vf.mo48101t(context);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        String str = (String) new C9976pw(context, intent, new C9976pw.a<InterfaceC7264i, String>() { // from class: com.byazt.sp.cp.2
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC7264i mo48103a(IBinder iBinder) {
                return InterfaceC7264i.vf.m30081vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String mo48105vf(InterfaceC7264i interfaceC7264i) throws Exception {
                if (interfaceC7264i == null) {
                    return null;
                }
                String strM48098vf = C9961cp.this.m48098vf(context);
                if (TextUtils.isEmpty(strM48098vf)) {
                    return null;
                }
                return interfaceC7264i.mo30080vf(context.getPackageName(), strM48098vf, "OUID");
            }
        }).m48140vf();
        InterfaceC9962cz.vf vfVar = new InterfaceC9962cz.vf();
        vfVar.f44846a = str;
        return vfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public String m48098vf(Context context) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
        } catch (Exception e) {
            C9549fo.m45788vf(e);
        }
        Signature[] signatureArr = packageInfo != null ? packageInfo.signatures : null;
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
                    return sb.toString();
                }
            } catch (Exception e2) {
                C9549fo.m45788vf(e2);
            }
        }
        return null;
    }
}
