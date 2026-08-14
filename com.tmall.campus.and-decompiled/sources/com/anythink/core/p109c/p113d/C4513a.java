package com.anythink.core.p109c.p113d;

import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4604ac;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4625ax;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4661cf;
import com.anythink.core.common.p182q.C5072a;
import com.anythink.core.common.p202v.C5175af;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.anythink.core.c.d.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4513a {

    /* JADX INFO: renamed from: a */
    static final String f10807a = "a";

    /* JADX INFO: renamed from: a */
    private static int m7661a(boolean z, int i, int i2) {
        return i == i2 ? !z ? 1 : 4 : (i == 67 || i == 35) ? 3 : 2;
    }

    /* JADX INFO: renamed from: b */
    private static int m7679b(boolean z, int i, int i2) {
        return i == i2 ? !z ? 1 : 2 : (i == 67 || i == 35) ? 3 : 4;
    }

    /* JADX INFO: renamed from: a */
    public static String m7667a(C4605ad c4605ad, C4661cf c4661cf, double d, double d2) {
        String str = c4605ad.winNoticeUrl;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i = c4605ad.f12454d;
        String strReplace = str.replace(C4515c.f10824f, m7665a(c4605ad, d2));
        if (i == 28 || i == 8 || i == 81 || i == 11) {
            return strReplace.replace(C4515c.f10820b, m7665a(c4605ad, d));
        }
        if (i == 66) {
            return m7669a(strReplace, m7675a(c4605ad, c4661cf, d2));
        }
        return i == 39 ? strReplace.replace(C4515c.f10826h, String.valueOf(d2)).replace(C4515c.f10825g, m7668a(c4605ad.f12452b)) : strReplace;
    }

    /* JADX INFO: renamed from: a */
    public static String m7666a(C4605ad c4605ad, C4625ax c4625ax, int i, boolean z, double d, double d2, String str, Map<String, Object> map) {
        String strReplace;
        double dMax;
        C4652bx c4652bxM9118B;
        int i2 = c4605ad.f12454d;
        String str2 = c4605ad.loseNoticeUrl;
        if (TextUtils.isEmpty(str2)) {
            if (c4625ax != null) {
                String strM9120D = c4625ax.m9120D();
                String strM9150j = c4625ax.m9150j();
                if (i2 == 8) {
                    str2 = C5175af.m14327b("kwwsv=22zlq1jgw1tt1frp2zlqbqrwlfh1ifj") + "?viewid=&position_id=" + strM9120D + "&loss=${AUCTION_LOSS}&win_price=${AUCTION_PRICE}&server_bidding_type=1&win_seat=${AUCTION_SEAT_ID}&mrqid=" + strM9150j + "&meSrc=299";
                } else {
                    str2 = "";
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
        }
        String strReplace2 = str2.replace(C4515c.f10820b, m7665a(c4605ad, d)).replace(C4515c.f10821c, m7681b(c4605ad, d)).replace(C4515c.f10822d, str);
        if (i2 == 8) {
            strReplace = strReplace2.replace(C4515c.f10823e, String.valueOf(i == i2 ? !z ? 1 : 4 : (i == 67 || i == 35) ? 3 : 2));
        } else if (i2 == 29) {
            strReplace = strReplace2.replace(C4515c.f10823e, i2 == i ? "1" : "10001");
        } else {
            strReplace = strReplace2.replace(C4515c.f10823e, "");
        }
        if (i2 == 6) {
            strReplace = strReplace.replace(C4515c.f10825g, ATAdConst.CURRENCY.USD.toString());
        } else if (i2 == 39) {
            strReplace = strReplace.replace(C4515c.f10822d, str).replace(C4515c.f10825g, m7668a(c4605ad.f12452b));
        }
        if (i2 == 66) {
            strReplace = m7669a(strReplace, m7674a(c4605ad, c4625ax, d, str));
        }
        if (i2 == 28 && map != null) {
            strReplace = m7670a(strReplace, map, c4605ad, d);
        }
        if (i2 != 65 && i2 != 25 && i2 != 12) {
            return strReplace;
        }
        C4652bx c4652bxM7688a = C4515c.m7688a(c4605ad);
        if (c4652bxM7688a != null) {
            double dM14603a = C5201o.m14603a(c4652bxM7688a);
            double d3 = c4605ad.f12462l;
            if (d3 > 0.0d) {
                dM14603a *= d3;
            }
            dMax = Math.max(d2, dM14603a);
        } else if (c4625ax == null || (c4652bxM9118B = c4625ax.m9118B()) == null || c4652bxM9118B.m9695az() <= 0.0d) {
            dMax = d2;
        } else {
            double dM9695az = c4652bxM9118B.m9695az();
            double d4 = c4605ad.f12462l;
            if (d4 > 0.0d) {
                dM9695az *= d4;
            }
            dMax = Math.max(d2, dM9695az);
        }
        if (dMax == 0.0d) {
            return strReplace;
        }
        double d5 = 0.01d + dMax;
        if (d5 < d) {
            dMax = d5;
        }
        return strReplace.replace(C4515c.f10824f, String.valueOf(dMax));
    }

    /* JADX INFO: renamed from: a */
    private static String m7670a(String str, Map<String, Object> map, C4605ad c4605ad, double d) {
        try {
            String strM7665a = m7665a(c4605ad, d);
            String strReplace = str.replace(C4515c.f10837s, strM7665a).replace(C4515c.f10838t, strM7665a);
            int iM14642a = C5202p.m14642a(map, ATBiddingNotice.ADN_ID, -1);
            int i = 1;
            if (iM14642a != 1 && iM14642a != 2) {
                i = 3;
                if (iM14642a == 3 || iM14642a == 4) {
                    i = 2;
                }
            }
            String strReplace2 = strReplace.replace(C4515c.f10830l, String.valueOf(i));
            String str2 = "other";
            int iM14642a2 = C5202p.m14642a(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
            if (iM14642a2 > 0) {
                if (iM14642a2 == 15) {
                    str2 = "chuanshanjia";
                } else if (iM14642a2 == 22) {
                    str2 = "baidu";
                }
            }
            String strReplace3 = strReplace2.replace(C4515c.f10831m, str2);
            Object obj = map.get(ATBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO);
            if (obj != null) {
                try {
                    String strM14646a = C5202p.m14646a((Map<String, Object>) obj, "native_material_tittle", "");
                    if (!TextUtils.isEmpty(strM14646a)) {
                        strReplace3 = strReplace3.replace(C4515c.f10833o, strM14646a);
                    }
                    String strM14646a2 = C5202p.m14646a((Map<String, Object>) obj, "native_material_publisher_name", "");
                    if (!TextUtils.isEmpty(strM14646a2)) {
                        strReplace3 = strReplace3.replace(C4515c.f10832n, strM14646a2);
                    }
                } catch (Throwable unused) {
                }
            }
            String strM14646a3 = C5202p.m14646a(map, ATBiddingNotice.ADN_REQUEST_ID, "");
            if (!TextUtils.isEmpty(strM14646a3)) {
                strReplace3 = strReplace3.replace(C4515c.f10834p, strM14646a3);
            }
            return strReplace3.replace(C4515c.f10835q, String.valueOf(C5202p.m14642a(map, ATBiddingNotice.ADN_REQUEST_IS_SHOW, 2))).replace(C4515c.f10836r, String.valueOf(C5202p.m14642a(map, ATBiddingNotice.ADN_REQUEST_IS_CLICK, 2)));
        } catch (Exception unused2) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m7665a(C4605ad c4605ad, double d) {
        int i = c4605ad.f12454d;
        if (i == 8 || i == 28) {
            return m7663a(i, String.valueOf((int) Math.round(d)));
        }
        if (i == 66 && c4605ad.m8869j() > 0.0d) {
            return String.valueOf(d / c4605ad.m8869j());
        }
        return String.valueOf(d);
    }

    /* JADX INFO: renamed from: b */
    private static String m7681b(C4605ad c4605ad, double d) {
        String strM7665a = m7665a(c4605ad, d);
        try {
            return String.valueOf((int) Math.round(Double.parseDouble(strM7665a)));
        } catch (Throwable unused) {
            return strM7665a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m7672a(boolean z, int i, int i2, boolean z2) {
        if (i == 3) {
            return BiddingConst.ADN_ID.OTHER;
        }
        if (i2 == 8) {
            if (i != 1) {
                return "1";
            }
            return "5";
        }
        if (i2 == 29) {
            if (i != 1) {
                return "2";
            }
            return ErrorCode.adapterNotExistError;
        }
        if (i2 == 34) {
            if (i == 2) {
                return "102";
            }
            return "1001";
        }
        if (i2 == 59) {
            return "102";
        }
        if (i2 == 39) {
            if (i != 6) {
                return "102";
            }
            return "103";
        }
        if (z2) {
            return "103";
        }
        if (i == 1) {
            return "2";
        }
        if (i == 5) {
            return "1";
        }
        if (z) {
            return "102";
        }
        return "103";
    }

    /* JADX INFO: renamed from: a */
    private static String m7662a(int i) {
        if (i != 2) {
            return "1001";
        }
        return "102";
    }

    /* JADX INFO: renamed from: a */
    public static String m7671a(boolean z, int i) {
        if (i == 3) {
            return BiddingConst.ADN_ID.OTHER;
        }
        if (i == 1) {
            return "5";
        }
        if (i == 4) {
            return "2";
        }
        if (i == 6) {
            return "104";
        }
        return z ? "102" : "103";
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m7676a(boolean z, int i, int i2, C4652bx c4652bx, C4605ad c4605ad) {
        int i3 = 2;
        HashMap map = new HashMap(2);
        if (i != i2) {
            i3 = (i == 67 || i == 35) ? 3 : 4;
        } else if (!z) {
            i3 = 1;
        }
        map.put(ATBiddingNotice.ADN_ID, Integer.valueOf(i3));
        m7678a(map, c4605ad);
        m7677a(map, i2, i, c4652bx);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private static void m7678a(Map<String, Object> map, C4605ad c4605ad) {
        if (c4605ad != null) {
            try {
                String originRequestId = c4605ad.getOriginRequestId();
                if (TextUtils.isEmpty(originRequestId)) {
                    return;
                }
                map.put(ATBiddingNotice.ADN_REQUEST_ID, originRequestId);
                List<C4604ac> list = c4605ad.f12471u;
                if (list == null || list.isEmpty()) {
                    return;
                }
                for (int i = 0; i < list.size(); i++) {
                    C4604ac c4604ac = list.get(i);
                    if (c4604ac != null && c4604ac.m8833c().equals(originRequestId)) {
                        map.put(ATBiddingNotice.ADN_REQUEST_IS_SHOW, Integer.valueOf(c4604ac.m8836f() ? 1 : 0));
                        map.put(ATBiddingNotice.ADN_REQUEST_IS_CLICK, Integer.valueOf(c4604ac.m8837g() ? 1 : 0));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m7677a(Map<String, Object> map, int i, int i2, C4652bx c4652bx) {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b == null || c5263bM15374b.m15257c() == null || !c5263bM15374b.m15257c().contains(Integer.valueOf(i)) || i2 == 8) {
            return;
        }
        map.put(ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, Integer.valueOf(i2));
        if (c4652bx != null) {
            map.put(ATBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO, c4652bx.m9718bf());
        }
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m7673a(int i, C4652bx c4652bx) {
        HashMap map = new HashMap(2);
        if (c4652bx != null) {
            int iM9795n = c4652bx.m9795n();
            int i2 = iM9795n == i ? 5 : 6;
            int i3 = c4652bx.m9827w() ? 101 : 100;
            map.put(ATBiddingNotice.ADN_ID, Integer.valueOf(i2));
            map.put(ATBiddingNotice.ADN_TYPE, Integer.valueOf(i3));
            m7677a(map, i, iM9795n, c4652bx);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m7675a(C4605ad c4605ad, C4661cf c4661cf, double d) {
        HashMap map = new HashMap();
        map.put(C4515c.f10824f, m7665a(c4605ad, d));
        String strM9942b = c4661cf.m9942b();
        if (!TextUtils.isEmpty(strM9942b)) {
            map.put(C4515c.f10827i, strM9942b);
        } else {
            map.put(C4515c.f10827i, "");
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m7674a(C4605ad c4605ad, C4625ax c4625ax, double d, String str) {
        HashMap map = new HashMap();
        map.put(C4515c.f10820b, m7665a(c4605ad, d));
        map.put(C4515c.f10821c, m7681b(c4605ad, d));
        map.put(C4515c.f10822d, str);
        String strM9143d = c4625ax.m9143d();
        if (!TextUtils.isEmpty(strM9143d)) {
            map.put(C4515c.f10827i, strM9143d);
        } else {
            map.put(C4515c.f10827i, "");
        }
        map.put(C4515c.f10828j, TextUtils.equals(str, "1") ? "900" : TextUtils.equals(str, "2") ? "203" : (TextUtils.equals(str, "102") || TextUtils.equals(str, "103")) ? "203" : "900");
        map.put(C4515c.f10829k, Long.valueOf(System.currentTimeMillis() / 1000));
        return map;
    }

    /* JADX INFO: renamed from: a */
    private static String m7669a(String str, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                str = str.replace(entry.getKey(), entry.getValue().toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private static String m7668a(String str) {
        if (!ATAdConst.CURRENCY.RMB.toString().equalsIgnoreCase(str)) {
            return C4559i.k.f11437a;
        }
        return C4559i.k.f11438b;
    }

    /* JADX INFO: renamed from: a */
    public static String m7663a(int i, String str) {
        String strM14472b;
        String strEncode;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (i != 8) {
            strM14472b = "";
        } else {
            strM14472b = C5196j.m14472b("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZ3d0RRWUpLb1pJaHZjTkFRRUJCUUFEU3dBd1NBSkJBTGpNVCt3QTZEdVViaGZvYTZ5MDQ4czVNWFcrOEY2bgpxNkxzb2FaMWNDdVJ0MDhLU0ZoZ3kwYmp3dWpLVkxLeW1nUVJRUWFGUkhFamF2aTNXd28vUG9jQ0F3RUFBUT09Ci0tLS0tRU5EIFBVQkxJQyBLRVktLS0tLQ==");
        }
        if (TextUtils.isEmpty(strM14472b)) {
            return str;
        }
        try {
            strEncode = URLEncoder.encode(C5072a.m13342a(strM14472b, str, false).m13349a());
        } catch (Throwable unused) {
            strEncode = null;
        }
        return !TextUtils.isEmpty(strEncode) ? strEncode : str;
    }

    /* JADX INFO: renamed from: b */
    private static String m7680b(int i) {
        if (i != 8) {
            return "";
        }
        return C5196j.m14472b("LS0tLS1CRUdJTiBQVUJMSUMgS0VZLS0tLS0KTUZ3d0RRWUpLb1pJaHZjTkFRRUJCUUFEU3dBd1NBSkJBTGpNVCt3QTZEdVViaGZvYTZ5MDQ4czVNWFcrOEY2bgpxNkxzb2FaMWNDdVJ0MDhLU0ZoZ3kwYmp3dWpLVkxLeW1nUVJRUWFGUkhFamF2aTNXd28vUG9jQ0F3RUFBUT09Ci0tLS0tRU5EIFBVQkxJQyBLRVktLS0tLQ==");
    }

    /* JADX INFO: renamed from: a */
    private static String m7664a(int i, String str, String str2) {
        if (i != 8) {
            return "";
        }
        return C5175af.m14327b("kwwsv=22zlq1jgw1tt1frp2zlqbqrwlfh1ifj") + "?viewid=&position_id=" + str + "&loss=${AUCTION_LOSS}&win_price=${AUCTION_PRICE}&server_bidding_type=1&win_seat=${AUCTION_SEAT_ID}&mrqid=" + str2 + "&meSrc=299";
    }
}
