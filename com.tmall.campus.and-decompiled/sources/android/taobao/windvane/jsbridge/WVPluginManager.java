package android.taobao.windvane.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.extra.performance2.IPerformance;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVPluginManager {
    public static WVPluginManager instance;
    public String DYNAMIC_PREFIX = "WVDynamic";
    public static final Map<String, WVApiPlugin> objPlugins = new ConcurrentHashMap();
    public static final Map<String, WVPluginInfo> plugins = new ConcurrentHashMap();
    public static final Map<IWVWebView, Map<String, WVPluginInfo>> localPlugins = new ConcurrentHashMap();
    public static final Map<String, String> aliasPlugins = new ConcurrentHashMap();
    public static IJsBridgeService jsBridgeService = null;

    public static WVPluginManager getInstance() {
        if (instance == null) {
            synchronized (WVPluginManager.class) {
                try {
                    if (instance == null) {
                        instance = new WVPluginManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls) {
        registerPlugin(str, cls, true);
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls, boolean z, Map<String, WVPluginInfo> map) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        map.put(str, new WVPluginInfo(cls.getName(), z ? cls.getClassLoader() : null));
        TaoLog.m19e("WVPluginManager", "HY_REGISTERPLUGIN:" + str + "::" + cls.getName());
        if (WVMonitorService.getJsBridgeMonitor() != null) {
            WVMonitorService.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", "WVPluginManager", "HY_REGISTERPLUGIN", str + "::" + cls.getName(), "");
        }
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls, boolean z) {
        registerPlugin(str, cls, z, plugins);
    }

    public static void registerWVJsBridgeService(IJsBridgeService iJsBridgeService) {
        jsBridgeService = iJsBridgeService;
    }

    public static void registerAlias(String str, String str2, String str3, String str4) {
        if (!plugins.containsKey(str3) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            TaoLog.m25w("WVPluginManager", "registerAlias quit, this is no original plugin or alias is invalid.");
            return;
        }
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return;
        }
        aliasPlugins.put(str + "::" + str2, str3 + "::" + str4);
    }

    public static Map<String, String> getOriginalPlugin(String str, String str2) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            TaoLog.m25w("WVPluginManager", "getOriginalPlugin failed, alias is empty.");
            return null;
        }
        String str3 = aliasPlugins.get(str + "::" + str2);
        if (TextUtils.isEmpty(str3) || (iIndexOf = str3.indexOf("::")) <= 0) {
            return null;
        }
        String strSubstring = str3.substring(0, iIndexOf);
        String strSubstring2 = str3.substring(iIndexOf + 2);
        HashMap map = new HashMap();
        map.put("name", strSubstring);
        map.put("method", strSubstring2);
        return map;
    }

    public static void unregisterPlugin(String str) {
        Map<String, WVPluginInfo> map = plugins;
        if (map.containsKey(str)) {
            map.remove(str);
            return;
        }
        Map<String, WVApiPlugin> map2 = objPlugins;
        if (map2.containsKey(str)) {
            map2.remove(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WVApiPlugin createPlugin(String str, Context context, IWVWebView iWVWebView, IPerformance iPerformance) {
        WVPluginInfo wVPluginInfo;
        String className;
        Class<?> clsLoadClass;
        Map<String, WVPluginInfo> concurrentHashMap = new ConcurrentHashMap<>();
        if (iWVWebView != null) {
            concurrentHashMap = localPlugins.get(iWVWebView);
        }
        Map<String, WVApiPlugin> map = objPlugins;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            wVPluginInfo = concurrentHashMap.get(str);
            if (wVPluginInfo == null) {
                TaoLog.m22i("WVPluginManager", "无局部API，尝试从全局API获取");
            } else {
                TaoLog.m22i("WVPluginManager", "使用局部API");
            }
        } else {
            if (jsBridgeService == null) {
                initJsBridgeService();
            }
            IJsBridgeService iJsBridgeService = jsBridgeService;
            if (iJsBridgeService == null) {
                wVPluginInfo = null;
            } else {
                Class<? extends WVApiPlugin> bridgeClass = iJsBridgeService.getBridgeClass(str);
                if (bridgeClass == null) {
                    bridgeClass = jsBridgeService.getBridgeClass(getInstance().DYNAMIC_PREFIX + "#" + str);
                }
                if (bridgeClass != null) {
                    registerPlugin(str, bridgeClass, true);
                    wVPluginInfo = plugins.get(str);
                    if (wVPluginInfo == null || wVPluginInfo.getClassName() == null) {
                        return null;
                    }
                    wVPluginInfo.getClassName();
                }
            }
        }
        if (wVPluginInfo != null) {
            className = wVPluginInfo.getClassName();
            if (TextUtils.isEmpty(className)) {
                wVPluginInfo = plugins.get(str);
                if (wVPluginInfo == null || wVPluginInfo.getClassName() == null) {
                    TaoLog.m19e("WVPluginManager", "create plugin failed, plugin not register or empty, " + str);
                    return null;
                }
                className = wVPluginInfo.getClassName();
            }
        }
        try {
            ClassLoader classLoader = wVPluginInfo.getClassLoader();
            if (classLoader == null) {
                clsLoadClass = Class.forName(className);
            } else {
                clsLoadClass = classLoader.loadClass(className);
            }
        } catch (Exception e) {
            TaoLog.m21e("WVPluginManager", "create plugin error: " + str, e.getMessage());
            e.printStackTrace();
        }
        if (clsLoadClass != null && WVApiPlugin.class.isAssignableFrom(clsLoadClass)) {
            WVApiPlugin wVApiPlugin = (WVApiPlugin) clsLoadClass.newInstance();
            wVApiPlugin.initialize(context, iPerformance, iWVWebView, wVPluginInfo.paramObj, str);
            return wVApiPlugin;
        }
        TaoLog.m19e("WVPluginManager", "create plugin failed: " + str);
        return null;
    }

    public static void initJsBridgeService() {
        registerWVJsBridgeService(new IJsBridgeService() { // from class: android.taobao.windvane.jsbridge.WVPluginManager.1
            @Override // android.taobao.windvane.jsbridge.IJsBridgeService
            public Class<? extends WVApiPlugin> getBridgeClass(String str) {
                ServiceInfo serviceInfo;
                if (GlobalConfig.context != null && !TextUtils.isEmpty(str)) {
                    Intent intent = new Intent(str.contains(WVPluginManager.getInstance().DYNAMIC_PREFIX) ? WVPluginManager.getInstance().DYNAMIC_PREFIX : str);
                    intent.setPackage(GlobalConfig.context.getPackageName());
                    List<ResolveInfo> listQueryIntentServices = GlobalConfig.context.getPackageManager().queryIntentServices(intent, 4);
                    if (listQueryIntentServices != null && listQueryIntentServices.size() > 0 && (serviceInfo = listQueryIntentServices.get(0).serviceInfo) != null && serviceInfo.name != null) {
                        try {
                            return ((IJsBridgeService) GlobalConfig.context.getClassLoader().loadClass(serviceInfo.name).newInstance()).getBridgeClass(str);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
                return null;
            }
        });
    }

    public static class WVPluginInfo {
        public ClassLoader classLoader;
        public String className;
        public Object paramObj;

        public WVPluginInfo(String str, ClassLoader classLoader) {
            this.className = str;
            this.classLoader = classLoader;
        }

        public String getClassName() {
            return this.className;
        }

        public ClassLoader getClassLoader() {
            return this.classLoader;
        }
    }
}
