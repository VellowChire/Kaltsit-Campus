package com.anythink.core.common.p117d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.NoticeUtils;
import com.anythink.core.common.C4550d;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.d.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C4567q {

    /* JADX INFO: renamed from: a */
    public static final String f11674a = "anythink_notice_handler";

    /* JADX INFO: renamed from: a */
    public static void m8149a(String str, String str2, Map<String, Object> map) {
        try {
            C4672n c4672nM8147a = m8147a(str, str2);
            if (c4672nM8147a != null) {
                if (ATSDK.isNetworkLogDebug()) {
                    Log.i(f11674a, "notifyWin, placementId: " + str + ", format: " + str2 + ", extra: " + map);
                }
                if (map != null) {
                    Object obj = map.get("second_price");
                    if (obj instanceof Double) {
                        c4672nM8147a.m10241b(((Double) obj).doubleValue());
                    }
                    Object obj2 = map.get("bidding_name");
                    if (obj2 instanceof String) {
                        c4672nM8147a.m10244b((String) obj2);
                    }
                    Object obj3 = map.get(NoticeUtils.ORIGIN_ILRD);
                    if (obj3 instanceof String) {
                        c4672nM8147a.m10251c((String) obj3);
                    }
                    Object obj4 = map.get("waterfall_info");
                    if (obj4 instanceof String) {
                        C4550d.m8063a().m8067a(str, (String) obj4);
                    }
                }
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(22, c4672nM8147a);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8148a(String str, String str2, String str3, double d, Map<String, Object> map) {
        try {
            C4672n c4672nM8147a = m8147a(str, str2);
            if (c4672nM8147a != null) {
                if (ATSDK.isNetworkLogDebug()) {
                    Log.i(f11674a, "notifyLoss, placementId: " + str + ", format: " + str2 + ", lossCode: " + str3 + ", winnerPrice: " + d + ", extra: " + map);
                }
                if (map != null) {
                    c4672nM8147a.m10178a(d);
                    try {
                        c4672nM8147a.m10249c(Integer.parseInt(str3));
                    } catch (Throwable unused) {
                    }
                    Object obj = map.get("bidding_name");
                    if (obj instanceof String) {
                        c4672nM8147a.m10191a((String) obj);
                    }
                    Object obj2 = map.get(NoticeUtils.ORIGIN_ILRD);
                    if (obj2 instanceof String) {
                        c4672nM8147a.m10251c((String) obj2);
                    }
                    Object obj3 = map.get("waterfall_info");
                    if (obj3 instanceof String) {
                        C4550d.m8063a().m8067a(str, (String) obj3);
                    }
                }
                C5159e.m14054a(C4569s.m8182b().m8317g());
                C5159e.m14055a(23, c4672nM8147a);
            }
            C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8317g(), str, str2);
            if (c4575fM8382a != null) {
                c4575fM8382a.m8454d();
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4672n m8147a(String str, String str2) {
        if (!C4569s.m8182b().f11754d) {
            Log.e(f11674a, "SDK should be inited first!");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f11674a, "Please put placementId!");
            return null;
        }
        C4575f c4575fM13867a = C5125t.m13864a().m13867a(str, str2);
        if (c4575fM13867a == null) {
            Log.e(f11674a, "The \"" + str + "\" object has not been created yet!");
            return null;
        }
        Context contextM8317g = C4569s.m8182b().m8317g();
        C4655c c4655cM8433a = c4575fM13867a.m8433a(contextM8317g, false, false, (C4606ae) null);
        if (c4655cM8433a != null) {
            return c4655cM8433a.m9863i().m10210ag();
        }
        C5273l c5273lM15749a = C5275n.m15745a(contextM8317g).m15749a(str);
        String strM8458h = c4575fM13867a.m8458h();
        if (TextUtils.isEmpty(strM8458h)) {
            strM8458h = "";
        }
        C4672n c4672nM14331a = C5177ah.m14331a(strM8458h, str, c5273lM15749a, 0, 0, null, null, 0, c4575fM13867a.m8459i());
        if (c5273lM15749a != null) {
            return c4672nM14331a;
        }
        c4672nM14331a.m9516L(str2);
        return c4672nM14331a;
    }
}
