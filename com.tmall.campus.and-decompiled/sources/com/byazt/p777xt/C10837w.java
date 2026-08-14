package com.byazt.p777xt;

import android.text.TextUtils;
import com.byazt.p265ar.C7038a;
import com.byazt.p265ar.C7039dt;
import com.byazt.p265ar.C7042i;
import com.byazt.p265ar.C7044t;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p777xt.C10833i;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xt.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, 80})
public class C10837w {

    /* JADX INFO: renamed from: mj */
    public static HashMap<String, String> f49359mj;

    /* JADX INFO: renamed from: a */
    public JSONObject f49360a;

    /* JADX INFO: renamed from: dt */
    public vf f49361dt;

    /* JADX INFO: renamed from: i */
    public C10835t f49362i;

    /* JADX INFO: renamed from: t */
    public C7044t f49363t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f49364vf;

    /* JADX INFO: renamed from: w */
    public C7039dt f49365w;

    static {
        HashMap<String, String> map = new HashMap<>();
        f49359mj = map;
        map.put(MediaFormat.KEY_SUBTITLE, "description");
        f49359mj.put("source", "source|app.app_name");
        f49359mj.put("screenshot", "dynamic_creative.screenshot");
    }

    public C10837w(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.f49364vf = jSONObject;
        this.f49360a = jSONObject2;
        this.f49363t = new C7044t(jSONObject2);
        this.f49361dt = vf.m52965vf(jSONObject3);
        this.f49365w = C7039dt.m27090vf(jSONObject4);
    }

    /* JADX INFO: renamed from: vf */
    public C7047y m52962vf(double d, int i, double d2, String str, C10653ju c10653ju) {
        JSONObject jSONObject;
        this.f49363t.m27198vf();
        try {
            jSONObject = new JSONObject(this.f49365w.f28572a);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            jSONObject = null;
        }
        C7047y c7047yM52964vf = m52964vf(C10830dt.m52931vf(this.f49364vf, jSONObject), (C7047y) null);
        m52961vf(c7047yM52964vf);
        C10833i c10833i = new C10833i(d, i, d2, str, c10653ju);
        C10833i.vf vfVar = new C10833i.vf();
        vf vfVar2 = this.f49361dt;
        vfVar.f49355vf = vfVar2.f49368vf;
        vfVar.f49353a = vfVar2.f49366a;
        vfVar.f49354t = 0.0f;
        c10833i.m52948vf(vfVar);
        c10833i.m52947vf(c7047yM52964vf, 0.0f, 0.0f);
        c10833i.m52945vf();
        C7038a c7038a = c10833i.f49352vf;
        if (c7038a.f28563dt == 65536.0f) {
            return null;
        }
        return c7038a.f28570w;
    }

