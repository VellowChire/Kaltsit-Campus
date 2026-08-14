package mtopsdk.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: classes8.dex */
public class ConfigStoreManager {
    public static final String APICACHE_STATS_STORE_PREFIX = "APICACHE_STATS_STORE.";
    public static final String API_CONFIG_STORE_PREFIX = "API_CONFIG_STORE.";
    public static final String API_UNIT_ITEM = "API_UNIT_ITEM";
    public static final String CACHE_CONFIG_STORE_PREFIX = "CACHE_CONFIG_STORE.";
    public static final String MTOP_CONFIG_STORE = "MtopConfigStore";
    public static final String PHONE_INFO_STORE_PREFIX = "PHONE_INFO_STORE.";
    public static final String SSR_CONFIG_STORE = "SSRConfigStore";
    private static final String TAG = "mtopsdk.ConfigStoreManager";
    public static final String UNIT_SETTING_STORE_PREFIX = "UNIT_SETTING_STORE.";
    private static volatile ConfigStoreManager instance;

    private ConfigStoreManager() {
    }

    public static ConfigStoreManager getInstance() {
        if (instance == null) {
            synchronized (ConfigStoreManager.class) {
                try {
                    if (instance == null) {
                        instance = new ConfigStoreManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public boolean saveConfigItem(Context context, String str, String str2, String str3, String str4) {
        if (context == null || StringUtils.isBlank(str) || StringUtils.isBlank(str3)) {
            return false;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            if (StringUtils.isNotBlank(str2)) {
                editorEdit.putString(str2 + str3, str4);
            } else {
                editorEdit.putString(str3, str4);
            }
            editorEdit.apply();
            return true;
        } catch (Exception unused) {
            if (!TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                return false;
            }
            TBSdkLog.m86617w(TAG, "[saveConfigItem] saveConfigItem error,store=" + str + ",keyprefix=" + str2 + ",key=" + str3);
            return false;
        }
    }

    public String getConfigItem(Context context, String str, String str2, String str3) {
        String string;
        if (context == null || StringUtils.isBlank(str) || StringUtils.isBlank(str3)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            if (StringUtils.isNotBlank(str2)) {
                string = sharedPreferences.getString(str2 + str3, null);
            } else {
                string = sharedPreferences.getString(str3, null);
            }
            return string;
        } catch (Exception unused) {
            if (!TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                return null;
            }
            TBSdkLog.m86617w(TAG, "[getConfigItem] getConfigItem error,store=" + str + ",keyprefix=" + str2 + ",key=" + str3);
            return null;
        }
    }

    public Map<String, String> getAllConfigItems(Context context, String str) {
        if (context == null || StringUtils.isBlank(str)) {
            return null;
        }
        try {
            return context.getSharedPreferences(str, 0).getAll();
        } catch (Exception unused) {
            if (!TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                return null;
            }
            TBSdkLog.m86617w(TAG, "[getAllConfigItems] getConfigItem error,store=" + str);
            return null;
        }
    }

    public Map<String, String> getAllConfigItemsByPrefix(Context context, String str, String str2) {
        if (context != null && !StringUtils.isBlank(str)) {
            try {
                Map all = context.getSharedPreferences(str, 0).getAll();
                if (StringUtils.isBlank(str2)) {
                    return all;
                }
                if (all != null && !all.isEmpty()) {
                    HashMap map = new HashMap();
                    for (Map.Entry entry : all.entrySet()) {
                        String str3 = (String) entry.getKey();
                        if (StringUtils.isNotBlank(str3) && str3.startsWith(str2)) {
                            map.put(str3, entry.getValue());
                        }
                    }
                    return map;
                }
            } catch (Exception unused) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                    TBSdkLog.m86617w(TAG, "[getAllConfigItemsByPrefix] getAllConfigItemsByPrefix error,store=" + str + ",prefix=" + str2);
                }
            }
        }
        return null;
    }
}
