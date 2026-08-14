package com.kwad.sdk.crash.report;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.utils.C15548ac;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import java.io.Serializable;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ReportEvent implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = 8652448382850235426L;
    public long clientIncrementId;
    public long clientTimeStamp;
    public String sessionId;
    public StatPackage statPackage;
    public String timeZone;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.clientTimeStamp = jSONObject.optLong("clientTimeStamp");
        this.clientIncrementId = jSONObject.optLong("clientIncrementId");
        this.sessionId = jSONObject.optString(ChannelProtocol.SessionId);
        this.statPackage.parseJson(jSONObject.optJSONObject("statPackage"));
        this.timeZone = jSONObject.optString("timeZone");
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "clientTimeStamp", this.clientTimeStamp);
        C15548ac.putValue(jSONObject, "clientIncrementId", this.clientIncrementId);
        C15548ac.putValue(jSONObject, ChannelProtocol.SessionId, this.sessionId);
        C15548ac.m70816a(jSONObject, "statPackage", this.statPackage);
        C15548ac.putValue(jSONObject, "timeZone", this.timeZone);
        return jSONObject;
    }

    public static class StatPackage implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = -6225392281821567840L;
        public CustomStatEvent customStatEvent;
        public ExceptionEvent exceptionEvent;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.exceptionEvent.parseJson(jSONObject.optJSONObject("exceptionEvent"));
            this.customStatEvent.parseJson(jSONObject.optJSONObject("customStatEvent"));
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.m70816a(jSONObject, "exceptionEvent", this.exceptionEvent);
            C15548ac.m70816a(jSONObject, "customStatEvent", this.customStatEvent);
            return jSONObject;
        }
    }

    public static class ExceptionEvent implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 5177557263564436344L;
        public String flag;
        public String message;
        public int type;
        public UrlPackage urlPackage;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.type = jSONObject.optInt("type");
            this.message = jSONObject.optString("message");
            this.urlPackage.parseJson(jSONObject.optJSONObject("urlPackage"));
            this.flag = jSONObject.optString(AgooConstants.MESSAGE_FLAG);
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "type", this.type);
            C15548ac.putValue(jSONObject, "message", this.message);
            C15548ac.m70816a(jSONObject, "urlPackage", this.urlPackage);
            C15548ac.putValue(jSONObject, AgooConstants.MESSAGE_FLAG, this.flag);
            return jSONObject;
        }
    }

    public static class CustomStatEvent implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 5177557263564436342L;
        public String key;
        public String value;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.key = jSONObject.optString("key");
            this.value = jSONObject.optString("value");
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "key", this.key);
            C15548ac.putValue(jSONObject, "value", this.value);
            return jSONObject;
        }
    }

    public static class UrlPackage implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 2535768638193007414L;
        public String identity;
        public String page;
        public int pageType;
        public String params;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.page = jSONObject.optString(UTDataCollectorNodeColumn.PAGE);
            this.params = jSONObject.optString("params");
            this.identity = jSONObject.optString("identity");
            this.pageType = jSONObject.optInt("pageType");
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, UTDataCollectorNodeColumn.PAGE, this.page);
            C15548ac.putValue(jSONObject, "params", this.params);
            C15548ac.putValue(jSONObject, "identity", this.identity);
            C15548ac.putValue(jSONObject, "pageType", this.pageType);
            return jSONObject;
        }
    }
}
