package com.byazt.p254ad;

import android.text.TextUtils;
import com.byazt.p296cc.C7329vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p530mv.C8998vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p616qu.C9669vf;
import com.byazt.p629rj.C9764a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10558a;
import com.byazt.pto.C9521a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.ad.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, 16})
public class C6963vf {

    /* JADX INFO: renamed from: vf */
    public static final LinkedList<String> f28135vf = new LinkedList<>();

    /* JADX INFO: renamed from: a */
    public static final LinkedList<String> f28128a = new LinkedList<>();

    /* JADX INFO: renamed from: t */
    public static final LinkedList<String> f28134t = new LinkedList<>();

    /* JADX INFO: renamed from: dt */
    public static final LinkedList<String> f28129dt = new LinkedList<>();

    /* JADX INFO: renamed from: i */
    public static final Map<String, Integer> f28132i = new HashMap();

    /* JADX INFO: renamed from: w */
    public static String f28136w = "upload_init";

    /* JADX INFO: renamed from: mj */
    public static int f28133mj = 0;

    /* JADX INFO: renamed from: y */
    public static int f28137y = 0;

    /* JADX INFO: renamed from: g */
    public static AtomicLong f28131g = new AtomicLong();

    /* JADX INFO: renamed from: fo */
    public static AtomicLong f28130fo = new AtomicLong();

