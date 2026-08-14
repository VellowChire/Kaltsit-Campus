package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.permission;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.meishu.sdk.core.view.DownloadView;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class PermissionModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = DownloadView.CLICK_DOWNLOAD_INFO_TYPE_DESCRIBE)
    private String describe;

    @InterfaceC6439ng(key = "permissionType")
    private String permissionType;

    @InterfaceC6439ng(key = "title")
    private String title;

    public PermissionModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getPermissionType() {
        return this.permissionType;
    }

    public String getTitle() {
        return this.title;
    }
}
