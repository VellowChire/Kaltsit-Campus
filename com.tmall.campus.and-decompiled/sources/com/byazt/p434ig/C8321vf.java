package com.byazt.p434ig;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.aka.C7006w;
import com.byazt.hpr.C8149vf;
import com.byazt.p291bw.C7301i;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7341a;
import com.byazt.p300cg.C7342t;
import com.byazt.p362fc.C7752t;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8156t;
import com.byazt.p420hs.C8157vf;
import com.byazt.p457je.C8510i;
import com.byazt.p457je.C8512t;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p514ma.InterfaceC8889vf;
import com.byazt.p515mb.C8894a;
import com.byazt.p534mz.C9039a;
import com.byazt.p538nc.C9111g;
import com.byazt.p538nc.C9115l;
import com.byazt.p538nc.C9121z;
import com.byazt.p540nf.C9136vf;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9239ot;
import com.byazt.p551nt.C9242qa;
import com.byazt.p551nt.C9244td;
import com.byazt.p551nt.C9246vf;
import com.byazt.p551nt.C9247w;
import com.byazt.p551nt.C9248ww;
import com.byazt.p551nt.C9251z;
import com.byazt.p567om.C9313a;
import com.byazt.p567om.C9318vf;
import com.byazt.p575oy.C9414td;
import com.byazt.p576oz.C9424dt;
import com.byazt.p590po.C9508vf;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9714mj;
import com.byazt.p622rc.C9716vf;
import com.byazt.p622rc.C9717w;
import com.byazt.p622rc.C9718y;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10287a;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11143tn;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.ubixnow.ooooo.o0O0o;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ig.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2168, 16})
public class C8321vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C8321vf f36775vf;

    /* JADX INFO: renamed from: com.byazt.ig.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo34066vf(C7303vf c7303vf);

        /* JADX INFO: renamed from: vf */
        void mo34067vf(C9714mj c9714mj);
    }

    /* JADX INFO: renamed from: vf */
    public static int m38171vf(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    /* JADX INFO: renamed from: vf */
    private String m38175vf(Map<String, InterfaceC8873vf> map, Context context, C10105a c10105a, C9711fo c9711fo, Map<String, Object> map2) {
        if (c10105a == null || c9711fo == null) {
            C8651a.m40000a("serverBiddingRequest", "adSlot is null or waterFallConfig is null can not get server bidding token");
            return "";
        }
        if (TextUtils.equals("baidu", c9711fo.m46702lg())) {
            C9885a c9885aM47745vf = C9885a.m47745vf(c9711fo, (InterfaceC8889vf) null);
            InterfaceC8873vf interfaceC8873vfM39011vf = C8512t.m39011vf(c9885aM47745vf, c10105a, (InterfaceC8867a) null);
            if (interfaceC8873vfM39011vf == null) {
                return "";
            }
            try {
                map.put(String.format("%1$s_%2$s_%3$s", c10105a.mo49223vf(), c10105a.mo49178c(), c9711fo.m46698jq()), interfaceC8873vfM39011vf);
                return interfaceC8873vfM39011vf.getBiddingToken(context, c9885aM47745vf, c10105a);
            } catch (Throwable unused) {
                return "";
            }
        }
        return C9318vf.m44027vf(map2, c9711fo.m46702lg());
    }

    /* JADX INFO: renamed from: vf */
    public static C8321vf m38172vf() {
        if (f36775vf == null) {
            synchronized (C8321vf.class) {
                try {
                    if (f36775vf == null) {
                        f36775vf = new C8321vf();
                    }
                } finally {
                }
            }
        }
        return f36775vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m38191vf(Map<String, InterfaceC8873vf> map, Context context, C7752t c7752t, final vf vfVar) {
        JSONObject jSONObject;
        C10338i c10338i;
        C10105a c10105a = c7752t.f33122vf;
        List<C9711fo> list = c7752t.f33117a;
        List<AbstractC10288t> list2 = c7752t.f33121t;
        C9709a c9709a = c7752t.f33118dt;
        int i = c7752t.f33119i;
        boolean z = c7752t.f33123w;
        final long j = c7752t.f33120mj;
        JSONObject jSONObject2 = new JSONObject();
        C10338i c10338iM53991a = C9039a.m42502vf().m42503a().m53991a();
        c10338iM53991a.m50510vf(C8156t.m36863t());
        String strM36932y = C8157vf.m36867l().m36932y();
        if (!TextUtils.isEmpty(strM36932y)) {
            c10338iM53991a.m50504a("X-Tt-Env", strM36932y);
            c10338iM53991a.m50504a("x-use-ppe", "1");
        }
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, C10287a.f46706vf);
        final boolean z2 = !C8155a.m36855a().m41496mj();
        if (z2) {
            c10338iM53991a.m50504a("x-pglcypher", "4");
            c10338iM53991a.m50521vf("application/octet-stream", C9238n.m43549a(m38176vf(map, context, c10105a, list, list2, c9709a, i, z, jSONObject2, false, j)));
            C7006w.m26946vf(jSONObject2, "0-encrypt", j);
            if (c10338iM53991a.m50518i() != null && c10338iM53991a.m50518i().f33836i != null) {
                C9238n.m43559vf(C8156t.m36863t(), c10338iM53991a.m50518i().f33836i, true);
            }
            c10338i = c10338iM53991a;
            jSONObject = jSONObject2;
        } else {
            jSONObject = jSONObject2;
            String strM38176vf = m38176vf(map, context, c10105a, list, list2, c9709a, i, z, jSONObject2, true, j);
            C7006w.m26946vf(jSONObject, "0-encrypt", j);
            c10338i = c10338iM53991a;
            c10338i.m50519t(strM38176vf);
            if (c10338i.m50518i() != null && c10338i.m50518i().f33835dt != null) {
                C9238n.m43559vf(C8156t.m36863t(), c10338i.m50518i().f33835dt, true);
            }
        }
        final JSONObject jSONObject3 = jSONObject;
        c10338i.m50520vf(new AbstractC10149vf() { // from class: com.byazt.ig.vf.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                JSONObject jSONObject4;
                JSONObject jSONObject5;
                C7006w.m26946vf(jSONObject3, "0-net", j);
                if (c11065a == null) {
                    C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onResponse...response is null");
                    C8321vf.this.m38180vf(-1, "response is null", vfVar, z2);
                    return;
                }
                int iM53974a = c11065a.m53974a();
                if (C9238n.m43560vf(c11065a)) {
                    C9238n.m43559vf(C8156t.m36863t(), c11065a.m53988z(), false);
                    String strM43557vf = C9238n.m43557vf(c11065a.m53988z());
                    C7006w.m26946vf(jSONObject3, "0-decrypt", j);
                    if (TextUtils.isEmpty(strM43557vf)) {
                        C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onResponse...response v4 is empty");
                        C8321vf.this.m38180vf(iM53974a, "response is empty", vfVar, z2);
                        return;
                    }
                    try {
                        C8321vf.this.m38187vf(new JSONObject(strM43557vf), jSONObject3, vfVar, z2, j);
                        return;
                    } catch (Throwable th) {
                        C8321vf.this.m38180vf(81014, th.getMessage(), vfVar, z2);
                        return;
                    }
                }
                if (TextUtils.isEmpty(c11065a.m53978i())) {
                    C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onResponse...response is empty");
                    C8321vf.this.m38180vf(iM53974a, "response is empty", vfVar, z2);
                    return;
                }
                try {
                    C9238n.m43559vf(C8156t.m36863t(), c11065a.m53978i(), false);
                    JSONObject jSONObject6 = new JSONObject(c11065a.m53978i());
                    int iOptInt = jSONObject6.optInt("cypher", -1);
                    String strOptString = jSONObject6.optString("message");
                    if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                        if (iOptInt == 2) {
                            String strM43556vf = C9238n.m43556vf(strOptString);
                            C7006w.m26946vf(jSONObject3, "0-decrypt", j);
                            if (TextUtils.isEmpty(strM43556vf)) {
                                jSONObject5 = null;
                                jSONObject4 = jSONObject5;
                            } else {
                                try {
                                    jSONObject5 = new JSONObject(strM43556vf);
                                } catch (Throwable th2) {
                                    C8651a.m40009vf("ServerBiddingHelper", ">>>>> server bidding data error: " + th2.toString());
                                    jSONObject5 = null;
                                }
                                jSONObject4 = jSONObject5;
                            }
                        } else {
                            if (iOptInt == 1) {
                                String strM43606a = C9246vf.m43606a(strOptString, C9221a.m43480vf());
                                C7006w.m26946vf(jSONObject3, "0-decrypt", j);
                                if (!TextUtils.isEmpty(strM43606a)) {
                                    try {
                                        jSONObject5 = new JSONObject(strM43606a);
                                    } catch (Throwable th3) {
                                        C8651a.m40010vf("ServerBiddingHelper", "server bidding data error: ", th3);
                                        jSONObject5 = null;
                                    }
                                    jSONObject4 = jSONObject5;
                                }
                            } else if (iOptInt == 0) {
                                jSONObject4 = new JSONObject(strOptString);
                            }
                            jSONObject5 = null;
                            jSONObject4 = jSONObject5;
                        }
                        C8321vf.this.m38187vf(jSONObject4, jSONObject3, vfVar, z2, j);
                        return;
                    }
                    int iOptInt2 = jSONObject6.optInt(o0O0o.o000o000, -2);
                    int iOptInt3 = jSONObject6.optInt("reason", -2);
                    String strOptString2 = jSONObject6.optString("desc");
                    C8651a.m40003dt("ServerBiddingHelper", "Server Bidding onResponse error ");
                    C8321vf.this.m38180vf(iOptInt2, "reason is " + iOptInt3 + "，desc is " + strOptString2, vfVar, z2);
                } catch (Throwable th4) {
                    C8321vf.this.m38180vf(81006, th4.getMessage(), vfVar, z2);
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                int i2 = iOException instanceof SocketTimeoutException ? 44405 : 44404;
                C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onError...errorCode=".concat(String.valueOf(i2)));
                C8321vf.this.m38180vf(i2, "request fail " + iOException.getMessage(), vfVar, z2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m38188vf(boolean z, long j) {
        C9248ww.m43635vf(z ? "v4Enc_exchange" : "v2Enc_exchange", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38180vf(int i, String str, vf vfVar, boolean z) {
        C9248ww.m43635vf(z ? "v4Enc_exchange" : "v2Enc_exchange", false, 0L, "code = " + i + "，msg = " + str);
        m38181vf(vfVar, new C7303vf(i, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38187vf(JSONObject jSONObject, JSONObject jSONObject2, vf vfVar, boolean z, long j) {
        String str;
        String str2;
        String str3;
        JSONArray jSONArray;
        String str4;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (jSONObject == null) {
            C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onResponse...data is null");
            m38180vf(-1, "data is null", vfVar, z);
            return;
        }
        if (TextUtils.isEmpty(jSONObject.toString())) {
            C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onResponse..data.string is null ");
            m38180vf(-1, "data.string is null", vfVar, z);
            return;
        }
        C9714mj c9714mj = new C9714mj();
        c9714mj.m46762vf(jSONObject2);
        c9714mj.m46755t(jSONObject.optString("request_id"));
        c9714mj.m46752i(jSONObject.optString("server_bidding_extra"));
        c9714mj.m46749dt(jSONObject.optString("server_request_id"));
        C9718y c9718y = new C9718y();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("winner");
        String str5 = C5255e.a.f18114h;
        if (jSONObjectOptJSONObject == null) {
            str = "ServerBiddingHelper";
        } else {
            c9718y.m46790a(jSONObjectOptJSONObject.optInt("req_bidding_type"));
            c9718y.m46803t(jSONObjectOptJSONObject.optString(C5255e.a.f18114h));
            c9718y.m46793dt(jSONObjectOptJSONObject.optString("load_price"));
            c9718y.m46795fo(jSONObjectOptJSONObject.optString("adm"));
            c9718y.m46799i(jSONObjectOptJSONObject.optString("name"));
            c9718y.m46801mj(jSONObjectOptJSONObject.optString("app_id"));
            c9718y.m46809w(jSONObjectOptJSONObject.optString("slot_id"));
            str = "ServerBiddingHelper";
            c9718y.m46811y(jSONObjectOptJSONObject.optString("win_callback", null));
            c9718y.m46797g(jSONObjectOptJSONObject.optString("fail_callback", null));
            c9718y.m46805vf(jSONObjectOptJSONObject.optInt("pricing_type", 1));
            c9714mj.m46759vf(c9718y);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("winners");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            str2 = str;
        } else {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < jSONArrayOptJSONArray.length()) {
                try {
                    C9718y c9718y2 = new C9718y();
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    jSONArray = jSONArrayOptJSONArray;
                    try {
                        c9718y2.m46790a(jSONObjectOptJSONObject2.optInt("req_bidding_type"));
                        c9718y2.m46803t(jSONObjectOptJSONObject2.optString(str5));
                        c9718y2.m46793dt(jSONObjectOptJSONObject2.optString("load_price"));
                        c9718y2.m46795fo(jSONObjectOptJSONObject2.optString("adm"));
                        c9718y2.m46799i(jSONObjectOptJSONObject2.optString("name"));
                        c9718y2.m46801mj(jSONObjectOptJSONObject2.optString("app_id"));
                        c9718y2.m46809w(jSONObjectOptJSONObject2.optString("slot_id"));
                        str3 = str5;
                        try {
                            c9718y2.m46811y(jSONObjectOptJSONObject2.optString("win_callback", null));
                            c9718y2.m46797g(jSONObjectOptJSONObject2.optString("fail_callback", null));
                            c9718y2.m46807vf(jSONObjectOptJSONObject2.optString("m_aid", null));
                            c9718y2.m46791a(jSONObjectOptJSONObject2.optString("ad_extra", null));
                            try {
                                c9718y2.m46805vf(jSONObjectOptJSONObject2.optInt("pricing_type", 1));
                                arrayList.add(c9718y2);
                                str4 = str;
                            } catch (Throwable th) {
                                th = th;
                                str4 = str;
                                C8651a.m40009vf(str4, "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str3 = str5;
                        str4 = str;
                        C8651a.m40009vf(str4, "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                        i++;
                        str = str4;
                        str5 = str3;
                        jSONArrayOptJSONArray = jSONArray;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str3 = str5;
                    jSONArray = jSONArrayOptJSONArray;
                }
                i++;
                str = str4;
                str5 = str3;
                jSONArrayOptJSONArray = jSONArray;
            }
            str2 = str;
            c9714mj.m46761vf(arrayList);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("auto_detail");
        if (jSONObjectOptJSONObject3 != null) {
            c9714mj.m46760vf(jSONObjectOptJSONObject3.optString("est_price"));
            c9714mj.m46757vf(jSONObjectOptJSONObject3.optInt("est_price_source"));
            c9714mj.m46746a(jSONObjectOptJSONObject3.optString("bidding_ecpm"));
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("waterfall");
        if (jSONObjectOptJSONObject4 != null) {
            C9714mj.vf vfVar2 = new C9714mj.vf();
            vfVar2.m46767vf(jSONObjectOptJSONObject4.optString("version"));
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject4.optJSONArray("adn_rit_conf");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    try {
                        JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray2.optJSONObject(i2);
                        C9711fo c9711fo = new C9711fo();
                        c9711fo.m46718t(jSONObjectOptJSONObject5.optString(MediationConstant.EXTRA_ADN_NAME));
                        c9711fo.m46697i(jSONObjectOptJSONObject5.optString("adn_slot_id"));
                        arrayList2.add(c9711fo);
                    } catch (Throwable th5) {
                        C8651a.m40009vf(str2, "new waterfallListJson parse error: " + th5.toString());
                    }
                }
            }
            vfVar2.m46768vf(arrayList2);
            c9714mj.m46758vf(vfVar2);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("invalid_non_server_bidding_results");
        ArrayList arrayList3 = new ArrayList();
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                try {
                    JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray3.optJSONObject(i3);
                    C9717w c9717w = new C9717w();
                    c9717w.m46788vf(jSONObjectOptJSONObject6.optString("name"));
                    c9717w.m46784a(jSONObjectOptJSONObject6.optString("slot_id"));
                    c9717w.m46787vf(jSONObjectOptJSONObject6.optInt("req_bidding_type"));
                    c9717w.m46783a(jSONObjectOptJSONObject6.optInt("error_code"));
                    c9717w.m46786t(jSONObjectOptJSONObject6.optString(MUSAppMonitor.ERROR_MSG));
                    c9717w.m46785dt(jSONObjectOptJSONObject6.optString("level_tag"));
                    arrayList3.add(c9717w);
                } catch (Throwable th6) {
                    C8651a.m40009vf(str2, "new invalid_non_server_bidding_results parse error: " + th6.toString());
                }
            }
            c9714mj.m46747a(arrayList3);
        }
        C7006w.m26946vf(jSONObject2, "0-parse", j);
        m38182vf(vfVar, c9714mj);
        m38188vf(z, jElapsedRealtime);
    }

    /* JADX INFO: renamed from: vf */
    private void m38185vf(C9714mj c9714mj, String str) {
        JSONObject jSONObject;
        if (c9714mj == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            int iOptInt = jSONObject2.optInt("cypher", -1);
            String strOptString = jSONObject2.optString("message");
            if (iOptInt < 0 || TextUtils.isEmpty(strOptString)) {
                C8651a.m40003dt("ServerBiddingHelper", "m_meta onResponse error ");
                return;
            }
            JSONObject jSONObject3 = null;
            if (iOptInt == 4) {
                InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
                String strDecryptWithCBC = interfaceC9809iM43561w != null ? interfaceC9809iM43561w.decryptWithCBC(strOptString) : null;
                if (!TextUtils.isEmpty(strDecryptWithCBC)) {
                    try {
                        jSONObject = new JSONObject(strDecryptWithCBC);
                        jSONObject3 = jSONObject;
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                        C8651a.m40009vf("ServerBiddingHelper", ">>>>> m_meta data 4 error: " + th.toString());
                    }
                }
            } else if (iOptInt == 2) {
                String strM43556vf = C9238n.m43556vf(strOptString);
                if (!TextUtils.isEmpty(strM43556vf)) {
                    try {
                        jSONObject = new JSONObject(strM43556vf);
                        jSONObject3 = jSONObject;
                    } catch (Throwable th2) {
                        C8826qa.m41139vf(th2);
                        C8651a.m40009vf("ServerBiddingHelper", ">>>>> m_meta data 2 error: " + th2.toString());
                    }
                }
            } else if (iOptInt == 1) {
                String strM43606a = C9246vf.m43606a(strOptString, C9221a.m43480vf());
                if (!TextUtils.isEmpty(strM43606a)) {
                    try {
                        jSONObject = new JSONObject(strM43606a);
                        jSONObject3 = jSONObject;
                    } catch (Throwable th3) {
                        C8651a.m40010vf("ServerBiddingHelper", "m_meta data 1 error: ", th3);
                    }
                }
            } else if (iOptInt == 0) {
                jSONObject3 = new JSONObject(strOptString);
            }
            if (jSONObject3 == null) {
                C8651a.m40003dt("ServerBiddingHelper", "m_meta...data is null");
            } else {
                if (TextUtils.isEmpty(jSONObject3.toString())) {
                    C8651a.m40003dt("ServerBiddingHelper", "m_meta..data.string is null ");
                    return;
                }
                c9714mj.m46755t(jSONObject3.optString("request_id"));
                c9714mj.m46752i(jSONObject3.optString("server_bidding_extra"));
                c9714mj.m46749dt(jSONObject3.optString("server_request_id"));
            }
        } catch (Throwable th4) {
            C8651a.m40003dt("ServerBiddingHelper", "m_meta onResponse throwable ：".concat(String.valueOf(th4.toString())));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C9718y m38173vf(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("m_adm");
        Object objOpt = jSONObject.opt("extra_data_and_no_parse");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(strOptString);
            int iOptInt = jSONObject3.optInt("cypher", -1);
            String strOptString2 = jSONObject3.optString("message");
            if (iOptInt < 0 || TextUtils.isEmpty(strOptString2)) {
                C8651a.m40003dt("ServerBiddingHelper", "adm winner data onResponse error ");
                return null;
            }
            if (iOptInt == 4) {
                InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
                String strDecryptWithCBC = interfaceC9809iM43561w != null ? interfaceC9809iM43561w.decryptWithCBC(strOptString2) : null;
                if (TextUtils.isEmpty(strDecryptWithCBC)) {
                    jSONObject2 = null;
                } else {
                    try {
                        jSONObject2 = new JSONObject(strDecryptWithCBC);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                        C8651a.m40009vf("ServerBiddingHelper", ">>>>> adm winner data 4 error: " + th.toString());
                        jSONObject2 = null;
                    }
                }
            } else if (iOptInt == 2) {
                String strM43556vf = C9238n.m43556vf(strOptString2);
                if (!TextUtils.isEmpty(strM43556vf)) {
                    try {
                        jSONObject2 = new JSONObject(strM43556vf);
                    } catch (Throwable th2) {
                        C8651a.m40009vf("ServerBiddingHelper", ">>>>> adm winner data 2 error: " + th2.toString());
                        jSONObject2 = null;
                    }
                }
            } else if (iOptInt == 1) {
                String strM43606a = C9246vf.m43606a(strOptString2, C9221a.m43480vf());
                if (!TextUtils.isEmpty(strM43606a)) {
                    try {
                        jSONObject2 = new JSONObject(strM43606a);
                    } catch (Throwable th3) {
                        C8651a.m40009vf("ServerBiddingHelper", ">>>>> adm winner data error: " + th3.toString());
                        jSONObject2 = null;
                    }
                }
            } else if (iOptInt == 0) {
                jSONObject2 = new JSONObject(strOptString2);
            }
            if (jSONObject2 == null) {
                C8651a.m40003dt("ServerBiddingHelper", "adm winner data is null");
                return null;
            }
            if (TextUtils.isEmpty(jSONObject2.toString())) {
                C8651a.m40003dt("ServerBiddingHelper", "adm winner data.string is null ");
                return null;
            }
            C9718y c9718y = new C9718y();
            c9718y.m46790a(jSONObject2.optInt("req_bidding_type"));
            c9718y.m46803t(jSONObject2.optString(C5255e.a.f18114h));
            c9718y.m46793dt(jSONObject2.optString("load_price"));
            c9718y.m46795fo(jSONObject2.optString("adm"));
            c9718y.m46799i(jSONObject2.optString("name"));
            c9718y.m46801mj(jSONObject2.optString("app_id"));
            c9718y.m46809w(jSONObject2.optString("slot_id"));
            c9718y.m46811y(jSONObject2.optString("win_callback", null));
            c9718y.m46797g(jSONObject2.optString("fail_callback", null));
            c9718y.m46807vf(jSONObject2.optString("m_aid", null));
            c9718y.m46791a(jSONObject2.optString("ad_extra", null));
            c9718y.m46805vf(jSONObject2.optInt("pricing_type", 1));
            c9718y.m46806vf(objOpt);
            return c9718y;
        } catch (Throwable th4) {
            C8651a.m40003dt("ServerBiddingHelper", "adm winner onResponse throwable ：".concat(String.valueOf(th4.toString())));
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38190vf(String str, vf vfVar) {
        if (!TextUtils.isEmpty(str)) {
            try {
                C9714mj c9714mj = new C9714mj();
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                String strOptString = jSONObject.optString("m_meta");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        try {
                            C9718y c9718yM38173vf = m38173vf(jSONArrayOptJSONArray.optJSONObject(i));
                            if (c9718yM38173vf != null) {
                                arrayList.add(c9718yM38173vf);
                            }
                        } catch (Throwable th) {
                            C8651a.m40009vf("ServerBiddingHelper", "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                        }
                    }
                    c9714mj.m46761vf(arrayList);
                }
                m38185vf(c9714mj, strOptString);
                m38182vf(vfVar, c9714mj);
                return;
            } catch (Throwable th2) {
                String string = th2.toString();
                C8651a.m40003dt("ServerBiddingHelper", "Server Bidding onResponse throwable ：".concat(String.valueOf(string)));
                if (TextUtils.isEmpty(string)) {
                    string = C7303vf.m30599vf(-1);
                }
                m38181vf(vfVar, new C7303vf(-1, string));
                return;
            }
        }
        C8651a.m40003dt("ServerBiddingHelper", "Server Bidding Request onResponse...response is invalid");
        m38181vf(vfVar, new C7303vf(-1, "response is invalid"));
    }

    /* JADX INFO: renamed from: vf */
    private void m38181vf(final vf vfVar, final C7303vf c7303vf) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.ig.vf.2
            @Override // java.lang.Runnable
            public void run() {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo34066vf(c7303vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m38182vf(final vf vfVar, final C9714mj c9714mj) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.ig.vf.3
            @Override // java.lang.Runnable
            public void run() {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo34067vf(c9714mj);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m38166a() {
        if (TextUtils.isEmpty(C8155a.m36855a().m41466cz())) {
            return null;
        }
        try {
            return new JSONObject(C8155a.m36855a().m41466cz());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m38179vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m38189vf(Map<String, InterfaceC8873vf> map, Context context, C10105a c10105a, List<C9711fo> list, C9709a c9709a, int i, boolean z, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (context == null) {
            return "";
        }
        try {
            jSONObject2 = new JSONObject(m38176vf(map, context, c10105a, list, null, c9709a, i, z, jSONObject, false, SystemClock.elapsedRealtime()));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            jSONObject2 = null;
        }
        InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
        if (interfaceC9809iM43561w != null) {
            return interfaceC9809iM43561w.encryptBody(jSONObject2).toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0567 A[Catch: Exception -> 0x04bb, TryCatch #14 {Exception -> 0x04bb, blocks: (B:126:0x04b3, B:132:0x04c8, B:134:0x04ff, B:136:0x0505, B:138:0x0522, B:158:0x0567, B:160:0x056a, B:162:0x0574, B:163:0x0579, B:165:0x0589, B:166:0x058d, B:168:0x0593, B:170:0x059b, B:172:0x05ad, B:175:0x05c0, B:176:0x05c7, B:178:0x05ff, B:179:0x0608, B:173:0x05b6, B:182:0x061f, B:155:0x0560), top: B:220:0x04b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0574 A[Catch: Exception -> 0x04bb, TryCatch #14 {Exception -> 0x04bb, blocks: (B:126:0x04b3, B:132:0x04c8, B:134:0x04ff, B:136:0x0505, B:138:0x0522, B:158:0x0567, B:160:0x056a, B:162:0x0574, B:163:0x0579, B:165:0x0589, B:166:0x058d, B:168:0x0593, B:170:0x059b, B:172:0x05ad, B:175:0x05c0, B:176:0x05c7, B:178:0x05ff, B:179:0x0608, B:173:0x05b6, B:182:0x061f, B:155:0x0560), top: B:220:0x04b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0589 A[Catch: Exception -> 0x04bb, TryCatch #14 {Exception -> 0x04bb, blocks: (B:126:0x04b3, B:132:0x04c8, B:134:0x04ff, B:136:0x0505, B:138:0x0522, B:158:0x0567, B:160:0x056a, B:162:0x0574, B:163:0x0579, B:165:0x0589, B:166:0x058d, B:168:0x0593, B:170:0x059b, B:172:0x05ad, B:175:0x05c0, B:176:0x05c7, B:178:0x05ff, B:179:0x0608, B:173:0x05b6, B:182:0x061f, B:155:0x0560), top: B:220:0x04b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0480 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0252  */
    /* JADX WARN: Type update failed for variable: r36v0 'this'  ??, new type: com.byazt.ig.vf
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16291. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:381)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyInvokeTypes(TypeUpdate.java:399)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.invokeListener(TypeUpdate.java:364)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:72)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m38176vf(Map<String, InterfaceC8873vf> map, Context context, C10105a c10105a, List<C9711fo> list, List<AbstractC10288t> list2, C9709a c9709a, int i, boolean z, JSONObject jSONObject, boolean z2, long j) {
        C8321vf c8321vf;
        JSONObject jSONObject2;
        boolean z3;
        JSONObject jSONObject3;
        C8321vf c8321vf2;
        C8321vf c8321vf3;
        JSONObject jSONObject4;
        int[] iArr;
        String str;
        int i2;
        Object obj;
        int[] iArr2;
        String str2;
        C9716vf c9716vfM41519vf;
        String strM43595vf;
        int i3;
        HashMap map2;
        JSONArray jSONArray;
        String str3;
        JSONObject jSONObject5;
        String strM46702lg;
        C9711fo c9711fo;
        String strM46713qa;
        C9716vf c9716vfM41519vf2;
        Map<String, Object> mapM44019a;
        long jElapsedRealtime;
        int i4;
        HashMap map3;
        JSONArray jSONArray2;
        String str4;
        String str5;
        String str6;
        boolean zM36894mg;
        String str7;
        String str8;
        String str9;
        String str10;
        JSONArray jSONArray3;
        C9111g c9111gM42806dt;
        C8321vf c8321vf4 = this;
        C10105a c10105a2 = c10105a;
        List<C9711fo> list3 = list;
        String str11 = "req_bidding_type";
        String str12 = PluginConstants.KEY_SDK_VERSION;
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject6.putOpt("request_id", c10105a.mo49223vf());
            jSONObject6.putOpt(PluginConstants.KEY_SDK_VERSION, C10287a.m50322a());
            jSONObject6.putOpt(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            jSONObject6.putOpt("waterfall_id", Long.valueOf(c9709a.m46619mg()));
            jSONObject6.putOpt("waterfall_version", c9709a.m46659xj());
            jSONObject6.putOpt("req_bidding_type", 2);
            jSONObject6.putOpt("segment_id", Integer.valueOf(c9709a.m46599gn()));
            jSONObject6.putOpt("segment_version", c9709a.m46624n());
            jSONObject6.putOpt("transparent_params", c10105a.mo49230w());
            if (c10105a.mo49209ot() != null) {
                try {
                    jSONObject6.putOpt("scenario_id", c10105a.mo49209ot());
                } catch (Exception e) {
                    e = e;
                    c8321vf = c8321vf4;
                    jSONObject2 = jSONObject6;
                    z3 = false;
                    C8651a.m40000a("tt_server_bidding", "ServerBiddingHelper#serverBiddingRequest getParam() error:" + e.toString());
                    c8321vf2 = c8321vf;
                    jSONObject3 = jSONObject2;
                    C7006w.m26946vf(jSONObject, "0-param_end", j);
                    return c8321vf2.m38177vf(jSONObject3, z3, z2);
                }
            }
            jSONObject6.putOpt("is_fusion", 1);
            if (!TextUtils.isEmpty(c10105a.mo49205mp())) {
                jSONObject6.putOpt("mediation_map_request", 1);
            }
            JSONObject jSONObjectM36824vf = C8149vf.m36815vf().m36824vf(m38166a());
            if (jSONObjectM36824vf != null) {
                jSONObject6.putOpt("app_abtest", jSONObjectM36824vf);
            }
            JSONObject jSONObjectM36818a = C8149vf.m36815vf().m36818a(c8321vf4.m38179vf(c9709a.m46592em()));
            if (jSONObjectM36818a != null) {
                jSONObject6.putOpt("waterfall_abtest", jSONObjectM36818a);
            }
            jSONObject6.putOpt("grouping_params", C8894a.m41374vf(C8157vf.m36867l().m36899ot()));
            JSONObject jSONObjectM41360a = C8894a.m41360a(C8157vf.m36867l().m36899ot());
            if (jSONObjectM41360a != null) {
                jSONObject6.putOpt("user_defined_grouping_params", jSONObjectM41360a);
            }
            JSONArray jSONArray4 = new JSONArray();
            HashMap map4 = new HashMap();
            map4.put(C9136vf.f40530vf, c10105a2);
            map4.put(C9136vf.f40527dt, c9709a.m46592em());
            int i5 = 0;
            boolean z4 = false;
            while (true) {
                try {
                    iArr = null;
                    str = str11;
                    if (i5 >= list.size()) {
                        break;
                    }
                    try {
                        c9711fo = list3.get(i5);
                    } catch (Throwable th) {
                        th = th;
                        i3 = i5;
                        map2 = map4;
                        jSONArray = jSONArray4;
                        str3 = str12;
                        jSONObject5 = jSONObject6;
                    }
                    if (c9711fo.m46714r() && C8510i.m38995vf(c10105a2, c9711fo) == null) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject5 = jSONObject6;
                        try {
                            strM46702lg = c9711fo.m46702lg();
                            try {
                                strM46713qa = c9711fo.m46713qa();
                                map4.put(C9136vf.f40526a, Integer.valueOf(c9711fo.m46687fo()));
                                map4.put(C9136vf.f40529t, Integer.valueOf(c9711fo.m46729w()));
                                map4.put(C9136vf.f40531w, c8321vf4.m38174vf(c10105a2, c9711fo));
                                map4.put("slot_id", c9711fo.m46698jq());
                                map4.put("rit_type", Integer.valueOf(c9711fo.m46699ju()));
                                map4.put("reward_name", c10105a.mo49232ww());
                                map4.put("reward_amount", Integer.valueOf(c10105a.mo49220td()));
                                c9716vfM41519vf2 = C8155a.m36855a().m41519vf(strM46702lg);
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                mapM44019a = C9318vf.m44019a(map4, strM46702lg);
                                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            } catch (Throwable th2) {
                                th = th2;
                                i3 = i5;
                                map2 = map4;
                                jSONArray = jSONArray4;
                                str3 = str12;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i3 = i5;
                            map2 = map4;
                            jSONArray = jSONArray4;
                            str3 = str12;
                            strM46702lg = null;
                            try {
                                C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                }
                                i5 = i3 + 1;
                                c8321vf4 = this;
                                c10105a2 = c10105a;
                                list3 = list;
                                jSONArray4 = jSONArray;
                                str12 = str3;
                                str11 = str;
                                jSONObject6 = jSONObject5;
                                map4 = map2;
                            } catch (Exception e2) {
                                e = e2;
                                c8321vf = this;
                                z3 = z4;
                                jSONObject2 = jSONObject5;
                                C8651a.m40000a("tt_server_bidding", "ServerBiddingHelper#serverBiddingRequest getParam() error:" + e.toString());
                                c8321vf2 = c8321vf;
                                jSONObject3 = jSONObject2;
                                C7006w.m26946vf(jSONObject, "0-param_end", j);
                                return c8321vf2.m38177vf(jSONObject3, z3, z2);
                            }
                        }
                        if (mapM44019a != null) {
                            try {
                                if (!mapM44019a.isEmpty()) {
                                    i4 = i5;
                                    try {
                                        JSONObject jSONObject8 = new JSONObject();
                                        map3 = map4;
                                        try {
                                            str5 = (String) mapM44019a.get("buyerId");
                                            jSONArray2 = jSONArray4;
                                            try {
                                                str6 = (String) mapM44019a.get(C3793d.f5678D);
                                                zM36894mg = C8157vf.m36867l().m36894mg();
                                                str4 = str12;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                str4 = str12;
                                                i3 = i4;
                                                map2 = map3;
                                                jSONArray = jSONArray2;
                                                str3 = str4;
                                                C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                                if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                                }
                                                i5 = i3 + 1;
                                                c8321vf4 = this;
                                                c10105a2 = c10105a;
                                                list3 = list;
                                                jSONArray4 = jSONArray;
                                                str12 = str3;
                                                str11 = str;
                                                jSONObject6 = jSONObject5;
                                                map4 = map2;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            jSONArray2 = jSONArray4;
                                            str4 = str12;
                                            i3 = i4;
                                            map2 = map3;
                                            jSONArray = jSONArray2;
                                            str3 = str4;
                                            C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                            if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                            }
                                            i5 = i3 + 1;
                                            c8321vf4 = this;
                                            c10105a2 = c10105a;
                                            list3 = list;
                                            jSONArray4 = jSONArray;
                                            str12 = str3;
                                            str11 = str;
                                            jSONObject6 = jSONObject5;
                                            map4 = map2;
                                        }
                                        try {
                                            String strM36886gn = C8157vf.m36867l().m36886gn();
                                            boolean zM36898n = C8157vf.m36867l().m36898n();
                                            boolean zM36904r = C8157vf.m36867l().m36904r();
                                            str7 = "slot_id";
                                            jSONObject8.putOpt(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.SDK_INFO, str6);
                                            jSONObject8.putOpt("wx_installed", Boolean.valueOf(zM36894mg));
                                            jSONObject8.putOpt("opensdk_ver", strM36886gn);
                                            jSONObject8.putOpt("support_h265", Boolean.valueOf(zM36898n));
                                            jSONObject8.putOpt("support_splash_zoomout", Boolean.valueOf(zM36904r));
                                            jSONObject7.putOpt("token", str5);
                                            jSONObject7.putOpt("extra", jSONObject8);
                                            if (jSONObject != null) {
                                                jSONObject.put(strM46702lg, jElapsedRealtime);
                                            }
                                            str8 = "show_sort";
                                            str9 = "load_sort";
                                            str10 = "exchange_rate";
                                            i3 = i4;
                                            map2 = map3;
                                            jSONArray3 = jSONArray2;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i3 = i4;
                                            map2 = map3;
                                            jSONArray = jSONArray2;
                                            str3 = str4;
                                            C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                            if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                            }
                                            i5 = i3 + 1;
                                            c8321vf4 = this;
                                            c10105a2 = c10105a;
                                            list3 = list;
                                            jSONArray4 = jSONArray;
                                            str12 = str3;
                                            str11 = str;
                                            jSONObject6 = jSONObject5;
                                            map4 = map2;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        map3 = map4;
                                        jSONArray2 = jSONArray4;
                                        str4 = str12;
                                        i3 = i4;
                                        map2 = map3;
                                        jSONArray = jSONArray2;
                                        str3 = str4;
                                        C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                        if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                        }
                                        i5 = i3 + 1;
                                        c8321vf4 = this;
                                        c10105a2 = c10105a;
                                        list3 = list;
                                        jSONArray4 = jSONArray;
                                        str12 = str3;
                                        str11 = str;
                                        jSONObject6 = jSONObject5;
                                        map4 = map2;
                                    }
                                } else {
                                    int i6 = i5;
                                    HashMap map5 = map4;
                                    JSONArray jSONArray5 = jSONArray4;
                                    str7 = "slot_id";
                                    str4 = str12;
                                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                    str10 = "exchange_rate";
                                    i3 = i6;
                                    str9 = "load_sort";
                                    map2 = map5;
                                    str8 = "show_sort";
                                    jSONArray3 = jSONArray5;
                                    try {
                                        String strM38175vf = m38175vf(map, context, c10105a, c9711fo, map2);
                                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                                        if (jSONObject != null) {
                                            jSONObject.put(strM46702lg, jElapsedRealtime4);
                                        }
                                        jSONObject7.putOpt("token", strM38175vf);
                                    } catch (Throwable th8) {
                                        th = th8;
                                        str3 = str4;
                                        jSONArray = jSONArray3;
                                        C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                        if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                        }
                                        i5 = i3 + 1;
                                        c8321vf4 = this;
                                        c10105a2 = c10105a;
                                        list3 = list;
                                        jSONArray4 = jSONArray;
                                        str12 = str3;
                                        str11 = str;
                                        jSONObject6 = jSONObject5;
                                        map4 = map2;
                                    }
                                }
                                String strM38165a = c8321vf4.m38165a(strM46702lg);
                                jSONObject7.putOpt("name", strM46702lg);
                                jSONObject7.putOpt("custom_adn_name", strM46713qa);
                                jSONObject7.putOpt(str8, Integer.valueOf(c9711fo.m46719td()));
                                jSONObject7.putOpt(str9, Integer.valueOf(c9711fo.m46732ww()));
                                jSONObject7.putOpt("discount", c9711fo.m46710p());
                                jSONObject7.putOpt(str10, c9711fo.m46694h());
                                jSONObject7.putOpt(str7, c9711fo.m46698jq());
                                jSONObject7.putOpt("sub_adType", Integer.valueOf(c9711fo.m46729w()));
                                str3 = str4;
                                try {
                                    jSONObject7.putOpt(str3, strM38165a);
                                    if (c9711fo.m46685f()) {
                                        C9716vf c9716vfM41457a = C8155a.m36855a().m41457a(strM46702lg);
                                        if (c9716vfM41457a != null) {
                                            jSONObject7.putOpt("app_id", c9716vfM41457a.m46777a());
                                        }
                                    } else if (c9716vfM41519vf2 != null) {
                                        jSONObject7.putOpt("app_id", c9716vfM41519vf2.m46777a());
                                    }
                                    if (!C9121z.m42840vf().m42846t(c10105a.mo49178c(), c9711fo.m46698jq())) {
                                        Pair<String, String> pairM42847vf = C9121z.m42840vf().m42847vf(c10105a.mo49178c(), c9711fo.m46698jq());
                                        if (pairM42847vf != null) {
                                            jSONObject7.putOpt("mediation_req_type", Integer.valueOf(z ? 2 : 3));
                                            jSONObject7.putOpt("media_req_type", 2);
                                            C7341a c7341a = new C7341a(41041, C7303vf.m30599vf(41041), (String) pairM42847vf.second, (String) pairM42847vf.first);
                                            jSONObject7.putOpt("error_code", Integer.valueOf(c7341a.f30746vf));
                                            JSONObject jSONObject9 = new JSONObject();
                                            jSONObject9.putOpt("error_code", Integer.valueOf(c7341a.f30746vf));
                                            jSONObject9.putOpt(MUSAppMonitor.ERROR_MSG, c7341a.f30742a);
                                            jSONObject9.putOpt("block_show_count", c7341a.m31005vf());
                                            jSONObject9.putOpt("adn_rit_show_rule_id", c7341a.m31004a());
                                            jSONObject7.putOpt("log_extra", jSONObject9);
                                        }
                                    } else if (!C9115l.m42801vf().m42807t(c10105a.mo49178c(), c9711fo.m46698jq()) && (c9111gM42806dt = C9115l.m42801vf().m42806dt(c10105a.mo49178c(), c9711fo.m46698jq())) != null) {
                                        jSONObject7.putOpt("mediation_req_type", Integer.valueOf(z ? 2 : 3));
                                        jSONObject7.putOpt("media_req_type", 2);
                                        String strM30599vf = C7303vf.m30599vf(41042);
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(C9115l.m42801vf().m42808vf(c10105a.mo49178c(), c9711fo.m46698jq()));
                                        C7342t c7342t = new C7342t(41042, strM30599vf, sb.toString(), c9111gM42806dt.m42758fo());
                                        jSONObject7.putOpt("error_code", Integer.valueOf(c7342t.f30746vf));
                                        JSONObject jSONObject10 = new JSONObject();
                                        jSONObject10.putOpt("error_code", Integer.valueOf(c7342t.f30746vf));
                                        jSONObject10.putOpt(MUSAppMonitor.ERROR_MSG, c7342t.f30742a);
                                        jSONObject10.putOpt("block_pacing", c7342t.m31007vf());
                                        jSONObject10.putOpt("adn_rit_show_rule_id", c7342t.m31006a());
                                        jSONObject7.putOpt("log_extra", jSONObject10);
                                    }
                                    jSONArray = jSONArray3;
                                } catch (Throwable th9) {
                                    th = th9;
                                    jSONArray = jSONArray3;
                                    C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                    if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                    }
                                    i5 = i3 + 1;
                                    c8321vf4 = this;
                                    c10105a2 = c10105a;
                                    list3 = list;
                                    jSONArray4 = jSONArray;
                                    str12 = str3;
                                    str11 = str;
                                    jSONObject6 = jSONObject5;
                                    map4 = map2;
                                }
                                try {
                                    jSONArray.put(jSONObject7);
                                } catch (Throwable th10) {
                                    th = th10;
                                    C8651a.m40003dt(MediationConstant.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + strM46702lg + "]-error:" + th.toString());
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                i4 = i5;
                            }
                            if (!MediationConstant.ADN_PANGLE.equals(strM46702lg)) {
                                z4 = true;
                            }
                        }
                        i5 = i3 + 1;
                        c8321vf4 = this;
                        c10105a2 = c10105a;
                        list3 = list;
                        jSONArray4 = jSONArray;
                        str12 = str3;
                        str11 = str;
                        jSONObject6 = jSONObject5;
                        map4 = map2;
                    }
                    i3 = i5;
                    map2 = map4;
                    jSONArray = jSONArray4;
                    str3 = str12;
                    jSONObject5 = jSONObject6;
                    i5 = i3 + 1;
                    c8321vf4 = this;
                    c10105a2 = c10105a;
                    list3 = list;
                    jSONArray4 = jSONArray;
                    str12 = str3;
                    str11 = str;
                    jSONObject6 = jSONObject5;
                    map4 = map2;
                } catch (Exception e3) {
                    e = e3;
                    c8321vf3 = c8321vf4;
                    jSONObject4 = jSONObject6;
                }
            }
            jSONObject4 = jSONObject6;
            try {
                jSONObject4.putOpt("bidders", jSONArray4);
                if (z4) {
                    c8321vf3 = this;
                } else {
                    c8321vf3 = this;
                    try {
                        jSONObject4.putOpt("bid_request", c8321vf3.m38178vf(c10105a));
                        c8321vf3 = c8321vf3;
                    } catch (Exception e4) {
                        e = e4;
                        z3 = z4;
                        c8321vf = c8321vf3;
                        jSONObject2 = jSONObject4;
                        C8651a.m40000a("tt_server_bidding", "ServerBiddingHelper#serverBiddingRequest getParam() error:" + e.toString());
                        c8321vf2 = c8321vf;
                        jSONObject3 = jSONObject2;
                    }
                }
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("group_type", c9709a.m46597g());
                jSONObject11.put("primerit_req_type", i);
                jSONObject11.put("req_type", c10105a.mo49181dt());
                jSONObject11.put("ad_type", c10105a.mo49221tn());
                jSONObject11.putOpt("waterfall_extra", c10105a.m49196jr());
                if (c10105a.mo49192i() != 2 || list.size() <= 0) {
                    i2 = 0;
                } else {
                    jSONObject11.put("if_test", c10105a.mo49192i());
                    i2 = 0;
                    jSONObject11.put("expect_winner", list.get(0).m46702lg());
                }
                C9424dt.m44995vf(c9709a.m46597g(), c10105a.mo49178c(), jSONObject11);
                Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
                if (mapMo49233xj != null) {
                    try {
                        obj = mapMo49233xj.get(MediationConstant.PANGLE_VID);
                    } catch (Throwable th12) {
                        th = th12;
                    }
                    if (obj instanceof int[]) {
                        iArr2 = (int[]) obj;
                        if (iArr2 != null && iArr2.length > 0) {
                            strM43595vf = C9242qa.m43595vf(iArr2);
                            if (!TextUtils.isEmpty(strM43595vf)) {
                                jSONObject11.put("external_vid", strM43595vf);
                            }
                        }
                        jSONObject4.putOpt("bid_request_ext", jSONObject11);
                        JSONArray jSONArray6 = new JSONArray();
                        if (!C9244td.m43603vf(list2)) {
                            for (AbstractC10288t abstractC10288t : list2) {
                                if (abstractC10288t != null) {
                                    JSONObject jSONObject12 = new JSONObject();
                                    String adNetWorkName = abstractC10288t.getAdNetWorkName();
                                    jSONObject12.put("name", adNetWorkName);
                                    if (abstractC10288t.isCustomAd()) {
                                        c9716vfM41519vf = C8155a.m36855a().m41457a(adNetWorkName);
                                    } else {
                                        c9716vfM41519vf = C8155a.m36855a().m41519vf(adNetWorkName);
                                    }
                                    if (c9716vfM41519vf != null) {
                                        jSONObject12.putOpt("app_id", c9716vfM41519vf.m46777a());
                                    }
                                    jSONObject12.put("slot_id", abstractC10288t.getAdNetworkSlotId());
                                    str2 = str;
                                    jSONObject12.put(str2, abstractC10288t.getAdNetworkSlotType());
                                    jSONObject12.put("level_tag", abstractC10288t.getLevelTag());
                                    jSONObject12.put("load_sort", abstractC10288t.getLoadSort());
                                    jSONObject12.put("show_sort", abstractC10288t.getShowSort());
                                    jSONObject12.put("exchange_rate", abstractC10288t.getExchangeRate());
                                    if (!TextUtils.isEmpty(abstractC10288t.getReqId())) {
                                        jSONObject12.put("req_id", abstractC10288t.getReqId());
                                    }
                                    jSONObject12.put("cpm", String.valueOf(abstractC10288t.getCpm()));
                                    jSONArray6.put(jSONObject12);
                                } else {
                                    str2 = str;
                                }
                                str = str2;
                            }
                            jSONObject4.putOpt("non_server_bidding_results", jSONArray6);
                        }
                        z3 = z4;
                        c8321vf2 = c8321vf3;
                        jSONObject3 = jSONObject4;
                    } else {
                        if (obj instanceof Integer[]) {
                            Integer[] numArr = (Integer[]) obj;
                            int[] iArr3 = new int[numArr.length];
                            while (i2 < numArr.length) {
                                try {
                                    iArr3[i2] = numArr[i2].intValue();
                                    i2++;
                                } catch (Throwable th13) {
                                    th = th13;
                                    iArr = iArr3;
                                    C8826qa.m41139vf(th);
                                }
                            }
                            iArr = iArr3;
                        }
                        iArr2 = iArr;
                        if (iArr2 != null) {
                            strM43595vf = C9242qa.m43595vf(iArr2);
                            if (!TextUtils.isEmpty(strM43595vf)) {
                            }
                        }
                        jSONObject4.putOpt("bid_request_ext", jSONObject11);
                        JSONArray jSONArray62 = new JSONArray();
                        if (!C9244td.m43603vf(list2)) {
                        }
                        z3 = z4;
                        c8321vf2 = c8321vf3;
                        jSONObject3 = jSONObject4;
                    }
                } else {
                    iArr2 = iArr;
                    if (iArr2 != null) {
                    }
                    jSONObject4.putOpt("bid_request_ext", jSONObject11);
                    JSONArray jSONArray622 = new JSONArray();
                    if (!C9244td.m43603vf(list2)) {
                    }
                    z3 = z4;
                    c8321vf2 = c8321vf3;
                    jSONObject3 = jSONObject4;
                }
            } catch (Exception e5) {
                e = e5;
                c8321vf3 = this;
            }
        } catch (Exception e6) {
            e = e6;
            c8321vf = c8321vf4;
            jSONObject2 = jSONObject6;
            z3 = false;
        }
        C7006w.m26946vf(jSONObject, "0-param_end", j);
        return c8321vf2.m38177vf(jSONObject3, z3, z2);
    }

    /* JADX INFO: renamed from: vf */
    private String m38174vf(C10105a c10105a, C9711fo c9711fo) {
        String strMo49223vf = c10105a != null ? c10105a.mo49223vf() : null;
        if (c9711fo == null) {
            return strMo49223vf;
        }
        return (strMo49223vf + "_") + c9711fo.m46698jq();
    }

    /* JADX INFO: renamed from: vf */
    private String m38177vf(JSONObject jSONObject, boolean z, boolean z2) {
        if (!z2) {
            if (jSONObject == null) {
                return null;
            }
            try {
                jSONObject.putOpt("token_type", Integer.valueOf(z ? 1 : 0));
            } catch (Exception unused) {
            }
            return jSONObject.toString();
        }
        JSONObject jSONObjectM43558vf = C9238n.m43558vf(jSONObject);
        if (jSONObjectM43558vf == null) {
            return null;
        }
        try {
            jSONObjectM43558vf.putOpt("token_type", Integer.valueOf(z ? 1 : 0));
        } catch (Exception unused2) {
        }
        return jSONObjectM43558vf.toString();
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m38178vf(C10105a c10105a) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", c10105a.mo49223vf());
            jSONObject.put("ad_sdk_version", C10287a.m50322a());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            jSONObject.put("source_type", "app");
            jSONObject.put("app", m38169t());
            JSONObject jSONObjectM43566vf = C9239ot.m43566vf(C8155a.getContext());
            if (jSONObjectM43566vf != null && c10105a.mo49190gn() > 0) {
                jSONObjectM43566vf.put(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, c10105a.mo49190gn());
            }
            jSONObject.put("device", jSONObjectM43566vf);
            jSONObject.put("ua", C10287a.f46706vf);
            jSONObject.put(TbAuthConstants.f4322IP, C11143tn.m54635vf());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(m38167a(c10105a));
            jSONObject.put("adslots", jSONArray);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, jCurrentTimeMillis);
            String strConcat = "";
            if (c10105a.mo49178c() != null && c10105a.mo49223vf() != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(c10105a.mo49178c()).concat(c10105a.mo49223vf());
            }
            jSONObject.put("req_sign", C9251z.m43641vf(strConcat));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m38167a(C10105a c10105a) {
        JSONObject jSONObject = new JSONObject();
        try {
            int iMo49221tn = c10105a.mo49221tn();
            jSONObject.put("id", c10105a.mo49178c());
            jSONObject.put("adtype", iMo49221tn);
            jSONObject.put("pos", m38171vf(iMo49221tn));
            if (C9414td.f41929dt < 7500) {
                m38186vf(jSONObject, "accepted_size", c10105a.mo49179cp(), c10105a.mo49210p());
            } else {
                m38186vf(jSONObject, "accepted_size", C7301i.m30561vf(C8155a.getContext(), c10105a.mo49197ju()), C7301i.m30561vf(C8155a.getContext(), c10105a.mo49191h()));
            }
            jSONObject.put("is_support_dpl", c10105a.mo49212pw());
            int iMo49184e = c10105a.mo49184e();
            int i = 1;
            if (iMo49184e <= 0) {
                iMo49184e = 1;
            }
            if (iMo49184e > 3) {
                iMo49184e = 3;
            }
            if (iMo49221tn != 7 && iMo49221tn != 8) {
                i = iMo49184e;
            }
            jSONObject.put("ad_count", i);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private void m38186vf(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m38168a(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", C9238n.m43555vf());
            jSONObject.put("version_code", C9238n.m43548a());
            jSONObject.put("version", C9238n.m43553t());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private void m38170t(JSONObject jSONObject) {
        if (C9247w.m43622vf(C8155a.getContext()) != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("latitude", r0.f41035vf);
                jSONObject2.put("longitude", r0.f41034a);
                jSONObject.put("geo", jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m38165a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            C9508vf c9508vfM44026vf = C9318vf.m44026vf(str);
            if (c9508vfM44026vf != null) {
                return c9508vfM44026vf.getNetworkSdkVersion();
            }
            InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str);
            if (interfaceC9133dtM44000vf == null) {
                return null;
            }
            return interfaceC9133dtM44000vf.getNetworkSdkVersion();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            C8651a.m40003dt("TTMediationSDK_SDK_Init", "GDT SDK 初始化失败。。 e=" + th.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m38169t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", C8157vf.m36867l().m36892ju());
            jSONObject.put("name", C8157vf.m36867l().m36911tn());
            m38168a(jSONObject);
            m38170t(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