    /* JADX INFO: renamed from: t */
    public static boolean m26556t(String str) {
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m26575vf(int i) {
        return i == 72 || i == 71;
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized int m26557vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Map<String, Integer> map = f28132i;
        Integer num = map.get(str);
        if (num == null) {
            map.put(str, 1);
            return 1;
        }
        int iIntValue = num.intValue() + 1;
        map.put(str, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m26537a(String str) {
        StringBuilder sb;
        try {
            LinkedList<String> linkedList = f28135vf;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            sb = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: dt */
    private static synchronized String m26542dt(String str) {
        StringBuilder sb;
        try {
            LinkedList<String> linkedList = f28128a;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            sb = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    private static synchronized String m26547i(String str) {
        StringBuilder sb;
        try {
            LinkedList<String> linkedList = f28134t;
            if (linkedList.size() >= 10) {
                linkedList.removeFirst();
                linkedList.add(str);
            } else {
                linkedList.add(str);
            }
            sb = new StringBuilder();
            Iterator<String> it = linkedList.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static synchronized String m26534a() {
        StringBuilder sb;
        try {
            sb = new StringBuilder();
            Iterator<String> it = f28129dt.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: w */
    private static synchronized void m26579w(String str) {
        LinkedList<String> linkedList = f28129dt;
        if (linkedList.size() >= 10) {
            linkedList.removeFirst();
            linkedList.add(str);
        } else {
            linkedList.add(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m26562vf(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a == null || interfaceC7873a.mo34749mj() == null || m26539a(interfaceC7877i) || m26544dt(interfaceC7877i)) {
            return null;
        }
        if (interfaceC7873a.mo34740a() == 3) {
            return interfaceC7873a.mo34749mj().optString("event");
        }
        return interfaceC7873a.mo34749mj().optString("label");
    }

    /* JADX INFO: renamed from: a */
    public static String m26536a(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a == null || interfaceC7873a.mo34749mj() == null || m26539a(interfaceC7877i) || m26544dt(interfaceC7877i)) {
            return null;
        }
        return interfaceC7873a.mo34749mj().optString("type");
    }

    /* JADX INFO: renamed from: t */
    public static String m26553t(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i != null && interfaceC7877i.mo34785dt() != null && interfaceC7877i.mo34785dt().mo34775vf()) {
            String strM26562vf = m26562vf(interfaceC7873a, interfaceC7877i);
            if (TextUtils.isEmpty(strM26562vf)) {
                if (TextUtils.isEmpty(m26536a(interfaceC7873a, interfaceC7877i))) {
                    return null;
                }
                return "type:" + m26536a(interfaceC7873a, interfaceC7877i);
            }
            return "label:" + strM26562vf;
        }
        return "";
    }

    /* JADX INFO: renamed from: dt */
    public static String m26541dt(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a != null && interfaceC7873a.mo34749mj() != null && interfaceC7873a.mo34745dt() == 1) {
            JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
            String strOptString = jSONObjectMo34749mj.optString("event_extra");
            String strOptString2 = jSONObjectMo34749mj.optString(PluginConstants.KEY_PLUGIN_VERSION);
            try {
                return new JSONObject(strOptString).optInt("stats_index") + "_" + strOptString2;
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return BiddingConst.ADN_ID.OTHER;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26571vf(List<InterfaceC7873a> list, String str) {
        InterfaceC7873a interfaceC7873a;
        JSONObject jSONObjectMo34749mj;
        JSONObject jSONObjectMo34749mj2;
        if (list != null) {
            try {
                if (list.isEmpty() || (interfaceC7873a = list.get(0)) == null) {
                    return;
                }
                byte bMo34745dt = interfaceC7873a.mo34745dt();
                if (bMo34745dt == 0) {
                    long jIncrementAndGet = f28131g.incrementAndGet();
                    for (InterfaceC7873a interfaceC7873a2 : list) {
                        if (interfaceC7873a2 != null && (jSONObjectMo34749mj = interfaceC7873a2.mo34749mj()) != null) {
                            String strOptString = jSONObjectMo34749mj.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                            if (!TextUtils.isEmpty(strOptString)) {
                                jSONObjectMo34749mj.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, m26563vf(strOptString, jIncrementAndGet));
                            }
                        }
                    }
                    return;
                }
                if (bMo34745dt != 1) {
                    return;
                }
                long jIncrementAndGet2 = f28130fo.incrementAndGet();
                for (InterfaceC7873a interfaceC7873a3 : list) {
                    if (interfaceC7873a3 != null && (jSONObjectMo34749mj2 = interfaceC7873a3.mo34749mj()) != null) {
                        String strOptString2 = jSONObjectMo34749mj2.optString("event_extra");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            jSONObjectMo34749mj2.put("event_extra", m26563vf(strOptString2, jIncrementAndGet2));
                        }
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m26563vf(String str, long j) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(DBHelpTool.RecordEntry.COLUMN_UPLOAD_COUNT, j);
            jSONObject.put("upload_ts", System.currentTimeMillis());
            return jSONObject.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: i */
    public static synchronized int m26546i(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a != null) {
            if (interfaceC7873a.mo34749mj() != null) {
                try {
                    return new JSONObject(interfaceC7873a.mo34749mj().optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA)).optInt("sdk_event_self_count");
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    return 0;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static String m26564vf(JSONObject jSONObject, InterfaceC7877i interfaceC7877i) {
        if (jSONObject != null && !m26539a(interfaceC7877i) && !m26544dt(interfaceC7877i)) {
            String strOptString = jSONObject.optString("log_extra");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    return new JSONObject(strOptString).optString("rit");
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: w */
    public static String m26578w(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7873a != null && interfaceC7873a.mo34749mj() != null && !m26539a(interfaceC7877i) && !m26544dt(interfaceC7877i)) {
            String strOptString = interfaceC7873a.mo34749mj().optString("log_extra");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    return new JSONObject(strOptString).optString("req_id");
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26569vf(List<InterfaceC7873a> list, InterfaceC7877i interfaceC7877i) {
        try {
            if (interfaceC7877i.mo34785dt().mo34771t()) {
                for (InterfaceC7873a interfaceC7873a : list) {
                    if (interfaceC7873a != null && interfaceC7873a.mo34747g() != 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - interfaceC7873a.mo34747g();
                        C7329vf c7329vf = C10558a.f48140vf;
                        c7329vf.m30942y().incrementAndGet();
                        c7329vf.m30919ju().getAndAdd(jCurrentTimeMillis);
                        interfaceC7873a.mo34751t(System.currentTimeMillis());
                    }
                    if (interfaceC7873a != null) {
                        m26550mj(interfaceC7873a, interfaceC7877i);
                    }
                }
                C7329vf c7329vf2 = C10558a.f48140vf;
                c7329vf2.m30913fo().getAndAdd(list.size());
                c7329vf2.m30927p().getAndAdd(m26558vf(list));
                c7329vf2.m30910e().getAndAdd(m26559vf(list, false));
                c7329vf2.m30929pw().getAndAdd(m26559vf(list, true));
                c7329vf2.m30934td().getAndAdd(m26533a(list, false));
                c7329vf2.m30943yz().getAndAdd(m26533a(list, true));
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m26558vf(List<InterfaceC7873a> list) {
        int i = 0;
        if (list != null && !list.isEmpty()) {
            for (InterfaceC7873a interfaceC7873a : list) {
                if (interfaceC7873a != null && interfaceC7873a.mo34746fo() <= 1) {
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    private static int m26559vf(List<InterfaceC7873a> list, boolean z) {
        int i = 0;
        if (list != null && !list.isEmpty()) {
            for (InterfaceC7873a interfaceC7873a : list) {
                if (interfaceC7873a != null && (!z || interfaceC7873a.mo34746fo() <= 1)) {
                    if (m26576vf(interfaceC7873a)) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    private static int m26533a(List<InterfaceC7873a> list, boolean z) {
        int i = 0;
        if (list != null && !list.isEmpty()) {
            for (InterfaceC7873a interfaceC7873a : list) {
                if (interfaceC7873a != null && (!z || interfaceC7873a.mo34746fo() <= 1)) {
                    if (m26538a(interfaceC7873a)) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m26576vf(InterfaceC7873a interfaceC7873a) {
        if (interfaceC7873a == null) {
            return false;
        }
        try {
            if (interfaceC7873a.mo34745dt() == 0 && interfaceC7873a.mo34749mj() != null) {
                if ("show".equals(interfaceC7873a.mo34749mj().optString("label"))) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26538a(InterfaceC7873a interfaceC7873a) {
        if (interfaceC7873a == null) {
            return false;
        }
        try {
            if (interfaceC7873a.mo34745dt() == 0 && interfaceC7873a.mo34749mj() != null) {
                if ("click".equals(interfaceC7873a.mo34749mj().optString("label"))) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: mj */
    public static void m26550mj(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        try {
            if (interfaceC7873a.mo34745dt() == 0 && interfaceC7877i.mo34785dt() != null && interfaceC7877i.mo34785dt().mo34765h()) {
                JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
                String strM26562vf = m26562vf(interfaceC7873a, interfaceC7877i);
                if (m26556t(strM26562vf)) {
                    return;
                }
                String strOptString = jSONObjectMo34749mj.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    if (TextUtils.isEmpty(jSONObject.optString("will_send_labels"))) {
                        jSONObject.put("will_send_labels", m26547i(strM26562vf));
                        jSONObject.put("send_success_valid_labels", m26534a());
                    }
                    jSONObjectMo34749mj.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("will_send_labels", m26547i(strM26562vf));
                jSONObject2.put("send_success_valid_labels", m26534a());
                jSONObjectMo34749mj.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m26581y(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        if (interfaceC7877i == null || interfaceC7877i.mo34785dt() == null || !interfaceC7877i.mo34785dt().mo34771t()) {
            return;
        }
        try {
            C10558a.f48140vf.m30938vf(System.currentTimeMillis() - interfaceC7873a.mo34759y(), interfaceC7873a);
            interfaceC7873a.mo34743a(System.currentTimeMillis());
            if (interfaceC7873a.mo34745dt() == 0 && interfaceC7877i.mo34785dt() != null && interfaceC7877i.mo34785dt().mo34765h()) {
                String strM26562vf = m26562vf(interfaceC7873a, interfaceC7877i);
                if (m26556t(strM26562vf)) {
                    return;
                }
                JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
                String strOptString = interfaceC7873a.mo34749mj().optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    if (TextUtils.isEmpty(jSONObject.optString("save_success_labels"))) {
                        jSONObject.put("save_success_labels", m26542dt(strM26562vf));
                    }
                    jSONObjectMo34749mj.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("save_success_labels", m26542dt(strM26562vf));
                jSONObjectMo34749mj.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m26577vf(InterfaceC7877i interfaceC7877i) {
        return interfaceC7877i != null && TextUtils.equals(interfaceC7877i.mo34788i(), Common.csjStr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26539a(InterfaceC7877i interfaceC7877i) {
        return interfaceC7877i != null && TextUtils.equals(interfaceC7877i.mo34788i(), "csj_mediation");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m26555t(InterfaceC7877i interfaceC7877i) {
        return interfaceC7877i != null && TextUtils.equals(interfaceC7877i.mo34788i(), MediationConstant.ADN_PANGLE);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m26544dt(InterfaceC7877i interfaceC7877i) {
        return interfaceC7877i != null && TextUtils.equals(interfaceC7877i.mo34788i(), "pgl_mediation");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m26549i(InterfaceC7877i interfaceC7877i) {
        return m26577vf(interfaceC7877i) || m26555t(interfaceC7877i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26573vf(JSONObject jSONObject, C9669vf c9669vf, InterfaceC7877i interfaceC7877i, int i) {
        InterfaceC7874dt interfaceC7874dtMo34785dt;
        if (interfaceC7877i != null && (interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt()) != null && interfaceC7874dtMo34785dt.mo34775vf() && m26549i(interfaceC7877i)) {
            jSONObject.optString("label");
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26568vf(List<InterfaceC7873a> list, int i, String str, InterfaceC7877i interfaceC7877i) {
        InterfaceC7874dt interfaceC7874dtMo34785dt;
        if (interfaceC7877i == null || (interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt()) == null || !interfaceC7874dtMo34785dt.mo34775vf() || list == null || m26539a(interfaceC7877i) || m26544dt(interfaceC7877i)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (InterfaceC7873a interfaceC7873a : list) {
            if (interfaceC7873a.mo34745dt() == 0) {
                JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
                String strM26562vf = m26562vf(interfaceC7873a, interfaceC7877i);
                if (interfaceC7873a.mo34740a() == 3) {
                    if (jSONObjectMo34749mj != null) {
                        strM26562vf = jSONObjectMo34749mj.optString("event");
                    }
                    sb.append(" [v3:");
                    sb.append(strM26562vf);
                    sb.append("] ");
                } else {
                    long jM26560vf = m26560vf(interfaceC7877i, interfaceC7873a);
                    int iM26546i = m26546i(interfaceC7873a, interfaceC7877i);
                    sb.append(" [");
                    sb.append(jM26560vf);
                    sb.append("_");
                    sb.append(strM26562vf);
                    if (iM26546i == 0) {
                        sb.append("] ");
                    } else {
                        sb.append("_");
                        sb.append(iM26546i);
                        sb.append("] ");
                    }
                }
                z = true;
            } else if (interfaceC7873a.mo34745dt() == 1) {
                String strM26536a = m26536a(interfaceC7873a, interfaceC7877i);
                String strM26541dt = m26541dt(interfaceC7873a, interfaceC7877i);
                sb.append(" [");
                sb.append(strM26541dt);
                sb.append("_");
                sb.append(strM26536a);
                sb.append("] ");
            }
        }
        if (z) {
            C6962t.m26523a("_upload", "ads:" + ((Object) sb) + m26535a(i) + SymbolExpUtil.SYMBOL_COMMA + str + ",total:" + list.size(), interfaceC7877i);
            return;
        }
        C6962t.m26523a("_upload", "stats:" + ((Object) sb) + m26535a(i) + SymbolExpUtil.SYMBOL_COMMA + str + ",total:" + list.size(), interfaceC7877i);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m26554t(InterfaceC7873a interfaceC7873a) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 0 && interfaceC7873a.mo34748i() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m26540a(List<InterfaceC7873a> list, InterfaceC7877i interfaceC7877i) {
        InterfaceC7873a interfaceC7873a;
        return (list == null || list.size() == 0 || (interfaceC7873a = list.get(0)) == null || interfaceC7873a.mo34745dt() != 0 || !m26577vf(interfaceC7877i)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m26545g(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 0 && m26577vf(interfaceC7877i);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m26543dt(InterfaceC7873a interfaceC7873a) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 3 && interfaceC7873a.mo34748i() == 2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m26548i(InterfaceC7873a interfaceC7873a) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 0 && interfaceC7873a.mo34748i() == 2;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m26580w(InterfaceC7873a interfaceC7873a) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 1 && interfaceC7873a.mo34748i() == 2;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m26551mj(InterfaceC7873a interfaceC7873a) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 1 && interfaceC7873a.mo34748i() == 3;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m26582y(InterfaceC7873a interfaceC7873a) {
        return interfaceC7873a != null && interfaceC7873a.mo34745dt() == 2 && interfaceC7873a.mo34748i() == 3;
    }

    /* JADX INFO: renamed from: a */
    public static String m26535a(int i) {
        switch (i) {
            case 71:
                return "flush once";
            case 72:
                return "flush memory db";
            case 73:
                return "flush memory";
            case 74:
                return "new event";
            case 75:
            default:
                return "default";
            case 76:
                return "empty message";
            case 77:
                return "net error";
            case 78:
                return "direct upload";
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m26567vf(InterfaceC7873a interfaceC7873a, String str, InterfaceC7874dt interfaceC7874dt, InterfaceC7877i interfaceC7877i) {
        String strM26562vf = m26562vf(interfaceC7873a, interfaceC7877i);
        if (m26556t(strM26562vf)) {
            return;
        }
        String strM26578w = m26578w(interfaceC7873a, interfaceC7877i);
        if (interfaceC7873a.mo34745dt() == 0 && interfaceC7874dt.mo34765h()) {
            m26579w(strM26562vf + "_" + strM26578w + "_" + str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m26560vf(InterfaceC7877i interfaceC7877i, InterfaceC7873a interfaceC7873a) {
        if (interfaceC7873a != null && interfaceC7873a.mo34749mj() != null) {
            try {
                return new JSONObject(interfaceC7873a.mo34749mj().optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA)).optLong("sdk_event_index");
            } catch (Exception e) {
                C6962t.m26526t(e.getMessage(), interfaceC7877i);
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26574vf(boolean z, int i, String str, String str2, int i2, String str3) {
        f28133mj++;
        if (z) {
            f28137y++;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("suc", z);
            jSONObject.put("scnt", f28137y);
            jSONObject.put("acnt", f28133mj);
            jSONObject.put("code", i);
            jSONObject.put("reqid", str2);
            jSONObject.put("len:", i2);
            jSONObject.put("rit", str3);
            jSONObject.put("msg", str);
            InterfaceC7874dt interfaceC7874dtMo34801dt = C8998vf.m42104a(Common.csjStr).mo34801dt();
            if (interfaceC7874dtMo34801dt != null) {
                jSONObject.put("url", interfaceC7874dtMo34801dt.mo34768l().mo34856w());
            } else {
                jSONObject.put("url", "emptyurl");
            }
            f28136w = jSONObject.toString();
        } catch (Exception unused) {
            f28136w = "unknown_json";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m26561vf() {
        return f28136w;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26566vf(InterfaceC7873a interfaceC7873a, InterfaceC7877i interfaceC7877i, String str) {
        InterfaceC7874dt interfaceC7874dtMo34801dt;
        if (m26539a(interfaceC7877i) || interfaceC7877i == null || m26544dt(interfaceC7877i) || (interfaceC7874dtMo34801dt = C8998vf.m42104a(interfaceC7877i.mo34788i()).mo34801dt()) == null || !interfaceC7874dtMo34801dt.mo34775vf()) {
            return;
        }
        if (!TextUtils.isEmpty(m26536a(interfaceC7873a, interfaceC7877i))) {
            m26541dt(interfaceC7873a, interfaceC7877i);
        }
        if (TextUtils.isEmpty(m26562vf(interfaceC7873a, interfaceC7877i))) {
            return;
        }
        m26560vf(interfaceC7877i, interfaceC7873a);
    }

    /* JADX INFO: renamed from: vf */
    public static void m26570vf(List<InterfaceC7873a> list, InterfaceC7877i interfaceC7877i, String str) {
        if (interfaceC7877i == null) {
            return;
        }
        try {
            InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
            if (interfaceC7874dtMo34785dt == null || !interfaceC7874dtMo34785dt.mo34775vf()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (InterfaceC7873a interfaceC7873a : list) {
                if (interfaceC7873a.mo34745dt() == 1) {
                    sb.append(m26536a(interfaceC7873a, interfaceC7877i));
                    sb.append("_");
                    sb.append(m26541dt(interfaceC7873a, interfaceC7877i));
                    sb.append("; ");
                } else if (interfaceC7873a.mo34745dt() == 0) {
                    if (interfaceC7873a.mo34740a() == 3) {
                        if (interfaceC7873a.mo34749mj() != null) {
                            sb.append(interfaceC7873a.mo34749mj().optString("event"));
                            long jM26560vf = m26560vf(interfaceC7877i, interfaceC7873a);
                            if (jM26560vf != 0) {
                                sb.append("_");
                                sb.append(jM26560vf);
                            }
                            sb.append("; ");
                        } else {
                            C6962t.m26523a("_delete", "v3_error", interfaceC7877i);
                        }
                    } else {
                        sb.append(m26562vf(interfaceC7873a, interfaceC7877i));
                        long jM26560vf2 = m26560vf(interfaceC7877i, interfaceC7873a);
                        if (jM26560vf2 != 0) {
                            sb.append("_");
                            sb.append(jM26560vf2);
                        }
                        sb.append("; ");
                    }
                }
            }
            sb.append("]");
            sb.append(" total:" + list.size());
            sb.append(" table:" + str);
            C6962t.m26523a("_remove", sb.toString(), interfaceC7877i);
        } catch (Exception e) {
            C6962t.m26527t("_delete error", e.getMessage(), interfaceC7877i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m26565vf(int i, List<InterfaceC7873a> list, long j, InterfaceC7877i interfaceC7877i, C9521a c9521a, C9764a c9764a) {
        InterfaceC7873a interfaceC7873a;
        if (interfaceC7877i != null) {
            try {
                if (interfaceC7877i.mo34785dt().mo34771t()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    if (i == 200) {
                        C7329vf c7329vf = C10558a.f48140vf;
                        c7329vf.m30928po().getAndAdd(jCurrentTimeMillis);
                        c7329vf.m30941xj().incrementAndGet();
                        c7329vf.m30907cp().getAndAdd(list.size());
                        c7329vf.m30940ww().getAndAdd(m26559vf(list, false));
                        c7329vf.m30922mg().getAndAdd(m26533a(list, false));
                        c7329vf.m30917i().getAndAdd(list.size());
                        return;
                    }
                    C6962t.m26526t("-------AdThread code is " + i + " error  ------------", interfaceC7877i);
                    byte bMo34745dt = -1;
                    if (i == -1) {
                        C7329vf c7329vf2 = C10558a.f48140vf;
                        c7329vf2.m30931r().getAndAdd(list.size());
                        c7329vf2.m30915gn().getAndAdd(m26559vf(list, false));
                        c7329vf2.m30925n().getAndAdd(m26533a(list, false));
                    } else {
                        C10558a.f48140vf.m30923mj().getAndAdd(list.size());
                    }
                    C7329vf c7329vf3 = C10558a.f48140vf;
                    c7329vf3.m30905ab().getAndAdd(jCurrentTimeMillis);
                    c7329vf3.m30912fj().incrementAndGet();
                    if (!list.isEmpty() && (interfaceC7873a = list.get(0)) != null) {
                        bMo34745dt = interfaceC7873a.mo34745dt();
                    }
                    if (c9521a != null) {
                        String str = c9521a.f42752dt;
                        int i2 = c9521a.f42751a;
                        String str2 = c9521a.f42754t;
                        StringBuffer stringBufferM30924mp = c7329vf3.m30924mp();
                        stringBufferM30924mp.append((int) bMo34745dt);
                        stringBufferM30924mp.append("_");
                        stringBufferM30924mp.append(str);
                        stringBufferM30924mp.append("_");
                        stringBufferM30924mp.append(i2);
                        stringBufferM30924mp.append("_");
                        stringBufferM30924mp.append(str2);
                        stringBufferM30924mp.append(TextNode.PADDING_TEXT);
                    } else {
                        StringBuffer stringBufferM30924mp2 = c7329vf3.m30924mp();
                        stringBufferM30924mp2.append((int) bMo34745dt);
                        stringBufferM30924mp2.append("_");
                        stringBufferM30924mp2.append(i);
                        stringBufferM30924mp2.append(TextNode.PADDING_TEXT);
                    }
                    if (c9764a != null) {
                        String strM47074a = c9764a.m47074a();
                        boolean zM47077vf = c9764a.m47077vf();
                        StringBuffer stringBufferM30911f = c7329vf3.m30911f();
                        stringBufferM30911f.append((int) bMo34745dt);
                        stringBufferM30911f.append("_");
                        stringBufferM30911f.append(zM47077vf);
                        stringBufferM30911f.append("_");
                        stringBufferM30911f.append(strM47074a);
                        return;
                    }
                    StringBuffer stringBufferM30911f2 = c7329vf3.m30911f();
                    stringBufferM30911f2.append((int) bMo34745dt);
                    stringBufferM30911f2.append("_ok");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m26552t(List<InterfaceC7873a> list, InterfaceC7877i interfaceC7877i) {
        JSONObject jSONObjectMo34749mj;
        String strOptString;
        if (list != null && list.size() == 1) {
            try {
                InterfaceC7873a interfaceC7873a = list.get(0);
                if (interfaceC7873a != null && interfaceC7873a.mo34748i() == 1 && (jSONObjectMo34749mj = interfaceC7873a.mo34749mj()) != null && interfaceC7873a.mo34745dt() == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectMo34749mj.optJSONObject("params");
                    if (jSONObjectOptJSONObject == null) {
                        strOptString = jSONObjectMo34749mj.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                    } else {
                        strOptString = jSONObjectOptJSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                    }
                    JSONObject jSONObject = new JSONObject(strOptString);
                    int iOptInt = jSONObject.optInt("inner_appid", 0);
                    if (iOptInt != 0) {
                        jSONObject.remove("inner_appid");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectMo34749mj.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                        } else {
                            jSONObjectOptJSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                            jSONObjectMo34749mj.put("params", jSONObjectOptJSONObject);
                        }
                        return iOptInt;
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26572vf(List<InterfaceC7873a> list, String str, InterfaceC7877i interfaceC7877i) {
        try {
            InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
            if (interfaceC7874dtMo34785dt != null && interfaceC7874dtMo34785dt.mo34771t() && list != null && interfaceC7874dtMo34785dt.mo34765h()) {
                for (InterfaceC7873a interfaceC7873a : list) {
                    if (interfaceC7873a != null) {
                        m26567vf(interfaceC7873a, str, interfaceC7874dtMo34785dt, interfaceC7877i);
                    }
                }
            }
        } catch (Exception e) {
            C6962t.m26526t(e.getMessage(), interfaceC7877i);
        }
    }
}
