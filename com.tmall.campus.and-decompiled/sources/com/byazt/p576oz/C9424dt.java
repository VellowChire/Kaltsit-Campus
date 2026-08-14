package com.byazt.p576oz;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9710dt;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9715t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10916dt;
import com.byazt.vog.C10349dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oz.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 848, 71})
public class C9424dt {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, C9709a> f42070vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static void m44994vf(int i, String str, int i2, double d) {
        C9709a c9709aM41518vf;
        C9710dt c9710dtM41483i;
        if (C8155a.m36855a().m41539xp() && (c9709aM41518vf = C8155a.m36855a().m41518vf(str, i2, 101)) != null) {
            if (c9709aM41518vf.m46597g() == 1 && i == 1) {
                C9425i.m45003dt().m45010vf(i2, d);
                return;
            }
            if (c9709aM41518vf.m46597g() != 2 || (c9710dtM41483i = C8155a.m36855a().m41483i(str)) == null) {
                return;
            }
            if (i == 2 && c9710dtM41483i.m46671t() == 2) {
                C9423a.m44984dt().m44989vf(str, 2, d);
            } else {
                if (i != 1 || c9710dtM41483i.m46671t() == 2) {
                    return;
                }
                C9423a.m44984dt().m44989vf(str, c9710dtM41483i.m46671t(), d);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44997vf(C9709a c9709a, double d, String str, int i) {
        if (!C8155a.m36855a().m41539xp() || c9709a == null) {
            return;
        }
        if (c9709a.m46597g() == 2) {
            m44994vf(2, str, i, d);
        } else if (c9709a.m46597g() == 3 || c9709a.m46597g() == 4) {
            C9423a.m44984dt().m45037vf(c9709a.m46629po(), "_last_load_cpm_", c9709a.m46659xj(), d);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44998vf(String str, String str2, int i, JSONObject jSONObject) {
        C9709a c9709aM50554vf;
        if (C8155a.m36855a().m41539xp() && (c9709aM50554vf = C10349dt.m50545vf().m50554vf(str, i, 101)) != null) {
            if ("mediation_request".equals(str2)) {
                if (c9709aM50554vf.m46597g() == 1) {
                    C9425i.m45003dt().m45038vf(String.valueOf(i), jSONObject, c9709aM50554vf.m46660y());
                    return;
                } else {
                    if (c9709aM50554vf.m46597g() == 2) {
                        C9423a.m44984dt().m45038vf(String.valueOf(i), jSONObject, c9709aM50554vf.m46660y());
                        return;
                    }
                    return;
                }
            }
            if (c9709aM50554vf.m46597g() != 2 || "sdk_init".equals(str2) || "sdk_init_end".equals(str2) || "get_config_start".equals(str2) || "get_config_final".equals(str2)) {
                return;
            }
            C9423a.m44984dt().m44986t(String.valueOf(i), jSONObject, c9709aM50554vf.m46660y());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9709a m44993vf(C9709a c9709a, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c9709a != null && C8155a.m36855a().m41539xp()) {
            if (i == 101) {
                return f42070vf.get(c9709a.m46629po());
            }
            if (i == 100 && (c9709a.m46597g() == 2 || c9709a.m46597g() == 3 || c9709a.m46597g() == 4)) {
                List<C9711fo> listM45016vf = C9426t.m45016vf(c9709a, c9709a.m46629po());
                Object obj = c9709a.m46660y().get("rule_in_use");
                int iIntValue = obj != null ? ((Integer) obj).intValue() : -1;
                c9709a.m46660y().put(HiAnalyticsConstant.BI_KEY_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                if (listM45016vf == null || iIntValue == 0) {
                    return c9709a;
                }
                C9709a c9709aClone = c9709a.clone();
                if (c9709aClone.m46601h()) {
                    c9709aClone.m46575a(listM45016vf);
                } else {
                    c9709aClone.m46651vf(listM45016vf);
                }
                Object obj2 = c9709aClone.m46660y().get("max_ecpm");
                Object obj3 = c9709aClone.m46660y().get("min_ecpm");
                if (obj2 != null) {
                    c9709aClone.m46587dt(((Double) obj2).doubleValue());
                }
                if (obj3 != null) {
                    c9709aClone.m46603i(((Double) obj3).doubleValue());
                }
                f42070vf.put(c9709a.m46629po(), c9709aClone);
                c9709aClone.m46660y().put(HiAnalyticsConstant.BI_KEY_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return c9709aClone;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static int m44992vf(String str, int i, Map<String, Object> map) {
        C9710dt c9710dtM41483i;
        int iM46673vf;
        if (!TextUtils.isEmpty(str) && i == 1 && (c9710dtM41483i = C8155a.m36855a().m41483i(str)) != null) {
            int iM46671t = c9710dtM41483i.m46671t();
            String strM46669dt = c9710dtM41483i.m46669dt();
            if (iM46671t > 0 && !TextUtils.isEmpty(strM46669dt)) {
                double dM45032vf = C9423a.m44984dt().m45032vf(3, str, iM46671t);
                List<C9715t> listM41534w = C8155a.m36855a().m41534w(String.valueOf(i));
                if (listM41534w == null || listM41534w.size() <= 0) {
                    iM46673vf = 0;
                    if (iM46673vf < 10000 && iM46673vf <= 180000) {
                        return iM46673vf;
                    }
                } else {
                    for (C9715t c9715t : listM41534w) {
                        if (dM45032vf > c9715t.m46775w() && dM45032vf <= c9715t.m46772i()) {
                            iM46673vf = c9710dtM41483i.m46673vf(String.valueOf(c9715t.m46773t()));
                            map.put("refresh_time", Integer.valueOf(iM46673vf));
                            break;
                        }
                    }
                    iM46673vf = 0;
                    if (iM46673vf < 10000) {
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static void m44995vf(int i, String str, JSONObject jSONObject) {
        C9710dt c9710dtM41483i;
        if (C8155a.m36855a().m41539xp() && i == 2 && (c9710dtM41483i = C8155a.m36855a().m41483i(str)) != null) {
            try {
                jSONObject.putOpt("dynamic_rule_id", c9710dtM41483i.m46669dt());
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44999vf(List<AbstractC10288t> list, C9709a c9709a) {
        Object obj;
        if (!C8155a.m36855a().m41539xp() || list == null || c9709a == null) {
            return;
        }
        for (AbstractC10288t abstractC10288t : list) {
            if (abstractC10288t != null) {
                if (c9709a.m46597g() == 1) {
                    abstractC10288t.getMediaExtraInfo().put(MediationConstant.KEY_GM_USB, C9425i.m45006t(c9709a.m46577ab()));
                } else if (c9709a.m46597g() == 2 && (obj = c9709a.m46660y().get("user_label_value")) != null) {
                    abstractC10288t.getMediaExtraInfo().put(MediationConstant.KEY_GM_USB, ((C9715t) obj).m46774vf());
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45000vf(boolean z, C10916dt c10916dt, JSONObject jSONObject, Map<String, Object> map) {
        if (c10916dt == null || !C8155a.m36855a().m41539xp()) {
            return;
        }
        C9425i.m45003dt().m45014vf(z, c10916dt, jSONObject, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m44996vf(int i, List<C9711fo> list, Map<String, Object> map) {
        if (list == null || list.size() == 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (C9711fo c9711fo : list) {
            if (c9711fo != null && c9711fo.m46720tn() == 0) {
                jSONArray.put(c9711fo.m46698jq());
            }
        }
        if (map != null) {
            map.put("rit_ids", jSONArray);
        }
    }
}
