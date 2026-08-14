package com.byazt.p311ct;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ct.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 447, 63})
public final class C7421a {

    /* JADX INFO: renamed from: a */
    public final List<dt> f31203a;

    /* JADX INFO: renamed from: vf */
    public final t f31204vf;

    /* JADX INFO: renamed from: vf */
    public static int m31242vf(String str) {
        if ("line".equals(str)) {
            return 1;
        }
        if ("rectangle".equals(str)) {
            return 2;
        }
        if ("circle".equals(str)) {
            return 3;
        }
        return "sphere".equals(str) ? 4 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m31239a(String str) {
        if ("outline".equals(str)) {
            return 1;
        }
        return "surface".equals(str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: t */
    public static int m31241t(String str) {
        if ("rect".equals(str)) {
            return 1;
        }
        return "star".equals(str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: dt */
    public static int m31240dt(String str) {
        if ("additive".equals(str)) {
            return 1;
        }
        if ("backToFront".equals(str) || "oldestFirst".equals(str)) {
            return 3;
        }
        return "oldestLast".equals(str) ? 4 : 0;
    }

    private C7421a(t tVar, List<dt> list) {
        this.f31204vf = tVar;
        this.f31203a = list;
    }

    /* JADX INFO: renamed from: vf */
    public t m31248vf() {
        return this.f31204vf;
    }

    /* JADX INFO: renamed from: a */
    public List<dt> m31246a() {
        return this.f31203a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m31247t() {
        List<dt> list = this.f31203a;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static C7421a m31243vf(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m31244vf(context, new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7421a m31244vf(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        t tVarM31253vf = t.m31253vf(jSONObject.optJSONObject("layer"));
        List<dt> listM31245vf = m31245vf(context, jSONObject.optJSONArray("particles"));
        if (listM31245vf.isEmpty()) {
            return null;
        }
        return new C7421a(tVarM31253vf, listM31245vf);
    }

    /* JADX INFO: renamed from: vf */
    private static List<dt> m31245vf(Context context, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(dt.m31251vf(context, jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.byazt.ct.a$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 447, 1085})
    public static final class t {

        /* JADX INFO: renamed from: a */
        public final String f31219a;

        /* JADX INFO: renamed from: dt */
        public final int f31220dt;

        /* JADX INFO: renamed from: fo */
        public final a f31221fo;

        /* JADX INFO: renamed from: g */
        public final a f31222g;

        /* JADX INFO: renamed from: i */
        public final int f31223i;

        /* JADX INFO: renamed from: mj */
        public final a f31224mj;

        /* JADX INFO: renamed from: t */
        public final String f31225t;

        /* JADX INFO: renamed from: vf */
        public final String f31226vf;

        /* JADX INFO: renamed from: w */
        public final int f31227w;

        /* JADX INFO: renamed from: y */
        public final a f31228y;

        private t(String str, String str2, String str3, a aVar, a aVar2, a aVar3, a aVar4) {
            this.f31226vf = str;
            this.f31219a = str2;
            this.f31225t = str3;
            this.f31220dt = C7421a.m31242vf(str);
            this.f31223i = C7421a.m31239a(str2);
            this.f31227w = C7421a.m31240dt(str3);
            this.f31224mj = aVar;
            this.f31228y = aVar2;
            this.f31222g = aVar3;
            this.f31221fo = aVar4;
        }

        /* JADX INFO: renamed from: vf */
        public static t m31253vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return m31252vf();
            }
            String strOptString = jSONObject.optString("emitterShape", "point");
            String strOptString2 = jSONObject.optString("emitterMode", "points");
            String strOptString3 = jSONObject.optString("renderMode", "unordered");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("emitterPosition");
            a aVarM31249vf = a.m31249vf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("x") : null, new a(0.5f, true));
            a aVarM31249vf2 = a.m31249vf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("y") : null, new a(0.0f, true));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("emitterSize");
            return new t(strOptString, strOptString2, strOptString3, aVarM31249vf, aVarM31249vf2, a.m31249vf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.opt("w") : null, new a(1.0f, true)), a.m31249vf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.opt(IAdInterListener.AdReqParam.HEIGHT) : null, new a(1.0f, true)));
        }

        /* JADX INFO: renamed from: vf */
        private static t m31252vf() {
            return new t("point", "points", "unordered", new a(0.5f, true), new a(0.0f, true), new a(1.0f, true), new a(1.0f, true));
        }
    }

    /* JADX INFO: renamed from: com.byazt.ct.a$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 447, 1767})
    public static final class dt {

        /* JADX INFO: renamed from: a */
        public final float f31207a;

        /* JADX INFO: renamed from: dt */
        public final float f31208dt;

        /* JADX INFO: renamed from: fo */
        public final float f31209fo;

        /* JADX INFO: renamed from: g */
        public final float f31210g;

        /* JADX INFO: renamed from: i */
        public final float f31211i;

        /* JADX INFO: renamed from: l */
        public final vf f31212l;

        /* JADX INFO: renamed from: mj */
        public final float f31213mj;

        /* JADX INFO: renamed from: t */
        public final float f31214t;

        /* JADX INFO: renamed from: vf */
        public final String f31215vf;

        /* JADX INFO: renamed from: w */
        public final float f31216w;

        /* JADX INFO: renamed from: y */
        public final float f31217y;

        /* JADX INFO: renamed from: z */
        public final float f31218z;

        private dt(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, vf vfVar) {
            this.f31215vf = str;
            this.f31207a = f;
            this.f31214t = f2;
            this.f31208dt = f3;
            this.f31211i = f4;
            this.f31216w = f5;
            this.f31213mj = f6;
            this.f31217y = f7;
            this.f31210g = f8;
            this.f31209fo = f9;
            this.f31218z = f10;
            this.f31212l = vfVar;
        }

        /* JADX INFO: renamed from: vf */
        public static dt m31251vf(Context context, JSONObject jSONObject) {
            return new dt(jSONObject.optString("name", ""), (float) jSONObject.optDouble("birthRate", 1.0d), (float) jSONObject.optDouble("lifetime", 1.0d), (float) jSONObject.optDouble("lifetimeRange", 0.0d), (float) jSONObject.optDouble("scale", 1.0d), (float) jSONObject.optDouble("scaleRange", 0.0d), (float) jSONObject.optDouble("velocity", 0.0d), (float) jSONObject.optDouble("velocityRange", 0.0d), (float) jSONObject.optDouble("emissionRange", 0.0d), (float) jSONObject.optDouble("alphaRange", 0.0d), (float) jSONObject.optDouble("alphaSpeed", 0.0d), vf.m31254vf(context, jSONObject.optJSONObject("content")));
        }
    }

    /* JADX INFO: renamed from: com.byazt.ct.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 447, 108})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public final int f31229a;

        /* JADX INFO: renamed from: dt */
        public final float f31230dt;

        /* JADX INFO: renamed from: i */
        public final int f31231i;

        /* JADX INFO: renamed from: t */
        public final float f31232t;

        /* JADX INFO: renamed from: vf */
        public final String f31233vf;

        private vf(String str, float f, float f2, int i) {
            this.f31233vf = str;
            this.f31229a = C7421a.m31241t(str);
            this.f31232t = f;
            this.f31230dt = f2;
            this.f31231i = i;
        }

        /* JADX INFO: renamed from: vf */
        public static vf m31254vf(Context context, JSONObject jSONObject) {
            if (jSONObject == null) {
                return new vf("circle", C7798y.m34335vf(context, 6.0f), C7798y.m34335vf(context, 6.0f), -1);
            }
            return new vf(jSONObject.optString("shape", "circle"), C7798y.m34335vf(context, (float) jSONObject.optDouble("width", 6.0d)), C7798y.m34335vf(context, (float) jSONObject.optDouble("height", 6.0d)), C7796vf.m34331vf(jSONObject.optString("color", "#FFFFFF"), -1));
        }
    }

    /* JADX INFO: renamed from: com.byazt.ct.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 447, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final boolean f31205a;

        /* JADX INFO: renamed from: vf */
        public final float f31206vf;

        public a(float f, boolean z) {
            this.f31206vf = f;
            this.f31205a = z;
        }

        /* JADX INFO: renamed from: vf */
        public static a m31249vf(Object obj, a aVar) {
            if (obj == null) {
                return aVar;
            }
            if (obj instanceof Number) {
                return new a(((Number) obj).floatValue(), false);
            }
            String strTrim = obj.toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return aVar;
            }
            try {
                if (strTrim.endsWith("%")) {
                    return new a(Float.parseFloat(strTrim.substring(0, strTrim.length() - 1)) / 100.0f, true);
                }
                return new a(Float.parseFloat(strTrim), false);
            } catch (NumberFormatException unused) {
                return aVar;
            }
        }

        /* JADX INFO: renamed from: vf */
        public float m31250vf(float f) {
            return this.f31205a ? f * this.f31206vf : this.f31206vf;
        }
    }
}
