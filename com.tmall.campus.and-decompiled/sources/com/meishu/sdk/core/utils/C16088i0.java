package com.meishu.sdk.core.utils;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.p1574uc.webview.base.cyclone.BSError;
import java.net.URLEncoder;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.i0 */
/* JADX INFO: compiled from: MacroUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16088i0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f60207a = 0;

    /* JADX INFO: renamed from: a */
    public static String m71902a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            return TextUtils.replace(str, new String[]{"__MS_EVENT_SEC__", "__MS_EVENT_MSEC__"}, new String[]{String.valueOf(jCurrentTimeMillis / 1000), String.valueOf(jCurrentTimeMillis)}).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71914b(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            try {
                strArr[i] = strArr[i].replace("__MS_CR__", String.valueOf(1));
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m71913b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String[] m71916b(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            try {
                strArr[i] = TextUtils.replace(strArr[i], new String[]{"__MS_STAT__"}, new String[]{str}).toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static String m71905a(String str, long j) {
        try {
            return TextUtils.isEmpty(str) ? "" : TextUtils.replace(str, new String[]{"__FINAL__", "__PST__"}, new String[]{String.valueOf(1), String.valueOf(j)}).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String[] m71915b(String[] strArr, int i) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    for (int i2 = 0; i2 < strArr.length; i2++) {
                        strArr[i2] = TextUtils.replace(strArr[i2], new String[]{"__MS_DP_SIGN__"}, new String[]{String.valueOf(i)}).toString();
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static String m71906a(String str, String str2, String str3) {
        try {
            return TextUtils.isEmpty(str) ? "" : TextUtils.replace(str, new String[]{"__UUID__", "__SUUID__"}, new String[]{m71913b(str2), m71913b(str3)}).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71907a(SdkAdInfo sdkAdInfo, View view) {
        if (sdkAdInfo == null || view == null) {
            return;
        }
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            String imp = sdkAdInfo.getImp();
            if (!TextUtils.isEmpty(imp)) {
                sdkAdInfo.setImp(m71903a(imp, width, height));
            }
            String clk = sdkAdInfo.getClk();
            if (TextUtils.isEmpty(clk)) {
                return;
            }
            sdkAdInfo.setClk(m71903a(clk, width, height));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71908a(InterfaceC16465c interfaceC16465c, ViewGroup viewGroup) {
        AdSlot adSlotMo72070a;
        try {
            int width = viewGroup.getWidth();
            int height = viewGroup.getHeight();
            if (width > 0 && height > 0 && (adSlotMo72070a = interfaceC16465c.mo72070a()) != null && adSlotMo72070a.getClickUrl() != null) {
                for (int i = 0; i < adSlotMo72070a.getClickUrl().length; i++) {
                    adSlotMo72070a.getClickUrl()[i] = m71903a(adSlotMo72070a.getClickUrl()[i], width, height);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71903a(String str, int i, int i2) {
        try {
            return TextUtils.isEmpty(str) ? "" : TextUtils.replace(str, new String[]{"__WIDTH__", "__HEIGHT__"}, new String[]{String.valueOf((int) C16099m.m71931b(AdSdk.getContext(), i)), String.valueOf((int) C16099m.m71931b(AdSdk.getContext(), i2))}).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71904a(String str, int i, AdType adType) {
        try {
            int iM71894a = C16084h.m71894a(i, adType.value());
            if (adType != AdType.SPLASH) {
                if ((i & 128) == 128) {
                    iM71894a &= BSError.BSDIFF_PATCH_FAILED;
                }
                if ((i & 32) == 32) {
                    iM71894a &= -33;
                }
            }
            return str.replace("__MS_CT__", iM71894a + "");
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m71912a(String[] strArr, String str) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    String[] strArr2 = new String[strArr.length];
                    for (int i = 0; i < strArr.length; i++) {
                        if (!TextUtils.isEmpty(strArr[i])) {
                            strArr2[i] = TextUtils.replace(strArr[i], new String[]{"__ACCEPT_ID__"}, new String[]{str}).toString();
                        }
                    }
                    return strArr2;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m71911a(String[] strArr, View view, View view2) {
        int measuredHeight;
        int iWidth;
        int iHeight;
        int measuredWidth;
        if (strArr != null) {
            try {
                if (strArr.length != 0 && view != null) {
                    Rect rect = new Rect();
                    int[] iArr = new int[2];
                    if (view.getGlobalVisibleRect(rect)) {
                        iWidth = rect.width();
                        iHeight = rect.height();
                        view.getLocationInWindow(iArr);
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                    } else {
                        if (view2 != null) {
                            if (view2.getGlobalVisibleRect(rect)) {
                                LogUtil.dev("i0", "replaceHWParams backUpView visible");
                                int iWidth2 = rect.width();
                                iHeight = rect.height();
                                view2.getLocationInWindow(iArr);
                                measuredWidth = view2.getMeasuredWidth();
                                int measuredHeight2 = view2.getMeasuredHeight();
                                iWidth = iWidth2;
                                measuredHeight = measuredHeight2;
                            } else {
                                LogUtil.dev("i0", "replaceHWParams backUpView not visible");
                            }
                        } else {
                            LogUtil.dev("i0", "replaceHWParams view not visible");
                        }
                        measuredHeight = 0;
                        iWidth = 0;
                        iHeight = 0;
                        measuredWidth = 0;
                    }
                    int i = ((iWidth * iHeight) * 100) / (measuredWidth * measuredHeight);
                    for (int i2 = 0; i2 < strArr.length; i2++) {
                        strArr[i2] = TextUtils.replace(strArr[i2], new String[]{"__M_SHOW_RATI__", "__M_SCREEN_X__", "__M_SCREEN_Y__"}, new String[]{String.valueOf(i), String.valueOf(iArr[0]), String.valueOf(iArr[1])}).toString();
                    }
                    LogUtil.dev("i0", "replaceHWParams ratio：" + i + " x:" + iArr[0] + " y:" + iArr[1]);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m71909a(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    for (int i = 0; i < strArr.length; i++) {
                        strArr[i] = TextUtils.replace(strArr[i], new String[]{"__M_SHOW_RATI__", "__M_SCREEN_X__", "__M_SCREEN_Y__"}, new String[]{String.valueOf(100), String.valueOf(0), String.valueOf(0)}).toString();
                    }
                    LogUtil.dev("i0", "replaceHWParams fullscreen");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m71910a(String[] strArr, int i) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    for (int i2 = 0; i2 < strArr.length; i2++) {
                        strArr[i2] = TextUtils.replace(strArr[i2], new String[]{"__MS_DP_OPEN__"}, new String[]{String.valueOf(i)}).toString();
                    }
                    LogUtil.dev("i0", "replaceDPOpen");
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return strArr;
    }
}
