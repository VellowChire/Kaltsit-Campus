package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ce */
/* JADX INFO: loaded from: classes5.dex */
public class C12955ce {
    /* JADX INFO: renamed from: a */
    public static void m58387a(final Context context, String str, String str2, boolean z) {
        JSONObject jSONObject;
        try {
            String str3 = C12969cs.f54424a + C12969cs.f54429f;
            String strM58450a = C12970ct.m58450a(context);
            if (!TextUtils.isEmpty(strM58450a)) {
                if (C12969cs.m58448a() && str2 != null) {
                    str3 = str3 + "?logId=" + str2 + "&" + strM58450a;
                } else {
                    str3 = str3 + "?" + strM58450a;
                }
            }
            String str4 = str3;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z) {
                jSONObject = new JSONObject();
                String strM58325c = new C12935bl(context).m58325c(str);
                if (!TextUtils.isEmpty(strM58325c)) {
                    jSONObject.put("data", strM58325c);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            C13003n.m58645a().m58647a(new RunnableC13000k(context, WeaponHI.cookieData, WeaponHI.encryENV, str4, jSONObject, new InterfaceC12998j() { // from class: com.kuaishou.weapon.p0.ce.1
                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: b */
                public final void mo58389b(String str5) {
                }

                @Override // com.kuaishou.weapon.p887p0.InterfaceC12998j
                /* JADX INFO: renamed from: a */
                public final void mo58388a(String str5) {
                    C12955ce.m58386a(context, str5);
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58386a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) == 1) {
                JSONObject jSONObject2 = new JSONObject(new C12935bl(context).m58322a(jSONObject.getString("dataRsp")));
                String string = jSONObject2.getString("conjure");
                if (jSONObject2.getInt("status") == 1) {
                    C12945bv.m58358a(context, string);
                    C12945bv.m58360b(context, string);
                }
            }
        } catch (Exception unused) {
        }
    }
}
