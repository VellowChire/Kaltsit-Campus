package com.kwad.sdk.resourceCache.model;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1100a.InterfaceC14539e;
import com.kwad.sdk.core.p1107d.C14991a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15592br;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class WarmUpResponse extends BaseResultData implements Serializable {
    private static final long serialVersionUID = -3822162279240949932L;
    public boolean cleanResourceWarmup;
    public boolean disableFontWarmup;
    public boolean disableImageWarmup;
    public boolean disableResourceWarmup;
    public boolean disableVideoWarmup;
    public boolean disableZipWarmup;
    public int minWarmupDiskSize;
    public WarmupVideos warmupVideos = new WarmupVideos();
    public WarmupImages warmupImages = new WarmupImages();
    public WarmupZips warmupZips = new WarmupZips();

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("data");
        InterfaceC14539e interfaceC14539e = (InterfaceC14539e) C14513d.m67002f(InterfaceC14539e.class);
        if (C15592br.isNullString(strOptString)) {
            return;
        }
        String responseData = interfaceC14539e.getResponseData(strOptString);
        if (TextUtils.isEmpty(responseData)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(responseData);
            this.disableResourceWarmup = jSONObject2.optBoolean("disableResourceWarmup");
            this.disableVideoWarmup = jSONObject2.optBoolean("disableVideoWarmup");
            this.disableImageWarmup = jSONObject2.optBoolean("disableImageWarmup");
            this.disableZipWarmup = jSONObject2.optBoolean("disableZipWarmup");
            this.disableFontWarmup = jSONObject2.optBoolean("disableFontWarmup");
            this.minWarmupDiskSize = jSONObject2.optInt("minWarmupDiskSize");
            this.cleanResourceWarmup = jSONObject2.optBoolean("cleanResourceWarmup");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("warmupVideos");
            if (jSONObjectOptJSONObject != null) {
                this.warmupVideos.parseJson(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("warmupImages");
            if (jSONObjectOptJSONObject2 != null) {
                this.warmupImages.parseJson(jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("warmupZips");
            if (jSONObjectOptJSONObject3 != null) {
                this.warmupZips.parseJson(jSONObjectOptJSONObject3);
            }
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        C15548ac.putValue(json, "result", this.result);
        C15548ac.putValue(json, "disableResourceWarmup", this.disableResourceWarmup);
        C15548ac.putValue(json, "disableVideoWarmup", this.disableVideoWarmup);
        C15548ac.putValue(json, "disableImageWarmup", this.disableImageWarmup);
        C15548ac.putValue(json, "disableZipWarmup", this.disableZipWarmup);
        C15548ac.putValue(json, "disableFontWarmup", this.disableFontWarmup);
        C15548ac.putValue(json, "minWarmupDiskSize", this.minWarmupDiskSize);
        C15548ac.putValue(json, "cleanResourceWarmup", this.cleanResourceWarmup);
        C15548ac.putValue(json, "warmupVideos", this.warmupVideos.toJson());
        C15548ac.putValue(json, "warmupImages", this.warmupImages.toJson());
        C15548ac.putValue(json, "warmupZips", this.warmupZips.toJson());
        return json;
    }

    public static class WarmupImages implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 9116421028365391209L;
        public ArrayList<ResourceItem> images = new ArrayList<>();

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray;
            if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("images")) == null) {
                return;
            }
            this.images.clear();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                ResourceItem resourceItem = new ResourceItem();
                resourceItem.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                this.images.add(resourceItem);
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<ResourceItem> it = this.images.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            C15548ac.putValue(jSONObject, "images", jSONArray);
            return jSONObject;
        }
    }

    public static class WarmupZips implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 6198220122324956576L;
        public boolean wifiOnly;
        public ArrayList<ResourceItem> zips = new ArrayList<>();
        public ArrayList<ResourceItem> fontZips = new ArrayList<>();

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.wifiOnly = jSONObject.optBoolean("wifiOnly");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("zips");
            if (jSONArrayOptJSONArray != null) {
                this.zips.clear();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ResourceItem resourceItem = new ResourceItem();
                    resourceItem.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                    this.zips.add(resourceItem);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("fontZips");
            if (jSONArrayOptJSONArray2 != null) {
                this.fontZips.clear();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    ResourceItem resourceItem2 = new ResourceItem();
                    resourceItem2.parseJson(jSONArrayOptJSONArray2.optJSONObject(i2));
                    this.fontZips.add(resourceItem2);
                }
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            C15548ac.putValue(jSONObject, "wifiOnly", this.wifiOnly);
            Iterator<ResourceItem> it = this.zips.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            C15548ac.putValue(jSONObject, "zips", jSONArray);
            Iterator<ResourceItem> it2 = this.fontZips.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().toJson());
            }
            C15548ac.putValue(jSONObject, "fontZips", jSONArray2);
            return jSONObject;
        }
    }

    public static class WarmupVideos implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = -5397366224830219648L;
        public ArrayList<ResourceItem> videos = new ArrayList<>();
        public boolean wifiOnly;

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.wifiOnly = jSONObject.optBoolean("wifiOnly");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("videos");
            if (jSONArrayOptJSONArray != null) {
                this.videos.clear();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    ResourceItem resourceItem = new ResourceItem();
                    resourceItem.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                    this.videos.add(resourceItem);
                }
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<ResourceItem> it = this.videos.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            C15548ac.putValue(jSONObject, "wifiOnly", this.wifiOnly);
            C15548ac.putValue(jSONObject, "videos", jSONArray);
            return jSONObject;
        }
    }

    public static class ResourceItem implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = 7792858892044915778L;
        public String cachePath;
        public double downloadSize;
        public long endTime;
        public String md5;
        public int priority;
        public String resourceKey;
        public String url;
        public String zipDir;
        public boolean isCached = false;
        public boolean isZip = false;
        public HashMap<String, String> md5FileMap = new HashMap<>();

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.resourceKey = jSONObject.optString("resourceKey");
            this.priority = jSONObject.optInt(RemoteMessageConst.Notification.PRIORITY);
            this.downloadSize = jSONObject.optDouble("downloadSize", 0.0d);
            this.url = jSONObject.optString("url");
            this.md5 = jSONObject.optString("md5");
            this.endTime = jSONObject.optLong("endTime");
            this.cachePath = jSONObject.optString("cachePath");
            this.isCached = jSONObject.optBoolean("isCached");
            this.isZip = jSONObject.optBoolean("isZip");
            this.zipDir = jSONObject.optString("zipDir");
            try {
                if (jSONObject.optString("md5FileMap").isEmpty()) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("md5FileMap"));
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.md5FileMap.put(next, jSONObject2.getString(next));
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                if (C14991a.f59609pe.booleanValue()) {
                    C14994c.printStackTrace(th);
                }
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "resourceKey", this.resourceKey);
            C15548ac.putValue(jSONObject, RemoteMessageConst.Notification.PRIORITY, this.priority);
            C15548ac.putValue(jSONObject, "downloadSize", this.downloadSize);
            C15548ac.putValue(jSONObject, "url", this.url);
            C15548ac.putValue(jSONObject, "md5", this.md5);
            C15548ac.putValue(jSONObject, "endTime", this.endTime);
            C15548ac.putValue(jSONObject, "cachePath", this.cachePath);
            C15548ac.putValue(jSONObject, "isCached", this.isCached);
            C15548ac.putValue(jSONObject, "isZip", this.isZip);
            C15548ac.putValue(jSONObject, "zipDir", this.zipDir);
            try {
                C15548ac.putValue(jSONObject, "md5FileMap", new JSONObject((Map<?, ?>) this.md5FileMap).toString());
            } catch (Throwable th) {
                if (C14991a.f59609pe.booleanValue()) {
                    C14994c.printStackTrace(th);
                }
            }
            return jSONObject;
        }
    }
}
