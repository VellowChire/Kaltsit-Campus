package mtopsdk.ssrcore.util;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.ConfigStoreManager;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.security.util.SecurityUtils;

/* JADX INFO: loaded from: classes8.dex */
public class SsrUnitRuleUtils {
    private static final String DELIMITER = "$";
    private static final String MAGIC_NUM = "tbssr_s9rs1g1x";
    private static final String SSR_STORE_PREFIX = "SSR_STORE_";
    private static ConcurrentHashMap<String, String> sServiceDomainMap = new ConcurrentHashMap<>();

    public static void initServiceDomain(Context context, HashMap<String, String> map) {
        if (context == null || map == null || map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            String str2 = map.get(str);
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : str2.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    if (TextUtils.isEmpty(getServiceDomain(context, str3))) {
                        saveServiceDomain(context, str3, str);
                    }
                }
            }
        }
    }

    public static String getServiceUnit(String str) {
        String unitByHost = StrategyCenter.getInstance().getUnitByHost(str);
        return TextUtils.isEmpty(unitByHost) ? "" : unitByHost;
    }

    public static String getServiceDomain(Context context, String str) {
        String configItem = sServiceDomainMap.get(str);
        if (TextUtils.isEmpty(configItem)) {
            configItem = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.SSR_CONFIG_STORE, SSR_STORE_PREFIX, str);
            if (!TextUtils.isEmpty(configItem)) {
                sServiceDomainMap.put(str, configItem);
            }
        }
        return configItem;
    }

    public static void saveServiceDomain(Context context, String str, String str2) {
        String str3 = sServiceDomainMap.get(str);
        if (TextUtils.isEmpty(str2) || TextUtils.equals(str3, str2)) {
            return;
        }
        sServiceDomainMap.put(str, str2);
        ConfigStoreManager.getInstance().saveConfigItem(context, ConfigStoreManager.SSR_CONFIG_STORE, SSR_STORE_PREFIX, str, str2);
    }

    public static String getServiceIps(String str) {
        List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str);
        String str2 = "";
        if (connStrategyListByHost != null && !connStrategyListByHost.isEmpty()) {
            for (IConnStrategy iConnStrategy : connStrategyListByHost) {
                if (iConnStrategy != null) {
                    String ip = iConnStrategy.getIp();
                    if (!TextUtils.isEmpty(ip)) {
                        str2 = TextUtils.isEmpty(str2) ? ip : str2 + SymbolExpUtil.SYMBOL_COMMA + ip;
                    }
                }
            }
        }
        return str2;
    }

    public static String getServiceToken(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        try {
            return SecurityUtils.getMd5(MAGIC_NUM + "$" + map.get(HttpHeaderConstant.X_APPKEY) + "$" + map.get(HttpHeaderConstant.X_APP_VER) + "$" + map.get(HttpHeaderConstant.X_UTDID) + "$" + map.get(HttpHeaderConstant.X_T) + "$" + map.get(HttpHeaderConstant.X_SERVICE_DOMAIN) + "$" + map.get(HttpHeaderConstant.X_SERVICE_UNIT) + "$" + map.get(HttpHeaderConstant.X_SERVICE_IPS));
        } catch (Throwable unused) {
            return "";
        }
    }
}
