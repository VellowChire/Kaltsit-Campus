package p007cj.mobile.p013jt.common.oaid.impl;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import java.security.MessageDigest;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.heytap.openid.AbstractBinderC2265b;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.heytap.openid.C2264a;
import p007cj.mobile.p013jt.common.oaid.repeackage.com.heytap.openid.InterfaceC2266c;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2234w implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3150a;

    /* JADX INFO: renamed from: b */
    public String f3151b;

    public C2234w(Context context) {
        if (context instanceof Application) {
            this.f3150a = context;
        } else {
            this.f3150a = context.getApplicationContext();
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3150a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3150a != null) {
            Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
            intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
            ServiceConnectionC2232u.m1398a(this.f3150a, intent, c2355w0, new C2233v(this));
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m1399a(IBinder iBinder) {
        String packageName = this.f3150a.getPackageName();
        String str = this.f3151b;
        InterfaceC2266c c2264a = null;
        if (str != null) {
            int i = AbstractBinderC2265b.f3174a;
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2266c)) {
                    c2264a = (InterfaceC2266c) iInterfaceQueryLocalInterface;
                } else {
                    c2264a = new C2264a(iBinder);
                }
            }
            if (c2264a != null) {
                return ((C2264a) c2264a).mo1429a(packageName, str, "OUID");
            }
            throw new C2188c("IOpenID is null");
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f3150a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
        }
        String string = sb.toString();
        this.f3151b = string;
        int i2 = AbstractBinderC2265b.f3174a;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface2 != null && (iInterfaceQueryLocalInterface2 instanceof InterfaceC2266c)) {
                c2264a = (InterfaceC2266c) iInterfaceQueryLocalInterface2;
            } else {
                c2264a = new C2264a(iBinder);
            }
        }
        if (c2264a != null) {
            return ((C2264a) c2264a).mo1429a(packageName, string, "OUID");
        }
        throw new C2188c("IOpenID is null");
    }
}
