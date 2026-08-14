package com.p1580ut.mini.scene;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class SceneInfo {
    private Map<String, String> mProperties = new HashMap();
    private Map<String, String> mPropertiesRule = new HashMap();
    private boolean mRuleFlag = false;
    private String mScene;

    public SceneInfo(String str, Map<String, String> map, Map<String, String> map2) {
        this.mScene = str;
        if (map != null) {
            this.mProperties.putAll(map);
        }
        setPropertiesRule(map2);
    }

    private void setPropertiesRule(Map<String, String> map) {
        if (map != null && map.size() > 0) {
            this.mPropertiesRule.putAll(map);
            this.mRuleFlag = true;
        } else {
            this.mRuleFlag = false;
        }
    }

    public void updateProperties(Map<String, String> map) {
        if (map != null) {
            this.mProperties.putAll(map);
        }
    }

    public void updateTmpProperties(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!this.mProperties.containsKey(key)) {
                this.mProperties.put("__UT_TMP_ARGS_KEY__" + key, value);
            }
        }
    }

    public void updatePropertiesByRule(Map<String, String> map) {
        Map<String, String> map2;
        if (!this.mRuleFlag || map == null || map.size() < 1 || (map2 = this.mPropertiesRule) == null || map2.size() < 1) {
            this.mRuleFlag = false;
            return;
        }
        for (Map.Entry<String, String> entry : this.mPropertiesRule.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                String str = map.get(key);
                if (!TextUtils.isEmpty(str)) {
                    this.mProperties.put(value, str);
                }
            }
        }
        this.mRuleFlag = false;
    }

    public Map<String, String> getSceneProperties() {
        return this.mProperties;
    }
}
