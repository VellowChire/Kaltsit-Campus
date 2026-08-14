package com.taobao.analysis.abtest;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class UTABTestInfo {
    public long bucketId;
    public HashMap<String, String> configMap;
    public String module;

    public UTABTestInfo(String str, String str2) {
        this.configMap = new HashMap<>();
        this.module = str;
        parseJson(str2);
    }

    public UTABTestInfo(String str) {
        this(str, null);
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bucketId", this.bucketId);
            JSONObject jSONObject2 = new JSONObject();
            for (String str : this.configMap.keySet()) {
                jSONObject2.put(str, this.configMap.get(str));
            }
            jSONObject.put(WeexContainerFragment.KEY_CONFIG, jSONObject2);
        } catch (JSONException e) {
            ALog.m355e("falco.UTABTestInfo", "toJson error.", null, e, new Object[0]);
        }
        return jSONObject.toString();
    }

    public final void parseJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.bucketId = jSONObject.getLong("bucketId");
            JSONObject jSONObject2 = jSONObject.getJSONObject(WeexContainerFragment.KEY_CONFIG);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.configMap.put(next, jSONObject2.getString(next));
            }
        } catch (JSONException e) {
            ALog.m355e("falco.UTABTestInfo", "parseJson error.", null, e, new Object[0]);
        }
    }
}
