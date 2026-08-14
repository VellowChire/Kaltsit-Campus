package com.anythink.core.common.p182q;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.AdError;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4577b;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p144k.InterfaceC4818e;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.q.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5076e implements InterfaceC4818e {

    /* JADX INFO: renamed from: a */
    private static String f16765a = "anythink_s2s_reward";

    /* JADX INFO: renamed from: b */
    private int f16766b = -1;

    /* JADX INFO: renamed from: c */
    private String f16767c = "";

    /* JADX INFO: renamed from: d */
    private String f16768d = "";

    /* JADX INFO: renamed from: a */
    public final int m13365a() {
        return this.f16766b;
    }

    /* JADX INFO: renamed from: b */
    public final String m13366b() {
        return this.f16768d;
    }

    @Override // com.anythink.core.common.p144k.InterfaceC4818e
    /* JADX INFO: renamed from: a */
    public final void mo11422a(final long j, final ATBaseAdAdapter aTBaseAdAdapter, final C4672n c4672n) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.q.e.1
            @Override // java.lang.Runnable
            public final void run() {
                C4672n c4672n2;
                String str;
                String str2;
                try {
                    if (aTBaseAdAdapter == null || (c4672n2 = c4672n) == null) {
                        return;
                    }
                    final String strM9532aO = c4672n2.m9532aO();
                    String strM10272g = c4672n.m10272g();
                    if (TextUtils.isEmpty(strM10272g) || TextUtils.equals(strM9532aO, strM10272g)) {
                        str = strM9532aO;
                        str2 = "";
                    } else {
                        str2 = strM9532aO;
                        str = strM10272g;
                    }
                    C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(str);
                    if (c5273lM15749a != null && c5273lM15749a.m15688bF() == 1) {
                        try {
                            Object objOpt = new JSONObject(C5072a.m13344a(c5273lM15749a.m15615Q())).opt("api_c");
                            if (objOpt == null) {
                                objOpt = new JSONObject();
                            }
                            String strM13362b = C5076e.m13362b(aTBaseAdAdapter, c5273lM15749a, c4672n, str, str2, j, objOpt);
                            C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                            if (TextUtils.isEmpty(strM13362b) || unitGroupInfo == null || TextUtils.isEmpty(unitGroupInfo.m9685ap())) {
                                return;
                            }
                            new C5074c(C4569s.m8182b().m8317g(), unitGroupInfo.m9685ap(), strM13362b, c4672n, c5273lM15749a, str, str2).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.core.common.q.e.1.1
                                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                                public final void onLoadCanceled(int i) {
                                }

                                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                                public final void onLoadStart(int i) {
                                }

                                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                                public final void onLoadFinish(int i, Object obj) {
                                    if (C4569s.m8182b().m8231H()) {
                                        Log.i(C5076e.f16765a, "S2S impression succeeded. PlacementId: " + strM9532aO + SymbolExpUtil.SYMBOL_COLON + obj);
                                    }
                                    if (obj != null) {
                                        try {
                                            JSONObject jSONObject = new JSONObject(obj.toString());
                                            C5076e.this.f16766b = jSONObject.optInt("code");
                                            if (C5076e.this.f16766b == 0) {
                                                C5076e.this.f16767c = jSONObject.optString("data");
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                }

                                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                                public final void onLoadError(int i, String str3, AdError adError) {
                                    C5076e.this.f16766b = -2;
                                    if (adError != null) {
                                        Log.e(C5076e.f16765a, "S2S impression error! PlacementId: " + strM9532aO + ", " + adError.printStackTrace());
                                        C5076e.this.f16768d = adError.toString();
                                        try {
                                            C5076e.this.f16766b = Integer.parseInt(adError.getPlatformCode());
                                        } catch (Exception unused) {
                                        }
                                    }
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m13362b(ATBaseAdAdapter aTBaseAdAdapter, C5273l c5273l, C4672n c4672n, String str, String str2, long j, Object obj) {
        if (c4672n != null) {
            try {
                JSONObject jSONObjectMo9518O = c4672n.mo9518O(4);
                if (jSONObjectMo9518O != null) {
                    jSONObjectMo9518O.put(C4902f.f15221br, j);
                    String userId = aTBaseAdAdapter.getUserId();
                    if (TextUtils.isEmpty(userId) && !TextUtils.isEmpty(str2)) {
                        userId = ATInitMediation.getStringFromMap(C5125t.m13864a().m13880b(str), "user_id");
                    }
                    jSONObjectMo9518O.put("api_c", obj);
                    jSONObjectMo9518O.put("user_id", userId);
                    jSONObjectMo9518O.put("curr_ts", j);
                    jSONObjectMo9518O.put("ps_ct", c5273l.m15669ap());
                    jSONObjectMo9518O.put(C5273l.a.f18709ay, c5273l.m15707bo());
                    jSONObjectMo9518O.put(C4813k.f14750x, C5178ai.m14352c(aTBaseAdAdapter.getUnitGroupInfo()));
                    return C5196j.m14474d(jSONObjectMo9518O.toString());
                }
                return "";
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
        return "";
    }

    @Override // com.anythink.core.common.p144k.InterfaceC4818e
    /* JADX INFO: renamed from: a */
    public final void mo11421a(final long j, final long j2, final ATBaseAdAdapter aTBaseAdAdapter, final C4672n c4672n) {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.q.e.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    final String strM9532aO = c4672n.m9532aO();
                    String strM10272g = c4672n.m10272g();
                    String str = "";
                    if (TextUtils.isEmpty(strM10272g) || TextUtils.equals(strM9532aO, strM10272g)) {
                        strM10272g = strM9532aO;
                    } else {
                        str = strM9532aO;
                    }
                    C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(strM10272g);
                    if (c5273lM15749a.m15738v() != 1) {
                        return;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j3 = j2;
                    long j4 = (j3 == 0 || jElapsedRealtime < j3) ? jElapsedRealtime : j3;
                    JSONObject jSONObject = new JSONObject(C5072a.m13344a(c5273lM15749a.m15615Q()));
                    int iOptInt = jSONObject.optInt("a");
                    String strOptString = jSONObject.optString("b");
                    Object objOpt = jSONObject.opt("api_c");
                    if (objOpt == null) {
                        objOpt = new JSONObject();
                    }
                    C5073b c5073bM13341a = C5072a.m13341a(strOptString, C5076e.this.m13360a(strM10272g, str, j, j4, c4672n, aTBaseAdAdapter, objOpt));
                    if (TextUtils.isEmpty(c5073bM13341a.m13349a())) {
                        C5160f.m14156a("1004658", strM10272g, str, c4672n, c5273lM15749a, "", c5073bM13341a.m13351b());
                    } else {
                        new C5075d(C4569s.m8182b().m8317g(), iOptInt, c5073bM13341a.m13349a(), c4672n, c5273lM15749a, strM10272g, str).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.core.common.q.e.2.1
                            @Override // com.anythink.core.common.p157m.InterfaceC4915s
                            public final void onLoadCanceled(int i) {
                            }

                            @Override // com.anythink.core.common.p157m.InterfaceC4915s
                            public final void onLoadStart(int i) {
                            }

                            @Override // com.anythink.core.common.p157m.InterfaceC4915s
                            public final void onLoadFinish(int i, Object obj) {
                                if (C4569s.m8182b().m8231H()) {
                                    Log.i(C5076e.f16765a, "S2S reward succeeded. PlacementId: " + strM9532aO);
                                }
                            }

                            @Override // com.anythink.core.common.p157m.InterfaceC4915s
                            public final void onLoadError(int i, String str2, AdError adError) {
                                Log.e(C5076e.f16765a, "S2S reward error! PlacementId: " + strM9532aO + ", " + adError.printStackTrace());
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
            }
        }, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m13360a(String str, String str2, long j, long j2, C4672n c4672n, ATBaseAdAdapter aTBaseAdAdapter, Object obj) {
        String string;
        String stringFromMap;
        Map<String, Object> mapM13880b;
        Map<String, Object> internalNetworkInfoMap;
        try {
            internalNetworkInfoMap = aTBaseAdAdapter.getInternalNetworkInfoMap();
        } catch (Throwable unused) {
        }
        if (internalNetworkInfoMap == null) {
            string = "";
        } else {
            string = new JSONObject((Map<?, ?>) internalNetworkInfoMap).toString();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C4902f.f15217bn, str);
            jSONObject.put("req_id", c4672n.m9533aP());
            jSONObject.put("show_id", c4672n.m10357z());
            jSONObject.put("unit_id", c4672n.m10150M());
            jSONObject.put("nw_firm_id", c4672n.m10173Y());
            jSONObject.put("scenario_id", c4672n.f13306H);
            jSONObject.put("rv_start_ts", j);
            jSONObject.put("r_callback_ts", j2);
            jSONObject.put("rv_play_dur", j2 - j);
            jSONObject.put("tp_bid_id", c4672n.m10312o());
            jSONObject.put(C4577b.a.f12017f, string);
            String userId = aTBaseAdAdapter.getUserId();
            if (!TextUtils.isEmpty(userId) || TextUtils.isEmpty(str2)) {
                stringFromMap = userId;
                mapM13880b = null;
            } else {
                mapM13880b = C5125t.m13864a().m13880b(str);
                stringFromMap = ATInitMediation.getStringFromMap(mapM13880b, "user_id");
            }
            String userCustomData = aTBaseAdAdapter.getUserCustomData();
            if (TextUtils.isEmpty(userCustomData) && !TextUtils.isEmpty(str2)) {
                if (mapM13880b == null) {
                    mapM13880b = C5125t.m13864a().m13880b(str);
                }
                userCustomData = ATInitMediation.getStringFromMap(mapM13880b, ATAdConst.KEY.USER_CUSTOM_DATA);
            }
            jSONObject.put("user_id", stringFromMap);
            jSONObject.put("extra_data", userCustomData);
            jSONObject.put("curr_ts", System.currentTimeMillis());
            jSONObject.put("api_c", obj);
            JSONObject jSONObjectM8138a = C4561k.m8135a(c4672n, aTBaseAdAdapter).m8138a();
            jSONObjectM8138a.put("o_p_usd", c4672n.m10148L());
            jSONObjectM8138a.put("cur_rate", c4672n.m10337u());
            jSONObject.put(C5273l.a.f18765i, jSONObjectM8138a.toString());
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(C5273l.a.f18698an, str2);
            }
            jSONObject.put("i_t", this.f16767c);
            jSONObject.put("i_t_c", this.f16766b);
            return jSONObject.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13361a(String str, String str2, ATBaseAdAdapter aTBaseAdAdapter, JSONObject jSONObject) {
        String stringFromMap;
        Map<String, Object> mapM13880b;
        String userId = aTBaseAdAdapter.getUserId();
        if (!TextUtils.isEmpty(userId) || TextUtils.isEmpty(str2)) {
            stringFromMap = userId;
            mapM13880b = null;
        } else {
            mapM13880b = C5125t.m13864a().m13880b(str);
            stringFromMap = ATInitMediation.getStringFromMap(mapM13880b, "user_id");
        }
        String userCustomData = aTBaseAdAdapter.getUserCustomData();
        if (TextUtils.isEmpty(userCustomData) && !TextUtils.isEmpty(str2)) {
            if (mapM13880b == null) {
                mapM13880b = C5125t.m13864a().m13880b(str);
            }
            userCustomData = ATInitMediation.getStringFromMap(mapM13880b, ATAdConst.KEY.USER_CUSTOM_DATA);
        }
        jSONObject.put("user_id", stringFromMap);
        jSONObject.put("extra_data", userCustomData);
    }
}
