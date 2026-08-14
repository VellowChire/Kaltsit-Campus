package com.alibaba.android.umbrella.trace;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.accs.common.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UmbrellaInfo implements Serializable {
    public Map<String, String> args;

    @JSONField(name = "sceneName")
    public String childBizName;
    public String featureType;
    public String invokePage;
    public String invokePageUrl;

    @JSONField(name = ProtocolConst.KEY_BIZNAME)
    public String mainBizName;
    public String samplingRate;

    @JSONField(name = Constants.KEY_SERVICE_ID)
    public String tagId;

    @JSONField(name = "version")
    public String tagVersion;

    private UmbrellaInfo() {
    }

    public String toJsonString() {
        return JSON.toJSONString(this);
    }

    public static final class UmbrellaBuilder {
        public Map<String, String> args;
        public String childBizName;
        public String featureType;
        public String invokePage;
        public String invokePageUrl;
        public String mainBizName;
        public String samplingRate;
        public String tagId;
        public String tagVersion;

        public UmbrellaBuilder(String str, String str2, String str3, String str4, String str5) {
            this.tagId = str;
            this.tagVersion = str2;
            this.featureType = str3;
            this.mainBizName = str4;
            this.childBizName = str5;
        }

        public UmbrellaBuilder setVersion(String str) {
            this.tagVersion = str;
            return this;
        }

        public UmbrellaBuilder setParams(Map<String, String> map) {
            if (map == null) {
                return this;
            }
            if (this.args == null) {
                this.args = new HashMap();
            }
            this.args.putAll(map);
            return this;
        }

        public UmbrellaInfo build() {
            UmbrellaInfo umbrellaInfo = new UmbrellaInfo();
            umbrellaInfo.tagId = this.tagId;
            umbrellaInfo.tagVersion = this.tagVersion;
            umbrellaInfo.mainBizName = this.mainBizName;
            umbrellaInfo.childBizName = this.childBizName;
            umbrellaInfo.featureType = this.featureType;
            umbrellaInfo.samplingRate = this.samplingRate;
            umbrellaInfo.invokePage = this.invokePage;
            umbrellaInfo.invokePageUrl = this.invokePageUrl;
            umbrellaInfo.args = this.args;
            return umbrellaInfo;
        }
    }
}
