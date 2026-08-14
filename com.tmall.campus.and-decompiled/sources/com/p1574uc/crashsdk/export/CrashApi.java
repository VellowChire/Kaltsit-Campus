package com.p1574uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.p1574uc.crashsdk.C23664a;
import com.p1574uc.crashsdk.C23673b;
import com.p1574uc.crashsdk.C23675d;
import com.p1574uc.crashsdk.C23676e;
import com.p1574uc.crashsdk.C23678g;
import com.p1574uc.crashsdk.JNIBridge;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23668d;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.C23672h;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class CrashApi {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* JADX INFO: renamed from: a */
    private static CrashApi f74016a = null;

    /* JADX INFO: renamed from: c */
    private static boolean f74017c = true;

    /* JADX INFO: renamed from: d */
    private static boolean f74018d = false;

    /* JADX INFO: renamed from: b */
    private boolean f74019b;

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        try {
            if (f74016a == null) {
                f74016a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z, z2, z3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f74016a;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z) {
        return createInstanceEx(context, str, z, null);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z, Bundle bundle) {
        return createInstanceEx(context, str, z, bundle, null);
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z, Bundle bundle, ICrashClient iCrashClient) {
        CrashApi crashApi = f74016a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        f74017c = bundle.getBoolean("useApplicationContext", true);
        Context contextM81380a = m81380a(context);
        m81386b(contextM81380a);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = true;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z;
        CustomInfo customInfoM81442a = C23678g.m81442a(customInfo, bundle);
        VersionInfo versionInfoM81443a = C23678g.m81443a(bundle);
        boolean z2 = bundle.getBoolean("enableJavaLog", true);
        boolean z3 = bundle.getBoolean("enableNativeLog", true);
        boolean z4 = bundle.getBoolean("enableUnexpLog", C23673b.m81163F());
        boolean z5 = bundle.getBoolean("enableANRLog", true);
        CrashApi crashApiCreateInstance = createInstance(contextM81380a, customInfoM81442a, versionInfoM81443a, iCrashClient, z2, z3, z4);
        C23673b.m81188a(z5);
        if (z3 || z4) {
            if (C23676e.m81331e("libcrashsdk.so")) {
                crashApiCreateInstance.crashSoLoaded();
            } else {
                C23665a.m81035d("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i >= 0 && C23673b.m81163F()) {
            C23676e.m81304b(i);
        }
        return crashApiCreateInstance;
    }

    public boolean registerCallback(int i, ValueCallback<Bundle> valueCallback) {
        valueCallback.getClass();
        if (i == 1) {
            return C23675d.m81239a(valueCallback);
        }
        if (i == 2) {
            return C23675d.m81241c(valueCallback);
        }
        if (i == 3) {
            return C23675d.m81242d(valueCallback);
        }
        if (i == 4) {
            return C23675d.m81240b(valueCallback);
        }
        throw new IllegalArgumentException("Unknown event type: " + i);
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        customInfo.getClass();
        return C23678g.m81450b(customInfo);
    }

    public int updateCustomInfo(Bundle bundle) {
        bundle.getClass();
        return updateCustomInfo(C23678g.m81442a((CustomInfo) null, bundle));
    }

    public static CrashApi getInstance() {
        return f74016a;
    }

    public void crashSoLoaded() {
        if (m81384a("crashSoLoaded")) {
            return;
        }
        C23673b.f73917f = true;
        m81385b();
        synchronized (C23673b.f73916e) {
            try {
                if (C23673b.f73919h && C23673b.f73917f && !C23673b.f73914c) {
                    if (!C23673b.f73915d) {
                        m81387c();
                        C23678g.m81454d();
                    }
                    C23676e.m81372x();
                    C23673b.f73914c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C23664a.m81026n();
        C23676e.m81355m();
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        versionInfo.getClass();
        C23678g.m81448a(versionInfo);
    }

    public void updateVersionInfo(Bundle bundle) {
        bundle.getClass();
        updateVersionInfo(C23678g.m81443a(bundle));
    }

    public void disableLog(int i) {
        synchronized (C23673b.f73916e) {
            try {
                C23673b.m81199b(i);
                if (LogType.isForJava(i) && C23673b.f73901a) {
                    C23676e.m81368t();
                    C23673b.f73901a = false;
                }
                if (LogType.isForNative(i)) {
                    if (C23673b.f73913b) {
                        JNIBridge.cmd(9);
                        C23673b.f73913b = false;
                    } else {
                        C23673b.f73918g = false;
                    }
                }
                if (LogType.isForANR(i)) {
                    C23673b.m81188a(false);
                }
                if (LogType.isForUnexp(i)) {
                    if (C23673b.f73914c) {
                        if (C23676e.m81374z()) {
                            C23673b.f73914c = false;
                        }
                    } else {
                        C23673b.f73919h = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean addStatInfo(String str, String str2) {
        if (m81384a("addStatInfo")) {
            return false;
        }
        if (C23671g.m81087a(str)) {
            throw null;
        }
        if (str.length() > 24) {
            throw new IllegalArgumentException("key is too long!");
        }
        if (str2 != null && str2.length() > 512) {
            str2 = str2.substring(0, 512);
        }
        return C23672h.m81123a(str, str2);
    }

    public String getCrashLogUploadUrl() {
        if (m81384a("getCrashLogUploadUrl")) {
            return null;
        }
        return C23676e.m81350k();
    }

    public int getLastExitType() {
        if (m81384a("getLastExitType")) {
            return 1;
        }
        return C23673b.m81166I();
    }

    public int getLastExitTypeEx() {
        if (m81384a("getLastExitTypeEx")) {
            return 1;
        }
        return C23673b.m81167J();
    }

    public int getUnexpReason() {
        if (m81384a("getUnexpReason")) {
            return 100;
        }
        return C23676e.m81371w();
    }

    public int reportCrashStats(boolean z) {
        if (m81384a("reportCrashStats")) {
            return 0;
        }
        if (C23678g.m81429M()) {
            C23665a.m81029a("CrashApi::reportCrashStats. currentProcessOnly: " + z);
        }
        C23676e.m81324d(z);
        return C23676e.m81328e(z);
    }

    public int resetCrashStats(boolean z) {
        if (m81384a("resetCrashStats")) {
            return 0;
        }
        if (C23678g.m81429M()) {
            C23665a.m81029a("CrashApi::resetCrashStats. currentProcessOnly: " + z);
        }
        return C23676e.m81333f(z);
    }

    public void onExit() {
        C23673b.m81227w();
    }

    public void setNewInstall() {
        if (m81384a("setNewInstall")) {
            return;
        }
        C23673b.m81226v();
    }

    public void setForeground(boolean z) {
        C23673b.m81201b(z);
    }

    public void uploadCrashLogs() {
        if (m81384a("uploadCrashLogs")) {
            return;
        }
        C23676e.m81299a(false, true);
    }

    public int registerThread(int i, String str) {
        return C23664a.m80993a(i, str);
    }

    public boolean generateCustomLog(CustomLogInfo customLogInfo) {
        String str;
        StringBuilder sb;
        customLogInfo.getClass();
        if (customLogInfo.mData == null || (str = customLogInfo.mLogType) == null) {
            throw new NullPointerException("mData or mLogType is null!");
        }
        if (str.contains("_") || customLogInfo.mLogType.contains(TextNode.PADDING_TEXT)) {
            throw new IllegalArgumentException("mLogType can not contain char '_' and ' '");
        }
        ArrayList<Integer> arrayList = customLogInfo.mDumpTids;
        if (arrayList == null || arrayList.size() <= 0) {
            sb = null;
        } else {
            sb = new StringBuilder();
            Iterator<Integer> it = customLogInfo.mDumpTids.iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append(TextNode.PADDING_TEXT);
            }
        }
        long j = customLogInfo.mAddHeader ? 1L : 0L;
        if (customLogInfo.mAddFooter) {
            j |= 2;
        }
        if (customLogInfo.mAddLogcat) {
            j |= 4;
        }
        if (customLogInfo.mAddThreadsDump) {
            j |= 8;
        }
        if (customLogInfo.mAddBuildId) {
            j |= 16;
        }
        if (customLogInfo.mUploadNow) {
            j |= 32;
        }
        return C23676e.m81298a(customLogInfo.mData, customLogInfo.mLogType, j, customLogInfo.mDumpFiles, customLogInfo.mCallbacks, customLogInfo.mCachedInfos, sb != null ? sb.toString() : null);
    }

    public boolean generateCustomLog(StringBuffer stringBuffer, String str, Bundle bundle) {
        CustomLogInfo customLogInfo = new CustomLogInfo(stringBuffer, str);
        if (bundle != null) {
            customLogInfo.mAddHeader = bundle.getBoolean("mAddHeader", customLogInfo.mAddHeader);
            customLogInfo.mAddFooter = bundle.getBoolean("mAddFooter", customLogInfo.mAddFooter);
            customLogInfo.mAddLogcat = bundle.getBoolean("mAddLogcat", customLogInfo.mAddLogcat);
            customLogInfo.mUploadNow = bundle.getBoolean("mUploadNow", customLogInfo.mUploadNow);
            customLogInfo.mAddThreadsDump = bundle.getBoolean("mAddThreadsDump", customLogInfo.mAddThreadsDump);
            customLogInfo.mAddBuildId = bundle.getBoolean("mAddBuildId", customLogInfo.mAddBuildId);
            customLogInfo.mDumpFiles = bundle.getStringArrayList("mDumpFiles");
            customLogInfo.mCallbacks = bundle.getStringArrayList("mCallbacks");
            customLogInfo.mCachedInfos = bundle.getStringArrayList("mCachedInfos");
            customLogInfo.mDumpTids = bundle.getIntegerArrayList("mDumpTids");
        }
        return generateCustomLog(customLogInfo);
    }

    public void addHeaderInfo(String str, String str2) {
        str.getClass();
        C23664a.m81005a(str, str2);
    }

    public int createCachedInfo(String str, int i, int i2) {
        str.getClass();
        if (i <= 0) {
            throw new IllegalArgumentException("capacity must > 0!");
        }
        if ((1048849 & i2) == 0) {
            return 0;
        }
        return C23664a.m80994a(str, i, i2);
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return C23664a.m81009b(str, str2);
    }

    public int registerInfoCallback(String str, int i) {
        str.getClass();
        if ((1048849 & i) == 0) {
            return 0;
        }
        return C23664a.m80995a(str, i, null, 0L, 0);
    }

    public int registerInfoCallback(String str, int i, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i) == 0) {
            return 0;
        }
        return C23664a.m80995a(str, i, callable, 0L, 0);
    }

    public int addDumpFile(DumpFileInfo dumpFileInfo) {
        String str;
        dumpFileInfo.getClass();
        String str2 = dumpFileInfo.mCategory;
        if (str2 == null || (str = dumpFileInfo.mFileTobeDump) == null) {
            throw null;
        }
        int i = dumpFileInfo.mLogType;
        if ((1048849 & i) == 0) {
            return 0;
        }
        return C23664a.m80996a(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i, dumpFileInfo.mDeleteAfterDump);
    }

    public int addDumpFile(String str, String str2, int i, Bundle bundle) {
        DumpFileInfo dumpFileInfo = new DumpFileInfo(str, str2, i);
        if (bundle != null) {
            dumpFileInfo.mIsEncrypted = bundle.getBoolean("mIsEncrypted", dumpFileInfo.mIsEncrypted);
            dumpFileInfo.mWriteCategory = bundle.getBoolean("mWriteCategory", dumpFileInfo.mWriteCategory);
            dumpFileInfo.mDeleteAfterDump = bundle.getBoolean("mDeleteAfterDump", dumpFileInfo.mDeleteAfterDump);
        }
        return addDumpFile(dumpFileInfo);
    }

    public Throwable getUncaughtException() {
        return C23676e.m81370v();
    }

    public boolean updateUnexpInfo() {
        if (m81384a("updateUnexpInfo")) {
            return false;
        }
        return C23664a.m81008a(true);
    }

    public ParcelFileDescriptor getHostFd() {
        return C23676e.m81247E();
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C23676e.m81293a(parcelFileDescriptor);
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return C23676e.m81247E();
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C23676e.m81293a(parcelFileDescriptor);
    }

    public boolean generateTraces(String str, long j) {
        if (m81384a("generateTraces")) {
            return false;
        }
        if (C23673b.f73915d) {
            return JNIBridge.nativeCmd(12, j, str, null) == 1;
        }
        C23665a.m81035d("crashsdk", "Crash so is not loaded!");
        return false;
    }

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z, boolean z2, boolean z3) {
        this.f74019b = false;
        Context contextM81380a = m81380a(context);
        m81386b(contextM81380a);
        C23673b.f73918g = z2;
        C23673b.f73919h = z3;
        if (C23673b.m81169L()) {
            m81386b(contextM81380a);
            m81382a(contextM81380a, customInfo, versionInfo, iCrashClient);
            if (z) {
                m81381a();
            }
            if (C23673b.f73918g && C23676e.m81331e("libcrashsdk.so")) {
                C23673b.f73917f = true;
                m81385b();
                return;
            }
            return;
        }
        if (customInfo == null || versionInfo == null) {
            C23665a.m81035d("crashsdk", "VersionInfo and CustomInfo can not be null!");
            throw null;
        }
        C23678g.m81446a(customInfo);
        try {
            m81382a(contextM81380a, customInfo, versionInfo, iCrashClient);
        } catch (Throwable th) {
            m81383a(th);
        }
        if (z) {
            try {
                m81381a();
            } catch (Throwable th2) {
                m81383a(th2);
            }
        }
        try {
            C23673b.m81170M();
            C23672h.m81111a();
            C23668d.m81054a();
            C23671g.m81105j();
        } catch (Throwable th3) {
            C23671g.m81082a(th3);
        }
        try {
            if (!C23673b.m81190a(contextM81380a)) {
                C23665a.m81035d("crashsdk", "registerLifecycleCallbacks failed!");
            }
        } catch (Throwable th4) {
            C23671g.m81082a(th4);
        }
        try {
            C23664a.m81026n();
            try {
                C23676e.m81243A();
            } catch (Throwable th5) {
                C23671g.m81091b(th5);
            }
            C23676e.m81244B();
        } catch (Throwable th6) {
            C23671g.m81082a(th6);
        }
        try {
            if (C23678g.m81468r() && C23673b.m81163F() && !this.f74019b) {
                C23676e.m81249G();
                this.f74019b = true;
            }
        } catch (Throwable th7) {
            C23671g.m81091b(th7);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81381a() {
        if (C23673b.f73901a) {
            C23665a.m81032b("Has enabled java log!");
            return;
        }
        C23676e.m81367s();
        C23676e.m81358o();
        C23673b.f73901a = true;
    }

    /* JADX INFO: renamed from: b */
    private static void m81385b() {
        synchronized (C23673b.f73916e) {
            try {
                if (C23673b.f73918g && C23673b.f73917f) {
                    if (C23673b.f73913b) {
                        C23665a.m81032b("Has enabled native log!");
                        return;
                    }
                    m81387c();
                    C23676e.m81246D();
                    C23673b.f73913b = true;
                    JNIBridge.cmd(6);
                    C23678g.m81454d();
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m81382a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        C23675d.m81235a(iCrashClient);
        C23678g.m81447a(customInfo, versionInfo);
        if (C23673b.m81169L()) {
            return;
        }
        C23676e.m81360p();
        C23676e.m81280a(context);
        C23676e.m81305b(context);
    }

    /* JADX INFO: renamed from: a */
    private static Context m81380a(Context context) {
        if (context == null) {
            C23665a.m81035d("crashsdk", "context can not be null!");
            throw null;
        }
        if (!f74017c || (context instanceof Application) || ((context = context.getApplicationContext()) != null && (context instanceof Application))) {
            return context;
        }
        C23665a.m81035d("crashsdk", "Can not get Application context from given context!");
        throw new IllegalArgumentException("Can not get Application context from given context!");
    }

    /* JADX INFO: renamed from: b */
    private static void m81386b(Context context) {
        try {
            if (f74018d) {
                return;
            }
            C23671g.m81079a(context);
            C23664a.f73795a = context.getPackageName();
            f74018d = true;
        } catch (Throwable th) {
            m81383a(th);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m81387c() {
        if (C23673b.f73915d) {
            return;
        }
        C23678g.m81451b();
        JNIBridge.cmd(5);
        C23678g.m81452c();
        C23673b.f73915d = true;
    }

    /* JADX INFO: renamed from: a */
    private static void m81383a(Throwable th) {
        new C23676e().m81375a(Thread.currentThread(), th, true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81384a(String str) {
        if (!C23673b.m81169L()) {
            return false;
        }
        C23665a.m81035d("crashsdk", "Can not call '" + str + "' in isolated process!");
        return true;
    }
}
