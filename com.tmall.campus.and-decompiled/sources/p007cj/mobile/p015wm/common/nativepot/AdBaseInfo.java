package p007cj.mobile.p015wm.common.nativepot;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class AdBaseInfo {
    public String adLogoUrl;
    public String crid;
    public String desc;
    public WMDownloadAppInfo downloadAppInfo;
    public String iconURL;
    public String imageUrl;
    public List<String> imageUrls;
    public InteractionType interactionType;
    public MaterialType materialType;
    public int pictureHeight;
    public int pictureWidth;
    public String title;
    public int videoHeight;
    public String videoUrl;
    public int videoWidth;

    public enum InteractionType {
        NORMAL,
        DOWNLOAD
    }

    public enum MaterialType {
        NORMAL,
        VIDEO,
        HTML
    }

    public static class WMDownloadAppInfo {
        public List<WMPermission> WMPermissionList;
        public String appDescContent;
        public String appDescUrl;
        public String appDeveloper;
        public String appIconUrl;
        public String appName;
        public long appSize;
        public String appVersion;
        public String permissionUrl;
        public String privacyUrl;

        public String getAppDescContent() {
            return this.appDescContent;
        }

        public String getAppDescUrl() {
            return this.appDescUrl;
        }

        public String getAppDeveloper() {
            return this.appDeveloper;
        }

        public String getAppIconUrl() {
            return this.appIconUrl;
        }

        public String getAppName() {
            return this.appName;
        }

        public long getAppSize() {
            return this.appSize;
        }

        public String getAppVersion() {
            return this.appVersion;
        }

        public List<WMPermission> getPermissionList() {
            return this.WMPermissionList;
        }

        public String getPermissionUrl() {
            return this.permissionUrl;
        }

        public String getPrivacyUrl() {
            return this.privacyUrl;
        }

        public void setAppDescContent(String str) {
            this.appDescContent = str;
        }

        public void setAppDescUrl(String str) {
            this.appDescUrl = str;
        }

        public void setAppDeveloper(String str) {
            this.appDeveloper = str;
        }

        public void setAppIconUrl(String str) {
            this.appIconUrl = str;
        }

        public void setAppName(String str) {
            this.appName = str;
        }

        public void setAppSize(long j) {
            this.appSize = j;
        }

        public void setAppVersion(String str) {
            this.appVersion = str;
        }

        public void setPermissionList(List<WMPermission> list) {
            this.WMPermissionList = list;
        }

        public void setPermissionUrl(String str) {
            this.permissionUrl = str;
        }

        public void setPrivacyUrl(String str) {
            this.privacyUrl = str;
        }

        public String toString() {
            return dexc.dexa("EpxompbeBqqJogp|bqqObnf>(") + this.appName + DinamicTokenizer.TokenSQ + dexc.dexa("-!bqqWfstjpo>(") + this.appVersion + DinamicTokenizer.TokenSQ + dexc.dexa("-!bqqEfwfmpqfs>(") + this.appDeveloper + DinamicTokenizer.TokenSQ + dexc.dexa("-!bqqEftdVsm>(") + this.appDescUrl + DinamicTokenizer.TokenSQ + dexc.dexa("-!bqqEftdDpoufou>(") + this.appDescContent + DinamicTokenizer.TokenSQ + dexc.dexa("-!qfsnjttjpoVsm>(") + this.permissionUrl + DinamicTokenizer.TokenSQ + dexc.dexa("-!qfsnjttjpoMjtu>") + this.WMPermissionList + dexc.dexa("-!qsjwbdzVsm>(") + this.privacyUrl + DinamicTokenizer.TokenSQ + dexc.dexa("-!bqqJdpoVsm>(") + this.appIconUrl + DinamicTokenizer.TokenSQ + dexc.dexa("-!bqqTj{f>") + this.appSize + DinamicTokenizer.TokenRBR;
        }
    }

    public String getAdLogoUrl() {
        return this.adLogoUrl;
    }

    public String getCrid() {
        return this.crid;
    }

    public String getDesc() {
        return this.desc;
    }

    public WMDownloadAppInfo getDownloadAppInfo() {
        return this.downloadAppInfo;
    }

    public String getIconURL() {
        return this.iconURL;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public List<String> getImageUrls() {
        return this.imageUrls;
    }

    public InteractionType getInteractionType() {
        return this.interactionType;
    }

    public MaterialType getMaterialType() {
        return this.materialType;
    }

    public int getPictureHeight() {
        return this.pictureHeight;
    }

    public int getPictureWidth() {
        return this.pictureWidth;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }

    public void setAdLogoUrl(String str) {
        this.adLogoUrl = str;
    }

    public void setCrid(String str) {
        this.crid = str;
    }

    public AdBaseInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public AdBaseInfo setDownloadAppInfo(WMDownloadAppInfo wMDownloadAppInfo) {
        this.downloadAppInfo = wMDownloadAppInfo;
        return this;
    }

    public AdBaseInfo setIconURL(String str) {
        this.iconURL = str;
        return this;
    }

    public AdBaseInfo setImageUrl(String str) {
        this.imageUrl = str;
        return this;
    }

    public AdBaseInfo setImageUrls(List<String> list) {
        this.imageUrls = list;
        return this;
    }

    public AdBaseInfo setInteractionType(InteractionType interactionType) {
        this.interactionType = interactionType;
        return this;
    }

    public AdBaseInfo setMaterialType(MaterialType materialType) {
        this.materialType = materialType;
        return this;
    }

    public AdBaseInfo setPictureHeight(int i) {
        this.pictureHeight = i;
        return this;
    }

    public AdBaseInfo setPictureWidth(int i) {
        this.pictureWidth = i;
        return this;
    }

    public AdBaseInfo setTitle(String str) {
        this.title = str;
        return this;
    }

    public AdBaseInfo setVideoHeight(int i) {
        this.videoHeight = i;
        return this;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public AdBaseInfo setVideoWidth(int i) {
        this.videoWidth = i;
        return this;
    }

    public String toString() {
        return dexc.dexa("BeCbtfJogp|ujumf>(") + this.title + DinamicTokenizer.TokenSQ + dexc.dexa("-!jdpoVSM>(") + this.iconURL + DinamicTokenizer.TokenSQ + dexc.dexa("-!eftd>(") + this.desc + DinamicTokenizer.TokenSQ + dexc.dexa("-!jnbhfVsm>(") + this.imageUrl + DinamicTokenizer.TokenSQ + dexc.dexa("-!jnbhfVsmt>") + this.imageUrls + dexc.dexa("-!qjduvsfXjeui>") + this.pictureWidth + dexc.dexa("-!qjduvsfIfjhiu>") + this.pictureHeight + dexc.dexa("-!wjefpXjeui>") + this.videoWidth + dexc.dexa("-!wjefpIfjhiu>") + this.videoHeight + dexc.dexa("-!nbufsjbmUzqf>") + this.materialType + dexc.dexa("-!joufsbdujpoUzqf>") + this.interactionType + dexc.dexa("-!epxompbeBqqJogp>") + this.downloadAppInfo + DinamicTokenizer.TokenRBR;
    }
}
