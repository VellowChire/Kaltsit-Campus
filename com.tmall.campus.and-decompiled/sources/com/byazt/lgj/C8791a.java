package com.byazt.lgj;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.byazt.bhi.C7233a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7080gt;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p397gs.C8054a;
import com.byazt.p404hb.C8102a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lgj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1531, 63})
public class C8791a {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m40893vf(float f, float f2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", f);
            jSONObject.put("height", f2);
            if (z) {
                jSONObject.put("isLandscape", true);
            }
            return jSONObject;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40895vf(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return null;
        }
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            Context context = C9390c.getContext();
            jSONObject.put("width", C11112ab.m54235dt(context, width) * 1.0f);
            jSONObject.put("height", C11112ab.m54235dt(context, height) * 1.0f);
            return jSONObject;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40896vf(C7088k c7088k) {
        C7080gt c7080gtM28058mj = C7084if.m28058mj(c7088k);
        if (c7080gtM28058mj == null) {
            return null;
        }
        String strM27992dt = c7080gtM28058mj.m27992dt();
        try {
            if (!TextUtils.isEmpty(strM27992dt)) {
                return new JSONObject(strM27992dt);
            }
            String strM29846vf = C7233a.m29839vf().m29846vf("ad", c7080gtM28058mj.m27997vf(), c7080gtM28058mj.m27991a());
            if (!TextUtils.isEmpty(strM29846vf)) {
                return new JSONObject(strM29846vf);
            }
            C8826qa.m41125dt("TemplateUtils", "template is null");
            return null;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40898vf(C7088k c7088k, JSONObject jSONObject, JSONObject jSONObject2, boolean z, String str, boolean z2) {
        JSONObject jSONObjectM28288ll = c7088k.m28288ll();
        try {
            jSONObjectM28288ll.put("xSetting", C9397gn.m44508vf(c7088k, (AtomicBoolean) null));
            jSONObjectM28288ll.put("xAdInfo", m40897vf(c7088k, str));
            JSONObject jSONObject3 = new JSONObject();
            C9397gn.m44512vf(jSONObject3, C11136po.m54586z(c7088k));
            jSONObject3.put("platform", "android");
            jSONObjectM28288ll.put("xAppInfo", jSONObject3);
            jSONObjectM28288ll.put("xCreative", m40889a(c7088k));
            if (jSONObject2 != null) {
                jSONObjectM28288ll.put("xTemplate", jSONObject2);
            }
            if (jSONObject != null) {
                float fOptDouble = (float) jSONObject.optDouble("width");
                float fOptDouble2 = (float) jSONObject.optDouble("height");
                boolean zOptBoolean = jSONObject.optBoolean("isLandscape");
                if (!Float.isNaN(fOptDouble) && !Float.isNaN(fOptDouble2)) {
                    if (z2 && C9390c.m44357a().m52345oy()) {
                        float f = C9390c.getContext().getResources().getDisplayMetrics().density;
                        float f2 = Resources.getSystem().getDisplayMetrics().density;
                        jSONObject.put("width", C11112ab.m54225a(f2, C11112ab.m54262vf(f, fOptDouble)));
                        jSONObject.put("height", C11112ab.m54225a(f2, C11112ab.m54262vf(f, fOptDouble2)));
                    } else {
                        if (!z2 && C9390c.m44357a().m52255eo() && !zOptBoolean) {
                            jSONObject.put("width", Math.min(fOptDouble, C11112ab.m54235dt(C9390c.getContext(), C11112ab.m54234dt(C9390c.getContext()))));
                        }
                        jSONObject.put("height", fOptDouble2);
                    }
                } else {
                    jSONObject.put("width", 0.0d);
                    jSONObject.put("height", 0.0d);
                }
                try {
                    jSONObject.put("render_height_limit", C7084if.m28060vf(c7088k, jSONObject.optInt("width")));
                } catch (JSONException unused) {
                }
                jSONObjectM28288ll.put("xSize", jSONObject);
            }
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            Context context = C9390c.getContext();
            jSONObject5.put("width", C11112ab.m54235dt(context, C11112ab.m54234dt(context)));
            jSONObject5.put("height", C11112ab.m54235dt(context, C11112ab.m54244i(context)));
            jSONObject4.put("screen_size", jSONObject5);
            jSONObject4.put("content_size", jSONObject);
            jSONObject4.put("platform", "android");
            jSONObjectM28288ll.put("xEnvInfo", jSONObject4);
            jSONObjectM28288ll.put("gesture_through_enable", z && C9390c.m44357a().m52219ag());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObjectM28288ll;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40897vf(C7088k c7088k, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strMo28171dt = c7088k.mo28171dt();
            if (!TextUtils.isEmpty(strMo28171dt)) {
                jSONObject.put(InnoMain.INNO_KEY_CID, strMo28171dt);
            }
            String strMo28488w_ = c7088k.mo28488w_();
            if (!TextUtils.isEmpty(strMo28488w_)) {
                jSONObject.put("log_extra", strMo28488w_);
            }
            String strM54545tn = C11136po.m54545tn(c7088k);
            if (!TextUtils.isEmpty(strM54545tn)) {
                jSONObject.put("download_url", strM54545tn);
            }
            jSONObject.put("isDirectDownload", c7088k.m28140bp());
            jSONObject.put("dynamic_configs", c7088k.mo28352qa());
            if (!TextUtils.isEmpty(str) && str.contains("advance_reward")) {
                jSONObject.put("userData", str);
            }
            if (C7115tn.m28855ju(c7088k)) {
                jSONObject.put("voice_btn_position", C7115tn.m28848cz(c7088k));
            }
            jSONObject.put("if_show_win", c7088k.m28253j());
            String strM28501xc = c7088k.m28501xc();
            if (!TextUtils.isEmpty(strM28501xc) && strM28501xc.contains(SymbolExpUtil.SYMBOL_COMMA)) {
                jSONObject.put("isMultAd", 1);
            }
            jSONObject.put("is_derive_image", C10582vf.m51630dt(c7088k));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40894vf(float f, float f2, boolean z, C7088k c7088k, boolean z2) {
        String strM36057i;
        String strM28028w;
        C8054a c8054aM36392vf;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            if (z2 && C9390c.m44357a().m52345oy()) {
                float f3 = C9390c.getContext().getResources().getDisplayMetrics().density;
                float f4 = Resources.getSystem().getDisplayMetrics().density;
                jSONObject2.put("width", C11112ab.m54225a(f4, C11112ab.m54262vf(f3, f)));
                jSONObject2.put("height", C11112ab.m54225a(f4, C11112ab.m54262vf(f3, f2)));
            } else {
                jSONObject2.put("width", f);
                jSONObject2.put("height", f2);
            }
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put("creative", m40889a(c7088k));
            if (C7084if.m28068w(c7088k) != null) {
                strM36057i = C7084if.m28068w(c7088k).m28018i();
                strM28028w = C7084if.m28068w(c7088k).m28028w();
            } else {
                strM36057i = null;
                strM28028w = null;
            }
            if (TextUtils.isEmpty(strM36057i)) {
                strM36057i = (C7084if.m28068w(c7088k) == null || (c8054aM36392vf = C8102a.m36392vf(C7084if.m28068w(c7088k).m28010a())) == null) ? null : c8054aM36392vf.m36057i();
            }
            jSONObject.put("template_Plugin", strM36057i);
            jSONObject.put("diff_template_Plugin", strM28028w);
            jSONObject.put("dynamic_configs", c7088k.mo28352qa());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m40899vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m40889a(C7088k c7088k) {
        int[] iArrM28715i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", c7088k.m28526yr());
            if (c7088k.m28385su() != null) {
                jSONObject.put(RemoteMessageConst.Notification.ICON, c7088k.m28385su().m28759vf());
            }
            JSONArray jSONArray = new JSONArray();
            if (c7088k.m28346pv() != null) {
                for (int i = 0; i < c7088k.m28346pv().size(); i++) {
                    C7109r c7109r = c7088k.m28346pv().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", c7109r.m28758t());
                    jSONObject2.put("width", c7109r.m28752a());
                    jSONObject2.put("url", c7109r.m28759vf());
                    jSONObject2.put("image_key", c7109r.m28757mj());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", c7088k.m28539zc());
            jSONObject.put("interaction_type", c7088k.mo28209g());
            jSONObject.put("is_compliance_template", m40892t(c7088k));
            jSONObject.put("title", c7088k.mo28422v_());
            jSONObject.put("description", c7088k.m28345pr());
            jSONObject.put("source", c7088k.m28340pe());
            if (c7088k.mo28284lg() != null) {
                jSONObject.put("comment_num", c7088k.mo28284lg().m28047w());
                jSONObject.put("score", c7088k.mo28284lg().m28039i());
                jSONObject.put("app_size", c7088k.mo28284lg().m28040mj());
                jSONObject.put("app", c7088k.mo28284lg().m28048y());
            }
            if (C7104ox.m28719lg(c7088k) != null) {
                JSONObject jsonObj = C7104ox.m28714h(c7088k).toJsonObj();
                if (c7088k.m28371rl() > 0 && C7104ox.m28720mj(c7088k) > c7088k.m28371rl()) {
                    jsonObj.put("video_duration", c7088k.m28371rl());
                }
                if (C10582vf.m51642vf(c7088k) && (iArrM28715i = C7104ox.m28715i(c7088k)) != null && iArrM28715i.length >= 2 && !C10582vf.m51635mj(c7088k)) {
                    jsonObj.put("cover_width", iArrM28715i[0]);
                    jsonObj.put("cover_height", iArrM28715i[1]);
                }
                C7104ox.m28720mj(c7088k);
                jSONObject.put("video", jsonObj);
            }
            if (C7116u.m28873cz(c7088k)) {
                jSONObject.put("reward_full_play_time", C7116u.m28883lg(c7088k));
                jSONObject.put("reward_full_time_type", 1);
            }
            jSONObject.put("reward_need_click", C7116u.m28893td(c7088k));
            if (C7084if.m28068w(c7088k) != null) {
                jSONObject.put("dynamic_creative", C7084if.m28068w(c7088k).m28022mj());
            }
            jSONObject.put("live_ad", m40901w(c7088k));
            m40900vf(c7088k, jSONObject);
            if (C9285a.m43852vf().m43854a(c7088k)) {
                jSONObject.put("live_interaction_type", 2);
            } else {
                jSONObject.put("live_interaction_type", 1);
            }
            jSONObject.put("adx_name", c7088k.m28404te());
            jSONObject.put("can_show_interactive", c7088k.m28504xi());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    private static JSONObject m40901w(C7088k c7088k) {
        JSONObject jSONObject = new JSONObject();
        if (c7088k != null && C10554vf.m51549vf(c7088k)) {
            try {
                jSONObject.put("live_show_time", C7096mp.m28587a(c7088k));
                jSONObject.put("live_author_nickname", C7096mp.m28596t(c7088k));
                if (C7096mp.m28588dt(c7088k) > 0) {
                    jSONObject.put("live_author_follower_count", C7096mp.m28588dt(c7088k));
                }
                if (C7096mp.m28592i(c7088k) > 0) {
                    jSONObject.put("live_watch_count", C7096mp.m28592i(c7088k));
                }
                jSONObject.put("live_description", C7096mp.m28598w(c7088k));
                jSONObject.put("live_feed_url", C7096mp.m28595mj(c7088k));
                jSONObject.put("live_cover_image_url", C7096mp.m28599y(c7088k));
                jSONObject.put("live_avatar_url", C7096mp.m28590g(c7088k));
                jSONObject.put("live_cover_image_width", C7096mp.m28594l(c7088k));
                jSONObject.put("live_cover_image_height", C7096mp.m28593ju(c7088k));
                jSONObject.put("live_avatar_width", C7096mp.m28589fo(c7088k));
                jSONObject.put("live_avatar_height", C7096mp.m28600z(c7088k));
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private static void m40900vf(C7088k c7088k, JSONObject jSONObject) {
        if (C11136po.m54586z(c7088k) == 7 && C7061b.m27605vf(c7088k)) {
            c7088k.m28206fw().m27609vf(jSONObject);
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m40892t(C7088k c7088k) {
        return c7088k != null && C7063c.m27632l(c7088k) == 2;
    }

    /* JADX INFO: renamed from: dt */
    public static String m40890dt(C7088k c7088k) {
        if (C7084if.m28068w(c7088k) == null) {
            return null;
        }
        return C7084if.m28068w(c7088k).m28010a();
    }

    /* JADX INFO: renamed from: a */
    public static String m40888a(C7088k c7088k, String str) {
        List<C7109r> listM28346pv;
        if (c7088k != null && (listM28346pv = c7088k.m28346pv()) != null && listM28346pv.size() > 0) {
            for (C7109r c7109r : listM28346pv) {
                if (c7109r != null && TextUtils.equals(str, c7109r.m28759vf())) {
                    return c7109r.m28757mj();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static Map<String, String> m40891i(C7088k c7088k) {
        HashMap map = null;
        if (c7088k == null) {
            return null;
        }
        List<C7109r> listM28346pv = c7088k.m28346pv();
        if (listM28346pv != null && listM28346pv.size() > 0) {
            map = new HashMap();
            for (C7109r c7109r : listM28346pv) {
                if (c7109r != null) {
                    map.put(c7109r.m28759vf(), c7109r.m28757mj());
                }
            }
        }
        return map;
    }
}
