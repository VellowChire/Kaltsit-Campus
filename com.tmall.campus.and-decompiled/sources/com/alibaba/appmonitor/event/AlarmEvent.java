package com.alibaba.appmonitor.event;

import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AlarmEvent extends Event {
    public Map<String, Integer> errorCodeCount;
    public Map<String, String> errorMsgMap;
    public int successCount = 0;
    public int failCount = 0;

    public synchronized void incrSuccess(Long l) {
        this.successCount++;
        super.commit(l);
    }

    public synchronized void incrFail(Long l) {
        this.failCount++;
        super.commit(l);
    }

    public synchronized void addError(String str, String str2) {
        try {
            if (StringUtils.isBlank(str)) {
                return;
            }
            if (this.errorMsgMap == null) {
                this.errorMsgMap = new HashMap();
            }
            if (this.errorCodeCount == null) {
                this.errorCodeCount = new HashMap();
            }
            if (StringUtils.isNotBlank(str2)) {
                int length = 100;
                if (str2.length() <= 100) {
                    length = str2.length();
                }
                this.errorMsgMap.put(str, str2.substring(0, length));
            }
            if (!this.errorCodeCount.containsKey(str)) {
                this.errorCodeCount.put(str, 1);
            } else {
                Map<String, Integer> map = this.errorCodeCount;
                map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        try {
            jSONObjectDumpToJSONObject = super.dumpToJSONObject();
            jSONObjectDumpToJSONObject.put(TLogEventConst.PARAM_UPLOAD_SUCCESS_COUNT, Integer.valueOf(this.successCount));
            jSONObjectDumpToJSONObject.put("failCount", Integer.valueOf(this.failCount));
            if (this.errorCodeCount != null) {
                JSONArray jSONArray = (JSONArray) BalancedPool.getInstance().poll(ReuseJSONArray.class, new Object[0]);
                for (Map.Entry<String, Integer> entry : this.errorCodeCount.entrySet()) {
                    JSONObject jSONObject = (JSONObject) BalancedPool.getInstance().poll(ReuseJSONObject.class, new Object[0]);
                    String key = entry.getKey();
                    jSONObject.put("errorCode", (Object) key);
                    jSONObject.put("errorCount", (Object) entry.getValue());
                    if (this.errorMsgMap.containsKey(key)) {
                        jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) this.errorMsgMap.get(key));
                    }
                    jSONArray.add(jSONObject);
                }
                jSONObjectDumpToJSONObject.put(AtomString.ATOM_errors, (Object) jSONArray);
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObjectDumpToJSONObject;
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public synchronized void clean() {
        try {
            super.clean();
            this.successCount = 0;
            this.failCount = 0;
            Map<String, String> map = this.errorMsgMap;
            if (map != null) {
                map.clear();
            }
            Map<String, Integer> map2 = this.errorCodeCount;
            if (map2 != null) {
                map2.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
