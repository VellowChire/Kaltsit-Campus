package p007cj.mobile.adsdk.lib.model;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;
import p007cj.mobile.C1597_j;
import p007cj.mobile._ib;
import p007cj.mobile._p5;

/* JADX INFO: loaded from: classes.dex */
public class AppInfo implements Serializable {
    public String appVersion;
    public String developers;
    public String functionDescUrl;
    private String icon_url;
    private String name;
    private String package_name;
    public String permissionProtocolUrl;
    public String privacyProtocolUrl;
    private _p5 wechatExt;

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getDevelopers() {
        return this.developers;
    }

    public String getFunctionDescUrl() {
        return this.functionDescUrl;
    }

    public String getIcon_url() {
        return this.icon_url;
    }

    public String getName() {
        return this.name;
    }

    public String getPackage_name() {
        return this.package_name;
    }

    public String getPermissionProtocolUrl() {
        return this.permissionProtocolUrl;
    }

    public String getPrivacyProtocolUrl() {
        return this.privacyProtocolUrl;
    }

    public _p5 getWechatExt() {
        return this.wechatExt;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setDevelopers(String str) {
        this.developers = str;
    }

    public void setFunctionDescUrl(String str) {
        this.functionDescUrl = str;
    }

    public void setIcon_url(String str) {
        this.icon_url = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPackage_name(String str) {
        this.package_name = str;
    }

    public void setPermissionProtocolUrl(String str) {
        this.permissionProtocolUrl = str;
    }

    public void setPrivacyProtocolUrl(String str) {
        this.privacyProtocolUrl = str;
    }

    public void setWechatExt(_p5 _p5Var) {
        this.wechatExt = _p5Var;
    }

    public String toString() {
        StringBuilder sbM798_a = C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(C1597_j.m798_a(_ib.m779_a("AppInfo{icon_url='"), this.icon_url, DinamicTokenizer.TokenSQ, ", name='"), this.name, DinamicTokenizer.TokenSQ, ", package_name='"), this.package_name, DinamicTokenizer.TokenSQ, ", appVersion='"), this.appVersion, DinamicTokenizer.TokenSQ, ", developers='"), this.developers, DinamicTokenizer.TokenSQ, ", privacyProtocolUrl='"), this.privacyProtocolUrl, DinamicTokenizer.TokenSQ, ", permissionProtocolUrl='"), this.permissionProtocolUrl, DinamicTokenizer.TokenSQ, ", functionDescUrl='");
        sbM798_a.append(this.functionDescUrl);
        sbM798_a.append(DinamicTokenizer.TokenSQ);
        sbM798_a.append(DinamicTokenizer.TokenRBR);
        return sbM798_a.toString();
    }
}
