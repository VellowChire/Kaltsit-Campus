package mtopsdk.config;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.cache.domain.AppConfigDo;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class AppConfigManager {
    private static final String CACEH_KEY_TYPE = "kt=";
    private static final String CACHE_KEY_LIST = "ks=";
    private static final String FILE_DIR_MTOP = "/mtop";
    private static final String FILE_NAME_API_CACHE_CONFIG = "apiCacheConf";
    private static final String FILE_NAME_APP_CONFIG = "appConf";
    private static final String TAG = "mtopsdk.AppConfigManager";
    private static AppConfigManager instance = null;
    private static String sMtopFileDir = "";
    ConcurrentHashMap<String, ApiCacheDo> apiCacheGroup = new ConcurrentHashMap<>();
    private Set<String> tradeUnitApiSet = new HashSet();

    public static AppConfigManager getInstance() {
        if (instance == null) {
            synchronized (AppConfigManager.class) {
                try {
                    if (instance == null) {
                        instance = new AppConfigManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public ApiCacheDo getApiCacheDoByKey(String str) {
        if (StringUtils.isBlank(str)) {
            return null;
        }
        return this.apiCacheGroup.get(str);
    }

    public void addApiCacheDoToGroup(String str, ApiCacheDo apiCacheDo) {
        if (StringUtils.isBlank(str) || apiCacheDo == null) {
            return;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m86607d(TAG, "[addApiCacheDoToGroup] apiCacheDo:" + apiCacheDo);
        }
        this.apiCacheGroup.put(str, apiCacheDo);
    }

    public boolean isTradeUnitApi(String str) {
        return this.tradeUnitApiSet.contains(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parseCacheControlHeader(@NonNull String str, @NonNull ApiCacheDo apiCacheDo) {
        byte b;
        if (str == null || apiCacheDo == null) {
            return;
        }
        for (String str2 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
            try {
                if (HttpHeaderConstant.OFFLINE_FLAG_ON.equalsIgnoreCase(str2)) {
                    apiCacheDo.offline = true;
                } else if (HttpHeaderConstant.PRIVATE_FLAG_FALSE.equalsIgnoreCase(str2)) {
                    apiCacheDo.privateScope = false;
                } else if (str2.contains(CACEH_KEY_TYPE)) {
                    String strSubstring = str2.substring(3);
                    switch (strSubstring.hashCode()) {
                        case 64897:
                            b = strSubstring.equals("ALL") ? (byte) 0 : (byte) -1;
                            break;
                        case 69104:
                            if (strSubstring.equals(ApiCacheDo.CacheKeyType.EXC)) {
                                b = 3;
                                break;
                            }
                            break;
                        case 72638:
                            if (strSubstring.equals(ApiCacheDo.CacheKeyType.INC)) {
                                b = 2;
                                break;
                            }
                            break;
                        case 2402104:
                            if (strSubstring.equals("NONE")) {
                                b = 1;
                                break;
                            }
                            break;
                    }
                    if (b == 0) {
                        apiCacheDo.cacheKeyType = "ALL";
                    } else if (b == 1) {
                        apiCacheDo.cacheKeyType = "NONE";
                    } else if (b == 2) {
                        apiCacheDo.cacheKeyType = ApiCacheDo.CacheKeyType.INC;
                    } else if (b == 3) {
                        apiCacheDo.cacheKeyType = ApiCacheDo.CacheKeyType.EXC;
                    }
                } else {
                    if (str2.contains(CACHE_KEY_LIST)) {
                        apiCacheDo.cacheKeyItems = Arrays.asList(str2.substring(3).split(SymbolExpUtil.SYMBOL_VERTICALBAR));
                    }
                    apiCacheDo.cacheControlHeader = str;
                }
            } catch (Exception unused) {
                TBSdkLog.m86617w(TAG, "[parseCacheControlHeader] parse item in CacheControlHeader error.item =" + str2 + ",CacheControlHeader=" + str);
            }
        }
    }

    public boolean parseAppConfig(@NonNull String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clientCache");
            if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("clientCacheAppConfList")) == null) {
                return false;
            }
            for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(length);
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString = jSONObjectOptJSONObject2.optString("api");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("v");
                    String strOptString3 = jSONObjectOptJSONObject2.optString(AtomString.ATOM_EXT_block);
                    String strConcatStr2LowerCase = StringUtils.concatStr2LowerCase(strOptString, strOptString2);
                    ApiCacheDo apiCacheDoByKey = getInstance().getApiCacheDoByKey(strConcatStr2LowerCase);
                    if (apiCacheDoByKey != null) {
                        apiCacheDoByKey.blockName = strOptString3;
                    } else {
                        getInstance().addApiCacheDoToGroup(strConcatStr2LowerCase, new ApiCacheDo(strOptString, strOptString2, strOptString3));
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("unit");
            if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("tradeUnitApiList")) != null) {
                HashSet hashSet = new HashSet();
                for (int length2 = jSONArrayOptJSONArray2.length() - 1; length2 >= 0; length2--) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(length2);
                    if (jSONObjectOptJSONObject4 != null) {
                        hashSet.add(StringUtils.concatStr2LowerCase(jSONObjectOptJSONObject4.optString("api"), jSONObjectOptJSONObject4.optString("v")));
                    }
                }
                this.tradeUnitApiSet = hashSet;
            }
            return true;
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, str2, "[parseAppConfig]parse appConf node error.", e);
            return false;
        }
    }

    public void reloadAppConfig(MtopConfig mtopConfig) {
        if (mtopConfig == null) {
            return;
        }
        try {
            File file = new File(mtopConfig.context.getExternalFilesDir(null).getAbsoluteFile() + FILE_DIR_MTOP);
            AppConfigDo appConfigDo = (AppConfigDo) MtopUtils.readObject(file, FILE_NAME_APP_CONFIG);
            if (appConfigDo != null && StringUtils.isNotBlank(appConfigDo.appConf) && appConfigDo.appConfigVersion > mtopConfig.xAppConfigVersion) {
                synchronized (mtopConfig.lock) {
                    try {
                        if (appConfigDo.appConfigVersion > mtopConfig.xAppConfigVersion && getInstance().parseAppConfig(appConfigDo.appConf, "")) {
                            mtopConfig.xAppConfigVersion = appConfigDo.appConfigVersion;
                            TBSdkLog.m86614i(TAG, "[reloadAppConfig] reload appConf succeed. appConfVersion=" + mtopConfig.xAppConfigVersion);
                        }
                    } finally {
                    }
                }
            }
            Map map = (Map) MtopUtils.readObject(file, FILE_NAME_API_CACHE_CONFIG);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    ApiCacheDo apiCacheDo = (ApiCacheDo) entry.getValue();
                    ApiCacheDo apiCacheDo2 = this.apiCacheGroup.get(str);
                    if (apiCacheDo2 == null) {
                        this.apiCacheGroup.put(str, apiCacheDo);
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m86614i(TAG, "[reloadAppConfig] add apiCacheDo config,apiKey=" + str);
                        }
                    } else if (!apiCacheDo2.equals(apiCacheDo)) {
                        apiCacheDo2.cacheControlHeader = apiCacheDo.cacheControlHeader;
                        apiCacheDo2.privateScope = apiCacheDo.privateScope;
                        apiCacheDo2.offline = apiCacheDo.offline;
                        apiCacheDo2.cacheKeyType = apiCacheDo.cacheKeyType;
                        apiCacheDo2.cacheKeyItems = apiCacheDo.cacheKeyItems;
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m86614i(TAG, "[reloadAppConfig] update apiCacheDo config,apiKey=" + str);
                        }
                    }
                }
            }
        } catch (Exception unused) {
            TBSdkLog.m86610e(TAG, "[reloadAppConfig] reload appConf file error.");
        }
    }

    public void storeApiCacheDoMap(final Context context, final String str) {
        MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.config.AppConfigManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (TextUtils.isEmpty(AppConfigManager.sMtopFileDir)) {
                        String unused = AppConfigManager.sMtopFileDir = context.getExternalFilesDir(null).getAbsoluteFile() + AppConfigManager.FILE_DIR_MTOP;
                    }
                    MtopUtils.writeObject(AppConfigManager.this.apiCacheGroup, new File(AppConfigManager.sMtopFileDir), AppConfigManager.FILE_NAME_API_CACHE_CONFIG);
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m86615i(AppConfigManager.TAG, str, "[storeApiCacheDoMap] save apiCacheConf succeed.");
                    }
                } catch (Exception e) {
                    TBSdkLog.m86612e(AppConfigManager.TAG, str, "[storeApiCacheDoMap] save apiCacheConf error.", e);
                }
            }
        });
    }
}
