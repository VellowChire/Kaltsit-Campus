package com.alibaba.ariver.resource.api.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.themis.utils.TMSJSONUtils;
import com.taobao.themis.utils.p1476io.TMSIOUtils;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class PluginModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<PluginModel> CREATOR = new Parcelable.Creator<PluginModel>() { // from class: com.alibaba.ariver.resource.api.models.PluginModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PluginModel createFromParcel(Parcel parcel) {
            return new PluginModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PluginModel[] newArray(int i) {
            return new PluginModel[i];
        }
    };
    private static final long serialVersionUID = 5268600696037076004L;

    @JSONField
    private String appId;

    @JSONField
    private String appKey;

    @JSONField
    private String bytePackageUrl;

    @JSONField
    private String developerVersion;

    @JSONField
    private JSONObject extendInfo;

    @JSONField
    private String fallbackBaseUrl;

    @JSONField
    private String newFallbackBaseUrl;

    @JSONField
    private String newPackageSize;

    @JSONField
    private String newPackageUrl;

    @JSONField
    private String packageSize;

    @JSONField
    private String packageUrl;

    @JSONField
    private JSONObject permission;

    @JSONField
    private JSONObject permissionControl;

    @JSONField
    private String pluginScene;

    @JSONField
    private String pluginType;

    @JSONField
    private String requireVersion;
    private ConcurrentHashMap<String, String> startInfoData;

    @JSONField(name = "deployVersion")
    private String version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PluginModel() {
        this.startInfoData = new ConcurrentHashMap<>();
    }

    public PluginModel(Parcel parcel) {
        this.appId = parcel.readString();
        this.pluginType = parcel.readString();
        this.appKey = parcel.readString();
        this.packageUrl = parcel.readString();
        this.newPackageUrl = parcel.readString();
        this.bytePackageUrl = parcel.readString();
        this.packageSize = parcel.readString();
        this.newPackageSize = parcel.readString();
        this.fallbackBaseUrl = parcel.readString();
        this.newFallbackBaseUrl = parcel.readString();
        this.developerVersion = parcel.readString();
        this.requireVersion = parcel.readString();
        this.pluginScene = parcel.readString();
        this.version = parcel.readString();
        int i = parcel.readInt();
        if (i > 0) {
            byte[] buf = TMSIOUtils.getBuf(i);
            parcel.readByteArray(buf);
            this.permission = TMSJSONUtils.unmarshallJSONObject(buf);
        }
        int i2 = parcel.readInt();
        if (i2 > 0) {
            byte[] buf2 = TMSIOUtils.getBuf(i2);
            parcel.readByteArray(buf2);
            this.extendInfo = TMSJSONUtils.unmarshallJSONObject(buf2);
        }
        int i3 = parcel.readInt();
        if (i3 > 0) {
            byte[] buf3 = TMSIOUtils.getBuf(i3);
            parcel.readByteArray(buf3);
            this.permissionControl = TMSJSONUtils.unmarshallJSONObject(buf3);
        }
        Serializable serializable = parcel.readSerializable();
        if (serializable instanceof ConcurrentHashMap) {
            this.startInfoData = (ConcurrentHashMap) serializable;
        } else {
            this.startInfoData = new ConcurrentHashMap<>();
        }
    }

    public String getPluginScene() {
        return this.pluginScene;
    }

    public void setPluginScene(String str) {
        this.pluginScene = str;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getPluginType() {
        return this.pluginType;
    }

    public void setPluginType(String str) {
        this.pluginType = str;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public String getPackageUrl() {
        return this.packageUrl;
    }

    public void setPackageUrl(String str) {
        this.packageUrl = str;
    }

    public String getPackageSize() {
        return this.packageSize;
    }

    public void setPackageSize(String str) {
        this.packageSize = str;
    }

    public String getDeveloperVersion() {
        return this.developerVersion;
    }

    public void setDeveloperVersion(String str) {
        this.developerVersion = str;
    }

    public String getFallbackBaseUrl() {
        return this.fallbackBaseUrl;
    }

    public void setFallbackBaseUrl(String str) {
        this.fallbackBaseUrl = str;
    }

    public String getNewFallbackBaseUrl() {
        return this.newFallbackBaseUrl;
    }

    public void setNewFallbackBaseUrl(String str) {
        this.newFallbackBaseUrl = str;
    }

    public String getRequireVersion() {
        return this.requireVersion;
    }

    public void setRequireVersion(String str) {
        this.requireVersion = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public JSONObject getPermission() {
        return this.permission;
    }

    public void setPermission(JSONObject jSONObject) {
        this.permission = jSONObject;
    }

    public JSONObject getExtendInfo() {
        return this.extendInfo;
    }

    public void setExtendInfo(JSONObject jSONObject) {
        this.extendInfo = jSONObject;
    }

    public String getNewPackageUrl() {
        return this.newPackageUrl;
    }

    public void setNewPackageUrl(String str) {
        this.newPackageUrl = str;
    }

    public String getBytePackageUrl() {
        return this.bytePackageUrl;
    }

    public void setBytePackageUrl(String str) {
        this.bytePackageUrl = str;
    }

    public String getNewPackageSize() {
        return this.newPackageSize;
    }

    public void setNewPackageSize(String str) {
        this.newPackageSize = str;
    }

    public JSONObject getPermissionControl() {
        return this.permissionControl;
    }

    public void setPermissionControl(JSONObject jSONObject) {
        this.permissionControl = jSONObject;
    }

    public String toString() {
        return "PluginModel{appId='" + this.appId + DinamicTokenizer.TokenSQ + "pluginType='" + this.pluginType + DinamicTokenizer.TokenSQ + ", appKey='" + this.appKey + DinamicTokenizer.TokenSQ + ", packageUrl='" + this.packageUrl + DinamicTokenizer.TokenSQ + ", packageSize='" + this.packageSize + DinamicTokenizer.TokenSQ + ", newPackageUrl='" + this.newPackageUrl + DinamicTokenizer.TokenSQ + ", newPackageSize='" + this.newPackageSize + DinamicTokenizer.TokenSQ + ", fallbackBaseUrl='" + this.fallbackBaseUrl + DinamicTokenizer.TokenSQ + ", newFallbackBaseUrl='" + this.newFallbackBaseUrl + DinamicTokenizer.TokenSQ + ", developerVersion='" + this.developerVersion + DinamicTokenizer.TokenSQ + ", requireVersion='" + this.requireVersion + DinamicTokenizer.TokenSQ + ", pluginScene='" + this.pluginScene + DinamicTokenizer.TokenSQ + ", version='" + this.version + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appId);
        parcel.writeString(this.pluginType);
        parcel.writeString(this.appKey);
        parcel.writeString(this.packageUrl);
        parcel.writeString(this.newPackageUrl);
        parcel.writeString(this.bytePackageUrl);
        parcel.writeString(this.packageSize);
        parcel.writeString(this.newPackageSize);
        parcel.writeString(this.fallbackBaseUrl);
        parcel.writeString(this.newFallbackBaseUrl);
        parcel.writeString(this.developerVersion);
        parcel.writeString(this.requireVersion);
        parcel.writeString(this.pluginScene);
        parcel.writeString(this.version);
        byte[] bArrMarshallJSONObject = TMSJSONUtils.marshallJSONObject(this.permission);
        int length = bArrMarshallJSONObject == null ? 0 : bArrMarshallJSONObject.length;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeByteArray(bArrMarshallJSONObject);
        }
        byte[] bArrMarshallJSONObject2 = TMSJSONUtils.marshallJSONObject(this.extendInfo);
        int length2 = bArrMarshallJSONObject2 == null ? 0 : bArrMarshallJSONObject2.length;
        parcel.writeInt(length2);
        if (length2 > 0) {
            parcel.writeByteArray(bArrMarshallJSONObject2);
        }
        byte[] bArrMarshallJSONObject3 = TMSJSONUtils.marshallJSONObject(this.permissionControl);
        int length3 = bArrMarshallJSONObject3 != null ? bArrMarshallJSONObject3.length : 0;
        parcel.writeInt(length3);
        if (length3 > 0) {
            parcel.writeByteArray(bArrMarshallJSONObject3);
        }
        ConcurrentHashMap<String, String> concurrentHashMap = this.startInfoData;
        if (concurrentHashMap != null) {
            parcel.writeSerializable(concurrentHashMap);
        }
    }

    public String getData(String str) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (str == null || (concurrentHashMap = this.startInfoData) == null || concurrentHashMap.isEmpty()) {
            return null;
        }
        return this.startInfoData.get(str);
    }

    public void setData(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (this.startInfoData == null) {
            this.startInfoData = new ConcurrentHashMap<>();
        }
        this.startInfoData.put(str, str2);
    }
}
