package com.xiaomi.clientreport.data;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class PerfClientReport extends C24091a {
    public int code;
    public long perfCounts = -1;
    public long perfLatencies = -1;

    public static PerfClientReport getBlankInstance() {
        return new PerfClientReport();
    }

    @Override // com.xiaomi.clientreport.data.C24091a
    public JSONObject toJson() {
        try {
            JSONObject json = super.toJson();
            if (json == null) {
                return null;
            }
            json.put("code", this.code);
            json.put("perfCounts", this.perfCounts);
            json.put("perfLatencies", this.perfLatencies);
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
