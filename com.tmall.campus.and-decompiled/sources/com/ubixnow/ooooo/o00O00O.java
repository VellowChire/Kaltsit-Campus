package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4594s;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BiddingFeedBackUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00O00O {
    public static String OooO00o = "a1";

    public static void OooO00o(o0O0ooO o0o0ooo, long j, o000O0 o000o0) {
        if ("a1".equals(OooO00o)) {
            OooO00o = oO00o00O.OooO0OO(OooO00o);
        }
        if (o0o0ooo == null || o0o0ooo.mBaseAdConfig.OooO00o.OooOO0O != 1) {
            return;
        }
        o00O00 o00o00 = new o00O00();
        o00o00.OooO00o = true;
        o00o00.OooO0O0 = j;
        oO00o00O.OooO00o(OooO00o, oO00o00O.OooO0OO("a6") + o0o0ooo.mBaseAdConfig.OooO0o + oO00o00O.OooO0OO("a5") + o0o0ooo.mBaseAdConfig.OooO00o.OooO0OO + "【ads_slot_id】:" + o0o0ooo.mBaseAdConfig.OooO00o.OooO0o0 + ";【ad_slotId】:" + o0o0ooo.mBaseAdConfig.OooO0O0);
        o0o0ooo.biddingLoss(o00o00, o000o0.OooO00o);
    }

    public static void OooO00o(o000O0 o000o0, oo00o oo00oVar, ConcurrentHashMap<String, oo00o> concurrentHashMap, o00O00 o00o00) {
        if (oo00oVar == null || oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooOOo0 != 2) {
            if ("a1".equals(OooO00o)) {
                OooO00o = oO00o00O.OooO0OO(OooO00o);
            }
            o0O0ooO o0o0ooo = oo00oVar.OooO0O0;
            o0000O o0000o = o0o0ooo.mBaseAdConfig;
            o00o00.OooO0O0 = o0000o.OooO;
            oOO00O ooo00o = o00o00.OooO0Oo;
            ooo00o.OooO0O0 = o0000o.OooO00o.OooO0OO;
            ooo00o.OooO00o = oo00oVar.OooO00o;
            ooo00o.OooO0OO = o0o0ooo.getUbixInfo().feedbackMaterialBean;
            OooO00o(o00o00.OooO0Oo.OooO0OO, oo00oVar.OooO0O0.getUbixInfo().devMaterialInfo, oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO);
            if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                OooO00o(o000o0, concurrentHashMap, o00o00);
            }
            if (OooO00o(oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooOOO0, true)) {
                o0OOOO00 o0oooo00 = oo00oVar.OooO0O0.mBaseAdConfig.OooO00o;
                if (o0oooo00.OooO0OO == 6 || o0oooo00.OooOO0O == 1) {
                    oO00o00O.OooO00o(OooO00o, oO00o00O.OooO0OO("a3") + oo00oVar.OooO0O0.mBaseAdConfig.OooO0o + oO00o00O.OooO0OO("a4") + oo00oVar.OooO0O0.mBaseAdConfig.OooO0OO + oO00o00O.OooO0OO("a5") + oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + "【ads_slot_id】:" + oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0o0 + ";【ad_slotId】:" + oo00oVar.OooO0O0.mBaseAdConfig.OooO0O0);
                    oo00oVar.OooO0O0.biddingWin(o00o00);
                }
            }
        }
    }

    private static void OooO00o(o00O00o0 o00o00o0, JSONObject jSONObject, int i) {
        if (o00o00o0 == null || jSONObject == null || i != 5) {
            return;
        }
        String strOptString = jSONObject.optString(C4594s.a.f12185b);
        if (!TextUtils.isEmpty(strOptString)) {
            o00o00o0.OooO0OO.add(strOptString);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image_urls");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            o00o00o0.OooO0OO.add(jSONArrayOptJSONArray.optString(i2));
        }
    }

    private static boolean OooO00o(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("advCo");
            String strOptString = jSONObject.optString("bidding_win_feedback_switch");
            if (z) {
                if ("1".equals(strOptString)) {
                    return true;
                }
            } else if ("1".equals(jSONObject.optString("bidding_loss_feedback_switch"))) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static void OooO00o(o000O0 o000o0, ConcurrentHashMap<String, oo00o> concurrentHashMap, o00O00 o00o00) {
        try {
            if ("a1".equals(OooO00o)) {
                OooO00o = oO00o00O.OooO0OO(OooO00o);
            }
            Iterator<Map.Entry<String, oo00o>> it = concurrentHashMap.entrySet().iterator();
            String str = "";
            long j = 0;
            while (it.hasNext()) {
                Map.Entry<String, oo00o> next = it.next();
                if (j < next.getValue().OooO00o || j == next.getValue().OooO00o) {
                    long j2 = next.getValue().OooO00o;
                    String key = next.getKey();
                    long j3 = j2;
                    str = key;
                    j = j3;
                }
                if (OooO00o(next.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooOOO0, false) && (next.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0OO == 3 || next.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0OO == 6 || next.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooOO0O == 1)) {
                    oO00o00O.OooO00o(OooO00o, oO00o00O.OooO0OO("a2") + next.getValue().OooO0O0.mBaseAdConfig.OooO0o + "【waterfall失败价格：】:" + next.getValue().OooO0O0.mBaseAdConfig.OooO0OO + "【广告平台：】" + next.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + "【ads_slot_id】:" + next.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0o0 + ";【ad_slotId】:" + next.getValue().OooO0O0.mBaseAdConfig.OooO0O0);
                    next.getValue().OooO0O0.biddingLoss(o00o00, o000o0.OooO00o);
                    if (next.getValue().OooO0O0.feedBackEventListener != null) {
                        o000o0.OooOo00.add(next.getValue().OooO0O0.feedBackEventListener);
                    }
                }
            }
            oo00o oo00oVar = concurrentHashMap.get(str);
            if (oo00oVar != null) {
                oOO00O ooo00o = o00o00.OooO0o0;
                ooo00o.OooO00o = oo00oVar.OooO00o;
                ooo00o.OooO0O0 = oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO;
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
