package com.bytedance.sdk.openadsdk.mediation.p831ad;

import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.Crop;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, Crop.REQUEST_EDIT_CROP})
public abstract class MediationSplashRequestInfo implements IMediationSplashRequestInfo {

    /* JADX INFO: renamed from: a */
    private String f52314a;

    /* JADX INFO: renamed from: dt */
    private String f52315dt;

    /* JADX INFO: renamed from: t */
    private String f52316t;

    /* JADX INFO: renamed from: vf */
    private String f52317vf;

    public MediationSplashRequestInfo(String str, String str2, String str3, String str4) {
        this.f52317vf = str;
        this.f52314a = str2;
        this.f52316t = str3;
        this.f52315dt = str4;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationSplashRequestInfo
    @Nullable
    public String getAdnName() {
        return this.f52317vf;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationSplashRequestInfo
    @Nullable
    public String getAdnSlotId() {
        return this.f52314a;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationSplashRequestInfo
    @Nullable
    public String getAppId() {
        return this.f52316t;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationSplashRequestInfo
    @Nullable
    public String getAppkey() {
        return this.f52315dt;
    }
}
