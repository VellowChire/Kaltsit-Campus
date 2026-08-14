package com.byazt.p271az;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.anythink.core.common.p120g.C4598c;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p595pw.C9530i;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p794yq.C10944h;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11133n;
import com.byazt.p817zn.C11136po;
import com.byazt.xlh.InterfaceC10749i;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.xj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1282})
public class C7123xj {

    /* JADX INFO: renamed from: fo */
    public static boolean f29666fo;

    /* JADX INFO: renamed from: g */
    public static final Set<String> f29667g;

    /* JADX INFO: renamed from: i */
    public static final Set<String> f29668i;

    /* JADX INFO: renamed from: l */
    public static volatile boolean f29669l;

    /* JADX INFO: renamed from: mj */
    public static final Set<String> f29670mj;

    /* JADX INFO: renamed from: vf */
    public static final Set<String> f29672vf;

    /* JADX INFO: renamed from: w */
    public static final Set<String> f29673w;

    /* JADX INFO: renamed from: y */
    public static final Set<String> f29674y;

    /* JADX INFO: renamed from: z */
    public static final Map<String, String> f29675z;

    /* JADX INFO: renamed from: a */
    public int f29676a;

    /* JADX INFO: renamed from: t */
    public static final Set<String> f29671t = new HashSet();

    /* JADX INFO: renamed from: dt */
    public static final Set<String> f29665dt = new CopyOnWriteArraySet();

    static {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        f29668i = copyOnWriteArraySet;
        f29673w = new CopyOnWriteArraySet();
        f29670mj = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        f29674y = copyOnWriteArraySet2;
        f29667g = new CopyOnWriteArraySet();
        f29666fo = false;
        f29675z = new HashMap();
        f29672vf = new CopyOnWriteArraySet();
        f29669l = false;
        copyOnWriteArraySet2.addAll(Arrays.asList(".*thefatherofsalmon\\.com.*@3", ".*qallzmx\\.quicklyopen\\.com.*@3", ".*fastappjump-drcn\\.hispace\\.hicloud\\.com.*@3", ".*fastappjump-drcn\\.hispace\\.dbankcloud\\.cn.*@3"));
        copyOnWriteArraySet.addAll(Arrays.asList("^hap://app", "^hwfastapp://", ".*thefatherofsalmon\\.com.*", ".*qallzmx\\.quicklyopen\\.com.*", ".*fastappjump-drcn\\.hispace\\.hicloud\\.com.*", ".*fastappjump-drcn\\.hispace\\.dbankcloud\\.cn.*"));
    }

    public C7123xj(JSONObject jSONObject) {
        this.f29676a = jSONObject.optInt("block_auto_open");
    }

