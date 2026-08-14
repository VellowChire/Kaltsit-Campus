package android.taobao.windvane.config;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVConfigManager {
    public static volatile WVConfigManager instance;
    public ConcurrentHashMap<String, IConfig> mOtherConfigMap = new ConcurrentHashMap<>();

    public enum WVConfigUpdateFromType {
        WVConfigUpdateFromTypeCustom,
        WVConfigUpdateFromTypeActive,
        WVConfigUpdateFromTypeFinish,
        WVConfigUpdateFromTypePush,
        WVConfigUpdateFromTypeLaunch,
        WVConfigUpdateFromTypeAppActive,
        WVConfigUpdateFromTypeLocaleChange,
        WVConfigUpdateFromZCache3_0
    }

    public static WVConfigManager getInstance() {
        if (instance == null) {
            synchronized (WVConfigManager.class) {
                try {
                    if (instance == null) {
                        instance = new WVConfigManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void registerConfigImpl(String str, IConfig iConfig) {
        this.mOtherConfigMap.put(str, iConfig);
    }

    public void updateConfigByKey(String str, String str2) {
        IConfig iConfig = this.mOtherConfigMap.get(str);
        if (iConfig != null) {
            iConfig.setConfig(str2);
        }
    }

    public void resetConfig() {
        ConcurrentHashMap<String, IConfig> concurrentHashMap = this.mOtherConfigMap;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, IConfig>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().setConfig("");
            }
        }
    }
}
