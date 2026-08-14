package com.bytedance.pangle.plugin;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.byazt.bfn.C7186t;
import com.byazt.hwu.C8182a;
import com.byazt.hwu.C8183dt;
import com.byazt.hwu.C8184i;
import com.byazt.hwu.C8185t;
import com.byazt.p335du.C7565w;
import com.byazt.p574ov.C9375i;
import com.byazt.p631rm.C9783a;
import com.byazt.tck.C10103t;
import com.byazt.tck.RunnableC10100a;
import com.byazt.xml.C10766g;
import com.byazt.xml.InterfaceC10772t;
import com.byazt.ydj.C10887a;
import com.byazt.ydj.C10892ju;
import com.byazt.ydj.C10893l;
import com.byazt.ydj.C10894mj;
import com.byazt.ydj.C10895t;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusApplication;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class Plugin {
    public static final int LIFE_INSTALLED = 2;
    public static final int LIFE_LOADED = 3;
    public static final int LIFE_LOADING = 4;
    public static final int LIFE_PENDING = 1;
    public static final String TAG = "Plugin";
    public volatile Function mApiBridge;
    public int mApiVersionCode;
    public final String mAppKey;
    public final String mAppSecretKey;
    public ZeusApplication mApplication;
    public PluginClassLoader mClassLoader;
    public PluginApplicationWrapper mHostApplication;
    public ApplicationInfo mHostApplicationInfoHookSomeField;
    public volatile boolean mInitialized;
    public String mInternalPath;
    public int mInternalVersionCode;
    public boolean mIsDexPlugin;
    public boolean mIsSupportLibIso;
    public int mMaxVersionCode;
    public int mMinVersionCode;
    public final boolean mOpenLoadClassOpt;
    public String mPackageDir;
    public String mPkgName;
    public volatile Function mPluginBridge;
    public final boolean mReInstallInternalPluginByMd5;
    public Resources mResources;
    public String mSignature;
    public final boolean mUnInstallPluginWhenHostChange;
    public final boolean mUseMemoryForActivityIntent;
    public int mVersionCode;
    public String response;
    public HashMap<String, ActivityInfo> pluginActivities = new HashMap<>();
    public HashMap<String, ServiceInfo> pluginServices = new HashMap<>();
    public HashMap<String, ActivityInfo> pluginReceiver = new HashMap<>();
    public HashMap<String, ProviderInfo> pluginProvider = new HashMap<>();
    public volatile int mLifeCycle = 1;
    public final List<String> mSharedHostSos = new ArrayList();
    public final Object installLock = new Object();
    public final Object initializeLock = new Object();
    public CopyOnWriteArrayList<InterfaceC11409vf> mBindServiceTaskList = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<InterfaceC11409vf> mStartServiceTaskList = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: com.bytedance.pangle.plugin.Plugin$vf */
    public interface InterfaceC11409vf {
        /* JADX INFO: renamed from: vf */
        void mo49465vf(int i) throws RemoteException;
    }

    public JSONObject getJsonConfig() {
        return null;
    }

    public Plugin(JSONObject jSONObject) throws JSONException {
        this.mInternalVersionCode = -1;
        this.mMaxVersionCode = Integer.MAX_VALUE;
        this.mIsDexPlugin = false;
        this.mPkgName = jSONObject.getString("packageName");
        this.mMinVersionCode = jSONObject.optInt("minPluginVersion", 0);
        this.mMaxVersionCode = jSONObject.optInt("maxPluginVersion", Integer.MAX_VALUE);
        this.mApiVersionCode = jSONObject.getInt("apiVersionCode");
        if (jSONObject.has("isDexPlugin")) {
            this.mIsDexPlugin = jSONObject.getInt("isDexPlugin") == 1;
        }
        String signature = GlobalParam.getInstance().getSignature(this.mPkgName);
        this.mSignature = signature;
        if (TextUtils.isEmpty(signature)) {
            this.mSignature = jSONObject.optString(ProtocolConst.KEY_SIGNATURE, "");
        }
        this.mIsSupportLibIso = jSONObject.optBoolean("isSupportLibIsolate", false);
        this.mInternalPath = jSONObject.optString("internalPath", "");
        this.mInternalVersionCode = jSONObject.optInt("internalVersionCode", -1);
        this.mAppKey = jSONObject.optString("appKey", "");
        this.mAppSecretKey = jSONObject.optString("appSecretKey", "");
        this.mOpenLoadClassOpt = jSONObject.optBoolean("loadClassOpt", false);
        this.mUnInstallPluginWhenHostChange = jSONObject.optBoolean("unInstallPluginWhenHostChange", false);
        this.mUseMemoryForActivityIntent = jSONObject.optBoolean("useMemoryForActivityIntent", false);
        this.mReInstallInternalPluginByMd5 = jSONObject.optBoolean("reInstallInternalPluginByMd5", false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sharedHostSo");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.mSharedHostSos.add((String) jSONArrayOptJSONArray.get(i));
            }
        }
        setupInternalPlugin();
    }

    public boolean isIsDexPlugin() {
        return this.mIsDexPlugin;
    }

    private void setupInternalPlugin() {
        int iM53176vf;
        if (C10892ju.m53141vf().m53154i(this.mPkgName, this.mApiVersionCode)) {
            return;
        }
        if (TextUtils.isEmpty(this.mInternalPath) || this.mInternalVersionCode == -1) {
            try {
                for (String str : Zeus.getAppApplication().getAssets().list(C10766g.f49238dt)) {
                    if (str.startsWith(this.mPkgName + "_") && (iM53176vf = C10893l.m53176vf(str.split("_")[1], -1)) != -1) {
                        this.mInternalPath = C10766g.f49238dt + "/" + str;
                        this.mInternalVersionCode = iM53176vf;
                        return;
                    }
                }
            } catch (IOException e) {
                ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "setupInternalPlugin failed.", e);
            }
        }
    }

    public void init() {
        if (this.mInitialized) {
            return;
        }
        synchronized (this.initializeLock) {
            try {
                if (this.mInitialized) {
                    return;
                }
                if (C8183dt.m37065a(Zeus.getAppApplication())) {
                    int iModifyResIfNeed = 0;
                    boolean zM53162t = C10892ju.m53141vf().m53146a(this.mPkgName) ? C10892ju.m53141vf().m53162t(this.mPkgName) : false;
                    deleteIfNeeded();
                    int installedMaxVer = getInstalledMaxVer();
                    if (checkVersionValid(installedMaxVer, this.mApiVersionCode, zM53162t)) {
                        iModifyResIfNeed = modifyResIfNeed(installedMaxVer);
                        updateToInstalled(iModifyResIfNeed);
                    }
                    deleteOtherExpiredVer(iModifyResIfNeed);
                    ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "Plugin initPlugins result=".concat(String.valueOf(this)));
                    C10892ju.m53141vf().m53164vf(this.mPkgName);
                    C10892ju.m53141vf().m53147dt(this.mPkgName);
                    C10892ju.m53141vf().m53170vf(this.mPkgName, C10887a.m53112vf(Zeus.getAppApplication()));
                    C10892ju.m53141vf().m53165vf(this.mPkgName, this.mApiVersionCode);
                } else {
                    updateInstallStateFromMainProcess();
                }
                this.mInitialized = true;
                installInternalPlugin();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void installInternalPlugin() {
        if (C8183dt.m37065a(Zeus.getAppApplication())) {
            if (this.mReInstallInternalPluginByMd5) {
                if (getVersion() > this.mInternalVersionCode) {
                    return;
                }
            } else if (getVersion() >= this.mInternalVersionCode) {
                return;
            }
            if (TextUtils.isEmpty(this.mInternalPath)) {
                return;
            }
            C8184i.m37072vf(new Runnable() { // from class: com.bytedance.pangle.plugin.Plugin.1
                @Override // java.lang.Runnable
                public void run() {
                    File file;
                    try {
                        if (Plugin.this.mInternalPath.endsWith(".7z.zip")) {
                            file = new File(C8185t.m37083t(), Plugin.this.mPkgName + ".7z.zip");
                        } else {
                            file = new File(C8185t.m37083t(), Plugin.this.mPkgName + ".apk");
                        }
                        ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "Plugin copyInternalPlugin " + Plugin.this.mInternalPath + " --> " + file.getAbsolutePath());
                        C10894mj.m53183vf(Zeus.getAppApplication().getAssets().open(Plugin.this.mInternalPath), new FileOutputStream(file));
                        if (file.exists()) {
                            new RunnableC10100a(Plugin.this.mPkgName, file).run();
                            return;
                        }
                        ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "installInternalPlugin failed. " + file.getAbsolutePath() + " is not exists.");
                    } catch (Throwable th) {
                        ZeusLogger.m55335w(ZeusLogger.TAG_INSTALL, "installInternalPlugin failed. ", th);
                    }
                }
            });
        }
    }

    private int modifyResIfNeed(int i) {
        String strM53112vf = C10887a.m53112vf(Zeus.getAppApplication());
        if (!TextUtils.isEmpty(strM53112vf) && TextUtils.equals(C10892ju.m53141vf().m53171w(this.mPkgName), strM53112vf)) {
            return i;
        }
        if (this.mUnInstallPluginWhenHostChange || GlobalParam.getInstance().unInstallPluginWhenHostChange(this.mPkgName)) {
            ZeusLogger.m55328d(ZeusLogger.TAG_INIT, "uninstall plugin by host update. " + this.mPkgName + TextNode.PADDING_TEXT + i);
            return 0;
        }
        ZeusLogger.m55328d(ZeusLogger.TAG_INIT, "modifyRes by init. " + this.mPkgName + TextNode.PADDING_TEXT + i);
        int iM29455vf = new C7186t().m29455vf(new File(C8185t.m37075a(this.mPkgName, i)), true, new StringBuilder());
        if (iM29455vf == 100 || iM29455vf == 200) {
            return i;
        }
        return 0;
    }

    public void setLifeCycle(int i) {
        this.mLifeCycle = i;
        if (i == 3) {
            runServiceTask(this.mBindServiceTaskList, i);
            runServiceTask(this.mStartServiceTaskList, i);
        }
    }

    private void runServiceTask(List<InterfaceC11409vf> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            for (InterfaceC11409vf interfaceC11409vf : list) {
                if (interfaceC11409vf != null) {
                    interfaceC11409vf.mo49465vf(i);
                }
            }
            list.clear();
        } catch (Exception e) {
            C7565w.m32366vf(e);
        }
    }

    public int getLifeCycle() {
        updateInstallStateFromMainProcess();
        return this.mLifeCycle;
    }

    public int getApiVersionCode() {
        return this.mApiVersionCode;
    }

    public int getVersion() {
        updateInstallStateFromMainProcess();
        return this.mVersionCode;
    }

    public int getInternalVersionCode() {
        return this.mInternalVersionCode;
    }

    public void updateInstallStateFromMainProcess() {
        InterfaceC10772t interfaceC10772tM47159vf;
        try {
            if (C8183dt.m37065a(Zeus.getAppApplication()) || this.mLifeCycle >= 2 || (interfaceC10772tM47159vf = C9783a.m47159vf()) == null || !interfaceC10772tM47159vf.mo52835vf(this.mPkgName)) {
                return;
            }
            updateToInstalled(interfaceC10772tM47159vf.mo52832a(this.mPkgName));
        } catch (Throwable th) {
            ZeusLogger.m55335w(ZeusLogger.TAG_PPM, "updateInstallStateFromMainProcess error. process = " + C8183dt.m37067vf(Zeus.getAppApplication()), th);
        }
    }

    public boolean isInstalled() {
        updateInstallStateFromMainProcess();
        return this.mLifeCycle >= 2;
    }

    public void updateToInstalled(int i) {
        this.mVersionCode = i;
        this.mLifeCycle = 2;
    }

    public boolean isLoaded() {
        return this.mLifeCycle == 3;
    }

    public boolean isLoading() {
        return this.mLifeCycle == 4;
    }

    public int getInstalledMaxVer() {
        File[] installFiles = getInstallFiles();
        int i = -1;
        if (installFiles != null) {
            for (File file : installFiles) {
                int i2 = Integer.parseInt(file.getName().split("-")[1]);
                if (i2 > i && C10892ju.m53141vf().m53149dt(this.mPkgName, i2) && new File(C8185t.m37075a(this.mPkgName, i2)).exists()) {
                    i = i2;
                }
            }
        }
        ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "Plugin getInstalledMaxVersion, pkg=" + this.mPkgName + ", maxVer=" + i);
        return i;
    }

    public boolean unInstall(int i) {
        if (i == this.mVersionCode) {
            C10892ju.m53141vf().m53157mj(this.mPkgName);
            return true;
        }
        File[] installFiles = getInstallFiles();
        if (installFiles != null) {
            for (File file : installFiles) {
                if (Integer.parseInt(file.getName().split("-")[1]) == i) {
                    C10892ju.m53141vf().m53169vf(this.mPkgName, i, false);
                    C10894mj.m53182vf(file);
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkVersionValid(int i, int i2, boolean z) {
        int iM53153i = C10892ju.m53141vf().m53153i(this.mPkgName);
        boolean z2 = false;
        if (iM53153i > i2) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, TAG.concat(String.format(" checkVersionValid %s apiVersion downgrade , lastApiVersion=%s , currentApiVersion=%s", this.mPkgName, Integer.valueOf(iM53153i), Integer.valueOf(i2))));
            return false;
        }
        boolean z3 = i >= 0 && i >= this.mMinVersionCode && i <= this.mMaxVersionCode;
        if (z3 && i2 != -1) {
            int iM53142a = C10892ju.m53141vf().m53142a(this.mPkgName, i);
            int iM53159t = C10892ju.m53141vf().m53159t(this.mPkgName, i);
            if (i2 < iM53142a || i2 > iM53159t) {
                ZeusLogger.m55334w(ZeusLogger.TAG_INIT, TAG.concat(String.format(" checkVersionValid plugin[%s, ver=%s] is not compatible with api[ver_code=%s], apiCompatibleVer=[%s,%s]", this.mPkgName, Integer.valueOf(this.mVersionCode), Integer.valueOf(i2), Integer.valueOf(iM53142a), Integer.valueOf(iM53159t))));
                z3 = false;
            }
        }
        if (z3 && z && C8182a.m37051a(new File(C8185t.m37075a(this.mPkgName, i)))) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, TAG.concat(String.format(" checkVersionValid plugin[%s, ver=%s] not match hostAbi", this.mPkgName, Integer.valueOf(i))));
        } else {
            z2 = z3;
        }
        ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "Plugin checkVersionValid, pkg=" + this.mPkgName + ", ver=" + this.mVersionCode + ", valid=" + z2);
        return z2;
    }

    public void deleteIfNeeded() {
        if (C8183dt.m37065a(Zeus.getAppApplication()) && C10892ju.m53141vf().m53151g(this.mPkgName)) {
            C10892ju.m53141vf().m53174y(this.mPkgName);
            deleteInstalledPlugin();
            ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "Plugin deleteIfNeeded " + this.mPkgName);
        }
    }

    private void deleteInstalledPlugin() {
        if (TextUtils.isEmpty(this.mPackageDir)) {
            this.mPackageDir = C8185t.m37087vf(this.mPkgName);
        }
        new File(this.mPackageDir).listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.Plugin.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file.getName().matches("^version-(\\d+)$")) {
                    C10892ju.m53141vf().m53169vf(Plugin.this.mPkgName, Integer.parseInt(file.getName().split("-")[1]), false);
                }
                return false;
            }
        });
        C10894mj.m53186vf(this.mPackageDir);
    }

    private void deleteOtherExpiredVer(int i) {
        if (C8183dt.m37065a(Zeus.getAppApplication())) {
            if (TextUtils.isEmpty(this.mPackageDir)) {
                this.mPackageDir = C8185t.m37087vf(this.mPkgName);
            }
            final String strConcat = "version-".concat(String.valueOf(i));
            new File(this.mPackageDir).listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.Plugin.3
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file != null && !strConcat.equals(file.getName()) && !"data".equals(file.getName())) {
                        C10894mj.m53186vf(file.getAbsolutePath());
                        ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "Plugin deleteOtherExpired " + file.getAbsolutePath());
                        if (file.getName().matches("^version-(\\d+)$")) {
                            C10892ju.m53141vf().m53169vf(Plugin.this.mPkgName, Integer.parseInt(file.getName().split("-")[1]), false);
                        }
                    }
                    return false;
                }
            });
        }
    }

    public void setApiCompatVersion(int i, int i2, int i3) {
        C10892ju.m53141vf().m53167vf(this.mPkgName, i, i2, i3);
    }

    public boolean isVersionInstalled(int i) {
        return C10892ju.m53141vf().m53149dt(this.mPkgName, i);
    }

    public boolean install(File file, C9375i c9375i) {
        boolean zM49162vf = false;
        try {
            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "Plugin install from local file " + file + ", " + Thread.currentThread().getName());
            String str = c9375i.f41557vf;
            int i = c9375i.f41555a;
            synchronized (this.installLock) {
                try {
                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "Plugin synchronized begin, plugin=".concat(String.valueOf(this)));
                    boolean zCheckValid = checkValid(file, str, i);
                    if (zCheckValid) {
                        String str2 = C10895t.m53189vf(file)[0];
                        zM49162vf = C10103t.m49162vf(file, str, i);
                        if (zM49162vf) {
                            C10892ju.m53141vf().m53145a(this.mPkgName, str2);
                            C10892ju.m53141vf().m53169vf(this.mPkgName, i, true);
                            ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "Plugin markPluginInstalled, " + this.mPkgName + SymbolExpUtil.SYMBOL_COLON + i + " identity=" + str2);
                            C10894mj.m53182vf(file);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (zCheckValid) {
                                if (this.mLifeCycle == 3) {
                                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin LIFE_LOADED, valid next restart " + str + SymbolExpUtil.SYMBOL_COLON + i);
                                } else if (zM49162vf) {
                                    updateToInstalled(i);
                                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "Plugin INSTALLED " + str + SymbolExpUtil.SYMBOL_COLON + i);
                                } else {
                                    ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "Plugin INSTALL_FAILED" + str + SymbolExpUtil.SYMBOL_COLON + i);
                                    C10894mj.m53182vf(file);
                                    ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin delete file by failedCount > 0 " + str + SymbolExpUtil.SYMBOL_COLON + i);
                                }
                            } else {
                                C10894mj.m53182vf(file);
                                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin deleting invalid " + str + SymbolExpUtil.SYMBOL_COLON + i);
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "Plugin IMPOSSIBLE!!!", th2);
        }
        return zM49162vf;
    }

    private boolean checkValid(File file, String str, int i) {
        if (!TextUtils.equals(this.mPkgName, str)) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin checkValid " + str + " package name not match !!!");
            return false;
        }
        if (i < this.mMinVersionCode || i > this.mMaxVersionCode) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin checkValid " + str + TextNode.PADDING_TEXT + String.format(" pluginApk ver[%s] not match plugin VerRange[%s, %s].", Integer.valueOf(i), Integer.valueOf(this.mMinVersionCode), Integer.valueOf(this.mMaxVersionCode)));
            return false;
        }
        if (i < this.mVersionCode && isInstalled()) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin checkValid " + str + String.format(" pluginApk ver[%s] lower than installed plugin[%s].", Integer.valueOf(i), Integer.valueOf(this.mVersionCode)));
            return false;
        }
        if (file == null || !file.exists()) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin checkValid " + str + " pluginApk not exist.");
            return false;
        }
        if (i == this.mVersionCode && C10892ju.m53141vf().m53150fo(str).equals(C10895t.m53189vf(file)[0])) {
            ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "Plugin checkValid " + str + " pluginApk with the same identity has already installed.");
            return false;
        }
        ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "Plugin checkValid " + str + SymbolExpUtil.SYMBOL_COLON + i + " true");
        return true;
    }

    public String getNativeLibraryDir() {
        int i = this.mVersionCode;
        if (i > 0) {
            return C8185t.m37077dt(this.mPkgName, i);
        }
        return C8185t.m37087vf(this.mPkgName);
    }

    public void injectResponse(String str) {
        this.response = str;
    }

    public String getInternalPath() {
        return this.mInternalPath;
    }

    public Function getApiBridge() {
        return this.mApiBridge;
    }

    public void setApiBridge(Function function) {
        this.mApiBridge = function;
    }

    public Function getPluginBridge() {
        return this.mPluginBridge;
    }

    public void setPluginBridge(Function function) {
        this.mPluginBridge = function;
    }

    public List<Integer> getInstalledVersionCodes() {
        File[] installFiles = getInstallFiles();
        ArrayList arrayList = new ArrayList();
        if (installFiles != null) {
            for (File file : installFiles) {
                int i = Integer.parseInt(file.getName().split("-")[1]);
                if (C10892ju.m53141vf().m53149dt(this.mPkgName, i)) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        return arrayList;
    }

    private File[] getInstallFiles() {
        if (TextUtils.isEmpty(this.mPackageDir)) {
            this.mPackageDir = C8185t.m37087vf(this.mPkgName);
        }
        return new File(this.mPackageDir).listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.Plugin.4
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file != null && file.getName().matches("^version-(\\d+)$");
            }
        });
    }

    public String toString() {
        return "Plugin{pkg=" + this.mPkgName + ", ver=" + this.mVersionCode + ", life=" + this.mLifeCycle + DinamicTokenizer.TokenRBR;
    }

    public void addBindServicePluginPendingTask(InterfaceC11409vf interfaceC11409vf) {
        this.mBindServiceTaskList.add(interfaceC11409vf);
    }

    public void addStartServicePluginPendingTask(InterfaceC11409vf interfaceC11409vf) {
        this.mStartServiceTaskList.add(interfaceC11409vf);
    }

    public Object getInitializeLock() {
        return this.initializeLock;
    }
}
