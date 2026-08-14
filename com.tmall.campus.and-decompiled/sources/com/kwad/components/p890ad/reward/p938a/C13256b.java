package com.kwad.components.p890ad.reward.p938a;

import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13256b {
    /* JADX INFO: renamed from: hL */
    public static int m60895hL() {
        return C13255a.f56504uo.getValue().intValue();
    }

    /* JADX INFO: renamed from: hM */
    public static String m60896hM() {
        return C13255a.f56508us.getValue();
    }

    /* JADX INFO: renamed from: hN */
    public static int m60897hN() {
        return C13255a.f56505up.getValue().intValue();
    }

    /* JADX INFO: renamed from: hO */
    public static boolean m60898hO() {
        return C13255a.f56507ur.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: hP */
    public static int m60899hP() {
        return C13255a.f56506uq.getValue().intValue();
    }

    /* JADX INFO: renamed from: hQ */
    private static boolean m60900hQ() {
        return C13255a.f56510uu.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m60911j(AdInfo adInfo) {
        return !m60912k(adInfo) && C15132a.m68923cW(adInfo) && m60900hQ();
    }

    /* JADX INFO: renamed from: k */
    public static boolean m60912k(AdInfo adInfo) {
        return C15132a.m68923cW(adInfo) && C13255a.f56512uw.getValue().intValue() == 1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m60913l(AdInfo adInfo) {
        return m60911j(adInfo);
    }

    /* JADX INFO: renamed from: hR */
    public static float m60901hR() {
        return C13255a.f56515uz.getValue().floatValue();
    }

    /* JADX INFO: renamed from: hS */
    public static boolean m60902hS() {
        return C13255a.f56515uz.getValue().floatValue() > 0.0f && C13255a.f56515uz.getValue().floatValue() < 1.0f;
    }

    /* JADX INFO: renamed from: hT */
    public static boolean m60903hT() {
        return C13255a.f56498uA.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: hU */
    public static long m60904hU() {
        return C13255a.f56513ux.getValue().intValue();
    }

    /* JADX INFO: renamed from: hV */
    public static int m60905hV() {
        return C13255a.f56514uy.getValue().intValue();
    }

    /* JADX INFO: renamed from: hW */
    public static int m60906hW() {
        return C13255a.f56499uB.getValue().intValue();
    }

    /* JADX INFO: renamed from: hX */
    public static boolean m60907hX() {
        return C13255a.f56500uC.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: hY */
    public static boolean m60908hY() {
        return C13255a.f56501uD.getValue().intValue() == 1 || C13255a.f56501uD.getValue().intValue() == 3;
    }

    /* JADX INFO: renamed from: hZ */
    public static boolean m60909hZ() {
        return C13255a.f56502uE.getValue().booleanValue();
    }

    /* JADX INFO: renamed from: ia */
    public static boolean m60910ia() {
        return C13255a.f56503uF.getValue().booleanValue();
    }
}
