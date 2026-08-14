package com.byazt.ydj;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.ydj.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C10890g {
    /* JADX INFO: renamed from: a */
    public static boolean m53120a() {
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m53123dt() {
        return false;
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m53124fo() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m53125g() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m53127i() {
        return false;
    }

    /* JADX INFO: renamed from: ju */
    public static boolean m53129ju() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53136vf() {
        return true;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m53137w() {
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m53139z() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m53134t() {
        return Build.VERSION.SDK_INT <= 28;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m53132mj() {
        return Build.VERSION.SDK_INT <= 28;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m53138y() {
        int i = Build.VERSION.SDK_INT;
        return i >= 29 && i <= 30;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m53130l() {
        return Build.VERSION.SDK_INT <= 28;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m53126h() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: lg */
    public static boolean m53131lg() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return i == 28 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: qa */
    public static boolean m53133qa() {
        return Build.VERSION.SDK_INT == 29;
    }

    /* JADX INFO: renamed from: cz */
    public static boolean m53122cz() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: jq */
    public static boolean m53128jq() {
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            return i == 30 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: tn */
    public static boolean m53135tn() {
        return TextUtils.equals(Build.BRAND.toLowerCase(), AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m53121c() {
        return TextUtils.equals(Build.BRAND.toLowerCase(), "samsung");
    }
}
