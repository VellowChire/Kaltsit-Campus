package com.beizi.fusion.asnp.common.analyse2.base.model.init;

import com.anythink.core.api.ATAdConst;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseUserModel extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(exclude = true, key = "oaid")
    private String oaid;

    @InterfaceC6439ng(exclude = true, key = "said")
    private String said;

    @InterfaceC6439ng(key = ATAdConst.KEY.USER_CUSTOM_DATA)
    private String userCustomData;

    @InterfaceC6439ng(key = "user_id")
    private String userId;

    @InterfaceC6439ng(key = "lmt")
    private String userLmt;

    public AnalyseUserModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public String m20044a() {
        return this.oaid;
    }

    /* JADX INFO: renamed from: b */
    public String m20045b() {
        return this.said;
    }

    /* JADX INFO: renamed from: c */
    public String m20046c() {
        return this.userCustomData;
    }

    /* JADX INFO: renamed from: d */
    public String m20047d() {
        return this.userId;
    }

    /* JADX INFO: renamed from: e */
    public String m20048e() {
        return this.userLmt;
    }
}
