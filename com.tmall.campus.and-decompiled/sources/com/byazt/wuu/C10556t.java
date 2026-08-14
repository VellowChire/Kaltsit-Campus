package com.byazt.wuu;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.cxp.C7465w;
import com.byazt.fdf.C7760t;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p399gv.C8064a;
import com.byazt.p462jk.C8528vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p500lg.AbstractC8789vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p516mc.InterfaceC8898dt;
import com.byazt.p516mc.InterfaceC8899i;
import com.byazt.p516mc.InterfaceC8900t;
import com.byazt.p516mc.InterfaceC8902w;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.C10124t;
import com.byazt.p678tk.C10125vf;
import com.byazt.p678tk.EnumC10123a;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10340vf;
import com.byazt.p753wt.C10551a;
import com.byazt.p753wt.C10552vf;
import com.byazt.p763xd.C10674z;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10940a;
import com.byazt.p809zf.C11065a;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.InterfaceC10283vf;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.o0O0o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wuu.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 180, 15})
public class C10556t {

    /* JADX INFO: renamed from: dt */
    public static long f48108dt;

    /* JADX INFO: renamed from: i */
    public static long f48109i;

    /* JADX INFO: renamed from: mj */
    public static String f48110mj;

    /* JADX INFO: renamed from: w */
    public static String f48113w;

    /* JADX INFO: renamed from: vf */
    public static AtomicInteger f48112vf = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static int f48107a = -1;

    /* JADX INFO: renamed from: t */
    public static int f48111t = -1;

    /* JADX INFO: renamed from: y */
    public static volatile int f48114y = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static InterfaceC10749i m51563i(String str) {
        return C10726dt.m52705a(str, "uchain_data");
    }