    /* JADX INFO: renamed from: vf */
    private void m52961vf(C7047y c7047y) {
        int iM54958vf;
        if (c7047y == null) {
            return;
        }
        if (C9914vf.m47892vf().m47896t() != null) {
            iM54958vf = C9914vf.m47892vf().m47896t().mo44667lg();
        } else {
            iM54958vf = C11201y.m54958vf(C8046dt.getContext());
        }
        int iM54951a = C11201y.m54951a(C8046dt.getContext(), iM54958vf);
        vf vfVar = this.f49361dt;
        float fMin = vfVar.f49367t ? vfVar.f49368vf : Math.min(vfVar.f49368vf, iM54951a);
        if (this.f49361dt.f49366a == 0.0f) {
            c7047y.m27463i(fMin);
            c7047y.m27459fo().m27112i().m27295fo("auto");
            c7047y.m27488w(0.0f);
        } else {
            c7047y.m27463i(fMin);
            int iM54951a2 = C11201y.m54951a(C8046dt.getContext(), C11201y.m54955t(C8046dt.getContext()));
            vf vfVar2 = this.f49361dt;
            c7047y.m27488w(vfVar2.f49367t ? vfVar2.f49366a : Math.min(vfVar2.f49366a, iM54951a2));
            c7047y.m27459fo().m27112i().m27295fo(AtomString.ATOM_EXT_fixed);
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7047y m52964vf(JSONObject jSONObject, C7047y c7047y) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.f49365w != null) {
                C10835t c10835t = new C10835t();
                this.f49362i = c10835t;
                JSONObject jSONObjectM52954vf = c10835t.m52954vf(this.f49365w.f28575vf, iOptInt, jSONObject);
                if (jSONObjectM52954vf != null) {
                    jSONObject = jSONObjectM52954vf;
                }
            }
        }
        C7047y c7047yM52963vf = m52963vf(jSONObject);
        c7047yM52963vf.m27481vf(c7047y);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            c7047yM52963vf.m27484vf((List<C7047y>) null);
            return c7047yM52963vf;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(strOptString, "tag-group")) {
                    length = c7047yM52963vf.m27459fo().m27112i().m27271d();
                } else {
                    length = jSONArrayOptJSONArray2.length();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    C7047y c7047yM52964vf = m52964vf(jSONArrayOptJSONArray2.optJSONObject(i2), c7047yM52963vf);
                    if (C8046dt.m36050vf() && "skip-with-time".equals(c7047yM52963vf.m27459fo().getType()) && !AtomString.ATOM_EXT_transparent.equals(c7047yM52963vf.m27471p()) && !TextUtils.isEmpty(c7047yM52963vf.m27471p())) {
                        c7047yM52964vf.m27475t(c7047yM52963vf.m27471p());
                    }
                    arrayList.add(c7047yM52964vf);
                    arrayList3.add(c7047yM52964vf);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            c7047yM52963vf.m27484vf(arrayList);
        }
        if (arrayList2.size() > 0) {
            c7047yM52963vf.m27452a(arrayList2);
        }
        return c7047yM52963vf;
    }

    /* JADX INFO: renamed from: vf */
    public C7047y m52963vf(JSONObject jSONObject) {
        String strM52958vf;
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AtomString.ATOM_values);
        C10832g.m52940vf(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectM52937vf = C10832g.m52937vf(strOptString, C10832g.m52938vf(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        C7047y c7047y = new C7047y();
        if (TextUtils.isEmpty(strOptString2)) {
            c7047y.m27451a(String.valueOf(c7047y.hashCode()));
        } else {
            c7047y.m27451a(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            m52956a(c7047y);
            c7047y.m27474t((float) jSONObjectOptJSONObject.optDouble("x"));
            c7047y.m27457dt((float) jSONObjectOptJSONObject.optDouble("y"));
            c7047y.m27463i((float) jSONObjectOptJSONObject.optDouble("width"));
            c7047y.m27488w((float) jSONObjectOptJSONObject.optDouble("height"));
            c7047y.m27469mj(jSONObjectOptJSONObject.optInt("remainWidth"));
            C7042i c7042i = new C7042i();
            c7042i.m27118vf(strOptString);
            c7042i.m27109a(jSONObjectOptJSONObject.optString("data"));
            c7042i.m27115t(jSONObjectOptJSONObject.optString("filterData"));
            c7042i.m27111dt(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            C7046w c7046wM27241vf = C7046w.m27241vf(jSONObjectOptJSONObject);
            c7042i.m27117vf(c7046wM27241vf);
            C7046w c7046wM27241vf2 = C7046w.m27241vf(jSONObjectM52937vf);
            if (c7046wM27241vf2 == null) {
                c7042i.m27108a(c7046wM27241vf);
            } else {
                c7042i.m27108a(c7046wM27241vf2);
            }
            m52960vf(c7046wM27241vf);
            m52960vf(c7046wM27241vf2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.f49360a) != null) {
                m52959vf(c7042i, jSONObject2.optInt("image_mode"));
            }
            String type = c7042i.getType();
            C7046w c7046wM27112i = c7042i.m27112i();
            if (f49359mj.containsKey(type) && !c7046wM27112i.m27255b()) {
                c7046wM27112i.m27261c(f49359mj.get(type));
            }
            if (c7046wM27112i.m27255b()) {
                strM52958vf = c7042i.m27107a();
            } else {
                strM52958vf = m52958vf(c7042i.m27107a());
            }
            if (C8046dt.m36050vf()) {
                if (TextUtils.equals(type, "star") || TextUtils.equals(type, "text_star")) {
                    strM52958vf = m52958vf("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(type, "score-count") || TextUtils.equals(type, "score-count-type-1") || TextUtils.equals(type, "score-count-type-2")) {
                    strM52958vf = m52958vf("dynamic_creative.comment_num_i18n|");
                }
                if (ProtocolConst.KEY_ROOT.equals(type) && c7046wM27241vf.m27263cm()) {
                    strM52958vf = m52958vf("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(m52957vf()) && (TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                c7042i.m27109a(strM52958vf + "adx:" + m52957vf());
            } else {
                c7042i.m27109a(strM52958vf);
            }
            c7042i.m27115t(m52958vf(c7042i.m27114t()));
            c7047y.m27480vf(c7042i);
        }
        return c7047y;
    }

    /* JADX INFO: renamed from: a */
    private void m52956a(C7047y c7047y) {
        C7044t c7044t;
        Object objM27197vf;
        Object objM27197vf2;
        Object objM27197vf3;
        Object objM27197vf4;
        if (c7047y == null || (c7044t = this.f49363t) == null || (objM27197vf = c7044t.m27197vf("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objM27197vf);
        if (TextUtils.isEmpty(strValueOf) || (objM27197vf2 = this.f49363t.m27197vf("title")) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objM27197vf2);
        if (TextUtils.isEmpty(strValueOf2) || (objM27197vf3 = this.f49363t.m27197vf("description")) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objM27197vf3);
        if (TextUtils.isEmpty(strValueOf3) || (objM27197vf4 = this.f49363t.m27197vf(RemoteMessageConst.Notification.ICON)) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objM27197vf4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objM27197vf5 = this.f49363t.m27197vf("app.app_name");
        Object objM27197vf6 = this.f49363t.m27197vf("source");
        if (objM27197vf5 == null && objM27197vf6 == null) {
            return;
        }
        if (objM27197vf5 == null) {
            objM27197vf5 = objM27197vf6;
        }
        String strValueOf5 = String.valueOf(objM27197vf5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        c7047y.m27483vf(XQRichTextView.IMAGE_URL, strValueOf);
        c7047y.m27483vf("title", strValueOf2);
        c7047y.m27483vf("description", strValueOf3);
        c7047y.m27483vf(RemoteMessageConst.Notification.ICON, strValueOf4);
        c7047y.m27483vf("app_name", strValueOf5);
        c7047y.m27486vf(true);
    }

    /* JADX INFO: renamed from: vf */
    private void m52959vf(C7042i c7042i, int i) {
        int iLastIndexOf;
        if (i == 5 || i == 15 || i == 50 || i == 154) {
            c7042i.m27118vf("video");
            String strM52935vf = C10832g.m52935vf("video");
            c7042i.m27112i().m27261c(strM52935vf);
            String strM52936vf = C10832g.m52936vf("video", "clickArea");
            if (!TextUtils.isEmpty(strM52936vf)) {
                c7042i.m27112i().m27342lg(strM52936vf);
                c7042i.m27113mj().m27342lg(strM52936vf);
            }
            c7042i.m27113mj().m27261c(strM52935vf);
            c7042i.m27109a(strM52935vf);
            c7042i.m27112i().m27253ac();
            return;
        }
        c7042i.m27118vf("image");
        String strM52935vf2 = C10832g.m52935vf("image");
        C7046w c7046wM27112i = c7042i.m27112i();
        c7046wM27112i.m27261c(strM52935vf2);
        c7042i.m27113mj().m27261c(strM52935vf2);
        String strM52936vf2 = C10832g.m52936vf("image", "clickArea");
        if (!TextUtils.isEmpty(strM52936vf2)) {
            c7046wM27112i.m27342lg(strM52936vf2);
            c7042i.m27113mj().m27342lg(strM52936vf2);
        }
        JSONObject jSONObjectM27380rx = c7046wM27112i.m27380rx();
        if (jSONObjectM27380rx != null) {
            c7046wM27112i.m27369p(jSONObjectM27380rx.optString("imageLottieTosPath"));
            c7046wM27112i.m27339l(jSONObjectM27380rx.optBoolean("animationsLoop"));
            c7046wM27112i.m27428ww(jSONObjectM27380rx.optInt("lottieAppNameMaxLength"));
            c7046wM27112i.m27444yz(jSONObjectM27380rx.optInt("lottieAdDescMaxLength"));
            c7046wM27112i.m27396td(jSONObjectM27380rx.optInt("lottieAdTitleMaxLength"));
        }
        c7042i.m27109a(strM52935vf2);
        if (strM52935vf2 != null && (iLastIndexOf = strM52935vf2.lastIndexOf(".")) > 0) {
            String strSubstring = strM52935vf2.substring(0, iLastIndexOf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", m52958vf(strSubstring + ".width"));
                jSONObject.put("height", m52958vf(strSubstring + ".height"));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            c7042i.m27111dt(jSONObject.toString());
        }
        c7046wM27112i.m27407ut();
    }

    /* JADX INFO: renamed from: vf */
    private String m52958vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split(SymbolExpUtil.SYMBOL_VERTICALBAR)) {
            if (this.f49363t.m27196a(str2)) {
                String strValueOf = String.valueOf(this.f49363t.m27197vf(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    private String m52957vf() {
        C7044t c7044t = this.f49363t;
        if (c7044t == null) {
            return "";
        }
        return String.valueOf(c7044t.m27197vf("adx_name"));
    }

    /* JADX INFO: renamed from: vf */
    private void m52960vf(C7046w c7046w) {
        if (c7046w == null) {
            return;
        }
        String strM27347mg = c7046w.m27347mg();
        if (C8046dt.m36050vf()) {
            String strM54952dt = C11201y.m54952dt(C8046dt.getContext());
            if ("zh".equals(strM54952dt)) {
                strM54952dt = AdvanceSetting.CLEAR_NOTIFICATION;
            }
            if (!TextUtils.isEmpty(strM54952dt) && c7046w.m27418w() != null) {
                String strOptString = c7046w.m27418w().optString(strM54952dt);
                if (!TextUtils.isEmpty(strOptString)) {
                    strM27347mg = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strM27347mg)) {
            return;
        }
        int iIndexOf = strM27347mg.indexOf("{{");
        int iIndexOf2 = strM27347mg.indexOf("}}");
        if (iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf2 < iIndexOf) {
            c7046w.m27338l(strM27347mg);
            return;
        }
        String strM52958vf = m52958vf(strM27347mg.substring(iIndexOf + 2, iIndexOf2));
        StringBuilder sb = new StringBuilder(strM27347mg.substring(0, iIndexOf));
        if (!TextUtils.isEmpty(strM52958vf)) {
            sb.append(strM52958vf);
        }
        sb.append(strM27347mg.substring(iIndexOf2 + 2));
        c7046w.m27338l(sb.toString());
    }

    /* JADX INFO: renamed from: com.byazt.xt.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 313, 480})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public float f49366a;

        /* JADX INFO: renamed from: t */
        public boolean f49367t;

        /* JADX INFO: renamed from: vf */
        public float f49368vf;

        /* JADX INFO: renamed from: vf */
        public static vf m52965vf(JSONObject jSONObject) {
            vf vfVar = new vf();
            if (jSONObject != null) {
                vfVar.f49368vf = (float) jSONObject.optDouble("width");
                vfVar.f49366a = (float) jSONObject.optDouble("height");
                vfVar.f49367t = jSONObject.optBoolean("isLandscape");
            }
            return vfVar;
        }
    }
}
