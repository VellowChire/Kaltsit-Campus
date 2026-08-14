package anetwork.channel.cache;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alipay.sdk.p048m.p069k.C3719b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.HttpHeaderConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CacheConfig {
    public String abExperiment;
    public String bizName;
    public long cacheSize;
    public final List<String> refererList = new CopyOnWriteArrayList();
    public final List<String> urlList = new CopyOnWriteArrayList();
    public final CachePrediction prediction = new CachePrediction() { // from class: anetwork.channel.cache.CacheConfig.1
        @Override // anetwork.channel.cache.CachePrediction
        public boolean handleCache(String str, Map<String, String> map) {
            String value;
            boolean zContainsKey;
            boolean zContainsKey2;
            if (map == null || map.containsKey(HttpHeaderConstant.X_PV)) {
                return false;
            }
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    value = null;
                    break;
                }
                Map.Entry<String, String> next = it.next();
                if (next != null && "Referer".equalsIgnoreCase(next.getKey())) {
                    value = next.getValue();
                    break;
                }
            }
            if (TextUtils.isEmpty(value) || CacheConfig.this.refererList.isEmpty()) {
                zContainsKey = false;
            } else {
                CacheConfig cacheConfig = CacheConfig.this;
                zContainsKey = cacheConfig.containsKey(value, cacheConfig.refererList);
            }
            if (TextUtils.isEmpty(str) || CacheConfig.this.urlList.isEmpty()) {
                zContainsKey2 = false;
            } else {
                CacheConfig cacheConfig2 = CacheConfig.this;
                zContainsKey2 = cacheConfig2.containsKey(str, cacheConfig2.urlList);
            }
            return zContainsKey || zContainsKey2;
        }
    };

    public static CacheConfig create(JSONObject jSONObject) {
        CacheConfig cacheConfig = new CacheConfig();
        try {
            cacheConfig.bizName = jSONObject.getString(C3719b.f5131l);
            cacheConfig.cacheSize = jSONObject.getLong("size");
            cacheConfig.abExperiment = jSONObject.optString("ab");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("referer");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String string = jSONArrayOptJSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        cacheConfig.refererList.add(string);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    String string2 = jSONArrayOptJSONArray2.getString(i2);
                    if (!TextUtils.isEmpty(string2)) {
                        cacheConfig.urlList.add(string2);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return cacheConfig;
    }

    public static CacheConfig create(String str, long j) {
        CacheConfig cacheConfig = new CacheConfig();
        cacheConfig.bizName = str;
        cacheConfig.cacheSize = j;
        return cacheConfig;
    }

    public String getBizName() {
        return this.bizName;
    }

    public long getCacheSize() {
        return this.cacheSize;
    }

    public String getAbExperiment() {
        return this.abExperiment;
    }

    public final boolean containsKey(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    ALog.m356e("anet.CacheConfig", "containsKey", null, "key", str, "container", list);
                    return true;
                }
            }
        }
        return false;
    }

    public CachePrediction getPrediction() {
        return this.prediction;
    }
}
