package com.beizi.fusion.asnp.common.analyse2.base.model.biz;

import com.beizi.fusion.AbstractC6279ib;
import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseSimpleLog extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(key = "error_code")
    private String error_code;

    @InterfaceC6439ng(key = "error_info")
    private String error_info;

    @InterfaceC6439ng(key = "beta_hits")
    private List<String> mBetaHits;

    @InterfaceC6439ng(key = HiAnalyticsConstant.BI_KEY_COST_TIME)
    private String mCostTime;

    @InterfaceC6439ng(key = "event_code")
    private String mEventCode;

    @InterfaceC6439ng(key = UTDataCollectorNodeColumn.EVENT_ID)
    private String mEventID;

    @InterfaceC6439ng(key = "event_time")
    private String mEventTime;

    @InterfaceC6439ng(key = "sample")
    private String mSample;

    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class AnalyseSimpleLogWrapper extends AbstractC6279ib implements InterfaceC6325k2.c {

        @InterfaceC6439ng(key = "error_code")
        private String error_code;

        @InterfaceC6439ng(key = "error_info")
        private String error_info;

        @InterfaceC6439ng(key = "beta_hits")
        private List<String> mBetaHits;

        @InterfaceC6439ng(key = HiAnalyticsConstant.BI_KEY_COST_TIME)
        private String mCostTime;

        @InterfaceC6439ng(key = "event_code")
        private String mEventCode;

        @InterfaceC6439ng(key = UTDataCollectorNodeColumn.EVENT_ID)
        private String mEventID;

        @InterfaceC6439ng(key = "event_time")
        private String mEventTime;

        @InterfaceC6439ng(key = "sample")
        private String mSample;

        public AnalyseSimpleLogWrapper(AnalyseSimpleLog analyseSimpleLog) {
            this.mEventID = analyseSimpleLog.mEventID;
            this.mEventCode = analyseSimpleLog.mEventCode;
            this.mEventTime = analyseSimpleLog.mEventTime;
            this.mCostTime = analyseSimpleLog.mCostTime;
            this.error_code = analyseSimpleLog.error_code;
            this.error_info = analyseSimpleLog.error_info;
            this.mSample = analyseSimpleLog.mSample;
            this.mBetaHits = analyseSimpleLog.mBetaHits;
        }
    }

    public AnalyseSimpleLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    public String getEventCode() {
        return this.mEventCode;
    }

    /* JADX INFO: renamed from: a */
    public void m20013a(String str) {
        this.mSample = str;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6325k2.c mo20002a() {
        return new AnalyseSimpleLogWrapper(this);
    }
}
