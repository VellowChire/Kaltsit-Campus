package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down;

import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.permission.PermissionModel;
import com.meishu.sdk.core.view.DownloadView;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class DownloadInfoModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "md5")
    private String apkMD5;

    @InterfaceC6439ng(key = "appIntro")
    private String appIntroduction;

    @InterfaceC6439ng(key = "bundle")
    private String bundle;

    @InterfaceC6439ng(key = "developer")
    private String developer;

    @InterfaceC6439ng(key = "iconUrl")
    private String iconUrl;

    @InterfaceC6439ng(key = "name")
    private String name;

    @InterfaceC6439ng(key = DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION)
    private List<PermissionModel> permission;

    @InterfaceC6439ng(key = "permissionUrl")
    private String permissionUrl;

    @InterfaceC6439ng(key = "policy")
    private String policy;

    @InterfaceC6439ng(key = "policyUrl")
    private String policyUrl;

    @InterfaceC6439ng(key = "size")
    private String size;

    @InterfaceC6439ng(key = "version")
    private String version;

    public DownloadInfoModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getApkMD5() {
        return this.apkMD5;
    }

    public String getAppIntroduction() {
        return this.appIntroduction;
    }

    public String getBundle() {
        return this.bundle;
    }

    public String getDeveloper() {
        return this.developer;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getName() {
        return this.name;
    }

    public List<PermissionModel> getPermission() {
        return this.permission;
    }

    public String getPermissionUrl() {
        return this.permissionUrl;
    }

    public String getPolicy() {
        return this.policy;
    }

    public String getPolicyUrl() {
        return this.policyUrl;
    }

    public String getSize() {
        return this.size;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isConformanceByDlInfo() {
        if (TextUtils.isEmpty(this.name) || TextUtils.isEmpty(this.developer) || TextUtils.isEmpty(this.version)) {
            return false;
        }
        if (TextUtils.isEmpty(this.policy) && TextUtils.isEmpty(this.policyUrl)) {
            return false;
        }
        List<PermissionModel> list = this.permission;
        return (((list == null || list.isEmpty()) && TextUtils.isEmpty(this.permissionUrl)) || TextUtils.isEmpty(this.appIntroduction)) ? false : true;
    }
}
