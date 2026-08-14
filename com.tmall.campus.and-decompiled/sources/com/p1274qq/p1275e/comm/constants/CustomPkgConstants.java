package com.p1274qq.p1275e.comm.constants;

import android.text.TextUtils;
import com.p1274qq.p1275e.ads.ADActivity;
import com.p1274qq.p1275e.ads.LandscapeADActivity;
import com.p1274qq.p1275e.ads.PortraitADActivity;
import com.p1274qq.p1275e.ads.RewardvideoLandscapeADActivity;
import com.p1274qq.p1275e.ads.RewardvideoPortraitADActivity;
import com.p1274qq.p1275e.comm.DownloadService;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;

/* JADX INFO: loaded from: classes6.dex */
public class CustomPkgConstants {

    /* JADX INFO: renamed from: a */
    public static final String f64782a = DownloadService.class.getName();

    /* JADX INFO: renamed from: b */
    public static final String f64783b = ADActivity.class.getName();

    /* JADX INFO: renamed from: c */
    public static final String f64784c = PortraitADActivity.class.getName();

    /* JADX INFO: renamed from: d */
    public static final String f64785d = RewardvideoPortraitADActivity.class.getName();

    /* JADX INFO: renamed from: e */
    public static final String f64786e = LandscapeADActivity.class.getName();

    /* JADX INFO: renamed from: f */
    public static final String f64787f = RewardvideoLandscapeADActivity.class.getName();

    public static String getADActivityName() {
        String customADActivityClassName = GlobalSetting.getCustomADActivityClassName();
        return !TextUtils.isEmpty(customADActivityClassName) ? customADActivityClassName : f64783b;
    }

    public static String getAssetPluginXorKey() {
        return "";
    }

    public static String getDownLoadServiceName() {
        return f64782a;
    }

    public static String getLandscapeADActivityName() {
        String customLandscapeActivityClassName = GlobalSetting.getCustomLandscapeActivityClassName();
        return !TextUtils.isEmpty(customLandscapeActivityClassName) ? customLandscapeActivityClassName : f64786e;
    }

    public static String getPortraitADActivityName() {
        String customPortraitActivityClassName = GlobalSetting.getCustomPortraitActivityClassName();
        return !TextUtils.isEmpty(customPortraitActivityClassName) ? customPortraitActivityClassName : f64784c;
    }

    public static String getRewardvideoLandscapeADActivityName() {
        String customRewardvideoLandscapeActivityClassName = GlobalSetting.getCustomRewardvideoLandscapeActivityClassName();
        return !TextUtils.isEmpty(customRewardvideoLandscapeActivityClassName) ? customRewardvideoLandscapeActivityClassName : f64787f;
    }

    public static String getRewardvideoPortraitADActivityName() {
        String customRewardvideoPortraitActivityClassName = GlobalSetting.getCustomRewardvideoPortraitActivityClassName();
        return !TextUtils.isEmpty(customRewardvideoPortraitActivityClassName) ? customRewardvideoPortraitActivityClassName : f64785d;
    }
}
