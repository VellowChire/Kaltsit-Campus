package com.byazt.p370fm;

import android.graphics.Color;
import android.text.TextUtils;
import com.byazt.p369fl.C7796vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 71})
public class C7823dt {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m34515vf(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject3;
        if (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("xAppInfo")) == null || jSONObjectOptJSONObject.optInt("themeStatus") != 1) {
            return;
        }
        if (jSONObject2.optJSONObject("xSetting") != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("xSetting");
            Objects.requireNonNull(jSONObjectOptJSONObject2);
            if (jSONObjectOptJSONObject2.optJSONObject("dark_mode_config") != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("xSetting");
                Objects.requireNonNull(jSONObjectOptJSONObject3);
                jSONObject3 = jSONObjectOptJSONObject3.optJSONObject("dark_mode_config");
            } else {
                jSONObject3 = null;
            }
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        int iM34513vf = m34513vf(jSONObject.optString("backgroundColor"), jSONObject3);
        if (iM34513vf == 1) {
            jSONObject.put("backgroundColor", m34511dt(jSONObject.optString("backgroundColor"), jSONObject3));
        } else if (iM34513vf == 2) {
            jSONObject.put("backgroundColor", m34510a(jSONObject.optString("backgroundColor"), jSONObject3));
        }
        if (m34513vf(jSONObject.optString("textColor"), jSONObject3) == 1) {
            jSONObject.put("textColor", m34512t(jSONObject.optString("textColor"), jSONObject3));
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m34513vf(String str, JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("luminance_upper", 90);
            int iOptInt2 = jSONObject.optInt("luminance_lower", 40);
            int iOptInt3 = jSONObject.optInt("gray_threshold", 20);
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            int iM34329vf = C7796vf.m34329vf(str);
            int iRed = Color.red(iM34329vf);
            int iGreen = Color.green(iM34329vf);
            int iBlue = Color.blue(iM34329vf);
            int iMax = Math.max(iRed, Math.max(iGreen, iBlue));
            int iMin = Math.min(iRed, Math.min(iGreen, iBlue));
            int i = (iMax + iMin) / 2;
            int i2 = iMax - iMin;
            if (i > iOptInt && i2 < iOptInt3) {
                return 2;
            }
            if (i < iOptInt2 && i2 < iOptInt3) {
                return 1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    private static String m34514vf(int i, int i2, int i3, int i4) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    /* JADX INFO: renamed from: a */
    private static String m34510a(String str, JSONObject jSONObject) {
        int iM34329vf = C7796vf.m34329vf(str);
        try {
            int iOptInt = jSONObject.optInt("gray_threshold", 20);
            int iOptInt2 = jSONObject.optInt("dark_gray_threshold", 30);
            int iRed = Color.red(iM34329vf);
            int iGreen = Color.green(iM34329vf);
            int iBlue = Color.blue(iM34329vf);
            int iAlpha = Color.alpha(iM34329vf);
            if (iAlpha < 0) {
                iAlpha = 1;
            }
            int iMax = Math.max(iRed, Math.max(iGreen, iBlue));
            int iMin = Math.min(iRed, Math.min(iGreen, iBlue));
            int i = 255 - iRed;
            int i2 = 255 - iGreen;
            int i3 = 255 - iBlue;
            if (iMax - iMin < iOptInt) {
                return m34514vf(iAlpha, i, i2, i3);
            }
            return m34514vf(iAlpha, iOptInt2, iOptInt2, iOptInt2);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m34512t(String str, JSONObject jSONObject) {
        int iM34329vf = C7796vf.m34329vf(str);
        try {
            int iOptInt = jSONObject.optInt("gray_threshold", 20);
            int iOptInt2 = jSONObject.optInt("light_gray_threshold", 225);
            int iRed = Color.red(iM34329vf);
            int iGreen = Color.green(iM34329vf);
            int iBlue = Color.blue(iM34329vf);
            int iAlpha = Color.alpha(iM34329vf);
            if (iAlpha < 0) {
                iAlpha = 1;
            }
            int iMax = Math.max(iRed, Math.max(iGreen, iBlue));
            int iMin = Math.min(iRed, Math.min(iGreen, iBlue));
            int i = 255 - iRed;
            int i2 = 255 - iGreen;
            int i3 = 255 - iBlue;
            if (iMax - iMin < iOptInt) {
                return m34514vf(iAlpha, i, i2, i3);
            }
            return m34514vf(iAlpha, iOptInt2, iOptInt2, iOptInt2);
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static String m34511dt(String str, JSONObject jSONObject) {
        int iM34329vf = C7796vf.m34329vf(str);
        try {
            int iOptInt = jSONObject.optInt("black_bright_offset", 20);
            int iRed = Color.red(iM34329vf);
            int iGreen = Color.green(iM34329vf);
            int iBlue = Color.blue(iM34329vf);
            int iAlpha = Color.alpha(iM34329vf);
            int iMax = Math.max(0, Math.min(100, iOptInt));
            return m34514vf(iAlpha, Math.min(255, iRed + ((255 - iRed) * (iMax / 100))), Math.min(255, iGreen + ((255 - iGreen) * (iMax / 100))), Math.min(255, iBlue + ((255 - iBlue) * (iMax / 100))));
        } catch (Exception unused) {
            return str;
        }
    }
}
