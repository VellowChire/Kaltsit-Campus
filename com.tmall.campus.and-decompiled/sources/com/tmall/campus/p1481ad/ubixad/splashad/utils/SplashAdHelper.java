package com.tmall.campus.p1481ad.ubixad.splashad.utils;

import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SplashAdHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/splashad/utils/SplashAdHelper;", "", "()V", "checkTakuColdAd", "", "checkTakuHotAd", "checkVocColdAd", "checkVocHotAd", "checkZMColdAd", "checkZMHotAd", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SplashAdHelper {

    @NotNull
    public static final SplashAdHelper INSTANCE = new SplashAdHelper();

    public final boolean checkVocColdAd() {
        return ProgramConfigUtils.checkProgramAd$default(ProgramConfigUtils.INSTANCE, AdConfigNode.VOC_COLD_SPLASH.getProgramNode(), null, 2, null);
    }

    public final boolean checkVocHotAd() {
        return ProgramConfigUtils.checkProgramAd$default(ProgramConfigUtils.INSTANCE, AdConfigNode.VOC_HOT_SPLASH.getProgramNode(), null, 2, null);
    }

    public final boolean checkZMColdAd() {
        return ProgramConfigUtils.checkProgramAd$default(ProgramConfigUtils.INSTANCE, AdConfigNode.ZM_TAKU_POP.getProgramNode(), null, 2, null);
    }

    public final boolean checkZMHotAd() {
        return ProgramConfigUtils.checkProgramAd$default(ProgramConfigUtils.INSTANCE, AdConfigNode.ZM_TAKU_HOTSPLASH.getProgramNode(), null, 2, null);
    }

    public final boolean checkTakuColdAd() {
        return ProgramConfigUtils.checkProgramAd$default(ProgramConfigUtils.INSTANCE, AdConfigNode.CF_COLD_SPLASH.getProgramNode(), null, 2, null);
    }

    public final boolean checkTakuHotAd() {
        return ProgramConfigUtils.checkProgramAd$default(ProgramConfigUtils.INSTANCE, AdConfigNode.CF_HOT_SPLASH.getProgramNode(), null, 2, null);
    }
}
