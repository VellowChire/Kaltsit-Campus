package com.byazt.p777xt;

import android.text.TextUtils;
import android.widget.TextView;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p334dt.C7555a;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p777xt.C10829a;
import com.byazt.p823zt.C11197mj;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xt.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C10839z {

    /* JADX INFO: renamed from: a */
    public static String f49369a;

    /* JADX INFO: renamed from: vf */
    public static final Set<String> f49370vf = Collections.unmodifiableSet(new HashSet(Arrays.asList(C7555a.AD_TAG_DISLIKE, "close", "close-fill", "webview-close")));

    /* JADX WARN: Removed duplicated region for block: B:220:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03fa A[Catch: Exception -> 0x040a, TryCatch #4 {Exception -> 0x040a, blocks: (B:221:0x03ef, B:223:0x03fa, B:227:0x0403), top: B:267:0x03ef }] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10829a.t m52971vf(String str, String str2, String str3, boolean z, boolean z2, int i, C7047y c7047y, double d, int i2, double d2, String str4, C10653ju c10653ju) {
        int i3;
        int i4;
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        float f;
        String str5;
        float f2;
        float f3;
        C7046w c7046wM27112i;
        String strOptString = str;
        String strM52016w = c10653ju.m52016w();
        if (C8046dt.m36050vf() && i2 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new C10829a.t(0.0f, 0.0f);
        }
        C10829a.t tVar = new C10829a.t();
        if (strOptString.startsWith("<svg") || f49370vf.contains(str2)) {
            try {
                if ("close".equals(str2) || (C8046dt.m36050vf() && "close-fill".equals(str2))) {
                    float fOptDouble4 = (float) new JSONObject(str3).optDouble("fontSize");
                    tVar.f49345vf = fOptDouble4;
                    tVar.f49344a = fOptDouble4;
                    return tVar;
                }
            } catch (Exception unused) {
            }
            tVar.f49345vf = 10.0f;
            tVar.f49344a = 10.0f;
            return tVar;
        }
        if ("logo".equals(str2)) {
            if (!C8046dt.m36050vf() && ((!TextUtils.isEmpty(str) && strOptString.contains("adx:")) || m52967a())) {
                if (m52967a()) {
                    return m52969vf(tVar, strOptString, str3, f49369a);
                }
                return m52969vf(tVar, strOptString, str3, "");
            }
            tVar.f49345vf = "union".equals(strOptString) ? 10.0f : 20.0f;
            tVar.f49344a = 10.0f;
            if (C8046dt.m36050vf()) {
                String str6 = str2 + strOptString;
                float fM52966a = (float) m52966a(str3);
                if (str6.contains("logoad")) {
                    return m52970vf("AD", str3);
                }
                tVar.f49344a = fM52966a;
            }
            return tVar;
        }
        if ("development-name".equals(str2)) {
            strOptString = "开发者：".concat(strOptString);
        }
        if ("app-version".equals(str2)) {
            strOptString = "版本号：V".concat(String.valueOf(strOptString));
        }
        if ("score-count".equals(str2)) {
            try {
                i3 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused2) {
                i3 = 0;
            }
            if (C8046dt.m36050vf() && i3 < 0) {
                return new C10829a.t(0.0f, 0.0f);
            }
            return m52970vf("(" + String.format("%1$s个评分", Integer.valueOf(i3)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i4 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused3) {
                i4 = 0;
            }
            if (C8046dt.m36050vf() && i4 < 0) {
                return new C10829a.t(0.0f, 0.0f);
            }
            return m52970vf("(" + String.format(new DecimalFormat("###,###,###").format(i4), Integer.valueOf(i4)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2)) {
            if (C8046dt.m36050vf()) {
                C10829a.t tVar2 = new C10829a.t();
                float fM52966a2 = (float) m52966a(str3);
                tVar2.f49345vf = fM52966a2;
                tVar2.f49344a = fM52966a2;
                return tVar2;
            }
            return m52970vf("反馈", str3);
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            if (c10653ju.m52011t() && C11197mj.m54936a(strM52016w)) {
                return m52970vf("0s", str3);
            }
            if (d < 10.0d) {
                return m52970vf("0S", str3);
            }
            return m52970vf("00S", str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return m52970vf("| 跳过", str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return m52970vf("| ".concat(String.format("%1$ss后可跳过", "00")), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            C10829a.t tVarM52970vf = m52970vf("| 跳过", str3);
            if (C8046dt.m36050vf()) {
                try {
                    tVarM52970vf.f49344a = (float) ((((double) tVarM52970vf.f49344a) * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                tVarM52970vf.f49345vf = tVarM52970vf.f49344a;
            }
            return tVarM52970vf;
        }
        if ("skip".equals(str2)) {
            return m52970vf("跳过", str3);
        }
        if ("timedown".equals(str2)) {
            return m52970vf("0.0", str3);
        }
        if ("text_star".equals(str2)) {
            if (C8046dt.m36050vf() && (d2 < 0.0d || d2 > 5.0d)) {
                return new C10829a.t(0.0f, 0.0f);
            }
            return m52970vf("0.0", str3);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return m52970vf("功能 | 权限 | 隐私", str3);
        }
        if ("arrowButton".equals(str2)) {
            return m52970vf("Download", str3);
        }
        if ("text".equals(str2) && C8046dt.m36050vf() && TextUtils.isEmpty(strOptString) && (c7046wM27112i = c7047y.m27459fo().m27112i()) != null) {
            strOptString = c7046wM27112i.m27441yf() != null ? c7047y.m27459fo().m27112i().m27441yf().optString(C11201y.m54952dt(C8046dt.getContext())) : "";
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || AtomString.ATOM_EXT_button.equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && (!C8046dt.m36050vf() || !"open_ad".equals(strM52016w))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
            return m52970vf(strOptString, str3);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int length = strOptString.length();
            fOptDouble = (float) jSONObject.optDouble("fontSize");
            float fOptDouble5 = (float) jSONObject.optDouble(AtomString.ATOM_EXT_letterSpacing);
            fOptDouble2 = (float) jSONObject.optDouble("lineHeight");
            fOptDouble3 = (float) jSONObject.optDouble("maxWidth");
            f = (length * (fOptDouble + fOptDouble5)) - fOptDouble5;
            str5 = strOptString;
            C8826qa.m41125dt("DynamicBaseWidget", "getDomSizeFromNative letterSpacing==" + fOptDouble5 + ",lineHeight==" + fOptDouble2 + ",maxWidth ==" + fOptDouble3 + ",totalStrLength" + f);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if ("muted".equals(str2)) {
            tVar.f49345vf = fOptDouble;
            tVar.f49344a = fOptDouble;
            return tVar;
        }
        if ("star".equals(str2)) {
            if (C8046dt.m36050vf() && (d2 < 0.0d || d2 > 5.0d || i2 != 4)) {
                return new C10829a.t(0.0f, 0.0f);
            }
            C10829a.t tVarM52970vf2 = m52970vf("str", str3);
            tVarM52970vf2.f49345vf = fOptDouble * 5.0f;
            return tVarM52970vf2;
        }
        if (RemoteMessageConst.Notification.ICON.equals(str2)) {
            tVar.f49345vf = fOptDouble;
            tVar.f49344a = fOptDouble;
            return tVar;
        }
        if (z) {
            int i5 = ((int) (f / fOptDouble3)) + 1;
            if (z2 && i5 >= i) {
                i5 = i;
            }
            f2 = (float) (((double) (fOptDouble2 * fOptDouble * i5)) * 1.2d);
        } else {
            f2 = (float) (((double) (fOptDouble2 * fOptDouble)) * 1.2d);
            if (f <= fOptDouble3) {
                f3 = f;
                if (!"title".equals(str2) || (C8046dt.m36050vf() && "open_ad".equals(strM52016w) && "source".equals(str2))) {
                    try {
                        C10829a.t tVarM52972vf = m52972vf(str5.replace('\n', ' '), str3, false);
                        if (z) {
                            int i6 = ((int) (f / fOptDouble3)) + 1;
                            if (z2 && i6 >= i) {
                                i6 = i;
                            }
                            tVarM52972vf.f49344a *= i6;
                        }
                        return tVarM52972vf;
                    } catch (Exception unused5) {
                    }
                }
                tVar.f49345vf = f3;
                tVar.f49344a = f2;
                return tVar;
            }
        }
        f3 = fOptDouble3;
        if (!"title".equals(str2)) {
            C10829a.t tVarM52972vf2 = m52972vf(str5.replace('\n', ' '), str3, false);
            if (z) {
            }
            return tVarM52972vf2;
        }
        return tVar;
    }

    /* JADX INFO: renamed from: vf */
    public static String m52974vf(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    /* JADX INFO: renamed from: vf */
    private static C10829a.t m52969vf(C10829a.t tVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            tVar.f49345vf = 0.0f;
            tVar.f49344a = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = m52974vf(str);
            }
            if (TextUtils.isEmpty(str3)) {
                tVar.f49345vf = 0.0f;
                tVar.f49344a = 0.0f;
            } else {
                return m52970vf(str3, str2);
            }
        }
        return tVar;
    }

    /* JADX INFO: renamed from: vf */
    public static C10829a.t m52970vf(String str, String str2) {
        return m52972vf(str, str2, false);
    }

    /* JADX INFO: renamed from: vf */
    public static C10829a.t m52972vf(String str, String str2, boolean z) {
        C10829a.t tVar = new C10829a.t();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrM52975vf = m52975vf(str, (float) m52966a(str2), z);
            tVar.f49345vf = iArrM52975vf[0];
            tVar.f49344a = iArrM52975vf[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                tVar.f49344a = 0.0f;
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return tVar;
    }

    /* JADX INFO: renamed from: a */
    public static double m52966a(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int[] m52975vf(String str, float f, boolean z) {
        int[] iArrM52968a = m52968a(str, f, z);
        return new int[]{C11201y.m54951a(C8046dt.getContext(), iArrM52968a[0]), C11201y.m54951a(C8046dt.getContext(), iArrM52968a[1])};
    }

    /* JADX INFO: renamed from: a */
    public static int[] m52968a(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(C8046dt.getContext());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52973vf() {
        return f49369a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m52967a() {
        return !TextUtils.isEmpty(f49369a);
    }
}
