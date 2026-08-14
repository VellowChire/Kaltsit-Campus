package com.beizi.fusion.model;

import com.beizi.fusion.model.JsonResolver;
import com.taobao.android.AliConfigListener;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class Configurator {

    @JsonNode(key = "checkInterval")
    private long checkInterval;

    @JsonNode(key = "configUrl")
    private String configUrl;

    @JsonNode(key = AliConfigListener.CONFIG_VERSION)
    private String configVersion;

    /* JADX INFO: renamed from: id */
    @JsonNode(key = "id")
    private String f25318id;

    @JsonNode(key = "job")
    private String job;

    @JsonNode(key = "s2sbidding")
    private S2SBiddingConfig s2sbidding;

    @JsonNode(key = "version")
    private String version;

    public static List<Configurator> arraySdkConfigFromData(String str) {
        try {
            return (List) JsonResolver.fromJson(str, new JsonResolver.TypeToken<ArrayList<Configurator>>() { // from class: com.beizi.fusion.model.Configurator.1
            }.getType());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Configurator objectFromData(String str) {
        try {
            return (Configurator) JsonResolver.fromJson(str, Configurator.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public long getCheckInterval() {
        return this.checkInterval;
    }

    public String getConfigUrl() {
        return this.configUrl;
    }

    public String getConfigVersion() {
        return this.configVersion;
    }

    public String getId() {
        return this.f25318id;
    }

    public String getJob() {
        return this.job;
    }

    public S2SBiddingConfig getS2sbidding() {
        return this.s2sbidding;
    }

    public String getVersion() {
        return this.version;
    }

    public void setCheckInterval(long j) {
        this.checkInterval = j;
    }

    public void setConfigUrl(String str) {
        this.configUrl = str;
    }

    public void setConfigVersion(String str) {
        this.configVersion = str;
    }

    public void setId(String str) {
        this.f25318id = str;
    }

    public void setJob(String str) {
        this.job = str;
    }

    public void setS2sbidding(S2SBiddingConfig s2SBiddingConfig) {
        this.s2sbidding = s2SBiddingConfig;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "Configurator{id='" + this.f25318id + DinamicTokenizer.TokenSQ + ", job='" + this.job + DinamicTokenizer.TokenSQ + ", version='" + this.version + DinamicTokenizer.TokenSQ + ", configVersion='" + this.configVersion + DinamicTokenizer.TokenSQ + ", checkInterval=" + this.checkInterval + ", configUrl='" + this.configUrl + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    public static Configurator objectFromData(String str, String str2) {
        try {
            return (Configurator) JsonResolver.fromJson(new JSONObject(str).getString(str), Configurator.class);
        } catch (JSONException | Exception unused) {
            return null;
        }
    }

    public static List<Configurator> arraySdkConfigFromData(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return (List) JsonResolver.fromJson(jSONObject.getJSONArray(str2).toString(), new JsonResolver.TypeToken<ArrayList<Configurator>>() { // from class: com.beizi.fusion.model.Configurator.2
            }.getType());
        } catch (JSONException | Exception unused) {
            return new ArrayList();
        }
    }
}
