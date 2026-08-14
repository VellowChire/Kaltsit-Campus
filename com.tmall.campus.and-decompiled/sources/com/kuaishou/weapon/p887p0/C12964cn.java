package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cn */
/* JADX INFO: loaded from: classes5.dex */
public class C12964cn {
    /* JADX INFO: renamed from: a */
    public static void m58431a(Context context, String str) {
        try {
            m58432a(context, str, null, false, true);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58432a(final Context context, String str, final String str2, final boolean z, boolean z2) {
        JSONObject jSONObject;
        try {
            String str3 = C12969cs.f54424a + C12969cs.f54428e;
            String strM58450a = C12970ct.m58450a(context);
            if (!TextUtils.isEmpty(strM58450a)) {
                if (C12969cs.m58448a() && str2 != null) {
                    str3 = str3 + "?logId=" + str2 + "&" + strM58450a;
                } else {
                    str3 = str3 + "?" + strM58450a;
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z2) {
                jSONObject = new JSONObject();
                String strM58325c = new C12935bl(context).m58325c(str);
                if (!TextUtils.isEmpty(strM58325c)) {
                    jSONObject.put("data", strM58325c);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            C13001l c13001lM58629a = C13001l.m58629a(context);
            C13002m c13002m = new C13002m(str3, jSONObject);
            c13002m.m58641a(WeaponHI.cookieData);
            c13002m.m58643b(WeaponHI.encryENV);
            c13001lM58629a.m58639b(c13002m, new InterfaceC12998j() { // from class: com.kuaishou.weapon.p0.cn.1
                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: a */
                public final void mo58388a(String str4) {
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    try {
                        if (str2.equals(C12959ci.f54365c)) {
                            C12981dd.m58492a(context).m58495a(System.currentTimeMillis());
                        } else if (str2.equals(C12959ci.f54366d)) {
                            C12981dd.m58492a(context).m58496a(C12981dd.f54575bj, System.currentTimeMillis());
                        } else if (str2.equals(C12959ci.f54367e)) {
                            C12981dd.m58492a(context).m58496a(C12981dd.f54574bi, System.currentTimeMillis());
                        } else if (str2.equals(C12959ci.f54370h)) {
                            C12981dd.m58492a(context).m58496a(C12981dd.f54578bm, System.currentTimeMillis());
                        } else if (str2.equals(C12959ci.f54363a)) {
                            C12981dd.m58492a(context).m58496a(C12981dd.f54573bh, System.currentTimeMillis());
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: b */
                public final void mo58389b(String str4) {
                    if (z) {
                        TextUtils.isEmpty(str2);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
