package com.beizi.fusion.asnp.common.analyse2.base.model.init;

import com.amap.api.fence.GeoFence;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import com.bykv.p828vk.component.ttvideo.utils.AVErrorInfo;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseLogStrategyModel extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(key = "acceptEncrypt")
    private String acceptEncrypt;

    @InterfaceC6439ng(key = AVErrorInfo.CRASH)
    private AnalyseCrashModel crashModel;

    @InterfaceC6439ng(key = "customData")
    private String customData;

    @InterfaceC6439ng(key = GeoFence.BUNDLE_KEY_CUSTOMID)
    private String customID;

    @InterfaceC6439ng(key = "event")
    private List<AnalyseEventModel> eventModels;

    @InterfaceC6439ng(key = "version")
    private String version;

    public AnalyseLogStrategyModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public String m20041a() {
        return this.acceptEncrypt;
    }

    /* JADX INFO: renamed from: b */
    public AnalyseCrashModel m20042b() {
        return this.crashModel;
    }

    public String getCustomData() {
        return this.customData;
    }

    public List getEventModels() {
        return this.eventModels;
    }

    public String getVersion() {
        return this.version;
    }
}
