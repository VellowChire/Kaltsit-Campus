package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.apps;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.apps.pkg.PkgModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AppsModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "delay")
    private int delay;

    @InterfaceC6439ng(key = "macros")
    private String macros;

    @InterfaceC6439ng(key = "pkgs")
    private List<PkgModel> pkgModelList;

    @InterfaceC6439ng(key = "reportUrl")
    private String reportUrl;

    @InterfaceC6439ng(key = "taskReport")
    private int taskReport;

    public AppsModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int getDelay() {
        return this.delay;
    }

    public String getMacros() {
        return this.macros;
    }

    public List<PkgModel> getPkgModelList() {
        return this.pkgModelList;
    }

    public String getReportUrl() {
        return this.reportUrl;
    }

    public int getTaskReport() {
        return this.taskReport;
    }
}