    /* JADX INFO: renamed from: vf */
    public void m29012vf(JSONObject jSONObject) {
        try {
            jSONObject.put("block_auto_open", this.f29676a);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28994a(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("turn_up_white_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                f29665dt.clear();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        f29665dt.add(strOptString);
                    }
                }
            }
        } catch (Exception unused) {
        }
        try {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("turn_up_black_list_1");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                f29668i.clear();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        f29668i.add(strOptString2);
                    }
                }
            }
        } catch (Exception unused2) {
        }
        try {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("turn_up_black_list_2");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                f29673w.clear();
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    String strOptString3 = jSONArrayOptJSONArray3.optString(i3);
                    if (!TextUtils.isEmpty(strOptString3)) {
                        f29673w.add(strOptString3);
                    }
                }
            }
        } catch (Exception unused3) {
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("url_report_rule_list");
                if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                    f29670mj.clear();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                        String strOptString4 = jSONArrayOptJSONArray4.optString(i4);
                        if (!TextUtils.isEmpty(strOptString4)) {
                            f29670mj.add(strOptString4);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("net_url_block_list");
                if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
                    f29674y.clear();
                    for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                        String strOptString5 = jSONArrayOptJSONArray5.optString(i5);
                        if (!TextUtils.isEmpty(strOptString5)) {
                            f29674y.add(strOptString5);
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject.optJSONArray("dialog_black_list");
                if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
                    f29667g.clear();
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray6.length(); i6++) {
                        String strOptString6 = jSONArrayOptJSONArray6.optString(i6);
                        if (!TextUtils.isEmpty(strOptString6)) {
                            f29667g.add(strOptString6);
                        }
                    }
                }
            } catch (Exception unused4) {
            }
        }
        f29666fo = true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29003vf(InterfaceC10749i interfaceC10749i) {
        interfaceC10749i.put("turn_up_white_list", f29665dt);
        interfaceC10749i.put("turn_up_black_list_1", f29668i);
        interfaceC10749i.put("turn_up_black_list_2", f29673w);
        interfaceC10749i.put("url_report_rule_list", f29670mj);
        interfaceC10749i.put("net_url_block_list", f29674y);
        interfaceC10749i.put("_turn_up_is_get_list", f29666fo);
        interfaceC10749i.put("dialog_black_list", f29667g);
    }

    /* JADX INFO: renamed from: a */
    public static void m28993a(InterfaceC10749i interfaceC10749i) {
        Set<String> set = f29665dt;
        set.addAll(interfaceC10749i.get("turn_up_white_list", set));
        Set<String> set2 = f29668i;
        set2.addAll(interfaceC10749i.get("turn_up_black_list_1", set2));
        Set<String> set3 = f29673w;
        set3.addAll(interfaceC10749i.get("turn_up_black_list_2", set3));
        Set<String> set4 = f29670mj;
        set4.addAll(interfaceC10749i.get("url_report_rule_list", set4));
        Set<String> set5 = f29674y;
        set5.addAll(interfaceC10749i.get("net_url_block_list", set5));
        f29666fo = interfaceC10749i.get("_turn_up_is_get_list", false);
        Set<String> set6 = f29667g;
        set6.addAll(interfaceC10749i.get("dialog_black_list", set6));
    }

    /* JADX INFO: renamed from: vf */
    public static int m28998vf(C7088k c7088k) {
        C7123xj c7123xjM28503xg;
        if (c7088k == null || (c7123xjM28503xg = c7088k.m28503xg()) == null) {
            return 0;
        }
        return c7123xjM28503xg.f29676a;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29005vf(WebView webView, AtomicInteger atomicInteger, C9397gn c9397gn, String str, boolean z, boolean z2) {
        if (!str.startsWith("bytedance") && !str.startsWith("nativeapp") && !str.startsWith("bds")) {
            if (!C11136po.m54574vf(str, atomicInteger) && m29006vf(webView, atomicInteger, str, true)) {
                return true;
            }
            if (c9397gn == null || !TextUtils.isEmpty(m28991a(str, f29671t)) || !TextUtils.isEmpty(m28991a(str, f29665dt))) {
                return false;
            }
            String strM28991a = m28991a(str, f29670mj);
            if (!TextUtils.isEmpty(strM28991a)) {
                m28992a(c9397gn.m44626y(), str, strM28991a);
            }
            String strM28999vf = m28999vf(str, c9397gn.m44544i(z2), z, z2);
            if (!TextUtils.isEmpty(strM28999vf) && f29666fo) {
                m29002vf(c9397gn.m44626y(), str, strM28999vf);
            }
            if (!TextUtils.isEmpty(strM28999vf)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m29006vf(WebView webView, AtomicInteger atomicInteger, String str, boolean z) {
        if (TextUtils.isEmpty(str) || webView == null) {
            return false;
        }
        final String[] strArr = {""};
        try {
            final String path = Uri.parse(str).getPath();
            Map<String, String> map = f29675z;
            if (map.containsKey(path)) {
                return m29008vf(atomicInteger, map.get(path), str, webView, z);
            }
            if (!f29669l) {
                for (String str2 : C11133n.m54445vf("cloud_path_check_res").get("cloud_path_check_res", new HashSet())) {
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COMMA);
                        f29675z.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
                Map<String, String> map2 = f29675z;
                if (map2.containsKey(path)) {
                    return m29008vf(atomicInteger, map2.get(path), str, webView, z);
                }
            }
            C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
            c10338iM53991a.m50510vf(Uri.parse("https://scc.bytedance.com/scc_sdk/url_scan_v4").buildUpon().appendQueryParameter(oO00OOOo.OooO0OO, "1181").appendQueryParameter("device_platform", "android").appendQueryParameter("device_id", C11128lg.m54407vf()).appendQueryParameter("scc_mode", AtomString.ATOM_raw).appendQueryParameter("scc_from", "App").toString());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, System.currentTimeMillis());
            jSONObject.put("scene", "common");
            jSONObject.put("url", str);
            jSONObject.put("extra", "");
            c10338iM53991a.m50523vf(jSONObject);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.az.xj.1
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    try {
                        strArr[0] = new JSONObject(c11065a.m53978i()).optJSONObject("data").optString("label");
                        if (TextUtils.isEmpty(strArr[0])) {
                            return;
                        }
                        if (C7123xj.f29675z.size() > 1000) {
                            Iterator it = C7123xj.f29675z.entrySet().iterator();
                            for (int i = 0; i < 200; i++) {
                                it.next();
                                it.remove();
                            }
                        }
                        C7123xj.f29675z.put(path, strArr[0]);
                        if (!C7123xj.f29669l) {
                            boolean unused = C7123xj.f29669l = true;
                            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.az.xj.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951iM54445vf = C11133n.m54445vf("cloud_path_check_res");
                                    interfaceSharedPreferencesC9951iM54445vf.clear();
                                    HashSet hashSet = new HashSet();
                                    for (Map.Entry entry : C7123xj.f29675z.entrySet()) {
                                        hashSet.add(((String) entry.getKey()) + SymbolExpUtil.SYMBOL_COMMA + ((String) entry.getValue()));
                                    }
                                    interfaceSharedPreferencesC9951iM54445vf.put("cloud_path_check_res", hashSet);
                                    boolean unused2 = C7123xj.f29669l = false;
                                }
                            }, C4598c.f12292a);
                        }
                    } catch (Throwable unused2) {
                    }
                    countDownLatch.countDown();
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
            return m29008vf(atomicInteger, strArr[0], str, webView, z);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: vf */
    private static boolean m29008vf(AtomicInteger atomicInteger, String str, String str2, WebView webView, boolean z) {
        String str3;
        if (webView == null || TextUtils.isEmpty(str) || atomicInteger == null) {
            return false;
        }
        if (atomicInteger.get() == 1) {
            return true;
        }
        switch (str.hashCode()) {
            case -284840886:
                str3 = "unknown";
                str.equals(str3);
                break;
            case 3181155:
                str3 = AtomString.ATOM_EXT_gray;
                str.equals(str3);
                break;
            case 93818879:
                if (str.equals(AtomString.ATOM_EXT_black)) {
                    atomicInteger.set(1);
                    C11124i.m54381vf(webView.getContext(), (String) null, true, (C11124i.vf) null);
                }
                break;
            case 113101865:
                str3 = AtomString.ATOM_EXT_white;
                str.equals(str3);
                break;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29004vf(WebView webView, AtomicInteger atomicInteger, C9397gn c9397gn, WebResourceRequest webResourceRequest, boolean z, boolean z2) {
        Uri url;
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
            return false;
        }
        return m29005vf(webView, atomicInteger, c9397gn, url.toString(), z, z2);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m29007vf(final C9397gn c9397gn, final int i, final String str) {
        final String strM28991a = m28991a(str, f29667g);
        boolean z = (f29666fo && TextUtils.isEmpty(strM28991a)) ? false : true;
        final boolean z2 = z;
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.xj.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("url", str);
                    jSONObject.putOpt("type", Integer.valueOf(i));
                    jSONObject.putOpt("is_block", Boolean.valueOf(z2));
                    jSONObject.putOpt("is_get_setting", Boolean.valueOf(C7123xj.f29666fo));
                    jSONObject.putOpt("pattern", strM28991a);
                    jSONObject.putOpt("customer_id", C11136po.m54502h(c9397gn.m44626y()));
                    return C10935a.m53374a().m53397vf("stats_dialog_report_rule").m53401y(c9397gn.m44626y().mo28488w_()).m53378a(jSONObject.toString());
                } catch (Throwable unused) {
                    return C10935a.m53374a();
                }
            }
        }, "stats_dialog_report_rule");
        return z;
    }

    /* JADX INFO: renamed from: vf */
    private static String m28999vf(String str, int i, boolean z, boolean z2) {
        boolean z3 = (!z2 || str.startsWith("http://") || str.startsWith("https://")) ? false : true;
        if (i == 1) {
            if (f29666fo) {
                return m28991a(str, f29673w);
            }
            return null;
        }
        if (i == 2) {
            if (!f29666fo) {
                if (z) {
                    return "local://no-setting";
                }
                return null;
            }
            if (z3) {
                return "local://short-internal";
            }
            String strM28991a = m28991a(str, f29668i);
            if (!TextUtils.isEmpty(strM28991a)) {
                return strM28991a;
            }
            String strM28991a2 = m28991a(str, f29673w);
            if (TextUtils.isEmpty(strM28991a2)) {
                return null;
            }
            return strM28991a2;
        }
        if (i != 3) {
            return null;
        }
        if (z || !f29666fo) {
            return "local://preload-setting:" + f29666fo;
        }
        if (z3) {
            return "local://short-internal";
        }
        String strM28991a3 = m28991a(str, f29668i);
        if (!TextUtils.isEmpty(strM28991a3)) {
            return strM28991a3;
        }
        String strM28991a4 = m28991a(str, f29673w);
        if (TextUtils.isEmpty(strM28991a4)) {
            return null;
        }
        return strM28991a4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m28991a(String str, Set<String> set) {
        if (str == null) {
            return null;
        }
        try {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2) && Pattern.compile(str2).matcher(str).find()) {
                    return str2;
                }
            }
            return null;
        } catch (Exception e) {
            C8826qa.m41125dt("JumpModel", e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29002vf(final C7088k c7088k, final String str, final String str2) {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.xj.3
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(oO00OOOo.OooO0OO, c7088k.mo28335p());
                jSONObject2.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
                jSONObject2.put("req_id", c7088k.mo28151cp());
                jSONObject2.put("customer_id", C11136po.m54502h(c7088k));
                jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, jSONObject2.toString());
                jSONObject.putOpt("pattern", str2);
                return C10935a.m53374a().m53397vf("stats_block_report").m53401y(c7088k.mo28488w_()).m53378a(jSONObject.toString());
            }
        }, "stats_block_report");
    }

    /* JADX INFO: renamed from: a */
    public static void m28992a(final C7088k c7088k, final String str, final String str2) {
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.xj.4
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(oO00OOOo.OooO0OO, c7088k.mo28335p());
                jSONObject2.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
                jSONObject2.put("req_id", c7088k.mo28151cp());
                jSONObject2.put("customer_id", C11136po.m54502h(c7088k));
                jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, jSONObject2.toString());
                jSONObject.putOpt("pattern", str2);
                return C10935a.m53374a().m53397vf("stats_url_report_rule").m53401y(c7088k.mo28488w_()).m53378a(jSONObject.toString());
            }
        }, "stats_url_report_rule");
    }

    /* JADX INFO: renamed from: vf */
    public static Set<String> m29001vf() {
        return f29674y;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7893g m28990a() {
        return new InterfaceC7893g() { // from class: com.byazt.az.xj.5
            @Override // com.byazt.p378fv.InterfaceC7893g
            /* JADX INFO: renamed from: vf */
            public AbstractC7901qa mo29013vf(InterfaceC7893g.vf vfVar) throws IOException {
                String str;
                AbstractC7901qa abstractC7901qaMo34910vf = vfVar.mo34910vf(vfVar.mo34909vf());
                String str2 = "";
                final String strMo34996vf = abstractC7901qaMo34910vf.mo34996vf("csj-location-record", "");
                final String strMo34996vf2 = abstractC7901qaMo34910vf.mo34996vf("csj-source-from", "");
                final String strMo34996vf3 = abstractC7901qaMo34910vf.mo34996vf("csj-extra-info", "");
                if (abstractC7901qaMo34910vf.mo34993t() == 8848) {
                    final String strMo34991i = abstractC7901qaMo34910vf.mo34991i();
                    C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.xj.5.1
                        @Override // com.byazt.p331dq.InterfaceC7545vf
                        /* JADX INFO: renamed from: vf */
                        public InterfaceC10936vf mo27576vf() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("url", strMo34991i);
                            jSONObject.putOpt("sourceFrom", strMo34996vf2);
                            jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, strMo34996vf3);
                            return C10935a.m53374a().m53397vf("stats_net_block_url").m53378a(jSONObject.toString());
                        }
                    }, "stats_net_block_url");
                }
                int i = 0;
                try {
                    String[] strArrM29010vf = C7123xj.m29010vf(strMo34996vf);
                    if (strArrM29010vf == null || strArrM29010vf.length <= 1) {
                        str = "";
                    } else {
                        String str3 = strArrM29010vf[0];
                        try {
                            str = strArrM29010vf[strArrM29010vf.length - 1];
                            str2 = str3;
                        } catch (Exception unused) {
                            str = "";
                            str2 = str3;
                        }
                    }
                    try {
                        i = Integer.parseInt(strMo34996vf2);
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    str = "";
                }
                final String str4 = str2;
                final String str5 = str;
                if (TextUtils.isEmpty(strMo34996vf) || i == 0 || !TextUtils.isEmpty(C7123xj.m28991a(str4, C7123xj.f29665dt))) {
                    return abstractC7901qaMo34910vf;
                }
                C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.xj.5.2
                    @Override // com.byazt.p331dq.InterfaceC7545vf
                    /* JADX INFO: renamed from: vf */
                    public InterfaceC10936vf mo27576vf() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("url", strMo34996vf);
                        jSONObject.putOpt("sourceFrom", strMo34996vf2);
                        jSONObject.putOpt("sourceUrl", str4);
                        jSONObject.putOpt("destUrl", str5);
                        jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, strMo34996vf3);
                        return C10935a.m53374a().m53397vf("stats_net_locations_url").m53378a(jSONObject.toString());
                    }
                }, "stats_net_locations_url");
                return abstractC7901qaMo34910vf;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m29010vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.substring(1, str.length() - 1).split(SymbolExpUtil.SYMBOL_COMMA);
    }
}
