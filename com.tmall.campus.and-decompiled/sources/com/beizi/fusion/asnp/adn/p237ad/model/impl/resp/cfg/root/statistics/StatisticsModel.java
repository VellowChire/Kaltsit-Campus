package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.apps.AppsModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.task.TaskUrlModel;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class StatisticsModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "apps")
    private AppsModel appsModel;

    @InterfaceC6439ng(key = "task")
    private List<TaskUrlModel> taskModels;

    @InterfaceC6439ng(key = "version")
    private String version;

    public StatisticsModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public AppsModel getAppsModel() {
        return this.appsModel;
    }

    public List<TaskUrlModel> getTaskModels() {
        return this.taskModels;
    }

    public String getVersion() {
        return this.version;
    }
}
