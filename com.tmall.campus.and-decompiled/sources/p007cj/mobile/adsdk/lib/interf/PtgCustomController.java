package p007cj.mobile.adsdk.lib.interf;

import java.util.List;
import p007cj.mobile.adsdk.lib.model.AdLocation;

/* JADX INFO: loaded from: classes.dex */
public abstract class PtgCustomController {
    public String getAliBoot() {
        return "";
    }

    public String getAliUpdate() {
        return "";
    }

    public String getMediaAndroidId() {
        return "";
    }

    public String getMediaDeviceImei() {
        return "";
    }

    public String getMediaDeviceOaId() {
        return "";
    }

    public List<String> getMediaInstalledPackages() {
        return null;
    }

    public AdLocation getMediaLocation() {
        return null;
    }

    public String getMediaMacAddress() {
        return "";
    }

    public boolean isAllowHardDiskSizeKBytes() {
        return true;
    }

    public boolean isAllowSDKInstallList() {
        return true;
    }

    public boolean isAllowSDKObtainAndroidId() {
        return true;
    }

    public boolean isAllowSDKObtainLocation() {
        return false;
    }

    @Deprecated
    public boolean isAllowSDKObtainNetworkState() {
        return true;
    }

    public boolean isAllowSDKObtainOaId() {
        return true;
    }

    @Deprecated
    public boolean isAllowSDKObtainStoragePermission() {
        return true;
    }

    public boolean isAllowSDKObtainWifiState() {
        return true;
    }

    public boolean isAllowSDKObtainWriteExternal() {
        return true;
    }

    public boolean isCanUseCarrier() {
        return true;
    }
}
