package com.tmall.campus.p1481ad.takuad;

import com.anythink.core.api.ATSDK;
import com.anythink.network.baidu.BaiduATCustomController;
import com.anythink.network.baidu.BaiduATInitManager;
import com.anythink.network.beizi.BzATInitManager;
import com.anythink.network.meishu.MsATInitManager;
import com.anythink.network.octopus.ZyATInitManager;
import com.anythink.network.p221ks.KSATCustomController;
import com.anythink.network.p221ks.KSATInitManager;
import com.anythink.network.qumeng.QMATInitManager;
import com.anythink.network.toutiao.TTATInitManager;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.beizi.fusion.BeiZiCustomController;
import com.beizi.p235ad.model.BeiZiLocation;
import com.bytedance.sdk.openadsdk.LocationProvider;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.kwad.sdk.api.KsCustomController;
import com.meishu.sdk.core.MSAdConfig;
import com.octopus.p1218ad.OctopusAdSdkController;
import com.octopus.p1218ad.model.OctLocation;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.qumeng.advlib.core.IQLocation;
import com.qumeng.advlib.core.QMCustomControl;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DecryptUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.CJMobileAd;

/* JADX INFO: compiled from: TakuManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\tR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/TakuManager;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "initTaku", "()V", "", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "configureAdSdkPrivacySettings", "forbidOctopus", "forbidBeiZi", "forbidMS", "forbidGDT", "forbidKuaishou", "forbidGroMore", "forbidBaidu", "forbidQumeng", "forbidLingye", "appId", "appKey", "initSdk", "takuAppId", "Ljava/lang/String;", "takuAppKey", "zjAppId", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TakuManager implements IConfigListener {

    @NotNull
    public static final TakuManager INSTANCE = new TakuManager();

    @Nullable
    public static String takuAppId;

    @Nullable
    public static String takuAppKey;

    @Nullable
    public static String zjAppId;

    public final void initTaku() {
        if (AppInfo.INSTANCE.isMainProcess()) {
            takuAppId = ConfigUtils.readStringConfig("advertisement_taku_app_id", "a673d7850b527c");
            takuAppKey = ConfigUtils.readStringConfig("advertisement_taku_app_key", "1b216bfd4471ec18c70ea40e67a06b63");
            zjAppId = ConfigUtils.readStringConfig("advertisement_zj_app_id", "Z2783546996");
            Configuration configuration = Configuration.INSTANCE;
            configuration.observe("advertisement_taku_app_id", this);
            configuration.observe("advertisement_taku_app_key", this);
            configuration.observe("advertisement_zj_app_id", this);
            String str = takuAppId;
            String str2 = str != null ? str : "a673d7850b527c";
            String str3 = takuAppKey;
            initSdk(str2, str3 != null ? str3 : "1b216bfd4471ec18c70ea40e67a06b63");
            configureAdSdkPrivacySettings();
        }
    }

    public final void configureAdSdkPrivacySettings() {
        forbidGDT();
        forbidKuaishou();
        forbidGroMore();
        forbidBaidu();
        forbidQumeng();
        forbidMS();
        forbidLingye();
        forbidBeiZi();
        forbidOctopus();
    }

    public final void forbidOctopus() {
        ZyATInitManager.getInstance().setOctopusAdSdkController(new OctopusAdSdkController() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidOctopus.1
            @Override // com.octopus.p1218ad.OctopusAdSdkController
            @Nullable
            public OctLocation getLocation() {
                return null;
            }

            @Override // com.octopus.p1218ad.OctopusAdSdkController
            public boolean isCanShake() {
                return true;
            }

            @Override // com.octopus.p1218ad.OctopusAdSdkController
            public boolean isCanUseAppList() {
                return false;
            }

            @Override // com.octopus.p1218ad.OctopusAdSdkController
            public boolean isCanUseLocation() {
                return false;
            }

            @Override // com.octopus.p1218ad.OctopusAdSdkController
            public boolean isCanUseOaid() {
                return true;
            }

            @Override // com.octopus.p1218ad.OctopusAdSdkController
            public boolean isCanUsePhoneState() {
                return false;
            }

            @Override // com.octopus.p1218ad.OctopusAdSdkController
            @NotNull
            public String getOaid() {
                return "";
            }
        });
    }

    public final void forbidBeiZi() {
        BzATInitManager.getInstance().setBeiZiCustomController(new BeiZiCustomController() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidBeiZi.1
            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean forbidSensor() {
                return false;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            @Nullable
            public String getAndroidId() {
                return null;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            @Nullable
            public String getDevOaid() {
                return null;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            @Nullable
            public BeiZiLocation getLocation() {
                return null;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            @Nullable
            public String getOaidVersion() {
                return null;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseAndroidId() {
                return true;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseAppList() {
                return false;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseGaid() {
                return false;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseLocation() {
                return false;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseOaid() {
                return true;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUsePhoneState() {
                return false;
            }

            @Override // com.beizi.fusion.BeiZiCustomController
            public boolean isCanUseWifiState() {
                return false;
            }
        });
    }

    public final void forbidMS() {
        MsATInitManager.getInstance().setMSAdConfigBuilder(new MSAdConfig.Builder().enableInstallBroadcast(false));
        MsATInitManager.getInstance().setCustomController(new MSAdConfig.CustomController() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidMS.1
            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean canReadInstalledPackages() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean canUseMacAddress() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean canUseStoragePermission() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean isCanUseImsi() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean isCanUseLocation() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean isCanUsePermissionRecordAudio() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean isCanUsePhoneState() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean isCanUseWifiState() {
                return false;
            }

            @Override // com.meishu.sdk.core.MSAdConfig.CustomController
            public boolean isCsjUsePhoneState() {
                return false;
            }
        });
    }

    public final void forbidGDT() {
        HashMap map = new HashMap();
        map.put("hieib", Boolean.FALSE);
        GlobalSetting.setConvOptimizeInfo(map);
        GlobalSetting.setEnableCollectAppInstallStatus(false);
        HashMap map2 = new HashMap();
        map2.put("sensor_ts", "0");
        GlobalSetting.setExtraUserData(map2);
    }

    public final void forbidKuaishou() {
        KSATInitManager.getInstance().setKSATCustomController(new KSATCustomController() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidKuaishou.1
            @Override // com.anythink.network.p221ks.KSATCustomController
            public boolean getCanReadICCID() {
                return false;
            }

            @Override // com.anythink.network.p221ks.KSATCustomController
            public boolean getCanReadMacAddress() {
                return false;
            }

            @Override // com.anythink.network.p221ks.KSATCustomController
            public boolean getCanReadNearbyWifiList() {
                return false;
            }

            @Override // com.anythink.network.p221ks.KSATCustomController
            @NotNull
            public KsCustomController getKsCustomeController() {
                return new KsCustomController() { // from class: com.tmall.campus.ad.takuad.TakuManager$forbidKuaishou$1$getKsCustomeController$1
                    @Override // com.kwad.sdk.api.KsCustomController
                    public boolean canReadInstalledPackages() {
                        return false;
                    }

                    @Override // com.kwad.sdk.api.KsCustomController
                    public boolean canReadLocation() {
                        return false;
                    }

                    @Override // com.kwad.sdk.api.KsCustomController
                    public boolean canUseMacAddress() {
                        return false;
                    }

                    @Override // com.kwad.sdk.api.KsCustomController
                    public boolean canUsePhoneState() {
                        return false;
                    }

                    @Override // com.kwad.sdk.api.KsCustomController
                    public boolean canUseStoragePermission() {
                        return false;
                    }
                };
            }
        });
    }

    public final void forbidGroMore() {
        TTATInitManager.getInstance().setTtCustomController(new TTCustomController() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidGroMore.1
            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean alist() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @Nullable
            public String getDevImei() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @Nullable
            public String getMacAddress() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @Nullable
            public LocationProvider getTTLocation() {
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseLocation() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUsePhoneState() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseWifiState() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseWriteExternal() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            @NotNull
            public Map<String, Object> userPrivacyConfig() {
                HashMap map = new HashMap();
                map.put("mcod", "0");
                map.put("motion_info", "0");
                return map;
            }
        });
    }

    public final void forbidBaidu() {
        BDAdConfig.Builder builder = new BDAdConfig.Builder();
        builder.putExtraParam("pk_change_rc", "false");
        builder.putExtraParam("mi_market_rc", "false");
        BaiduATInitManager.getInstance().setBDAdConfigBuilder(builder);
        BaiduATInitManager.getInstance().setBaiduATCustomController(new BaiduATCustomController() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidBaidu.1
            @Override // com.anythink.network.baidu.BaiduATCustomController
            public boolean getPermissionAppList() {
                return false;
            }

            @Override // com.anythink.network.baidu.BaiduATCustomController
            public boolean getPermissionAppUpdate() {
                return false;
            }

            @Override // com.anythink.network.baidu.BaiduATCustomController
            public boolean getPermissionLocation() {
                return false;
            }

            @Override // com.anythink.network.baidu.BaiduATCustomController
            public boolean getPermissionReadDeviceID() {
                return false;
            }

            @Override // com.anythink.network.baidu.BaiduATCustomController
            public boolean getPermissionRunningApp() {
                return false;
            }

            @Override // com.anythink.network.baidu.BaiduATCustomController
            public boolean getPermissionStorage() {
                return false;
            }
        });
    }

    public final void forbidQumeng() {
        QMATInitManager.getInstance().setQMCustomControl(new QMCustomControl() { // from class: com.tmall.campus.ad.takuad.TakuManager.forbidQumeng.1
            @Override // com.qumeng.advlib.core.QMCustomControl
            @Nullable
            public IQLocation getQLocation() {
                return null;
            }

            @Override // com.qumeng.advlib.core.QMCustomControl
            public boolean isCanUseAppList() {
                return false;
            }
        });
    }

    public final void forbidLingye() {
        CJMobileAd.isCanUseAppList(false);
    }

    public final void initSdk(String appId, String appKey) {
        HashMap map = new HashMap();
        DecryptUtil decryptUtil = DecryptUtil.INSTANCE;
        AppInfo appInfo = AppInfo.INSTANCE;
        map.put("user_id", decryptUtil.encryptUserId(appInfo.getUtdid()));
        ATSDK.initCustomMap(map);
        ATSDK.init(appInfo.getApplication(), appId, appKey);
        SDMSDK.getInstance().getSetting().deniedUploadDeviceInfo("it_src");
        ATSDK.start();
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "advertisement_taku_app_id")) {
            takuAppId = value == null ? "a673d7850b527c" : value;
        }
        if (Intrinsics.areEqual(config, "advertisement_taku_app_key")) {
            takuAppKey = value == null ? "1b216bfd4471ec18c70ea40e67a06b63" : value;
        }
        if (Intrinsics.areEqual(config, "advertisement_zj_app_id")) {
            if (value == null) {
                value = "Z2783546996";
            }
            zjAppId = value;
        }
    }
}
