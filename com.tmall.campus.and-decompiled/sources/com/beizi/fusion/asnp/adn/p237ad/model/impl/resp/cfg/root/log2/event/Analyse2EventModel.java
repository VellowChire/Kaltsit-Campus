package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.log2.event;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class Analyse2EventModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "codes")
    private List<String> codes;

    @InterfaceC6439ng(key = MUSMonitor.MODULE_MEASURE_KEY_COUNT)
    private int count;

    @InterfaceC6439ng(key = DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL)
    private List<String> exclude;

    @InterfaceC6439ng(key = "sample")
    private int sample;

    @InterfaceC6439ng(key = "time")
    private String time;

    @InterfaceC6439ng(key = "uploadUrl")
    private String url;

    public Analyse2EventModel(JSONObject jSONObject) {
        super(jSONObject);
    }
}