    /* JADX INFO: renamed from: vf */
    public static void m51583vf(String str, String str2, final String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = "95d9ae8de4e66aaf458fdd49879c67fa";
            str2 = "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/uchain/20108/uchain_dsl.bin";
        }
        f48113w = str;
        f48110mj = str2;
        f48109i = System.currentTimeMillis();
        JSONObject jSONObjectM51553a = m51553a(f48113w, f48110mj, str3);
        if (jSONObjectM51553a != null && jSONObjectM51553a.length() > 0) {
            f48111t = 2;
            long jCurrentTimeMillis = System.currentTimeMillis() - f48109i;
            f48108dt = jCurrentTimeMillis;
            m51554a(f48107a, f48111t, jCurrentTimeMillis);
            m51569t(jSONObjectM51553a);
            return;
        }
        C10340vf c10340vfM53993i = C9530i.m45672vf().m45673a().m53993i();
        if (c10340vfM53993i == null) {
            f48112vf.set(3);
            return;
        }
        c10340vfM53993i.m50510vf(f48110mj);
        final String str4 = f48113w;
        final String str5 = f48110mj;
        c10340vfM53993i.m50526vf(new AbstractC10149vf() { // from class: com.byazt.wuu.t.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                int unused = C10556t.f48111t = 1;
                String unused2 = C10556t.f48113w = str4;
                String unused3 = C10556t.f48110mj = str5;
                if (c11065a != null) {
                    try {
                        if (c11065a.m53977g()) {
                            JSONObject jSONObjectM31841vf = C7465w.m31841vf(c11065a.m53988z(), "uchain_dsl");
                            long unused4 = C10556t.f48108dt = System.currentTimeMillis() - C10556t.f48109i;
                            if (jSONObjectM31841vf != null && jSONObjectM31841vf.length() > 0) {
                                C10556t.m51554a(C10556t.f48107a, C10556t.f48111t, C10556t.f48108dt);
                                C10556t.m51569t(jSONObjectM31841vf);
                                C10556t.m51563i(str3).put(str4, C8831vf.m41160a(jSONObjectM31841vf.toString()));
                                return;
                            }
                            C10556t.m51594w(str3);
                            return;
                        }
                    } catch (Throwable unused5) {
                        C10556t.m51594w(str3);
                        return;
                    }
                }
                C10556t.m51594w(str3);
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                int unused = C10556t.f48111t = 1;
                C10556t.m51594w(str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static void m51594w(String str) {
        f48107a = 100008;
        long jCurrentTimeMillis = System.currentTimeMillis() - f48109i;
        f48108dt = jCurrentTimeMillis;
        m51554a(f48107a, f48111t, jCurrentTimeMillis);
        m51565mj(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m51569t(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            jSONObject = m51567t();
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            f48112vf.set(3);
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("template_info");
        if (jSONObjectOptJSONObject != null) {
            f48114y = jSONObjectOptJSONObject.optInt("version");
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("event_template");
        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() <= 0) {
            f48112vf.set(3);
        } else {
            EnumC10123a.INSTANCE.m49304vf(jSONObjectOptJSONObject2);
            f48112vf.set(2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m51576vf(JSONObject jSONObject) {
        C10124t c10124tM49303vf = EnumC10123a.INSTANCE.m49303vf("clickEvent");
        if (c10124tM49303vf == null) {
            return "";
        }
        ArrayList<C10125vf> arrayList = new ArrayList(c10124tM49303vf.m49314vf().values());
        Collections.sort(arrayList, new Comparator<C10125vf>() { // from class: com.byazt.wuu.t.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int compare(C10125vf c10125vf, C10125vf c10125vf2) {
                return c10125vf.m49318i() - c10125vf2.m49318i();
            }
        });
        for (C10125vf c10125vf : arrayList) {
            if (C10124t.m49307vf(c10125vf.m49320t(), jSONObject, new HashMap())) {
                String strM49315a = c10125vf.m49315a();
                if (TextUtils.isEmpty(strM49315a)) {
                    return "";
                }
                return Uri.parse(strM49315a).getHost();
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static int m51570vf() {
        return f48114y;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51557a() {
        boolean z = m51570vf() >= 3000;
        C8826qa.m41136vf("UChain_utils", "enableUChainModel: " + z);
        return z;
    }

    /* JADX INFO: renamed from: mj */
    private static void m51565mj(String str) {
        String strM52284hb;
        String strM52415wj;
        JSONObject jSONObjectM51553a;
        f48107a = -1;
        C10674z c10674zM44357a = C9390c.m44357a();
        if (c10674zM44357a != null && (jSONObjectM51553a = m51553a((strM52284hb = c10674zM44357a.m52284hb()), (strM52415wj = c10674zM44357a.m52415wj()), str)) != null && jSONObjectM51553a.length() > 0) {
            f48111t = 2;
            f48113w = strM52284hb;
            f48110mj = strM52415wj;
            long jCurrentTimeMillis = System.currentTimeMillis() - f48109i;
            f48108dt = jCurrentTimeMillis;
            m51554a(f48107a, f48111t, jCurrentTimeMillis);
            m51569t(jSONObjectM51553a);
            return;
        }
        JSONObject jSONObjectM51567t = m51567t();
        if (jSONObjectM51567t == null || jSONObjectM51567t.length() <= 0) {
            f48112vf.set(3);
            m51554a(f48107a, f48111t, f48108dt);
            return;
        }
        f48111t = 0;
        f48110mj = "uc_dsl/uc_dsl.bin";
        long jCurrentTimeMillis2 = System.currentTimeMillis() - f48109i;
        f48108dt = jCurrentTimeMillis2;
        m51554a(f48107a, f48111t, jCurrentTimeMillis2);
        m51569t(jSONObjectM51567t);
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m51553a(String str, String str2, String str3) {
        if ((TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str4 = m51563i(str3).get(str, "");
            if (TextUtils.isEmpty(str4)) {
                return null;
            }
            String strM41161t = C8831vf.m41161t(str4);
            f48111t = 2;
            f48113w = str;
            f48110mj = str2;
            return new JSONObject(strM41161t);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m51554a(final int i, final int i2, final long j) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.wuu.t.3
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() {
                JSONObject jSONObject = new JSONObject();
                try {
                    int i3 = i;
                    if (i3 != -1) {
                        jSONObject.put("dsl_error_code", i3);
                    }
                    jSONObject.put("dsl_url", C10556t.f48110mj);
                    jSONObject.put("dsl_md5", C10556t.f48113w);
                    jSONObject.put("dsl_load_type", i2);
                    jSONObject.put("dsl_load_time", j);
                    jSONObject.put("dsl_stats_id", UUID.randomUUID());
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("uchain_stats_tracker").m53378a(jSONObject.toString());
            }
        }, "uchain_stats_tracker", true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m51581vf(C7088k c7088k, Map<String, Object> map, String str, HashMap<String, Object> map2, String str2, HashMap<String, Object> map3, long j) {
        if (f48112vf.get() != 2) {
            f48109i = System.currentTimeMillis();
            m51565mj(c7088k == null ? null : c7088k.m28184el());
        }
        if (c7088k == null) {
            return;
        }
        long jCurrentTimeMillis = j > 0 ? System.currentTimeMillis() - j : -1L;
        JSONObject jSONObjectM28288ll = c7088k.m28288ll();
        try {
            for (Map.Entry<String, Object> entry : map3.entrySet()) {
                jSONObjectM28288ll.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        JSONArray jSONArray = new JSONArray();
        HashMap map4 = new HashMap();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        StringBuilder sb = new StringBuilder("");
        m51586vf(str, jSONObjectM28288ll, map2, new AnonymousClass4(map4, atomicBoolean, jSONArray, sb, c7088k, uuidRandomUUID, str, str2, j, jCurrentTimeMillis), (JSONObject) null);
        if (map != null) {
            map.put("uchain_event_id", uuidRandomUUID);
        }
        if (m51557a()) {
            return;
        }
        C8567dt.m39448a(c7088k, m51572vf(sb.toString(), c7088k));
        m51555a(uuidRandomUUID, str, jSONArray, c7088k, str2, j > 0 ? System.currentTimeMillis() - j : -1L, jCurrentTimeMillis, atomicBoolean.get());
    }

    /* JADX INFO: renamed from: com.byazt.wuu.t$4, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 180, 202})
    public static class AnonymousClass4 implements InterfaceC8900t {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AtomicBoolean f48121a;

        /* JADX INFO: renamed from: dt */
        public final /* synthetic */ StringBuilder f48122dt;

        /* JADX INFO: renamed from: fo */
        public final /* synthetic */ long f48123fo;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ long f48124g;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7088k f48125i;

        /* JADX INFO: renamed from: mj */
        public final /* synthetic */ String f48126mj;

        /* JADX INFO: renamed from: t */
        public final /* synthetic */ JSONArray f48127t;

        /* JADX INFO: renamed from: vf */
        public final /* synthetic */ Map f48128vf;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ UUID f48129w;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f48130y;

        public AnonymousClass4(Map map, AtomicBoolean atomicBoolean, JSONArray jSONArray, StringBuilder sb, C7088k c7088k, UUID uuid, String str, String str2, long j, long j2) {
            this.f48128vf = map;
            this.f48121a = atomicBoolean;
            this.f48127t = jSONArray;
            this.f48122dt = sb;
            this.f48125i = c7088k;
            this.f48129w = uuid;
            this.f48126mj = str;
            this.f48130y = str2;
            this.f48124g = j;
            this.f48123fo = j2;
        }

        @Override // com.byazt.p516mc.InterfaceC8900t
        /* JADX INFO: renamed from: vf */
        public void mo41552vf(C10552vf c10552vf) {
            this.f48128vf.put(c10552vf.m51540y().m49321vf(), Long.valueOf(System.currentTimeMillis()));
            c10552vf.m51534vf(new InterfaceC8898dt() { // from class: com.byazt.wuu.t.4.1
                @Override // com.byazt.p516mc.InterfaceC8898dt
                /* JADX INFO: renamed from: a */
                public InterfaceC8902w mo41547a() {
                    return new InterfaceC8902w() { // from class: com.byazt.wuu.t.4.1.1
                        @Override // com.byazt.p516mc.InterfaceC8902w
                        /* JADX INFO: renamed from: vf */
                        public JSONObject mo41555vf(JSONObject jSONObject, C10552vf c10552vf2) {
                            Map<String, Object> mapM51532vf = c10552vf2.m51532vf();
                            if (mapM51532vf != null) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject();
                                    for (Map.Entry<String, Object> entry : mapM51532vf.entrySet()) {
                                        jSONObject2.put(entry.getKey(), entry.getValue());
                                    }
                                    jSONObject.put("u_context", jSONObject2);
                                } catch (JSONException unused) {
                                }
                            }
                            return jSONObject;
                        }

                        @Override // com.byazt.p516mc.InterfaceC8902w
                        /* JADX INFO: renamed from: vf */
                        public Map<String, Object> mo41554vf(Map<String, Object> map, C10552vf c10552vf2) {
                            return Collections.emptyMap();
                        }

                        @Override // com.byazt.p516mc.InterfaceC8902w
                        /* JADX INFO: renamed from: vf */
                        public String mo41553vf(String str, C10552vf c10552vf2) {
                            return "";
                        }
                    };
                }

                @Override // com.byazt.p516mc.InterfaceC8898dt
                /* JADX INFO: renamed from: t */
                public InterfaceC8899i mo41548t() {
                    return new InterfaceC8899i() { // from class: com.byazt.wuu.t.4.1.2
                        @Override // com.byazt.p516mc.InterfaceC8899i
                        /* JADX INFO: renamed from: vf */
                        public void mo41549vf(C10552vf c10552vf2, Map<String, Object> map) {
                            try {
                                C10125vf c10125vfM51540y = c10552vf2.m51540y();
                                String strM49321vf = c10125vfM51540y.m49321vf();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("event", strM49321vf);
                                jSONObject.put("status", true);
                                Long l = (Long) AnonymousClass4.this.f48128vf.remove(strM49321vf);
                                if (l != null) {
                                    jSONObject.put("duration", System.currentTimeMillis() - l.longValue());
                                }
                                C10556t.m51588vf(map, jSONObject);
                                AnonymousClass4.this.f48121a.set(true);
                                AnonymousClass4.this.f48127t.put(jSONObject);
                                if (TextUtils.isEmpty(c10125vfM51540y.m49315a())) {
                                    return;
                                }
                                AnonymousClass4.this.f48122dt.append(Uri.parse(c10125vfM51540y.m49315a()).getHost());
                            } catch (JSONException e) {
                                C8826qa.m41139vf(e);
                            }
                        }

                        @Override // com.byazt.p516mc.InterfaceC8899i
                        /* JADX INFO: renamed from: vf */
                        public void mo41550vf(C10552vf c10552vf2, Map<String, Object> map, final C9785vf c9785vf) {
                            if (c9785vf != null) {
                                try {
                                    C10556t.m51587vf(map, new AbstractC8789vf() { // from class: com.byazt.wuu.t.4.1.2.1
                                        @Override // com.byazt.p500lg.AbstractC8789vf
                                        /* JADX INFO: renamed from: a */
                                        public String mo40886a() {
                                            return c9785vf.m47163a();
                                        }

                                        @Override // com.byazt.p500lg.AbstractC8789vf
                                        /* JADX INFO: renamed from: vf */
                                        public int mo40887vf() {
                                            return c9785vf.m47164vf();
                                        }
                                    });
                                } catch (JSONException e) {
                                    C8826qa.m41139vf(e);
                                    return;
                                }
                            }
                            String strM49321vf = c10552vf2.m51540y().m49321vf();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("event", strM49321vf);
                            jSONObject.put("status", false);
                            Long l = (Long) AnonymousClass4.this.f48128vf.remove(strM49321vf);
                            if (l != null) {
                                jSONObject.put("duration", System.currentTimeMillis() - l.longValue());
                            }
                            C10556t.m51588vf(map, jSONObject);
                            AnonymousClass4.this.f48127t.put(jSONObject);
                        }
                    };
                }
            });
        }

        @Override // com.byazt.p516mc.InterfaceC8900t
        /* JADX INFO: renamed from: vf */
        public void mo41551vf(C10551a c10551a) {
            if (C10556t.m51557a()) {
                C8567dt.m39448a(this.f48125i, C10556t.m51572vf(this.f48122dt.toString(), this.f48125i));
                C10556t.m51555a(this.f48129w, this.f48126mj, this.f48127t, this.f48125i, this.f48130y, this.f48124g > 0 ? System.currentTimeMillis() - this.f48124g : -1L, this.f48123fo, this.f48121a.get());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m51572vf(String str, C7088k c7088k) {
        int i = 4;
        if (Constants.Stage.DOWNLOAD.equals(str)) {
            String strM28255jc = c7088k.m28255jc();
            if (c7088k.mo28284lg() != null && !TextUtils.isEmpty(c7088k.mo28284lg().m28037dt())) {
                strM28255jc = c7088k.mo28284lg().m28037dt();
            }
            if (C11136po.m54478a(strM28255jc)) {
                return 4;
            }
            i = 2;
            if (TextUtils.isEmpty(c7088k.mo28178e()) && c7088k.m28248in() != 2 && !C8064a.m36146vf(c7088k)) {
                return 1;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m51555a(UUID uuid, String str, JSONArray jSONArray, C7088k c7088k, String str2, long j, long j2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("uchain_event_id", uuid);
            jSONObject.put("pre_uchain", j2);
            jSONObject.put("duration", j);
            jSONObject.put("run_status", z);
            jSONObject.put("version", m51570vf());
            jSONObject.put(str, jSONArray);
            jSONObject.put("slot_type", C11136po.m54586z(c7088k));
            C8567dt.m39456a(c7088k, str2, "uchain_event_tracker", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m51592vf(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("is_feed_register_direct_download");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51558a(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("has_show_dl_factors");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m51567t() {
        try {
            return new JSONObject("{\"template_info\":{\"version\":\"2.1.8\"},\"event_template\":{\"clickEvent\":{\"main\":\"open_sass_live\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"open_sass_live\",\"scheme\":\"uchain://open_sass_live?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&coupon=${coupon}&ec_schema=${ec_schema}&ecom_live_params=${ecom_live_params}&live_interaction_type=${live_interaction_type}&live_room_id=${live_room_id}&deep_link=${deep_link}&landing_type=${landing_type}&saas_info=${saas_info}\",\"priority\":1,\"condition\":\"${coupon!=null || (ec_schema!=null&&ec_schema!='') || (live_room_id!=null&&live_room_id!='')}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"name\":\"open_miniapp\"}]}},{\"name\":\"open_miniapp\",\"scheme\":\"uchain://open_miniapp?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&wc_miniapp_info=${wc_miniapp_info}&target_url=${target_url}\",\"condition\":\"${wc_miniapp_info!=null}\",\"priority\":2,\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"condition\":\"${(is_video_lp==true||if_both_open==1)&&deep_link==null&&ulink==null}\",\"name\":\"open_landing_page\"},{\"condition\":\"${deep_link!=null||ulink!=null||(is_video_lp!=true&&if_both_open==0)}\",\"name\":\"open_scheme\"}]}},{\"name\":\"open_landing_page\",\"scheme\":\"uchain://open_landing_page?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&interaction_type=${interaction_type}&title=${title!=null?title:'广告'}&url=${target_url}&button_text=${button_text!=null?button_text:'立即下载'}&gecko_id=${gecko_id}&block_auto_open=${block_auto_open}&ugeno=${ugeno}&page_render_type=${page_render_type}&session_params=${session_params}&dylite_info=${dylite_info}&filter_words=${filter_words}&video=${video}&app_info=${app}&use_media_video_player=${use_media_video_player}&source=${source}&title=${title}&image_mode=${image_mode}&landing_page_conf=${landing_page_conf}&image=${image}&landing_scroll_percentage=${landing_scroll_percentage}&sdk_derive_info=${sdk_derive_info}&dynamic_join_type=${dynamic_join_type}&audio=${audio}&disable_video_join=${disable_video_join}&disable_top_bar=${disable_top_bar}&disable_rtn_button=${disable_rtn_button}&disable_safe_area=${disable_safe_area}&gnd_prefetch_timing=${gnd_prefetch_timing}&gnd_prefetch_cache_key=${gnd_prefetch_cache_key}&direct_landing_page_info=${direct_landing_page_info}&reward_browse_type=${reward_browse_type}&voice_control=${voice_control}&orientation=${orientation}&video_voice_control=${video_voice_control}&if_lpua_package=${if_lpua_package}\",\"priority\":4,\"condition\":\"${interaction_type==3||ext.interaction_type==3}\",\"params\":{},\"next\":[{\"condition\":\"${if_both_open==1&&(is_video_lp!=true||app.appleid==null||app.appleid=='0')}\",\"name\":\"download\"}],\"callback\":{\"success\":[],\"fail\":[]}},{\"name\":\"open_scheme\",\"scheme\":\"uchain://open_scheme?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&interaction_type=${interaction_type}&deep_link=${deep_link}&ulink=${ulink}&ulink_priority=${ulink_priority}&sub_convert_link=${sub_convert_link}&app_info=${app}&block_auto_open=${block_auto_open}\",\"priority\":3,\"condition\":\"${deep_link!=null||ulink!=null}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"condition\":\"${(deep_link!=null&&deep_link.fallback_type==1)||(deep_link==null&&(interaction_type==3||ext.interaction_type==3))}\",\"name\":\"open_landing_page\"},{\"condition\":\"${(deep_link!=null&&deep_link.fallback_type==2)||(deep_link==null&&(interaction_type==4||ext.interaction_type==4))}\",\"name\":\"download\"}]}},{\"name\":\"download\",\"scheme\":\"uchain://download?ad_id=${ad_id}&ad_info=${ad_info}&log_extra=${ext}&app_info=${app}&download_conf=${download_conf}&appstore_jump_type=${appstore_jump_type}&market_url=${market_url}&download_sdk_conf=${download_sdk_conf}&icon=${icon}&interaction_type=${interaction_type}&skan=${skan}\",\"priority\":5,\"condition\":\"${exist(app.download_url, download_url) != null && exist(app.download_url, download_url) != '' && (interaction_type==4||ext.interaction_type==4)}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[{\"condition\":\"${if_both_open==0}\",\"name\":\"open_landing_page\"}]}}]},\"ugen_view_visibility_tracker\":{\"main\":\"report_event\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"report_event\",\"scheme\":\"uchain://report_event?label=ugen_view_visibility&ad_id=${ad_id}&log_extra=${ext}&ugen_id=${ugen_event_params.ugen_id}&visibility=${ugen_event_params.visibility}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_rate\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=rate&identifier=${ad_info}&rate=1.0\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_pause\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=pause&identifier=${ad_info}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_play\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=play&identifier=${ad_info}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"video_replay\":{\"main\":\"video\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"video\",\"scheme\":\"uchain://video?action=replay&identifier=${ad_info}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"openPolicy\":{\"main\":\"open_policy\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"open_policy\",\"scheme\":\"uchain://open_policy?ad_info=${ad_info}&adx_name=${adx_name}&filter_words=${filter_words}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"continue_watch\":{\"main\":\"reward_continue\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"reward_continue\",\"scheme\":\"uchain://reward_continue\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"exit_watch\":{\"main\":\"close_reward\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"close_reward\",\"scheme\":\"uchain://close_reward\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]},\"reward_again\":{\"main\":\"reward_again\",\"lazyLoad\":\"0\",\"events\":[{\"name\":\"reward_again\",\"scheme\":\"uchain://reward_again?pression_sessions=${play_again.pression_sessions}&play_again_rit=${play_again.play_again_rit}&log_extra=${ext}\",\"params\":{},\"next\":[],\"callback\":{\"success\":[],\"fail\":[]}}]}}}");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51579vf(C7088k c7088k, HashMap<String, Object> map, C7760t c7760t) {
        JSONObject jSONObjectM28288ll;
        C11136po.m54585yz();
        if (c7760t == null || c7088k == null) {
            return;
        }
        String strM34091vf = c7760t.m34091vf("type");
        if (TextUtils.isEmpty(strM34091vf)) {
        }
        jSONObjectM28288ll = c7088k.m28288ll();
        strM34091vf.hashCode();
        switch (strM34091vf) {
            case "1":
                String strM34091vf2 = c7760t.m34091vf("name");
                if (!TextUtils.isEmpty(strM34091vf2)) {
                    m51584vf(strM34091vf2, jSONObjectM28288ll, map);
                    break;
                }
                break;
            case "2":
                String strM34091vf3 = c7760t.m34091vf("data");
                if (!TextUtils.isEmpty(strM34091vf3)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strM34091vf3);
                        m51586vf(jSONObject.keys().next(), jSONObjectM28288ll, map, (InterfaceC8900t) null, jSONObject);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                        return;
                    }
                    break;
                }
                break;
            case "3":
                String strM34091vf4 = c7760t.m34091vf(NativeModel.JSON_KEY_SCHEME);
                if (!TextUtils.isEmpty(strM34091vf4)) {
                    new C10551a.vf(strM34091vf4, 2).m51517vf(jSONObjectM28288ll).m51516vf(map).m51518vf().m51505vf();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51580vf(C7088k c7088k, HashMap<String, Object> map, C11095w.vf vfVar) {
        JSONObject jSONObjectM28288ll;
        C11136po.m54585yz();
        if (vfVar.m54135t() == null || c7088k == null) {
            return;
        }
        Object obj = vfVar.m54135t().get("type");
        String strValueOf = "";
        String strValueOf2 = obj != null ? String.valueOf(obj) : "";
        if (TextUtils.isEmpty(strValueOf2)) {
        }
        jSONObjectM28288ll = c7088k.m28288ll();
        switch (strValueOf2) {
            case "1":
                Object obj2 = vfVar.m54135t().get("name");
                if (obj2 != null) {
                    strValueOf = String.valueOf(obj2);
                }
                if (!TextUtils.isEmpty(strValueOf)) {
                    m51584vf(strValueOf, jSONObjectM28288ll, map);
                    break;
                }
                break;
            case "2":
                Object obj3 = vfVar.m54135t().get("data");
                if (obj3 != null) {
                    strValueOf = String.valueOf(obj3);
                }
                if (!TextUtils.isEmpty(strValueOf)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strValueOf);
                        m51586vf(jSONObject.keys().next(), jSONObjectM28288ll, map, (InterfaceC8900t) null, jSONObject);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                        return;
                    }
                    break;
                }
                break;
            case "3":
                Object obj4 = vfVar.m54135t().get(NativeModel.JSON_KEY_SCHEME);
                if (obj4 != null) {
                    strValueOf = String.valueOf(obj4);
                }
                if (!TextUtils.isEmpty(strValueOf)) {
                    new C10551a.vf(strValueOf, 2).m51517vf(jSONObjectM28288ll).m51516vf(map).m51518vf().m51505vf();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51585vf(String str, JSONObject jSONObject, Map<String, Object> map, final InterfaceC8899i interfaceC8899i) {
        C11136po.m54585yz();
        new C10551a.vf(str, 3).m51517vf(jSONObject).m51516vf(map).m51515vf(new InterfaceC8900t() { // from class: com.byazt.wuu.t.5
            @Override // com.byazt.p516mc.InterfaceC8900t
            /* JADX INFO: renamed from: vf */
            public void mo41551vf(C10551a c10551a) {
            }

            @Override // com.byazt.p516mc.InterfaceC8900t
            /* JADX INFO: renamed from: vf */
            public void mo41552vf(C10552vf c10552vf) {
                c10552vf.m51534vf(new InterfaceC8898dt() { // from class: com.byazt.wuu.t.5.1
                    @Override // com.byazt.p516mc.InterfaceC8898dt
                    /* JADX INFO: renamed from: a */
                    public InterfaceC8902w mo41547a() {
                        return null;
                    }

                    @Override // com.byazt.p516mc.InterfaceC8898dt
                    /* JADX INFO: renamed from: t */
                    public InterfaceC8899i mo41548t() {
                        return interfaceC8899i;
                    }
                });
            }
        }).m51518vf().m51505vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m51582vf(InterfaceC10283vf interfaceC10283vf, JSONObject jSONObject, Map<String, Object> map, Map<String, Object> map2) {
        if (interfaceC10283vf == null || jSONObject == null) {
            return;
        }
        C8528vf c8528vfM39106vf = C8528vf.m39106vf();
        List<String> listM39105a = C8528vf.m39105a(interfaceC10283vf.getClass());
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue() != null) {
                    if (interfaceC10283vf.mo50288vf() != null && interfaceC10283vf.mo50288vf().containsKey(key)) {
                        map4.put(interfaceC10283vf.mo50288vf().get(key), entry.getValue());
                    }
                    map3.put(key, entry.getValue());
                }
            }
        }
        m51591vf(jSONObject, (Map<String, Object>) map4);
        for (String str : listM39105a) {
            if (!TextUtils.isEmpty(str)) {
                map3.put(str, C10557vf.m51597vf(jSONObject, str));
            }
        }
        if (map2 != null) {
            map3.putAll(map2);
        }
        c8528vfM39106vf.m39110vf(interfaceC10283vf, map3);
    }

    /* JADX INFO: renamed from: vf */
    public static void m51591vf(JSONObject jSONObject, Map<String, Object> map) {
        if (jSONObject == null || map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            m51590vf(jSONObject, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m51590vf(JSONObject jSONObject, String str, Object obj) {
        String[] strArrSplit = str.split("\\.");
        for (int i = 0; i < strArrSplit.length - 1; i++) {
            try {
                String str2 = strArrSplit[i];
                if (!jSONObject.has(str2)) {
                    return;
                }
                jSONObject = jSONObject.getJSONObject(str2);
            } catch (Exception unused) {
                return;
            }
        }
        String str3 = strArrSplit[strArrSplit.length - 1];
        if (jSONObject.has(str3)) {
            jSONObject.put(str3, obj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7088k m51574vf(Object obj, Map<String, Object> map) {
        if (obj instanceof C7088k) {
            return (C7088k) obj;
        }
        return m51566t(map);
    }

    /* JADX INFO: renamed from: t */
    private static C7088k m51566t(Map<String, Object> map) {
        if (map == null || !map.containsKey("material_meta")) {
            return null;
        }
        return (C7088k) map.get("material_meta");
    }

    /* JADX INFO: renamed from: vf */
    public static void m51587vf(Map<String, Object> map, AbstractC8789vf abstractC8789vf) {
        if (map != null) {
            map.put(o0O0o.o000o000, Integer.valueOf(abstractC8789vf.mo40887vf()));
            map.put(o0O0o.o000o0O0, abstractC8789vf.mo40886a());
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51588vf(Map<String, Object> map, JSONObject jSONObject) {
        if (map == null || !m51557a()) {
            return;
        }
        try {
            jSONObject.put(o0O0o.o000o000, map.get(o0O0o.o000o000));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51578vf(C7088k c7088k, Context context, String str, Map<String, Object> map, InterfaceC8899i interfaceC8899i) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("material_meta", c7088k);
        map2.put(AtomString.ATOM_EXT_context, context);
        map2.put("event_tag", str);
        map2.put("landing_page_source", Integer.valueOf(C11136po.m54487dt(str)));
        m51585vf("open_landing_page", c7088k.m28288ll(), map2, interfaceC8899i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m51584vf(String str, JSONObject jSONObject, Map<String, Object> map) {
        m51586vf(str, jSONObject, map, (InterfaceC8900t) null, (JSONObject) null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m51586vf(String str, JSONObject jSONObject, Map<String, Object> map, InterfaceC8900t interfaceC8900t, JSONObject jSONObject2) {
        C11136po.m54585yz();
        try {
            jSONObject.put("u_setting", C9390c.m44357a().m52410vz());
        } catch (JSONException unused) {
        }
        new C10551a.vf(str).m51517vf(jSONObject).m51516vf(map).m51515vf(interfaceC8900t).m51514a(jSONObject2).m51518vf().m51505vf();
    }
}
