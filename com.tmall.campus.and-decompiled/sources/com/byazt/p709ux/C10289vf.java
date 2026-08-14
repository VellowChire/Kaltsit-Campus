package com.byazt.p709ux;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.ux.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE, 16})
public final class C10289vf {
    /* JADX INFO: renamed from: vf */
    public static String m50333vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.equalsIgnoreCase("gdt")) {
            return "gdt";
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_PANGLE)) {
            return MediationConstant.ADN_PANGLE;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_MINTEGRAL)) {
            return MediationConstant.ADN_MINTEGRAL;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_UNITY)) {
            return MediationConstant.ADN_UNITY;
        }
        if (str.equalsIgnoreCase("baidu")) {
            return "baidu";
        }
        if (str.equalsIgnoreCase("ks")) {
            return "ks";
        }
        if (str.equalsIgnoreCase("sigmob")) {
            return "sigmob";
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_KLEVIN)) {
            return MediationConstant.ADN_KLEVIN;
        }
        return str.equalsIgnoreCase("xiaomi") ? "xiaomi" : str;
    }

    /* JADX INFO: renamed from: a */
    public static int m50328a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.startsWith("gdt")) {
            return 3;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_PANGLE)) {
            return 1;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_MINTEGRAL)) {
            return 4;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_UNITY)) {
            return 5;
        }
        if (str.equalsIgnoreCase("baidu")) {
            return 6;
        }
        if (str.equalsIgnoreCase("ks")) {
            return 7;
        }
        if (str.equalsIgnoreCase("sigmob")) {
            return 8;
        }
        if (str.equalsIgnoreCase(MediationConstant.ADN_KLEVIN)) {
            return 9;
        }
        return str.equalsIgnoreCase("xiaomi") ? 10 : -1;
    }

    /* JADX INFO: renamed from: vf */
    public static String m50330vf(int i) {
        if (i == 3) {
            return "gdt";
        }
        if (i == 1) {
            return MediationConstant.ADN_PANGLE;
        }
        if (i == 4) {
            return MediationConstant.ADN_MINTEGRAL;
        }
        if (i == 5) {
            return MediationConstant.ADN_UNITY;
        }
        if (i == 6) {
            return "baidu";
        }
        if (i == 7) {
            return "ks";
        }
        if (i == 8) {
            return "sigmob";
        }
        if (i == 9) {
            return MediationConstant.ADN_KLEVIN;
        }
        if (i == 10) {
            return "xiaomi";
        }
        if (i == -1) {
            return "custom";
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m50329a(int i) {
        switch (i) {
            case 1:
                return C4559i.o.f11462c;
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                return "Native";
            case 6:
            default:
                return "UnKnow";
            case 7:
                return "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "Draw";
            case 10:
                return "InterstitialFull";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m50331vf(int i, int i2) {
        switch (i) {
            case 1:
                return C4559i.o.f11462c;
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                if (i2 == 4) {
                    return "Native";
                }
                if (i2 == 5) {
                    return "Draw";
                }
                if (i2 == 3) {
                    return C4559i.o.f11462c;
                }
                return "Native";
            case 6:
            default:
                return null;
            case 7:
                if (i2 == 6) {
                    return "RewardVideo";
                }
                return i2 == 7 ? "FullVideo" : i2 == 8 ? "Interstitial" : "RewardVideo";
            case 8:
                return "FullVideo";
            case 9:
                return "Draw";
            case 10:
                if (i2 == 1) {
                    return "Interstitial";
                }
                if (i2 == 2) {
                    return "FullVideo";
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m50332vf(int i, int i2, C9711fo c9711fo) {
        switch (i) {
            case 1:
                return C4559i.o.f11462c;
            case 2:
                return "Interstitial";
            case 3:
            case 4:
                return "Splash";
            case 5:
                if (i2 != 4) {
                    if (i2 == 5) {
                        return "NativeDraw";
                    }
                    if (i2 == 3) {
                        return C4559i.o.f11462c;
                    }
                    return "Native-自渲染";
                }
                if (c9711fo == null) {
                    return "Native-自渲染";
                }
                int iM46687fo = c9711fo.m46687fo();
                if (TextUtils.equals(c9711fo.m46680cz(), "baidu") && (iM46687fo == 1 || iM46687fo == 2)) {
                    return "Native-自渲染";
                }
                if (iM46687fo != 1 && iM46687fo != 3) {
                    return "Native-自渲染";
                }
                return "Native-模板渲染";
            case 6:
            default:
                return null;
            case 7:
                if (i2 == 6) {
                    return "Reward_RewardVideo";
                }
                if (i2 == 7) {
                    return "Reward_FullVideo";
                }
                if (i2 != 8) {
                    return "Reward_RewardVideo";
                }
                return "Reward_Interstitial";
            case 8:
                return "FullVideo";
            case 9:
                return "NativeDraw";
            case 10:
                if (i2 == 1) {
                    return "InterstitialFull—Interstitial";
                }
                if (i2 == 2) {
                    return "InterstitialFull—FullVideo";
                }
                return null;
        }
    }
}
