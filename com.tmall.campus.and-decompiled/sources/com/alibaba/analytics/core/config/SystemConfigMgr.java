package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SystemConfigMgr extends UTOrangeConfBiz {
    public static SystemConfigMgr mInstance;
    public final Map<String, String> mKVStore = Collections.synchronizedMap(new HashMap());
    public final Map<String, List<IKVChangeListener>> mListeners = Collections.synchronizedMap(new HashMap());
    public final String[] namespace = {"utap_system"};
    public final Map<String, UTSystemDelayItem> mSystemDelayItemMap = new HashMap();

    public interface IKVChangeListener {
        void onChange(String str, String str2);
    }

    public SystemConfigMgr() {
        try {
            if (Variables.getInstance().getDbMgr() != null) {
                List<? extends Entity> listFind = Variables.getInstance().getDbMgr().find(SystemConfig.class, null, null, -1);
                if (listFind.size() > 0) {
                    Map<String, String> mapSynchronizedMap = Collections.synchronizedMap(new HashMap(listFind.size()));
                    for (int i = 0; i < listFind.size(); i++) {
                        mapSynchronizedMap.put(((SystemConfig) listFind.get(i)).key, ((SystemConfig) listFind.get(i)).value);
                    }
                    updateConfig(mapSynchronizedMap);
                }
            }
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    public static synchronized SystemConfigMgr getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new SystemConfigMgr();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    public String get(String str) {
        return this.mKVStore.get(str);
    }

    public void register(String str, IKVChangeListener iKVChangeListener) {
        List<IKVChangeListener> arrayList;
        synchronized (this.mListeners) {
            try {
                if (this.mListeners.get(str) == null) {
                    arrayList = new ArrayList<>();
                } else {
                    arrayList = this.mListeners.get(str);
                }
                arrayList.add(iKVChangeListener);
                this.mListeners.put(str, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public String[] getOrangeGroupnames() {
        return this.namespace;
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public void onOrangeConfigurationArrive(String str, Map<String, String> map) {
        if ("utap_system".equalsIgnoreCase(str)) {
            updateConfig(map);
            Variables.getInstance().getDbMgr().clear(SystemConfig.class);
            Variables.getInstance().getDbMgr().insert(mapToList(this.mKVStore));
        }
    }

    public final void updateConfig(Map<String, String> map) {
        updateSystemDelayItemMap(map);
        HashMap map2 = new HashMap(this.mKVStore.size());
        map2.putAll(this.mKVStore);
        this.mKVStore.clear();
        this.mKVStore.putAll(map);
        for (String str : this.mKVStore.keySet()) {
            if ((this.mKVStore.get(str) == null && map2.get(str) != null) || (this.mKVStore.get(str) != null && !this.mKVStore.get(str).equalsIgnoreCase((String) map2.get(str)))) {
                dispatch(str, this.mKVStore.get(str));
            }
            map2.remove(str);
        }
        for (String str2 : map2.keySet()) {
            dispatch(str2, this.mKVStore.get(str2));
        }
    }

    public final void dispatch(String str, String str2) {
        List<IKVChangeListener> list = this.mListeners.get(str);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                list.get(i).onChange(str, str2);
            }
        }
        UTConfigMgr.postServerConfig(str, str2);
    }

    public final List<Entity> mapToList(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (String str : map.keySet()) {
            SystemConfig systemConfig = new SystemConfig();
            systemConfig.key = str;
            systemConfig.value = map.get(str);
            arrayList.add(systemConfig);
        }
        return arrayList;
    }

    public int getInt(String str) {
        String str2 = get(str);
        if (!TextUtils.isEmpty(str2)) {
            try {
                return Integer.valueOf(str2).intValue();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #1 {all -> 0x002d, blocks: (B:4:0x0003, B:7:0x000c, B:9:0x0016, B:14:0x002f, B:16:0x0033, B:17:0x003e, B:21:0x004b, B:23:0x0051, B:25:0x0061, B:27:0x0067, B:30:0x006e, B:31:0x0072, B:33:0x0076), top: B:40:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void updateSystemDelayItemMap(Map<String, String> map) {
        UTSystemDelayItem json;
        Map<String, UTSystemDelayItem> map2;
        if (map != null) {
            try {
                if (!map.containsKey("delay")) {
                    map2 = this.mSystemDelayItemMap;
                    if (map2 != null) {
                        map2.clear();
                    }
                } else if (this.mKVStore.get("delay") == null || !map.get("delay").equals(this.mKVStore.get("delay"))) {
                    Map<String, UTSystemDelayItem> map3 = this.mSystemDelayItemMap;
                    if (map3 != null) {
                        map3.clear();
                        try {
                            JSONObject jSONObject = new JSONObject(map.get("delay"));
                            Iterator<String> itKeys = jSONObject.keys();
                            if (itKeys == null) {
                                return;
                            }
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = jSONObject.getString(next);
                                if (!TextUtils.isEmpty(string) && (json = UTSystemDelayItem.parseJson(string)) != null) {
                                    this.mSystemDelayItemMap.put(next, json);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            map2 = this.mSystemDelayItemMap;
            if (map2 != null) {
            }
        }
    }

    public synchronized boolean enableDelayLog() {
        Map<String, UTSystemDelayItem> map = this.mSystemDelayItemMap;
        if (map != null) {
            if (map.size() > 0) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean checkDelayLog(Map<String, String> map) {
        int i;
        Map<String, UTSystemDelayItem> map2 = this.mSystemDelayItemMap;
        if (map2 != null && map2.size() >= 1) {
            LogField logField = LogField.EVENTID;
            if (map.containsKey(logField.toString())) {
                try {
                    i = Integer.parseInt(map.get(logField.toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    i = -1;
                }
            } else {
                i = -1;
            }
            if (this.mSystemDelayItemMap.containsKey(String.valueOf(i))) {
                return checkDelay(map, i);
            }
            int i2 = i - (i % 10);
            if (this.mSystemDelayItemMap.containsKey(String.valueOf(i2))) {
                return checkDelay(map, i2);
            }
            int i3 = i2 - (i2 % 100);
            if (this.mSystemDelayItemMap.containsKey(String.valueOf(i3))) {
                return checkDelay(map, i3);
            }
            int i4 = i3 - (i3 % 1000);
            if (this.mSystemDelayItemMap.containsKey(String.valueOf(i4))) {
                return checkDelay(map, i4);
            }
            if (!this.mSystemDelayItemMap.containsKey(String.valueOf(-1))) {
                return false;
            }
            return checkDelay(map, -1);
        }
        return false;
    }

    public final boolean checkDelay(Map<String, String> map, int i) {
        UTSystemDelayItem uTSystemDelayItem = this.mSystemDelayItemMap.get(String.valueOf(i));
        if (uTSystemDelayItem == null) {
            return false;
        }
        LogField logField = LogField.ARG1;
        return uTSystemDelayItem.checkDelay(map.containsKey(logField.toString()) ? map.get(logField.toString()) : null);
    }

    public static class UTSystemDelayItem {
        public int mAllDelay = -1;
        public List<String> mArg1List = new ArrayList();

        public static UTSystemDelayItem parseJson(String str) {
            try {
                UTSystemDelayItem uTSystemDelayItem = new UTSystemDelayItem();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("all_d")) {
                    uTSystemDelayItem.mAllDelay = jSONObject.optInt("all_d", -1);
                }
                if (jSONObject.has("arg1")) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray("arg1");
                    if (jSONArray != null) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(jSONArray.getString(i));
                        }
                    }
                    uTSystemDelayItem.mArg1List = arrayList;
                }
                return uTSystemDelayItem;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public boolean checkDelay(String str) {
            int i = this.mAllDelay;
            if (i == 0) {
                return matchArg1Name(str);
            }
            if (1 == i) {
                return !matchArg1Name(str);
            }
            return false;
        }

        public final boolean matchArg1Name(String str) {
            if (!TextUtils.isEmpty(str) && this.mArg1List != null) {
                for (int i = 0; i < this.mArg1List.size(); i++) {
                    String str2 = this.mArg1List.get(i);
                    if (!TextUtils.isEmpty(str2)) {
                        if (str2.length() > 2 && str2.startsWith("%") && str2.endsWith("%")) {
                            if (str.contains(str2.substring(1, str2.length() - 1))) {
                                return true;
                            }
                        } else if (str.equals(str2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }
}
