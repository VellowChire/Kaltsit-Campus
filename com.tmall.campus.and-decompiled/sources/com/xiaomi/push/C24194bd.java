package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.alipay.sdk.p048m.p080p0.C3755b;
import com.alipay.sdk.p048m.p080p0.C3756c;

/* JADX INFO: renamed from: com.xiaomi.push.bd */
/* JADX INFO: loaded from: classes8.dex */
public class C24194bd implements InterfaceC24182as {

    /* JADX INFO: renamed from: a */
    public static String f76140a = "content://com.vivo.vms.IdProvider/IdentifierId/";

    /* JADX INFO: renamed from: b */
    public static String f76141b = f76140a + "OAID";

    /* JADX INFO: renamed from: c */
    public static String f76142c = f76140a + "VAID_";

    /* JADX INFO: renamed from: d */
    public static String f76143d = f76140a + "AAID_";

    /* JADX INFO: renamed from: e */
    public static String f76144e = f76140a + C3755b.f5436h;

    /* JADX INFO: renamed from: f */
    public static String f76145f = C3756c.f5447c;

    /* JADX INFO: renamed from: a */
    public Context f76146a;

    public C24194bd(Context context) {
        this.f76146a = context;
    }

    /* JADX INFO: renamed from: a */
    private String m84133a(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        String string = null;
        try {
            cursorQuery = this.f76146a.getContentResolver().query(Uri.parse(str), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                    }
                    return string;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
        } catch (Exception unused2) {
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84134a(Context context) {
        try {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(Uri.parse(f76140a).getAuthority(), 128);
            if (providerInfoResolveContentProvider != null) {
                return (providerInfoResolveContentProvider.applicationInfo.flags & 1) != 0;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public String mo84065a() {
        return null;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public boolean mo84068a() {
        return "1".equals(C24422s.m85874a(f76145f, "0"));
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: b */
    public String mo84069b() {
        return m84133a(f76141b);
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: c */
    public String mo84071c() {
        return null;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: d */
    public String mo84072d() {
        return null;
    }
}
