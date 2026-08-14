package com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.statistics.task;

import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ASNPJsonResponseModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class TaskUrlModel extends ASNPJsonResponseModel {

    @InterfaceC6439ng(key = "implement")
    private String implement;

    @InterfaceC6439ng(key = "delay")
    private long nextTime;

    @InterfaceC6439ng(key = "randomTime")
    private long randomTime;

    @InterfaceC6439ng(key = "schedule")
    private int schedule;

    @InterfaceC6439ng(key = "url")
    private String url;

    public TaskUrlModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public long getDelay() {
        return this.nextTime;
    }

    public String getImplement() {
        return this.implement;
    }

    public long getRandomTime() {
        return this.randomTime;
    }

    public int getSchedule() {
        return this.schedule;
    }

    public String getUrl() {
        return this.url;
    }
}
