package anet.channel.detect;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DetectHistoryRecord {
    public Map<String, DetectRecord> detectedNetworks = new ConcurrentHashMap();
    public volatile long mValidTime = 21600000;
    public SharedPreferences sharedPreferences = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext());
    public String spName;

    public static class DetectRecord {
        public boolean enable;
        public long time;
    }

    public DetectHistoryRecord(String str) {
        this.spName = "default_detect";
        this.spName = str;
        load(this.spName);
    }

    public final void load(String str) {
        String string = this.sharedPreferences.getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                DetectRecord detectRecord = new DetectRecord();
                String string2 = jSONObject.getString("networkUniqueId");
                detectRecord.time = jSONObject.getLong("time");
                detectRecord.enable = jSONObject.getBoolean("enable");
                if (isValid(detectRecord.time)) {
                    synchronized (this.detectedNetworks) {
                        this.detectedNetworks.put(string2, detectRecord);
                    }
                }
            }
            ALog.m356e("awcn.DetectHistoryRecord", "DetectHistoryRecord load success.", null, "fileName", str, "content", jSONArray.toString());
        } catch (JSONException unused) {
        }
    }

    public boolean isNeedDetect(String str) {
        synchronized (this.detectedNetworks) {
            try {
                DetectRecord detectRecord = this.detectedNetworks.get(str);
                boolean z = true;
                if (detectRecord == null) {
                    return true;
                }
                if (isValid(detectRecord.time) && (!isValid(detectRecord.time) || detectRecord.enable)) {
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }

    public boolean isValid(long j) {
        return System.currentTimeMillis() - j < this.mValidTime;
    }

    public boolean isNeedsWifiFgDetect(String str, boolean z) {
        synchronized (this.detectedNetworks) {
            try {
                DetectRecord detectRecord = this.detectedNetworks.get(str);
                if (detectRecord != null && !detectRecord.enable) {
                    if (System.currentTimeMillis() - detectRecord.time < AwcnConfig.getDetectIntervalTime() * 1000 || detectRecord.enable) {
                        return false;
                    }
                    ALog.m356e("awcn.DetectHistoryRecord", "[wifi fg detect opt][DetectOpt] last detect ret = false, interval time > " + AwcnConfig.getDetectIntervalTime(), null, "isCondition", Boolean.valueOf(z));
                    return z;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[wifi fg detect opt][DetectOpt] last detect ret = ");
                sb.append(detectRecord == null ? "null" : "true");
                ALog.m356e("awcn.DetectHistoryRecord", sb.toString(), null, "isCondition", Boolean.valueOf(z));
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void update(String str, boolean z) {
        DetectRecord detectRecord = new DetectRecord();
        detectRecord.enable = z;
        detectRecord.time = System.currentTimeMillis();
        JSONArray jSONArray = new JSONArray();
        synchronized (this.detectedNetworks) {
            this.detectedNetworks.put(str, detectRecord);
            for (Map.Entry<String, DetectRecord> entry : this.detectedNetworks.entrySet()) {
                String key = entry.getKey();
                DetectRecord value = entry.getValue();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("networkUniqueId", key);
                    jSONObject.put("time", value.time);
                    jSONObject.put("enable", value.enable);
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        this.sharedPreferences.edit().putString(this.spName, jSONArray.toString()).apply();
    }

    public int detectStatus(String str) {
        synchronized (this.detectedNetworks) {
            try {
                DetectRecord detectRecord = this.detectedNetworks.get(str);
                if (detectRecord == null) {
                    return -1;
                }
                return detectRecord.enable ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public DetectRecord createDetectRecord(boolean z) {
        DetectRecord detectRecord = new DetectRecord();
        detectRecord.enable = z;
        detectRecord.time = System.currentTimeMillis();
        return detectRecord;
    }
}
