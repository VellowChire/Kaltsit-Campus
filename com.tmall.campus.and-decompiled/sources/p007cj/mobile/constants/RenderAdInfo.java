package p007cj.mobile.constants;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RenderAdInfo {
    public String adIconUrl;
    public int adType;
    public int imgHeight;
    public List<String> imgListUrls;
    public int imgWidth;
    public String title = "";
    public String desc = "";
    public String imgUrl = "";
    public String buttonText = "";
    public String appName = "";
    public String appIconUrl = "";
    public String appAuthorName = "";
    public String appVersionName = "";

    public String getAdIconUrl() {
        return this.adIconUrl;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAppAuthorName() {
        return this.appAuthorName;
    }

    public String getAppIconUrl() {
        return this.appIconUrl;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppVersionName() {
        return this.appVersionName;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getImgHeight() {
        return this.imgHeight;
    }

    public List<String> getImgListUrls() {
        return this.imgListUrls;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getImgWidth() {
        return this.imgWidth;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAdIconUrl(String str) {
        this.adIconUrl = str;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setAppAuthorName(String str) {
        this.appAuthorName = str;
    }

    public void setAppIconUrl(String str) {
        this.appIconUrl = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppVersionName(String str) {
        this.appVersionName = str;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setImgHeight(int i) {
        this.imgHeight = i;
    }

    public void setImgListUrls(List<String> list) {
        this.imgListUrls = list;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setImgWidth(int i) {
        this.imgWidth = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
