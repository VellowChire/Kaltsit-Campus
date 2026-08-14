package com.kwad.components.p890ad.splashscreen;

import android.text.TextUtils;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13492d {

    /* JADX INFO: renamed from: GF */
    public static int f57866GF;

    /* JADX INFO: renamed from: GG */
    private String f57867GG;

    /* JADX INFO: renamed from: GH */
    private int f57868GH = 2;

    /* JADX INFO: renamed from: a */
    public static C13492d m62287a(AdTemplate adTemplate, AdInfo adInfo, C13609d c13609d, int i) {
        C13492d c13492d = new C13492d();
        f57866GF = i;
        if (adInfo != null && c13609d != null) {
            if (i == 1 || i == 4) {
                c13492d.m62291ad(m62290a(adTemplate, adInfo, c13609d));
            } else if (i == 10) {
                if (C15132a.m68802aL(adInfo)) {
                    int iM63313qn = c13609d.m63313qn();
                    if (iM63313qn == 2) {
                        c13492d.m62291ad(m62289a(adTemplate, adInfo, iM63313qn, 0));
                    } else {
                        c13492d.m62291ad("扭动或点击" + m62289a(adTemplate, adInfo, iM63313qn, 0));
                    }
                } else {
                    try {
                        String strM69036dU = C15133b.m69036dU(adInfo);
                        if (!TextUtils.isEmpty(strM69036dU)) {
                            c13492d.m62291ad("扭动或点击" + strM69036dU);
                        } else {
                            c13492d.m62291ad("或点击跳转详情页或第三方应用");
                        }
                    } catch (Exception unused) {
                        c13492d.m62291ad("或点击跳转详情页或第三方应用");
                    }
                }
            } else if (C15132a.m68802aL(adInfo)) {
                c13492d.m62291ad("或点击" + m62289a(adTemplate, adInfo, c13609d.m63313qn(), 0));
            } else {
                String strM68207a = C14969e.m68207a(C13488a.f57853Hl);
                if (TextUtils.isEmpty(strM68207a)) {
                    strM68207a = "点击跳转详情页或第三方应用";
                }
                c13492d.m62291ad("或" + strM68207a);
            }
        }
        c13492d.m62292av(C15133b.m69088eb(adInfo));
        return c13492d;
    }

    /* JADX INFO: renamed from: a */
    public static String m62289a(AdTemplate adTemplate, AdInfo adInfo, int i, int i2) {
        String strM68801aK = C15132a.m68801aK(adInfo);
        if (i == 2) {
            return i2 + "%";
        }
        if (i == 4) {
            return "继续下载";
        }
        if (i != 8) {
            return i != 12 ? strM68801aK : C15132a.m68822af(adInfo);
        }
        return C15132a.m68907cK(adTemplate);
    }

    /* JADX INFO: renamed from: a */
    private static String m62288a(AdInfo adInfo, int i) {
        if (i == 1) {
            if (C15133b.m69036dU(adInfo) == null) {
                return "";
            }
            return C15133b.m69036dU(adInfo);
        }
        if (i != 4 || C15133b.m69038dV(adInfo) == null) {
            return "";
        }
        return C15133b.m69038dV(adInfo);
    }

    /* JADX INFO: renamed from: a */
    private static String m62290a(AdTemplate adTemplate, AdInfo adInfo, C13609d c13609d) {
        if (C15132a.m68802aL(adInfo)) {
            return m62289a(adTemplate, adInfo, c13609d.m63313qn(), 0);
        }
        String strM62288a = m62288a(adInfo, f57866GF);
        return TextUtils.isEmpty(strM62288a) ? "点击跳转详情页或第三方应用" : strM62288a;
    }

    /* JADX INFO: renamed from: lW */
    public final String m62293lW() {
        return this.f57867GG;
    }

    /* JADX INFO: renamed from: ad */
    private void m62291ad(String str) {
        this.f57867GG = str;
    }

    /* JADX INFO: renamed from: lX */
    public final int m62294lX() {
        return this.f57868GH;
    }

    /* JADX INFO: renamed from: av */
    private void m62292av(int i) {
        this.f57868GH = i;
    }
}
