package com.xiaomi.clientreport.data;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class EventClientReport extends C24091a {
    public String eventContent;
    public String eventId;
    public long eventTime;
    public int eventType;

    @Override // com.xiaomi.clientreport.data.C24091a
    public JSONObject toJson() {
        try {
            JSONObject json = super.toJson();
            if (json == null) {
                return null;
            }
            json.put("eventId", this.eventId);
            json.put("eventType", this.eventType);
            json.put(StrategyEventDBModel.COLUMN_EVENT_TIME, this.eventTime);
            String str = this.eventContent;
            if (str == null) {
                str = "";
            }
            json.put("eventContent", str);
            return json;
        } catch (JSONException e) {
            AbstractC24090b.m83713a(e);
            return null;
        }
    }

    @Override // com.xiaomi.clientreport.data.C24091a
    public String toJsonString() {
        return super.toJsonString();
    }
}
