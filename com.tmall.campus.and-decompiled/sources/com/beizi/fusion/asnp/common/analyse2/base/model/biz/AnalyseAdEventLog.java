package com.beizi.fusion.asnp.common.analyse2.base.model.biz;

import com.beizi.fusion.InterfaceC6325k2;
import com.beizi.fusion.InterfaceC6439ng;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AnalyseAdEventLog extends AnalyseSimpleLog {

    @InterfaceC6439ng(exclude = true, key = "amps")
    private AnalyseAdCommon amps;

    @InterfaceC6439ng(exclude = true, key = "asnp")
    private AnalyseAdCommon asnp;

    public AnalyseAdEventLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public AnalyseAdCommon m20003b() {
        AnalyseAdCommon analyseAdCommon = this.amps;
        if (analyseAdCommon != null) {
            return analyseAdCommon;
        }
        AnalyseAdCommon analyseAdCommon2 = this.asnp;
        if (analyseAdCommon2 != null) {
            return analyseAdCommon2;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC6325k2.a mo19981c();

    @Override // com.beizi.fusion.asnp.common.analyse2.base.model.biz.AnalyseSimpleLog
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC6325k2.a mo20002a() {
        return mo19981c();
    }
}
