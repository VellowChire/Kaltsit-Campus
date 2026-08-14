package com.byazt.tck;

import android.content.ComponentCallbacks;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.byazt.dxk.C7579a;
import com.byazt.eye.C7722vf;
import com.byazt.hvi.C8171a;
import com.byazt.hwu.C8183dt;
import com.byazt.hwu.C8184i;
import com.byazt.hwu.C8185t;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p785yc.C10879a;
import com.byazt.xjd.C10736a;
import com.byazt.xjd.C10737t;
import com.byazt.xlv.C10755a;
import com.byazt.xml.C10776z;
import com.byazt.ydj.C10890g;
import com.byazt.ydj.C10892ju;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusApplication;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.pangle.res.PluginResources;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.ubixnow.ooooo.o0O0o;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tck.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1255, 71})
public class C10101dt {

    /* JADX INFO: renamed from: vf */
    public static final C10776z f45526vf = C10776z.m52844vf();

    /* JADX INFO: renamed from: vf */
    public boolean m49143vf(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        if (plugin == null) {
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader loadPlugin, plugin == null, pkg = ".concat(String.valueOf(str)));
            return false;
        }
        if (!plugin.isInstalled()) {
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader loadPlugin, UN_INSTALLED, ".concat(String.valueOf(str)));
            return false;
        }
        if (plugin.isLoading()) {
            return false;
        }
        if (plugin.isLoaded()) {
            return true;
        }
        synchronized (plugin) {
            try {
                if (plugin.isLoaded()) {
                    return true;
                }
                plugin.setLifeCycle(4);
                C10776z c10776z = f45526vf;
                c10776z.m52853vf(2000, 0, plugin.mPkgName, plugin.getVersion(), null);
                C10736a c10736aM52731vf = C10736a.m52731vf(ZeusLogger.TAG_LOAD, "PluginLoader", "loadPlugin:".concat(String.valueOf(str)));
                m49139vf(C7579a.f32196y, C7579a.vf.f32207gn, plugin.mPkgName, plugin.getVersion(), -1L, (String) null);
                ZeusPluginStateListener.postStateChange(str, 8, new Object[0]);
                StringBuilder sb = new StringBuilder();
                boolean zM37016vf = plugin.isIsDexPlugin() ? C8171a.m37016vf(plugin, sb) : m49142vf(str, plugin, sb);
                if ((plugin instanceof C10104vf) && plugin.isIsDexPlugin()) {
                    ((C10104vf) plugin).m49169vf();
                }
                c10736aM52731vf.m52733vf("loadPluginInternal:".concat(String.valueOf(zM37016vf)));
                if (zM37016vf) {
                    plugin.setLifeCycle(3);
                    m49139vf(C7579a.f32189g, C7579a.vf.f32216n, plugin.mPkgName, plugin.getVersion(), c10736aM52731vf.m52732vf(), sb.toString());
                    ZeusPluginStateListener.postStateChange(str, 9, new Object[0]);
                    c10776z.m52853vf(2100, 0, plugin.mPkgName, plugin.getVersion(), null);
                } else {
                    plugin.setLifeCycle(2);
                    sb.append("plugin:");
                    sb.append(plugin.mPkgName);
                    sb.append(" versionCode:");
                    sb.append(plugin.getVersion());
                    sb.append("load failed;");
                    m49139vf(C7579a.f32189g, C7579a.vf.f32221r, plugin.mPkgName, plugin.getVersion(), -1L, sb.toString());
                    ZeusPluginStateListener.postStateChange(str, 10, new Object[0]);
                    c10776z.m52853vf(2100, -1, plugin.mPkgName, plugin.getVersion(), null);
                }
                ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "PluginLoader loadFinished, ".concat(String.valueOf(plugin)));
                if (!plugin.isLoaded()) {
                    return false;
                }
                ZeusLogger.m55328d(ZeusLogger.TAG_LOAD, "PluginLoader postResult, LOADED " + plugin.mPkgName);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m49142vf(final String str, final Plugin plugin, final StringBuilder sb) {
        boolean zM49129a;
        final PackageInfo[] packageInfoArr;
        try {
            if (plugin == null) {
                sb.append("loadPluginInternal, plugin == null;");
                ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader loadPluginInternal, plugin[" + str + "] not exist !!!");
                return false;
            }
            if (!plugin.isInstalled()) {
                sb.append("loadPluginInternal, !plugin.isInstalled();");
                ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader loadPluginInternal, plugin[" + str + "] not installed !!!");
                return false;
            }
            final String strM37075a = C8185t.m37075a(plugin.mPkgName, plugin.getVersion());
            ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoaderfind Apk: sourceApk:" + strM37075a + " ; pkgName:" + plugin.mPkgName + " ; " + plugin.getVersion());
            if (!new File(strM37075a).exists()) {
                sb.append("loadPluginInternal, sourceApk not exist;");
                ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader loadPluginInternal, plugin[" + str + "] file not exist !!!");
                return false;
            }
            zM49129a = m49129a(strM37075a, plugin, sb);
            try {
                final File file = new File(C8185t.m37077dt(plugin.mPkgName, plugin.getVersion()));
                final File fileM49133vf = m49133vf(plugin.mPkgName, plugin.getVersion(), strM37075a);
                boolean z = true;
                PackageInfo[] packageInfoArr2 = new PackageInfo[1];
                if (C10890g.m53128jq()) {
                    packageInfoArr = packageInfoArr2;
                    z = true;
                    C7722vf.m33717vf(true, new C7722vf.vf() { // from class: com.byazt.tck.dt.1
                        @Override // com.byazt.eye.C7722vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo33718vf() throws Exception {
                            C10101dt.this.m49137vf(plugin, strM37075a, file, fileM49133vf, sb);
                        }
                    }, new C7722vf.vf() { // from class: com.byazt.tck.dt.2
                        @Override // com.byazt.eye.C7722vf.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo33718vf() throws Throwable {
                            packageInfoArr[0] = C10101dt.this.m49131vf(str, plugin, sb, strM37075a, file);
                        }
                    });
                } else {
                    packageInfoArr = packageInfoArr2;
                    m49137vf(plugin, strM37075a, file, fileM49133vf, sb);
                    ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader before makeResources");
                    packageInfoArr[0] = m49131vf(str, plugin, sb, strM37075a, file);
                    ZeusLogger.m55334w(ZeusLogger.TAG_LOAD, "PluginLoader after makeResources");
                }
                m49138vf(plugin, sb, packageInfoArr[0]);
                return z;
            } catch (Throwable th) {
                th = th;
                String stackTraceString = Log.getStackTraceString(th);
                GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_error", "loadPluginInternal stack:".concat(String.valueOf(stackTraceString)));
                GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_error", "loadLog:" + sb.toString());
                sb.append("loadPluginInternal ");
                sb.append(th.getMessage());
                sb.append(";");
                sb.append(stackTraceString);
                ZeusLogger.m55335w(ZeusLogger.TAG_LOAD, "PluginLoader loadPluginInternal, plugin[" + str + "] ", th);
                if (zM49129a) {
                    C10892ju.m53141vf().m53168vf(str, plugin.getVersion(), MUSEvent.ON_LOAD);
                    if (C10892ju.m53141vf().m53143a(str, plugin.getVersion(), MUSEvent.ON_LOAD) > 3) {
                        Zeus.unInstallPlugin(str);
                    }
                }
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            zM49129a = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m49129a(String str, Plugin plugin, StringBuilder sb) {
        if (C10890g.m53132mj() || C10890g.m53128jq()) {
            sb.append("removeEntry skip 1;");
            return false;
        }
        if ((C10892ju.m53141vf().m53173y(plugin.mPkgName, plugin.getVersion()) & 1) == 0) {
            sb.append("removeEntry skip 2;");
            return false;
        }
        boolean zM37065a = C8183dt.m37065a(Zeus.getAppApplication());
        boolean zM53172w = C10892ju.m53141vf().m53172w(plugin.mPkgName, plugin.getVersion());
        if (zM37065a && zM53172w) {
            if (!C10892ju.m53141vf().m53158mj(plugin.mPkgName, plugin.getVersion())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zM53075vf = C10879a.m53075vf(str, true, false, plugin.mPkgName, plugin.getVersion(), 2);
                sb.append("removeEntry cost:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(";");
                C10892ju.m53141vf().m53160t(plugin.mPkgName, plugin.getVersion(), true);
                return zM53075vf;
            }
            sb.append("removeEntry skip 3;");
            return false;
        }
        sb.append("removeEntry skip 4 ");
        sb.append(zM37065a);
        sb.append(TextNode.PADDING_TEXT);
        sb.append(zM53172w);
        sb.append(";");
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m49138vf(Plugin plugin, StringBuilder sb, PackageInfo packageInfo) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        if (activityInfoArr != null) {
            for (ActivityInfo activityInfo : activityInfoArr) {
                if (TextUtils.isEmpty(activityInfo.processName) || !activityInfo.processName.contains(SymbolExpUtil.SYMBOL_COLON)) {
                    activityInfo.processName = "main";
                } else {
                    activityInfo.processName = activityInfo.processName.split(SymbolExpUtil.SYMBOL_COLON)[1];
                }
                plugin.pluginActivities.put(activityInfo.name, activityInfo);
            }
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (TextUtils.isEmpty(serviceInfo.processName) || !serviceInfo.processName.contains(SymbolExpUtil.SYMBOL_COLON)) {
                    serviceInfo.processName = "main";
                } else {
                    serviceInfo.processName = serviceInfo.processName.split(SymbolExpUtil.SYMBOL_COLON)[1];
                }
                plugin.pluginServices.put(serviceInfo.name, serviceInfo);
            }
        }
        ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
        if (activityInfoArr2 != null) {
            for (ActivityInfo activityInfo2 : activityInfoArr2) {
                if (TextUtils.isEmpty(activityInfo2.processName) || !activityInfo2.processName.contains(SymbolExpUtil.SYMBOL_COLON)) {
                    activityInfo2.processName = "main";
                } else {
                    activityInfo2.processName = activityInfo2.processName.split(SymbolExpUtil.SYMBOL_COLON)[1];
                }
                plugin.pluginReceiver.put(activityInfo2.name, activityInfo2);
            }
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        if (providerInfoArr != null) {
            for (ProviderInfo providerInfo : providerInfoArr) {
                if (TextUtils.isEmpty(providerInfo.processName) || !providerInfo.processName.contains(SymbolExpUtil.SYMBOL_COLON)) {
                    providerInfo.processName = "main";
                } else {
                    providerInfo.processName = providerInfo.processName.split(SymbolExpUtil.SYMBOL_COLON)[1];
                }
                plugin.pluginProvider.put(providerInfo.name, providerInfo);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, ProviderInfo> map = plugin.pluginProvider;
        if (map != null && map.size() > 0) {
            ContentProviderManager.getInstance().installContentProviders(plugin.pluginProvider.values(), plugin);
        }
        sb.append("installProvider cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(";");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!TextUtils.isEmpty(packageInfo.applicationInfo.className)) {
            ZeusApplication zeusApplication = (ZeusApplication) plugin.mClassLoader.loadClass(packageInfo.applicationInfo.className).newInstance();
            plugin.mApplication = zeusApplication;
            zeusApplication.attach(plugin, Zeus.getAppApplication());
        }
        sb.append("makeApplication cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb.append(";");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public PackageInfo m49131vf(String str, final Plugin plugin, StringBuilder sb, String str2, File file) throws PackageManager.NameNotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(str2, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE);
        plugin.mHostApplication = (PluginApplicationWrapper) ZeusTransformUtils.wrapperContext2Application(Zeus.getAppApplication(), plugin.mPkgName);
        ApplicationInfo applicationInfo = new ApplicationInfo(Zeus.getAppApplication().getApplicationInfo());
        plugin.mHostApplicationInfoHookSomeField = applicationInfo;
        applicationInfo.nativeLibraryDir = file.getAbsolutePath();
        plugin.mHostApplicationInfoHookSomeField.dataDir = plugin.mHostApplication.getDataDir().getAbsolutePath();
        plugin.mHostApplicationInfoHookSomeField.sourceDir = str2;
        if (TextUtils.isEmpty(packageArchiveInfo.applicationInfo.sourceDir)) {
            packageArchiveInfo.applicationInfo.sourceDir = str2;
        }
        if (TextUtils.isEmpty(packageArchiveInfo.applicationInfo.publicSourceDir)) {
            packageArchiveInfo.applicationInfo.publicSourceDir = str2;
        }
        plugin.mResources = new PluginResources(Zeus.getAppApplication().getPackageManager().getResourcesForApplication(packageArchiveInfo.applicationInfo), str);
        Zeus.getAppApplication().registerComponentCallbacks(new ComponentCallbacks() { // from class: com.byazt.tck.dt.3
            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
                plugin.mResources.updateConfiguration(configuration, Zeus.getAppApplication().getResources().getDisplayMetrics());
            }
        });
        sb.append("makeResources cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(";");
        return packageArchiveInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m49137vf(final Plugin plugin, String str, File file, File file2, StringBuilder sb) throws Exception {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m49136vf(plugin, str, file, file2);
        sb.append("classLoader cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" ;");
        if (plugin.mOpenLoadClassOpt) {
            C8184i.m37072vf(new Runnable() { // from class: com.byazt.tck.dt.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PluginClassLoader pluginClassLoader = plugin.mClassLoader;
                        pluginClassLoader.setAllPluginClasses((HashSet) MethodUtils.invokeStaticMethod(pluginClassLoader.loadClass("com.volcengine.PluginClassHolder"), "getPluginClasses", new Object[0]));
                    } catch (Throwable unused) {
                    }
                }
            });
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            String str2 = (String) FieldUtils.readStaticField(plugin.mClassLoader.loadClass("com.volcengine.StubConfig"), "actStubV1");
            if (str2 != null) {
                m49135vf(plugin, str2);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            sb.append("actStubV1 cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb.append(";");
            throw th;
        }
        sb.append("actStubV1 cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb.append(";");
    }

    /* JADX INFO: renamed from: vf */
    private void m49136vf(Plugin plugin, String str, File file, File file2) throws Exception {
        if (m49140vf()) {
            plugin.mClassLoader = new PluginClassLoader("", file2, file.getAbsolutePath(), null);
            synchronized (plugin.getInitializeLock()) {
                m49141vf(plugin.mClassLoader, str);
            }
            return;
        }
        plugin.mClassLoader = new PluginClassLoader(str, file2, file.getAbsolutePath(), null);
    }

    /* JADX INFO: renamed from: vf */
    private File m49133vf(String str, int i, String str2) {
        File file = new File(C8185t.m37084t(str, i));
        if (C10890g.m53137w()) {
            if (!C10755a.m52776vf(file + File.separator + C10755a.m52774vf(str2))) {
                file = null;
            }
        }
        if (file != null && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: vf */
    private static void m49135vf(Plugin plugin, String str) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mapping");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject2.getString(next));
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("forceMappings");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                int iOptInt = jSONObject2.optInt("minApi", 0);
                int iOptInt2 = jSONObject2.optInt("maxApi", Integer.MAX_VALUE);
                int apiVersionCode = plugin.getApiVersionCode();
                if (apiVersionCode <= iOptInt2 && apiVersionCode >= iOptInt && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("mapping")) != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        map.put(next2, jSONObjectOptJSONObject.getString(next2));
                    }
                }
            }
        }
        for (String str2 : map.keySet()) {
            String str3 = (String) map.get(str2);
            String str4 = plugin.mPkgName;
            StringBuilder sb = new StringBuilder();
            sb.append((str3 == null || !str3.contains(".")) ? plugin.mPkgName + "." : "");
            sb.append((String) map.get(str2));
            ComponentManager.registerActivity(str4, sb.toString(), str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49139vf(String str, int i, @NonNull String str2, int i2, long j, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt(o0O0o.o000o000, C10737t.m52735vf(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", C10737t.m52735vf(str2));
            jSONObject.putOpt("version_code", C10737t.m52735vf(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(C10737t.m52734a(Long.valueOf(j))));
            jSONObject2.putOpt("message", C10737t.m52735vf(str3));
        } catch (JSONException e) {
            C7565w.m32366vf(e);
        }
        C7579a.m32427vf().m32429vf(str, jSONObject, jSONObject3, jSONObject2);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m49140vf() {
        return C10890g.m53128jq();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m49141vf(Object obj, String str) {
        if (str != null) {
            try {
                for (String str2 : str.split(File.pathSeparator)) {
                    new File(str2).setReadOnly();
                }
            } catch (Throwable th) {
                C7565w.m32366vf(th);
                ZeusLogger.errReport(ZeusLogger.TAG_LOAD, "PluginLoader createPluginClassLoader#addDexPath fail >>>".concat(String.valueOf(str)), th);
                return false;
            }
        }
        MethodUtils.getAccessibleMethod(BaseDexClassLoader.class, "addDexPath", String.class).invoke(obj, str);
        ZeusLogger.m55330i(ZeusLogger.TAG_LOAD, "PluginLoader createPluginClassLoader#addDexPath success >>>".concat(String.valueOf(str)));
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static PluginClassLoader m49132vf(Plugin plugin, String str, StringBuilder sb) {
        try {
            File file = new File(C8185t.m37084t(str, plugin.getVersion()));
            if (!file.exists()) {
                file.mkdirs();
            }
            sb.append("makeDexPluginClassLoader dalvikCacheDir: " + file.getAbsolutePath());
            long jCurrentTimeMillis = System.currentTimeMillis();
            plugin.mClassLoader = new PluginClassLoader("", file, "", null);
            sb.append("makeDexPluginClassLoader cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" ;");
            return plugin.mClassLoader;
        } catch (Throwable th) {
            sb.append("makeDexPluginClassLoader fail:  " + th.getMessage());
            return null;
        }
    }
}
