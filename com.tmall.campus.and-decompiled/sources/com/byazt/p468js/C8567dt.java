package com.byazt.p468js;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4592q;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.cxp.C7464vf;
import com.byazt.mad.C8890a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7068dd;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7120wh;
import com.byazt.p346eh.C7632vf;
import com.byazt.p353ep.C7669a;
import com.byazt.p364fe.C7762a;
import com.byazt.p364fe.C7763dt;
import com.byazt.p370fm.C7826g;
import com.byazt.p399gv.C8075y;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8573vf;
import com.byazt.p481ki.C8628z;
import com.byazt.p505ln.C8815i;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p568on.C9321a;
import com.byazt.p568on.C9322t;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9393dt;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11137pw;
import com.byazt.p817zn.C11142td;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yvs.C11009t;
import com.byazt.zmq.C11104t;
import com.bytedance.android.metrics.LiveMetrics;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.js.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 71})
public class C8567dt {

    /* JADX INFO: renamed from: vf */
    public static int f37725vf;

    /* JADX INFO: renamed from: vf */
    public static void m39479vf(C7088k c7088k) {
    }

    /* JADX INFO: renamed from: vf */
    public static void m39510vf(String str, String str2, String str3, String str4, InterfaceC10342vf interfaceC10342vf) {
        new C8573vf.vf().m39622i(str3).m39621dt(str4).m39625vf(str).m39620a(str2).m39627vf(interfaceC10342vf);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39492vf(C7088k c7088k, String str, String str2, InterfaceC10342vf interfaceC10342vf) {
        if (c7088k == null) {
            return;
        }
        new C8573vf.vf().m39622i(c7088k.mo28171dt()).m39621dt(c7088k.mo28488w_()).m39625vf(str).m39620a(str2).m39623mj(c7088k.mo28151cp()).m39627vf(interfaceC10342vf);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39511vf(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, InterfaceC10342vf interfaceC10342vf) {
        new C8573vf.vf().m39621dt(str4).m39625vf(str).m39624t(str3).m39620a(str2).m39622i(str5).m39626vf(jSONObject).m39627vf(interfaceC10342vf);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39497vf(C7088k c7088k, String str, String str2, JSONObject jSONObject, InterfaceC10342vf interfaceC10342vf) {
        if (c7088k == null) {
            return;
        }
        new C8573vf.vf().m39622i(c7088k.mo28171dt()).m39621dt(c7088k.mo28488w_()).m39625vf(str).m39620a(str2).m39626vf(jSONObject).m39623mj(c7088k.mo28151cp()).m39627vf(interfaceC10342vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static void m39516w(C7088k c7088k, String str, JSONObject jSONObject) throws JSONException {
        C7762a c7762aM28208fy;
        if (C9414td.m44762y() && (c7762aM28208fy = c7088k.m28208fy()) != null) {
            String strMo28817ju = c7762aM28208fy.mo28817ju();
            if (TextUtils.isEmpty(strMo28817ju)) {
                return;
            }
            jSONObject.putOpt("media_extra", strMo28817ju);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39496vf(final C7088k c7088k, String str, String str2, final JSONObject jSONObject) {
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.1
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    C10582vf.m51640vf(jSONObject3, c7088k);
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39495vf(final C7088k c7088k, String str, String str2, final Map<String, Object> map) {
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.12
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                if (map != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    }
                    C10582vf.m51640vf(jSONObject2, c7088k);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39499vf(final C7088k c7088k, final String str, final Map<String, Object> map) {
        C8075y.m36205vf((Runnable) new AbstractRunnableC10183mj("repost_show_check") { // from class: com.byazt.js.dt.22
            @Override // java.lang.Runnable
            public void run() {
                if (c7088k == null) {
                    return;
                }
                final float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - C11136po.m54517lg(c7088k)).floatValue();
                C8567dt.m39492vf(c7088k, str, "show_check", new InterfaceC10342vf() { // from class: com.byazt.js.dt.22.1
                    @Override // com.byazt.p721vl.InterfaceC10342vf
                    public void onSend(JSONObject jSONObject) throws JSONException {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("device", C7464vf.m31829vf(C9390c.getContext(), C7826g.m34521vf(str)).toString());
                        jSONObject2.put("is_cache", c7088k.m28542zq() ? 1 : 0);
                        C7088k c7088k2 = c7088k;
                        jSONObject2.put("cache_type", c7088k2.m28532z(c7088k2.m28542zq()));
                        C11104t.m54146vf(c7088k, jSONObject2, false);
                        Map map2 = map;
                        if (map2 != null) {
                            for (Map.Entry entry : map2.entrySet()) {
                                jSONObject2.put((String) entry.getKey(), entry.getValue());
                            }
                        }
                        jSONObject2.put("start2req_time", SystemClock.elapsedRealtime() - C9400jq.f41842i);
                        jSONObject2.put("start_type", !C9400jq.f41840a.get() ? 1 : 0);
                        jSONObject2.put("show_count", C8567dt.f37725vf);
                        jSONObject2.put("can_use_sensor", C9420y.m44864qa().m44901i());
                        jSONObject2.put("is_shake_ads", C9420y.m44864qa().m44906jq());
                        jSONObject2.put("direction", C8391vf.m38418vf().m38428w());
                        AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                        C8567dt.m39516w(c7088k, str, jSONObject2);
                        C10582vf.m51640vf(jSONObject2, c7088k);
                        jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                        float f = fFloatValue;
                        if (f <= 0.0f) {
                            f = 0.0f;
                        }
                        jSONObject.putOpt(C4592q.a.f12179i, Float.valueOf(f));
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39500vf(final C7088k c7088k, final String str, final Map<String, Object> map, final Double d) {
        C8075y.m36204vf(new AbstractRunnableC10183mj("report_show") { // from class: com.byazt.js.dt.33
            @Override // java.lang.Runnable
            public void run() {
                C8567dt.m39457a(c7088k, str, (Map<String, Object>) map, d);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39457a(final C7088k c7088k, final String str, final Map<String, Object> map, final Double d) {
        if (c7088k == null) {
            return;
        }
        final float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - C11136po.m54517lg(c7088k)).floatValue();
        final String strM54324vf = C11117e.m54324vf(str, ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getUnlockTime(), C11136po.m54514l(c7088k), C7669a.m33293vf());
        c7088k.m28192fa().m27614t();
        f37725vf++;
        m39492vf(c7088k, str, "show", new InterfaceC10342vf() { // from class: com.byazt.js.dt.38
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("device", C7464vf.m31829vf(C9390c.getContext(), C7826g.m34521vf(str)).toString());
                jSONObject2.put("is_cache", c7088k.m28542zq() ? 1 : 0);
                C7088k c7088k2 = c7088k;
                jSONObject2.put("cache_type", c7088k2.m28532z(c7088k2.m28542zq()));
                C11104t.m54146vf(c7088k, jSONObject2, true);
                Map map2 = map;
                if (map2 != null) {
                    if (!map2.containsKey("show_send_type")) {
                        map.put("show_send_type", 0);
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    }
                }
                jSONObject2.put("start2req_time", SystemClock.elapsedRealtime() - C9400jq.f41842i);
                jSONObject2.put("start_type", !C9400jq.f41840a.get() ? 1 : 0);
                jSONObject2.put("show_count", C8567dt.f37725vf);
                String strM44901i = C9420y.m44864qa().m44901i();
                if (!TextUtils.isEmpty(strM44901i)) {
                    jSONObject2.put("can_use_sensor", strM44901i);
                }
                if (C9390c.m44357a().m52328mp()) {
                    jSONObject2.put("mcod", BiddingConst.ADN_ID.OTHER);
                } else if (!C9420y.m44864qa().m44895fo()) {
                    jSONObject2.put("mcod", "0");
                }
                if (!C9420y.m44864qa().m44919mj()) {
                    jSONObject2.put("od", "0");
                }
                jSONObject2.put("is_shake_ads", C9420y.m44864qa().m44906jq());
                jSONObject2.put("direction", C8391vf.m38418vf().m38428w());
                C8567dt.m39516w(c7088k, str, jSONObject2);
                String str2 = strM54324vf;
                if (str2 != null) {
                    C11112ab.m54265vf(jSONObject2, str2);
                }
                jSONObject2.put("live_sdk_status", C9285a.m43852vf().m43861t());
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject2.put("shakeLiSize", C8815i.m41010vf(C9390c.getContext()).m41012vf());
                if (c7088k.m28540zi()) {
                    jSONObject2.put("reward_show_type", c7088k.m28248in());
                    jSONObject2.put("browse_time", c7088k.m28494wq());
                }
                C8567dt.m39513vf(jSONObject2);
                c7088k.m28192fa().m27618vf(jSONObject2, true);
                JSONObject jSONObjectM28283lf = c7088k.m28283lf();
                if (jSONObjectM28283lf != null) {
                    C11136po.m54565vf(c7088k, jSONObjectM28283lf);
                    jSONObject2.putOpt("applist_info", jSONObjectM28283lf);
                }
                C8628z.m39984vf(c7088k);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                float f = fFloatValue;
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                jSONObject.putOpt(C4592q.a.f12179i, Float.valueOf(f));
                C11009t.m53743t().m53758vf(c7088k, fFloatValue);
                String strM28246ig = c7088k.m28246ig();
                if (!TextUtils.isEmpty(strM28246ig)) {
                    try {
                        double d2 = Double.parseDouble(strM28246ig);
                        if (d2 <= 0.0d) {
                            jSONObject.put("ttdsp_price", 0);
                            return;
                        }
                        jSONObject.put("ttdsp_price", d2);
                    } catch (Throwable th) {
                        jSONObject.put("ttdsp_price", 0);
                        C8826qa.m41139vf(th);
                    }
                }
                m39518vf(c7088k, d, jSONObject);
            }

            /* JADX INFO: renamed from: vf */
            public void m39518vf(C7088k c7088k2, Double d2, JSONObject jSONObject) {
                Object obj;
                Object obj2;
                try {
                    Map<String, Object> mapM28372rm = c7088k2.m28372rm();
                    if (mapM28372rm == null || (obj = mapM28372rm.get("sdk_bidding_type")) == null || Integer.parseInt(obj.toString()) != 2) {
                        return;
                    }
                    if (d2 != null) {
                        jSONObject.put("ttdsp_price", d2);
                    } else if (c7088k2.m28241ib() && (obj2 = mapM28372rm.get(C5255e.a.f18114h)) != null) {
                        jSONObject.put("ttdsp_price", Double.parseDouble(obj2.toString()));
                    }
                } catch (Throwable unused) {
                }
            }
        });
        String strM54407vf = C11128lg.m54407vf();
        List<String> listM28312mu = c7088k.m28312mu();
        if (!TextUtils.isEmpty(strM54407vf)) {
            HashMap map2 = new HashMap();
            map2.put(oO00OOOo.OooO0OO, c7088k.mo28335p());
            map2.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
            map2.put("req_id", c7088k.mo28151cp());
            map2.put("customer_id", C11136po.m54502h(c7088k));
            C10940a.m53418vf(strM54407vf, listM28312mu, true, map2, m39473vf(c7088k, str, "show"));
        } else if (listM28312mu != null && listM28312mu.size() != 0) {
            m39503vf(c7088k, listM28312mu, str, "no did", "show");
        }
        if (f37725vf % 5 == 0 && C7632vf.m33062vf() != null) {
            C7632vf.m33062vf().m33065a("AdShow" + System.currentTimeMillis());
        }
        if (C9285a.m43852vf().m43876w(c7088k)) {
            C10944h.m53429vf(c7088k);
            C10554vf.m51548vf(LiveMetrics.EVENT_LIVESDK_LIVE_SHOW, c7088k, 0L);
        }
        C11136po.m54538t();
        C8890a.m41315vf(c7088k.m28184el());
        C9285a.m43852vf().m43855dt();
        C9420y.m44864qa().m44932t().m54662dt();
        C11117e.m54327vf(f37725vf, 1);
        C9393dt.m44375vf().m44383t(c7088k.m28300mi());
        C11009t.m53743t().m53762w();
    }

    /* JADX INFO: renamed from: vf */
    private static void m39503vf(C7088k c7088k, List<String> list, String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("track_type", str3);
            jSONObject.put(MUSAppMonitor.ERROR_MSG, str2);
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(list.get(i));
                if (i == size - 1) {
                    sb.append("]");
                } else {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            jSONObject.put("url", sb.toString());
            jSONObject.put("urls_size", size);
        } catch (Exception unused) {
        }
        m39512vf(str, c7088k.mo28171dt(), c7088k.mo28488w_(), jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39486vf(final C7088k c7088k, final String str, final long j) {
        m39492vf(c7088k, str, "download_creative_duration", new InterfaceC10342vf() { // from class: com.byazt.js.dt.39
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("device", C7464vf.m31829vf(C9390c.getContext(), C7826g.m34521vf(str)).toString());
                jSONObject2.put("download_creative_duration", j);
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39507vf(final String str, C7088k c7088k, String str2, final int i, final Map<String, Long> map) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str2, "ad_show_time", new InterfaceC10342vf() { // from class: com.byazt.js.dt.40
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("source", Integer.valueOf(i));
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                jSONObject.put("duration", str);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39514vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("tag");
        String strOptString2 = jSONObject.optString(MediationConstant.EXTRA_ADID);
        String strOptString3 = jSONObject.optString("log_extra");
        if (TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString)) {
            return;
        }
        m39512vf(strOptString, strOptString2, strOptString3, jSONObject2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39512vf(String str, String str2, String str3, final JSONObject jSONObject) {
        m39510vf(str, "show_url", str2, str3, new InterfaceC10342vf() { // from class: com.byazt.js.dt.41
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3.toString());
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39481vf(final C7088k c7088k, final String str) {
        String strM54473a;
        if (c7088k == null || str == null || (strM54473a = C11136po.m54473a(c7088k)) == null) {
            return;
        }
        m39492vf(c7088k, strM54473a, "page_on_create", new InterfaceC10342vf() { // from class: com.byazt.js.dt.42
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(MUSAppMonitor.PAGE_NAME, str);
                C11112ab.m54265vf(jSONObject2, "");
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39506vf(String str, final C7088k c7088k, final C7077g c7077g, final String str2, final boolean z, final Map<String, Object> map, final int i, boolean z2, final boolean z3) {
        if (c7088k == null || z2) {
            return;
        }
        final float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - C11136po.m54517lg(c7088k)).floatValue();
        m39492vf(c7088k, str2, str, new InterfaceC10342vf() { // from class: com.byazt.js.dt.2
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                C7077g c7077g2 = c7077g;
                if (c7077g2 != null) {
                    JSONObject jSONObjectM27901vf = c7077g2.m27901vf(c7088k);
                    jSONObjectM27901vf.put("device", C7464vf.m31829vf(C9390c.getContext(), C7826g.m34521vf(str2)).toString());
                    jSONObjectM27901vf.put("is_valid", z);
                    int i2 = i;
                    if (i2 > 0 && i2 <= 2) {
                        jSONObjectM27901vf.put("user_behavior_type", i2);
                    }
                    C11112ab.m54265vf(jSONObjectM27901vf, "");
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObjectM27901vf.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    C8567dt.m39516w(c7088k, str2, jSONObjectM27901vf);
                    jSONObjectM27901vf.putOpt("obm_convert", C7063c.m27637t(c7088k));
                    jSONObjectM27901vf.put("can_use_sensor", C9420y.m44864qa().m44901i());
                    if (C9390c.m44357a().m52328mp()) {
                        jSONObjectM27901vf.put("mcod", BiddingConst.ADN_ID.OTHER);
                    } else if (!C9420y.m44864qa().m44895fo()) {
                        jSONObjectM27901vf.put("mcod", "0");
                    }
                    if (!C9420y.m44864qa().m44919mj()) {
                        jSONObjectM27901vf.put("od", "0");
                    }
                    jSONObjectM27901vf.put("is_shake_ads", C9420y.m44864qa().m44906jq());
                    jSONObjectM27901vf.put("live_sdk_config", C9285a.m43852vf().m43877y());
                    jSONObjectM27901vf.put("direction", C8391vf.m38418vf().m38428w());
                    jSONObjectM27901vf.put("is_cache", c7088k.m28542zq() ? 1 : 0);
                    C7088k c7088k2 = c7088k;
                    jSONObjectM27901vf.put("cache_type", c7088k2.m28532z(c7088k2.m28542zq()));
                    C11104t.m54146vf(c7088k, jSONObjectM27901vf, false);
                    jSONObjectM27901vf.put("source", z3 ? 1 : 0);
                    C10582vf.m51640vf(jSONObjectM27901vf, c7088k);
                    C11142td.m54630vf(jSONObjectM27901vf, c7088k);
                    C8567dt.m39513vf(jSONObjectM27901vf);
                    if (c7088k.m28540zi()) {
                        jSONObjectM27901vf.put("reward_show_type", c7088k.m28248in());
                        jSONObjectM27901vf.put("browse_time", c7088k.m28494wq());
                    }
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObjectM27901vf.toString());
                }
                float f = fFloatValue;
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                jSONObject.putOpt(C4592q.a.f12179i, Float.valueOf(f));
            }
        });
        String strM54407vf = C11128lg.m54407vf();
        List<String> listM28356qb = c7088k.m28356qb();
        if (!TextUtils.isEmpty(strM54407vf) && "click".equals(str)) {
            HashMap map2 = new HashMap();
            map2.put(oO00OOOo.OooO0OO, c7088k.mo28335p());
            map2.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
            map2.put("req_id", c7088k.mo28151cp());
            map2.put("customer_id", C11136po.m54502h(c7088k));
            C10940a.m53418vf(strM54407vf, listM28356qb, true, map2, m39473vf(c7088k, str2, "click"));
        } else if (listM28356qb != null && listM28356qb.size() != 0 && "click".equals(str)) {
            m39503vf(c7088k, listM28356qb, str2, "no did", "click");
        }
        if (str == "click") {
            if (C10554vf.m51549vf(c7088k)) {
                C10554vf.m51548vf(LiveMetrics.EVENT_LIVESDK_REC_LIVE_PLAY, c7088k, 0L);
            }
            C9285a.m43852vf().m43856dt(c7088k);
        }
        C11117e.m54327vf(1, 2);
        if (C8826qa.m41130t()) {
            C8826qa.m41136vf("AdEvent", str + TextNode.PADDING_TEXT + c7088k.mo28171dt());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m39473vf(C7088k c7088k, String str, String str2) {
        return m39474vf(c7088k.mo28488w_(), c7088k.mo28171dt(), c7088k.mo28151cp(), str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m39474vf(String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_extra", str);
            jSONObject.put(MediationConstant.EXTRA_ADID, str2);
            jSONObject.put("req_id", str3);
            jSONObject.put("tag", str4);
            jSONObject.put("track_type", str5);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m39455a(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39489vf(final C7088k c7088k, String str, String str2, final long j) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.3
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("duration", j);
                jSONObject2.put("rom_new_version", C11137pw.m54596h());
                jSONObject2.put("is_background", C9420y.m44864qa().m44954vf());
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39504vf(C9321a c9321a, C9907w c9907w) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c9907w);
        C9390c.m44358vf().mo44459vf(c9321a, arrayList);
        if (C8826qa.m41130t()) {
            C8826qa.m41136vf("AdEvent", "tt_dislike_icon " + c9321a.m44039dt());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39449a(C7088k c7088k, String str) {
        if (c7088k != null) {
            C9322t c9322t = new C9322t();
            c9322t.setId("0:00");
            c9322t.setName(str);
            C11009t.m53743t().m53761vf("skip", c7088k.mo28171dt(), c7088k.mo28151cp(), c7088k.mo28351q_(), (String) null);
            m39504vf(c7088k.m28319nn(), c9322t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39478vf(Context context, C7088k c7088k, String str, String str2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str2) || c7088k == null || jSONObject == null) {
            return;
        }
        Object objOpt = jSONObject.opt("value");
        if (objOpt == null) {
            objOpt = c7088k.mo28171dt();
        }
        String strOptString = jSONObject.optString("category");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = "app_union";
        }
        Object objOpt2 = jSONObject.opt("log_extra");
        if (objOpt2 == null) {
            objOpt2 = c7088k.mo28488w_();
        }
        try {
            jSONObject.putOpt("nt", Integer.valueOf(C8816jq.m41020t(context)));
            jSONObject.putOpt("scene_tag", "csj_sdk");
            jSONObject.putOpt("tag", "7.6.1.1");
            jSONObject.putOpt("subtag", str);
        } catch (Exception e) {
            C8826qa.m41126t(e.getMessage());
        }
        String string = "";
        String string2 = objOpt == null ? "" : objOpt.toString();
        if (objOpt2 != null) {
            string = objOpt2.toString();
        }
        new C8573vf.vf().m39622i(string2).m39624t(strOptString).m39621dt(string).m39625vf(str).m39626vf(jSONObject).m39620a(str2).m39627vf(new InterfaceC10342vf() { // from class: com.byazt.js.dt.4
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39476vf(final long j, final C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, "splash_ad", "skip", new InterfaceC10342vf() { // from class: com.byazt.js.dt.5
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("skip_duration", j);
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39502vf(final C7088k c7088k, String str, final JSONObject jSONObject) {
        m39492vf(c7088k, C11136po.m54473a(c7088k), str, new InterfaceC10342vf() { // from class: com.byazt.js.dt.6
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    C10582vf.m51640vf(jSONObject3, c7088k);
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39458a(C7088k c7088k, String str, final JSONObject jSONObject) {
        m39492vf(c7088k, C11136po.m54473a(c7088k), str, new InterfaceC10342vf() { // from class: com.byazt.js.dt.7
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3);
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m39470t(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: dt */
    public static void m39460dt(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: i */
    public static void m39463i(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39490vf(final C7088k c7088k, String str, String str2, final long j, final int i, final Map<String, Object> map) {
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.8
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                jSONObject.put("percent", i);
                if (map != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    }
                    C10582vf.m51640vf(jSONObject2, c7088k);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39480vf(final C7088k c7088k, final int i) {
        m39492vf(c7088k, C11136po.m54473a(c7088k), "reward_callback", new InterfaceC10342vf() { // from class: com.byazt.js.dt.9
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("reward_show_type", c7088k.m28248in());
                jSONObject2.put("browse_time", c7088k.m28494wq());
                jSONObject2.put("reward_action_type", i);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39448a(final C7088k c7088k, final int i) {
        if (c7088k.m28540zi()) {
            m39492vf(c7088k, C11136po.m54473a(c7088k), "reward_task_diff", new InterfaceC10342vf() { // from class: com.byazt.js.dt.10
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("reward_show_type", c7088k.m28248in());
                    jSONObject2.put("reward_action_type", i);
                    jSONObject2.put("task_action", c7088k.m28248in() == i ? 0 : 1);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39491vf(final C7088k c7088k, String str, String str2, final long j, final JSONObject jSONObject) {
        if (c7088k == null || jSONObject == null) {
            return;
        }
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.11
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put("duration", j);
                C10582vf.m51640vf(jSONObject, c7088k);
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39453a(C7088k c7088k, String str, String str2, final long j) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.13
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                jSONObject.put("timestamp", j);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39454a(final C7088k c7088k, String str, String str2, final long j, final JSONObject jSONObject) {
        if (c7088k == null || jSONObject == null) {
            return;
        }
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.14
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put("duration", j);
                C10582vf.m51640vf(jSONObject, c7088k);
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m39469t(final C7088k c7088k, String str, String str2, final long j, final JSONObject jSONObject) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.15
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put("duration", j);
                C10582vf.m51640vf(jSONObject, c7088k);
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static void m39515w(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39509vf(String str, String str2, String str3, String str4) {
        new C8573vf.vf().m39625vf(str3).m39620a(str4).m39622i(str).m39621dt(str2).m39627vf((InterfaceC10342vf) null);
        if (C8826qa.m41130t()) {
            C8826qa.m41136vf("AdEvent", "tag: " + str3 + "label: " + str4 + TextNode.PADDING_TEXT + str);
        }
    }

    /* JADX INFO: renamed from: mj */
    public static void m39465mj(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: a */
    public static void m39452a(C7088k c7088k, String str, String str2) {
        m39492vf(c7088k, str, str2, (InterfaceC10342vf) null);
    }

    /* JADX INFO: renamed from: t */
    public static void m39468t(C7088k c7088k, String str, String str2) {
        m39492vf(c7088k, str, str2, (InterfaceC10342vf) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m39456a(C7088k c7088k, String str, String str2, JSONObject jSONObject) {
        m39496vf(c7088k, str, str2, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m39451a(C7088k c7088k, String str, long j) {
        String str2;
        if (C9390c.m44357a().m52238da()) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - j;
            str.hashCode();
            switch (str) {
                case "banner_ad":
                    str2 = "banner_ad_loadtime";
                    break;
                case "rewarded_video":
                    str2 = "rewarded_video_loadtime";
                    break;
                case "stream":
                    str2 = "stream_loadtime";
                    break;
                case "fullscreen_interstitial_ad":
                    str2 = "fullscreen_interstitial_ad_loadtime";
                    break;
                case "embeded_ad":
                    str2 = "embeded_ad_loadtime";
                    break;
                case "interaction":
                    str2 = "interaction_loadtime";
                    break;
                case "draw_ad":
                    str2 = "draw_ad_loadtime";
                    break;
                default:
                    str2 = "";
                    break;
            }
            m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.16
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject) throws JSONException {
                    jSONObject.put("duration", jCurrentTimeMillis);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m39517y(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        C7120wh c7120whMo28112A_ = c7088k.mo28112A_();
        if (map == null) {
            map = new HashMap<>();
        }
        if (c7120whMo28112A_ != null) {
            map.put("wc_type", Integer.valueOf(c7120whMo28112A_.m28959i()));
        }
        map.put("rom_new_version", C11137pw.m54596h());
        map.put("is_background", Boolean.valueOf(C9420y.m44864qa().m44954vf()));
        map.put("interaction_type", Integer.valueOf(c7088k.mo28209g()));
        map.put("can_query", Boolean.valueOf(C11136po.m54579ww()));
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: g */
    public static void m39462g(C7088k c7088k, String str, String str2, Map<String, Object> map) {
        C7120wh c7120whMo28112A_ = c7088k.mo28112A_();
        if (map == null) {
            map = new HashMap<>();
        }
        if (c7120whMo28112A_ != null) {
            map.put("wc_type", Integer.valueOf(c7120whMo28112A_.m28959i()));
        }
        map.put("rom_new_version", C11137pw.m54596h());
        map.put("is_background", Boolean.valueOf(C9420y.m44864qa().m44954vf()));
        map.put("interaction_type", Integer.valueOf(c7088k.mo28209g()));
        map.put("can_query", Boolean.valueOf(C11136po.m54579ww()));
        m39495vf(c7088k, str, str2, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39493vf(C7088k c7088k, String str, String str2, String str3) {
        final JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("refer", str3);
                C10582vf.m51640vf(jSONObject, c7088k);
            }
        } catch (Throwable unused) {
        }
        m39492vf(c7088k, str, str2, new InterfaceC10342vf() { // from class: com.byazt.js.dt.17
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39508vf(String str, final String str2, final String str3, long j, long j2, JSONObject jSONObject, final byte b) {
        final float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - C11136po.m54581y(jSONObject.optString("log_extra"))).floatValue();
        new C8573vf.vf().m39625vf(str2).m39620a(str3).m39624t(str).m39622i(String.valueOf(j)).m39628w(String.valueOf(j2)).m39626vf(jSONObject).m39627vf(new InterfaceC10342vf() { // from class: com.byazt.js.dt.18
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = new JSONObject();
                String strOptString = jSONObject2.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, null);
                if (strOptString != null) {
                    jSONObject3 = new JSONObject(strOptString);
                }
                jSONObject3.put("device", C7464vf.m31829vf(C9390c.getContext(), C7826g.m34521vf(str2)).toString());
                jSONObject3.put("js_event", 1);
                byte b2 = b;
                if (b2 != -1) {
                    jSONObject3.put(DXFileDataBaseEntry.Columns.BIZ_TYPE, (int) b2);
                }
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3.toString());
                jSONObject2.put("tag", str2);
                if ("click".equals(str3)) {
                    float f = fFloatValue;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    }
                    jSONObject2.putOpt(C4592q.a.f12179i, Float.valueOf(f));
                }
            }
        });
        if (C8826qa.m41130t()) {
            C8826qa.m41136vf("AdEvent", "sendJsAdEvent");
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m39471t(C7088k c7088k, String str, String str2, JSONObject jSONObject) {
        if (c7088k == null) {
            return;
        }
        new C8573vf.vf().m39622i(c7088k.mo28171dt()).m39621dt(c7088k.mo28488w_()).m39625vf(str).m39620a(str2).m39626vf(jSONObject).m39627vf((InterfaceC10342vf) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39501vf(C7088k c7088k, String str, Map<String, Object> map, boolean z) {
        if (z) {
            m39495vf(c7088k, str, "lp_open_dpl", map);
            return;
        }
        C7120wh c7120whMo28112A_ = c7088k.mo28112A_();
        if (map == null) {
            map = new HashMap<>();
        }
        if (c7120whMo28112A_ != null) {
            map.put("wc_type", Integer.valueOf(c7120whMo28112A_.m28959i()));
        }
        map.put("rom_new_version", C11137pw.m54596h());
        map.put("is_background", Boolean.valueOf(C9420y.m44864qa().m44954vf()));
        map.put("interaction_type", Integer.valueOf(c7088k.mo28209g()));
        map.put("can_query", Boolean.valueOf(C11136po.m54579ww()));
        m39495vf(c7088k, str, "open_url_app", map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39498vf(C7088k c7088k, String str, Throwable th, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                m39494vf(c7088k, str, "lp_openurl", th);
                m39494vf(c7088k, str, "lp_deeplink_success_realtime", th);
                return;
            } else {
                m39494vf(c7088k, str, "deeplink_success_realtime", th);
                return;
            }
        }
        if (z) {
            m39494vf(c7088k, str, "lp_openurl_failed", th);
            m39494vf(c7088k, str, "lp_deeplink_fail_realtime", th);
        } else {
            m39494vf(c7088k, str, "deeplink_fail_realtime", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39494vf(C7088k c7088k, String str, String str2, Throwable th) {
        C7120wh c7120whMo28112A_ = c7088k.mo28112A_();
        JSONObject jSONObject = null;
        if (c7120whMo28112A_ != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("wc_type", c7120whMo28112A_.m28959i());
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject2;
            } catch (Throwable unused2) {
            }
        }
        if (th != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("throwable", th.getMessage());
            } catch (Exception unused3) {
            }
        }
        m39496vf(c7088k, str, str2, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m39477vf(final long j, String str, C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str, "open_appback", new InterfaceC10342vf() { // from class: com.byazt.js.dt.19
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
            }
        });
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        interfaceC10751tM44356vf.put("save_jump_success_time", 0L);
        interfaceC10751tM44356vf.put("save_jump_success_ad_tag", "");
    }

    /* JADX INFO: renamed from: a */
    public static void m39447a(final C7088k c7088k) {
        m39492vf(c7088k, "landingpage", "open_url_h5", new InterfaceC10342vf() { // from class: com.byazt.js.dt.20
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m39467t(final C7088k c7088k, String str, final long j) {
        m39492vf(c7088k, str, MUSEvent.ON_LOAD, new InterfaceC10342vf() { // from class: com.byazt.js.dt.21
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                C10582vf.m51640vf(jSONObject2, c7088k);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
                jSONObject.put("duration", Math.min(j, 600000L));
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public static void m39459dt(C7088k c7088k, String str, final long j) {
        m39492vf(c7088k, str, "render_live_picture_success", new InterfaceC10342vf() { // from class: com.byazt.js.dt.23
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, new JSONObject().toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39484vf(C7088k c7088k, String str, final int i, final String str2) {
        m39492vf(c7088k, str, "render_live_picture_fail", new InterfaceC10342vf() { // from class: com.byazt.js.dt.24
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("error_code", Integer.valueOf(i));
                jSONObject2.putOpt("error_message", str2);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39487vf(C7088k c7088k, String str, final long j, final String str2) {
        m39492vf(c7088k, str, "live_play_success", new InterfaceC10342vf() { // from class: com.byazt.js.dt.25
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("session_id", str2);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39485vf(C7088k c7088k, String str, final int i, final String str2, final String str3) {
        m39492vf(c7088k, str, "live_play_fail", new InterfaceC10342vf() { // from class: com.byazt.js.dt.26
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("error_code", Integer.valueOf(i));
                jSONObject2.putOpt("error_message", str2);
                jSONObject2.putOpt("session_id", str3);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39488vf(C7088k c7088k, String str, final long j, final JSONObject jSONObject, final String str2) {
        m39492vf(c7088k, str, "live_play_close", new InterfaceC10342vf() { // from class: com.byazt.js.dt.27
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    jSONObject3.putOpt("session_id", str2);
                    jSONObject2.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                }
                jSONObject2.put("duration", j);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39483vf(final C7088k c7088k, String str, final int i, final int i2, final int i3, final boolean z) {
        if (c7088k != null && c7088k.m28311mr() == 1) {
            m39492vf(c7088k, str, "open_live", new InterfaceC10342vf() { // from class: com.byazt.js.dt.28
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    int i4 = i3;
                    int iMo28235i = c7088k.mo28235i();
                    jSONObject2.put("live_interaction_type", iMo28235i);
                    jSONObject2.put("client_live_interaction_type", i);
                    jSONObject2.put("real_live_interaction_type", i2);
                    jSONObject2.put("reward_live_type", C7061b.m27595a(c7088k));
                    jSONObject2.put("is_inner", z);
                    C7068dd c7068ddMo28114C_ = c7088k.mo28114C_();
                    if (c7088k.mo28235i() == 9 && c7088k.mo28115D_() != null) {
                        c7068ddMo28114C_ = c7088k.mo28115D_().m29016dt();
                    }
                    if (c7068ddMo28114C_ != null) {
                        jSONObject2.putOpt("saas_info", c7068ddMo28114C_.m27749vf());
                    }
                    C7065cz c7065czMo28227h = c7088k.mo28227h();
                    if (c7065czMo28227h != null) {
                        String strM27665a = c7065czMo28227h.m27665a();
                        if (strM27665a.length() > 500) {
                            strM27665a = strM27665a.substring(0, 500);
                        }
                        jSONObject2.put(MeishuOpenDeepLinkActivity.KEY_DEEP_LINK, strM27665a);
                        if (!strM27665a.startsWith("snssdk1128") && !strM27665a.startsWith("snssdk2329") && iMo28235i == 1 && i4 != 0) {
                            i4 = 2;
                        }
                    }
                    jSONObject2.put("live_interaction_status", i4);
                    jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39482vf(final C7088k c7088k, String str, final int i) {
        m39492vf(c7088k, str, "qpon_join", new InterfaceC10342vf() { // from class: com.byazt.js.dt.29
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("join_status", i);
                    C10582vf.m51640vf(jSONObject2, c7088k);
                    jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39450a(final C7088k c7088k, String str, final int i) {
        m39492vf(c7088k, str, "qpon_apply", new InterfaceC10342vf() { // from class: com.byazt.js.dt.30
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("qpon_apply_status", i);
                    C10582vf.m51640vf(jSONObject2, c7088k);
                    jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m39472t(C7088k c7088k, String str, final JSONObject jSONObject) {
        if (c7088k == null || jSONObject == null) {
            return;
        }
        m39492vf(c7088k, str, "cache_correct_details", new InterfaceC10342vf() { // from class: com.byazt.js.dt.31
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m39446a(long j, final C7088k c7088k) {
        if (c7088k != null && C7088k.m28108t(c7088k)) {
            final long jCurrentTimeMillis = j > 0 ? System.currentTimeMillis() - j : 0L;
            m39492vf(c7088k, "splash_ad", "play_duration_sum", new InterfaceC10342vf() { // from class: com.byazt.js.dt.32
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("skip_duration", jCurrentTimeMillis);
                    C10582vf.m51640vf(jSONObject2, c7088k);
                    jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m39475vf(final int i, String str, final C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str, "saas_auth", new InterfaceC10342vf() { // from class: com.byazt.js.dt.34
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("saas_auth_status", i);
                C7068dd c7068ddMo28114C_ = c7088k.mo28114C_();
                if (c7068ddMo28114C_ != null) {
                    jSONObject2.put("saas_auth_type", c7068ddMo28114C_.m27745a());
                }
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39505vf(String str, C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        m39492vf(c7088k, str, "ec_mall_task", new InterfaceC10342vf() { // from class: com.byazt.js.dt.35
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mall_reward_callback", 1);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public static void m39461dt(C7088k c7088k, String str, final JSONObject jSONObject) {
        if (c7088k == null || jSONObject == null) {
            return;
        }
        m39492vf(c7088k, str, "splash_ad_showstat", new InterfaceC10342vf() { // from class: com.byazt.js.dt.36
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject2) throws JSONException {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m39513vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
            jSONObject2.put("isCanUseLocation", c7763dtM44880cz.isCanUseLocation());
            jSONObject2.put("isCanUsePhoneState", c7763dtM44880cz.isCanUsePhoneState());
            jSONObject2.put("isCanUseWifiState", c7763dtM44880cz.isCanUseWifiState());
            jSONObject2.put("isCanUseWriteExternal", c7763dtM44880cz.isCanUseWriteExternal());
            jSONObject2.put("alist", c7763dtM44880cz.alist());
            jSONObject2.put("isCanUseAndroidId", c7763dtM44880cz.isCanUseAndroidId());
            jSONObject2.put("isCanUsePermissionRecordAudio", c7763dtM44880cz.isCanUsePermissionRecordAudio());
            Map<String, Object> mapUserPrivacyConfig = c7763dtM44880cz.userPrivacyConfig();
            if (mapUserPrivacyConfig != null && !mapUserPrivacyConfig.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, Object> entry : mapUserPrivacyConfig.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (TextUtils.equals(key, "mcod") && C9390c.m44357a().m52328mp()) {
                        jSONObject3.put(key, BiddingConst.ADN_ID.OTHER);
                    } else {
                        jSONObject3.put(key, value);
                    }
                }
                jSONObject2.put("update_privacyConfig", jSONObject3);
            }
            jSONObject.put("regulation_data", jSONObject2);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m39466t(final C7088k c7088k, String str) {
        m39492vf(c7088k, str, "cache_ana_upload", new InterfaceC10342vf() { // from class: com.byazt.js.dt.37
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                c7088k.m28192fa().m27618vf(jSONObject2, false);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
            }
        });
    }
}
