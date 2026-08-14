package com.beizi.fusion.asnp.common.analyse2.base.model.init;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.common.analyse2.base.model.AnalyseBasicReceiveLog;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyseEventModel extends AnalyseBasicReceiveLog {

    @InterfaceC6439ng(key = MUSMonitor.MODULE_MEASURE_KEY_COUNT)
    private int count;

    @InterfaceC6439ng(key = DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL)
    private List<String> exclude;

    @InterfaceC6439ng(key = "codes")
    private List<String> handleCodes;

    @InterfaceC6439ng(key = "sample")
    private int sample;

    @InterfaceC6439ng(key = "time")
    private String time;

    @InterfaceC6439ng(key = "uploadUrl")
    private String uploadUrl;

    public AnalyseEventModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public List m20014a() {
        return this.exclude;
    }

    /* JADX INFO: renamed from: b */
    public List m20015b() {
        return this.handleCodes;
    }

    /* JADX INFO: renamed from: c */
    public int m20016c() {
        return this.sample;
    }

    /* JADX INFO: renamed from: d */
    public String m20017d() {
        return this.time;
    }

    /* JADX INFO: renamed from: e */
    public String m20018e() {
        return this.uploadUrl;
    }

    public int getCount() {
        return this.count;
    }
}
