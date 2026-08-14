package com.bytedance.pangle;

import android.app.Application;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.byazt.aur.C7054vf;
import com.byazt.hwu.C8182a;
import com.byazt.hwu.C8183dt;
import com.byazt.hwu.C8186vf;
import com.byazt.p631rm.C9783a;
import com.byazt.svj.C10065vf;
import com.byazt.tnv.BinderC10132vf;
import com.byazt.xlv.C10757i;
import com.byazt.xml.C10763a;
import com.byazt.xml.C10776z;
import com.byazt.xml.InterfaceC10767h;
import com.byazt.xml.InterfaceC10769ju;
import com.byazt.xml.InterfaceC10770l;
import com.byazt.xml.InterfaceC10772t;
import com.byazt.xrf.BinderC10824a;
import com.byazt.ydj.C10892ju;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class Zeus {
    public static Application sApplication;
    public static volatile Function sMainService;
    public static final HashMap<String, ProviderInfo> serverManagerHashMap = new HashMap<>();
    public static final Object wait = new Object();

    public static Application getAppApplication() {
        if (sApplication == null) {
            C10763a.m52826vf();
            try {
                sApplication = (Application) MethodUtils.invokeMethod(C8186vf.m37095vf(), "getApplication", new Object[0]);
            } catch (Throwable unused) {
            }
        }
        return sApplication;
    }

    public static void setAppContext(Application application) {
        if (application != null && TextUtils.equals(application.getClass().getSimpleName(), "PluginApplicationWrapper")) {
            try {
                sApplication = (Application) FieldUtils.readField(application, "mOriginApplication");
                return;
            } catch (Throwable unused) {
            }
        }
        sApplication = application;
    }

    public static HashMap<String, ProviderInfo> getServerManagerHashMap() {
        return serverManagerHashMap;
    }

    public static void init(Application application) {
        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_common", "start init");
        C10776z.m52844vf().m52854vf(application);
        Object obj = wait;
        synchronized (obj) {
            obj.notifyAll();
        }
        BinderC10132vf.m49450a().m49463t();
    }

    public static boolean waitInit(int i) {
        if (C10776z.m52844vf().m52849a()) {
            return true;
        }
        Object obj = wait;
        synchronized (obj) {
            try {
                if (!C10776z.m52844vf().m52849a()) {
                    try {
                        if (i == -1) {
                            obj.wait();
                        } else {
                            obj.wait(i);
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return C10776z.m52844vf().m52849a();
    }

    public static void hookHuaWeiVerifier(Application application) {
        C10065vf.m49032vf(application);
    }

    public static void installFromDownloadDir() {
        if (C8183dt.m37065a(getAppApplication())) {
            PluginManager.getInstance().installFromDownloadDir();
        }
    }

    public static void triggerBgDexOpt() {
        C10757i.m52800vf();
    }

    public static boolean hasInit() {
        return C10776z.m52844vf().m52849a();
    }

    public static void registerPluginStateListener(ZeusPluginStateListener zeusPluginStateListener) {
        C10776z.m52844vf().m52857vf(zeusPluginStateListener);
    }

    public static void unregisterPluginStateListener(ZeusPluginStateListener zeusPluginStateListener) {
        C10776z.m52844vf().m52848a(zeusPluginStateListener);
    }

    public static void addPluginEventCallback(InterfaceC10769ju interfaceC10769ju) {
        C10776z.m52844vf().m52855vf(interfaceC10769ju);
    }

    public static void removePluginEventCallback(InterfaceC10769ju interfaceC10769ju) {
        C10776z.m52844vf().m52847a(interfaceC10769ju);
    }

    public static Plugin getPlugin(String str) {
        return getPlugin(str, true);
    }

    public static Plugin getPlugin(String str, boolean z) {
        return PluginManager.getInstance().getPlugin(str, z);
    }

    public static boolean isPluginInstalled(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        return plugin != null && plugin.isInstalled();
    }

    public static boolean isPluginInstalled(String str, boolean z) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str, false);
        return plugin != null && plugin.isInstalled();
    }

    public static boolean isPluginLoaded(String str) {
        return PluginManager.getInstance().isLoaded(str);
    }

    public static boolean loadPlugin(String str) {
        return PluginManager.getInstance().loadPlugin(str);
    }

    public static boolean syncInstallPlugin(String str, String str2) {
        GlobalParam.getInstance().getReporter().mo43014vf("zeus_stage_plugin_install", "start");
        InterfaceC10772t interfaceC10772tM47159vf = C9783a.m47159vf();
        if (interfaceC10772tM47159vf == null) {
            return false;
        }
        try {
            return interfaceC10772tM47159vf.mo52836vf(str, str2);
        } catch (RemoteException e) {
            ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "syncInstallPlugin error.", e);
            return false;
        }
    }

    public static void registerPluginInstallListener(InterfaceC10767h interfaceC10767h) {
        try {
            InterfaceC10772t interfaceC10772tM47159vf = C9783a.m47159vf();
            if (interfaceC10772tM47159vf != null) {
                interfaceC10772tM47159vf.mo52834vf(interfaceC10767h.hashCode(), new BinderC10824a(interfaceC10767h));
            }
        } catch (RemoteException e) {
            ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "registerPluginInstallListener error.", e);
        }
    }

    public void unregisterPluginInstallListener(InterfaceC10767h interfaceC10767h) {
        try {
            InterfaceC10772t interfaceC10772tM47159vf = C9783a.m47159vf();
            if (interfaceC10772tM47159vf != null) {
                interfaceC10772tM47159vf.mo52833vf(interfaceC10767h.hashCode());
            }
        } catch (RemoteException e) {
            ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "unregisterPluginInstallListener error.", e);
        }
    }

    public static void unInstallPlugin(String str) {
        PluginManager.getInstance().unInstallPackage(str);
    }

    public static void unInstallPlugin(String str, int i) {
        Plugin plugin = getPlugin(str);
        if (plugin != null) {
            if (i > 0) {
                plugin.unInstall(i);
            } else {
                C10892ju.m53141vf().m53157mj(str);
            }
        }
    }

    public static String getHostAbi() {
        return C8182a.m37055vf();
    }

    public static int getMaxInstallVer(String str) {
        if (C8183dt.m37065a(getAppApplication())) {
            return getPlugin(str).getInstalledMaxVer();
        }
        return -1;
    }

    public static int getHostAbiBit() {
        return C8182a.m37049a();
    }

    public static int getInstalledPluginVersion(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        if (plugin == null) {
            return -1;
        }
        int version = plugin.getVersion();
        ZeusLogger.m55328d(ZeusLogger.TAG_DOWNLOAD, " getInstalledPluginVersion, " + str + " = " + version);
        return version;
    }

    public static void addExternalAssetsForPlugin(String str, String str2) {
        Plugin plugin;
        Resources resources;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (plugin = getPlugin(str)) == null || (resources = plugin.mResources) == null) {
            return;
        }
        new C7054vf().m27532vf(resources.getAssets(), str2, false);
    }

    public static void setDecodeCallback(InterfaceC10770l interfaceC10770l) {
        C10776z.m52844vf().m52856vf(interfaceC10770l);
    }

    public static void addPackageDexManager(String str, JSONObject jSONObject) {
        Map<String, JSONObject> mapM52851i = C10776z.m52844vf().m52851i();
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        mapM52851i.put(str, jSONObject);
    }

    public static Function getMainService() {
        return sMainService;
    }

    public static void setMainService(Function function) {
        if (sMainService != null || function == null) {
            return;
        }
        sMainService = function;
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 0);
        function.apply(sparseArray);
    }
}
