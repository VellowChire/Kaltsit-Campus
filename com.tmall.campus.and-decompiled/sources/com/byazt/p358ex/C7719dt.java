package com.byazt.p358ex;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p256af.C6967i;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10944h;
import com.byazt.rfk.AbstractC9745vf;
import com.byazt.rfk.C9747y;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.taobao.android.sopatch.common.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ex.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1288, 71})
public class C7719dt {

    /* JADX INFO: renamed from: vf */
    public static String f32918vf = "tt_csj_node_line_detail";

    /* JADX INFO: renamed from: vf */
    public static void m33705vf(String str, String str2) {
        C8826qa.m41136vf("Tme_node_line", "remove_n_l  key:" + str);
        m33691a(str2).remove(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m33706vf(String str, String str2, String str3) {
        C8826qa.m41136vf("Tme_node_line", "save_n_l key:" + str);
        m33691a(str3).put(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m33704vf(String str) {
        C8826qa.m41136vf("Tme_node_line", "report_n_l_start");
        InterfaceC10751t interfaceC10751tM33691a = m33691a(str);
        Map all = interfaceC10751tM33691a.getAll();
        if (all == null || all.isEmpty()) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "n_l_map.size:" + all.size());
        for (String str2 : all.keySet()) {
            Object obj = all.get(str2);
            if (str2 != null && (str2.startsWith("key_tt_csj_node_line_") || str2.startsWith("key_tt_csj_other_node_line_"))) {
                if (obj instanceof String) {
                    m33699t((String) obj, str);
                }
                interfaceC10751tM33691a.remove(str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC10751t m33691a(String str) {
        return C10726dt.m52709vf(str, f32918vf);
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m33694a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                C8826qa.m41136vf("Tme_node_line", "report_app_exit_start lifecycleId：" + str2);
                InterfaceC10751t interfaceC10751tM26608a = C6967i.m26608a(str);
                if (interfaceC10751tM26608a == null) {
                    return null;
                }
                String str3 = interfaceC10751tM26608a.get(C7721vf.m33714vf("app") + str2, "");
                if (TextUtils.isEmpty(str3)) {
                    return null;
                }
                return new JSONObject(str3);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private static void m33699t(String str, String str2) {
        String str3;
        JSONObject jSONObjectM33694a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String strOptString = jSONObject.optString("node_line_name");
            final String strOptString2 = jSONObject.optString("lifecycle_id");
            final int iOptInt = jSONObject.optInt("video_type", -1);
            final int iOptInt2 = jSONObject.optInt(C4582g.a.f12060l, -1);
            final String strOptString3 = jSONObject.optString("ad_load_id");
            final String strOptString4 = jSONObject.optString("ad_show_id");
            final String strOptString5 = jSONObject.optString("node_line_version");
            final int iOptInt3 = jSONObject.optInt("unexpected_type");
            final int iOptInt4 = jSONObject.optInt("bidding_type");
            String strOptString6 = jSONObject.optString("node_line");
            final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("node_line_detail");
            if (!"app_node_line".equals(strOptString) || TextUtils.isEmpty(strOptString6) || strOptString6.contains("0504") || jSONArrayOptJSONArray == null || (jSONObjectM33694a = m33694a(str2, strOptString2)) == null) {
                str3 = strOptString6;
            } else {
                str3 = strOptString6 + "0504";
                jSONArrayOptJSONArray.put(jSONObjectM33694a);
            }
            final String strOptString7 = jSONObject.optString("creative_id");
            final String strOptString8 = jSONObject.optString("req_id");
            final String strOptString9 = jSONObject.optString("extra");
            final int iOptInt5 = jSONObject.optInt("ad_type");
            final String strOptString10 = jSONObject.optString("rit");
            final String strOptString11 = jSONObject.optString("ad_info");
            long jOptLong = jSONObject.optLong(TimeDisplaySetting.TIME_DISPLAY_SETTING);
            final boolean zOptBoolean = jSONObject.optBoolean("need_node_line_detail");
            final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("key_element_info");
            final JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("no_action_array");
            final JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("motion_info");
            final String strOptString12 = jSONObject.optString("style_id");
            final int iOptInt6 = jSONObject.optInt("style_category");
            final int iOptInt7 = jSONObject.optInt("component_type");
            final int iOptInt8 = jSONObject.optInt("render_sequence");
            final int iOptInt9 = jSONObject.optInt("display_area");
            final JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("container_rect");
            final JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("image_rect");
            final JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("video_rect");
            final int iOptInt10 = jSONObject.optInt("image_mode");
            final String str4 = str3;
            C10944h.m53426vf().m53467vf(jOptLong, strOptString, new InterfaceC7545vf() { // from class: com.byazt.ex.dt.1
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        if (!TextUtils.isEmpty(strOptString2)) {
                            jSONObject2.putOpt("lifecycle_id", strOptString2);
                        }
                        if (!TextUtils.isEmpty(strOptString3)) {
                            jSONObject2.putOpt("ad_load_id", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            jSONObject2.putOpt("ad_show_id", strOptString4);
                        }
                        int i = iOptInt;
                        if (i > 0) {
                            jSONObject2.putOpt("video_type", Integer.valueOf(i));
                        }
                        int i2 = iOptInt2;
                        if (i2 > 0) {
                            jSONObject2.putOpt(C4582g.a.f12060l, Integer.valueOf(i2));
                        }
                        jSONObject2.putOpt("key_element_info", jSONObjectOptJSONObject);
                        jSONObject2.putOpt("no_action_array", jSONArrayOptJSONArray2);
                        jSONObject2.putOpt("motion_info", jSONObjectOptJSONObject2);
                        jSONObject2.putOpt("bidding_type", Integer.valueOf(iOptInt4));
                        jSONObject2.putOpt("is_from_cache", 1);
                        jSONObject2.putOpt("node_line_version", strOptString5);
                        jSONObject2.putOpt("unexpected_type", Integer.valueOf(iOptInt3));
                        jSONObject2.putOpt("node_line", str4);
                        if (zOptBoolean) {
                            jSONObject2.putOpt("node_line_detail", jSONArrayOptJSONArray);
                        }
                        if ("easy_play_node_line".equals(strOptString)) {
                            if (!TextUtils.isEmpty(strOptString12)) {
                                jSONObject2.putOpt("style_id", strOptString12);
                            }
                            jSONObject2.putOpt("style_category", Integer.valueOf(iOptInt6));
                            jSONObject2.putOpt("component_type", Integer.valueOf(iOptInt7));
                            jSONObject2.putOpt("render_sequence", Integer.valueOf(iOptInt8));
                            jSONObject2.putOpt("display_area", Integer.valueOf(iOptInt9));
                        }
                        if ("view_node_line".equals(strOptString)) {
                            jSONObject2.putOpt("container_rect", jSONObjectOptJSONObject3);
                            jSONObject2.putOpt("image_rect", jSONObjectOptJSONObject4);
                            jSONObject2.putOpt("video_rect", jSONObjectOptJSONObject5);
                            int i3 = iOptInt10;
                            if (i3 > 0) {
                                jSONObject2.putOpt("image_mode", Integer.valueOf(i3));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    return C10935a.m53374a().m53379dt(strOptString7).m53399w(strOptString8).m53401y(strOptString9).m53395vf(iOptInt5).m53393t(strOptString10).m53383g(strOptString11).m53378a(jSONObject2.toString());
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33707vf(final List<C7718a> list, final AbstractC9745vf abstractC9745vf, String str, final JSONObject jSONObject) {
        if (abstractC9745vf == null || jSONObject == null) {
            return;
        }
        C8826qa.m41136vf("Tme_node_line", "send_n_l_event");
        C10944h.m53426vf().m53467vf(System.currentTimeMillis() / 1000, str, new InterfaceC7545vf() { // from class: com.byazt.ex.dt.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                boolean zM52244dl = C9390c.m44357a().m52244dl();
                try {
                    jSONObject.putOpt("bidding_type", Integer.valueOf(C7719dt.m33700vf(abstractC9745vf)));
                    jSONObject.putOpt("node_line_version", "1.0.0");
                    jSONObject.putOpt("unexpected_type", Integer.valueOf(abstractC9745vf.f43821fo));
                    jSONObject.putOpt("node_line", C7719dt.m33703vf((List<C7718a>) list));
                    if (zM52244dl) {
                        jSONObject.putOpt("node_line_detail", C7719dt.m33693a((List<C7718a>) list));
                    }
                } catch (Throwable unused) {
                }
                C10935a<C10935a> c10935aM53374a = C10935a.m53374a();
                C7088k c7088k = abstractC9745vf.f43822g;
                if (c7088k != null) {
                    c10935aM53374a = c10935aM53374a.m53379dt(c7088k.mo28171dt()).m53399w(abstractC9745vf.f43822g.mo28151cp()).m53401y(abstractC9745vf.f43822g.mo28488w_()).m53383g(abstractC9745vf.f43822g.m28300mi());
                }
                return c10935aM53374a.m53395vf(abstractC9745vf.f43823mj).m53393t(abstractC9745vf.f43825y).m53378a(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static String m33703vf(List<C7718a> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<C7718a> it = list.iterator();
        while (it.hasNext()) {
            sb.append(m33702vf(it.next()));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m33702vf(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        if ("ad_load".equals(c7718a.m33685a())) {
            return m33692a(c7718a);
        }
        if ("ad_show".equals(c7718a.m33685a())) {
            return m33698t(c7718a);
        }
        if ("video".equals(c7718a.m33685a())) {
            return m33695dt(c7718a);
        }
        if (Constants.Stage.DOWNLOAD.equals(c7718a.m33685a())) {
            return m33696i(c7718a);
        }
        if ("app".equals(c7718a.m33685a())) {
            return m33709w(c7718a);
        }
        if ("view".equals(c7718a.m33685a())) {
            return m33697mj(c7718a);
        }
        if (!"easy_play".equals(c7718a.m33685a())) {
            return "";
        }
        return m33710y(c7718a);
    }

    /* JADX INFO: renamed from: a */
    private static String m33692a(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: t */
    private static String m33698t(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: dt */
    private static String m33695dt(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    private static String m33696i(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: w */
    private static String m33709w(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: mj */
    private static String m33697mj(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: y */
    private static String m33710y(C7718a c7718a) {
        if (c7718a == null) {
            return "";
        }
        String strM33689vf = c7718a.m33689vf();
        strM33689vf.hashCode();
        switch (strM33689vf) {
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m33693a(List<C7718a> list) {
        JSONArray jSONArray = new JSONArray();
        for (C7718a c7718a : list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("l_type", c7718a.m33685a());
                jSONObject.putOpt("type", c7718a.m33689vf());
                jSONObject.putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(c7718a.m33688t()));
                if (c7718a.m33686dt() >= 0) {
                    jSONObject.putOpt("source", Integer.valueOf(c7718a.m33686dt()));
                }
                if (c7718a.m33687i() >= 0 && "showed".equals(c7718a.m33689vf())) {
                    boolean z = true;
                    if (c7718a.m33687i() != 1) {
                        z = false;
                    }
                    jSONObject.putOpt("create_show_tracker", Boolean.valueOf(z));
                }
            } catch (Throwable unused) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    public static int m33700vf(AbstractC9745vf abstractC9745vf) {
        C7088k c7088k;
        if (abstractC9745vf != null && (c7088k = abstractC9745vf.f43822g) != null) {
            try {
                Map<String, Object> mapM28372rm = c7088k.m28372rm();
                if (mapM28372rm == null) {
                    return 0;
                }
                Object obj = mapM28372rm.get("sdk_bidding_type");
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33708vf(JSONObject jSONObject, AbstractC9745vf abstractC9745vf, List<C7718a> list, String str) {
        if (jSONObject == null || abstractC9745vf == null || list == null) {
            return;
        }
        try {
            jSONObject.putOpt("node_line_version", "1.0.0");
            jSONObject.putOpt("unexpected_type", Integer.valueOf(abstractC9745vf.f43821fo));
            jSONObject.putOpt("bidding_type", Integer.valueOf(m33700vf(abstractC9745vf)));
            jSONObject.putOpt("node_line", m33703vf(list));
            jSONObject.putOpt("node_line_detail", m33693a(list));
            C7088k c7088k = abstractC9745vf.f43822g;
            if (c7088k != null) {
                jSONObject.putOpt("creative_id", c7088k.mo28171dt());
                jSONObject.putOpt("req_id", abstractC9745vf.f43822g.mo28151cp());
                jSONObject.putOpt("extra", abstractC9745vf.f43822g.mo28488w_());
                jSONObject.putOpt("ad_info", abstractC9745vf.f43822g.m28300mi());
            }
            jSONObject.putOpt("ad_type", Integer.valueOf(abstractC9745vf.f43823mj));
            if (!TextUtils.isEmpty(abstractC9745vf.f43825y)) {
                jSONObject.putOpt("rit", abstractC9745vf.f43825y);
            }
            jSONObject.putOpt(TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(System.currentTimeMillis() / 1000));
            jSONObject.putOpt("need_node_line_detail", Boolean.valueOf(C9390c.m44357a().m52244dl()));
            m33706vf(C7721vf.m33714vf(str) + abstractC9745vf.m46979vf(), jSONObject.toString(), abstractC9745vf.m46978a());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m33701vf(C9747y c9747y) {
        if (c9747y == null) {
            return 0;
        }
        Object objM46981vf = c9747y.m46981vf("source");
        if (objM46981vf instanceof Integer) {
            return ((Integer) objM46981vf).intValue();
        }
        return 0;
    }
}
