package com.beizi.fusion.asnp.common.analyse2.base.model.biz;

import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ASNPExtraLog extends AnalyseAdEventLog {

    @InterfaceC6439ng(key = "click_type")
    private String clickType;

    @InterfaceC6439ng(key = "creative_id")
    private String creativeId;

    @InterfaceC6439ng(key = "dsp_id")
    private String dspId;

    @InterfaceC6439ng(key = "ecpm")
    private String ecpm;

    @InterfaceC6439ng(key = "floor_price")
    private String floorPrice;

    @InterfaceC6439ng(key = "material_id")
    private String materialId;

    @InterfaceC6439ng(key = "order_id")
    private String orderId;

    @InterfaceC6439ng(key = "scheme_id")
    private String schemeId;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class ASNPAnalyseAdEventLogWrapper extends AnalyseSimpleLog.AnalyseSimpleLogWrapper implements InterfaceC6325k2.a {

        @InterfaceC6439ng(key = "click_type")
        private String clickType;

        @InterfaceC6439ng(key = "creative_id")
        private String creativeId;

        @InterfaceC6439ng(key = "dsp_id")
        private String dspId;

        @InterfaceC6439ng(key = "ecpm")
        private String ecpm;

        @InterfaceC6439ng(key = "floor_price")
        private String floorPrice;

        @InterfaceC6439ng(key = "material_id")
        private String materialId;

        @InterfaceC6439ng(key = "order_id")
        private String orderId;

        @InterfaceC6439ng(key = "scheme_id")
        private String schemeId;

        public ASNPAnalyseAdEventLogWrapper(ASNPExtraLog aSNPExtraLog) {
            super(aSNPExtraLog);
            this.dspId = aSNPExtraLog.dspId;
            this.orderId = aSNPExtraLog.orderId;
            this.creativeId = aSNPExtraLog.creativeId;
            this.materialId = aSNPExtraLog.materialId;
            this.schemeId = aSNPExtraLog.schemeId;
            this.clickType = aSNPExtraLog.clickType;
            this.ecpm = aSNPExtraLog.ecpm;
            this.floorPrice = aSNPExtraLog.floorPrice;
        }
    }

    public ASNPExtraLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    @Override // com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseAdEventLog
    /* JADX INFO: renamed from: c */
    public InterfaceC6325k2.a mo19981c() {
        return new ASNPAnalyseAdEventLogWrapper(this);
    }
}
