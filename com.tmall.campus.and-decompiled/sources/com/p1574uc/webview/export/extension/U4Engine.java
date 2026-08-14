package com.p1574uc.webview.export.extension;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.base.klog.KLogHandler;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.setup.C23768a;
import com.p1574uc.webview.internal.setup.C23769b;
import com.p1574uc.webview.internal.setup.C23796d;
import com.p1574uc.webview.internal.setup.C23801e;
import com.p1574uc.webview.internal.setup.C23804h;
import com.p1574uc.webview.internal.setup.C23807k;
import com.p1574uc.webview.internal.setup.C23808l;
import com.p1574uc.webview.internal.setup.C23810n;
import com.p1574uc.webview.internal.setup.C23811o;
import com.p1574uc.webview.internal.setup.C23812p;
import com.p1574uc.webview.internal.setup.component.C23790t;
import com.p1574uc.webview.internal.setup.verify.C23817d;
import java.io.File;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public final class U4Engine {

    @Deprecated
    public static final int CORE_READY_READY_REASON_DOWNLOAD_FALLCK = 3;

    @Deprecated
    public static final int CORE_READY_READY_REASON_INIT_FAILED = 2;

    @Deprecated
    public static final int CORE_READY_READY_REASON_INIT_SUCCESS = 1;
    public static final int CORE_TYPE_READY_REASON_DOWNLOAD_FALLCK = 3;

    @Deprecated
    public static final int CORE_TYPE_READY_REASON_INIT_FAILED = 2;
    public static final int CORE_TYPE_READY_REASON_INIT_SUCCESS = 1;
    private static final String TAG = "U4Engine";

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface Extractor {

        /* JADX INFO: compiled from: U4Source */
        @Api
        public static class Client {
            public void onExists(File file, File file2) {
            }

            public void onFailed(UCKnownException uCKnownException) {
            }

            public boolean onStart(File file, File file2) {
                return true;
            }

            public void onSuccess(File file) {
            }

            public boolean onVerification(File file, File file2) {
                return false;
            }
        }

        Extractor setASync(boolean z);

        Extractor setClient(Client client);

        Extractor setCompressedFile(File file);

        Extractor setContext(Context context);

        Extractor setForceVerification(boolean z);

        Extractor setSpecifiedDir(File file);

        void start() throws UCKnownException;
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface IDownloadHandle {
        void cancel();

        void restart();
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface Initializer {
        Initializer setAuthKey(String str);

        Initializer setAuthKey(String[] strArr);

        Initializer setClient(InitializerClient initializerClient);

        Initializer setCompressedFile(File file);

        Initializer setContext(Context context);

        Initializer setDecompressedDir(File file);

        Initializer setDownloader(IUrlDownloader iUrlDownloader);

        Initializer setSpecifiedDir(File file);

        Initializer setUrl(String str);

        void start() throws UCKnownException;
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static class InitializerClient {
        public void onCoreTypeReady(int i, int i2) {
        }

        public IRunningCoreInfo onDecideCore(IRunningCoreInfo iRunningCoreInfo, IRunningCoreInfo iRunningCoreInfo2) {
            return null;
        }

        public void onDexReady(ClassLoader classLoader) {
        }

        public void onDownloadFinish(String str, File file) {
        }

        public void onDownloadProgress(int i) {
        }

        public boolean onDownloadStart(String str, IDownloadHandle iDownloadHandle) {
            return true;
        }

        public void onExtractFinish(File file) {
        }

        public boolean onExtractStart(File file, File file2) {
            return true;
        }

        public void onFailed(IRunningCoreInfo iRunningCoreInfo) {
        }

        public void onInitStart(IRunningCoreInfo iRunningCoreInfo) {
        }

        public void onNativeReady(File file) {
        }

        public void onSuccess(IRunningCoreInfo iRunningCoreInfo) {
        }
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface UpgradingObserver {
        void onFailed(int i, Object obj);

        void onProgress(int i);

        void onStart();

        void onSuccess(ICoreVersion iCoreVersion);
    }

    public static Initializer createInitializer() {
        return C23801e.m82097a();
    }

    public static Extractor createExtractor() {
        return new C23796d();
    }

    public static File getInnerCompressedFilePath(Context context) {
        return PathUtils.m81609c(context);
    }

    public static File getInnerCompressedFilePath(String str) {
        return PathUtils.m81602a(str);
    }

    public static File getExtractDir(Context context, File file) {
        return PathUtils.m81600a(context, file);
    }

    public static File getExtractDirByUrl(Context context, String str) {
        C23811o c23811oM82213b = C23811o.m82213b();
        File fileM81612e = PathUtils.m81612e(context);
        if (TextUtils.isEmpty(str)) {
            return fileM81612e;
        }
        C23808l c23808lM82224g = c23811oM82213b.m82224g();
        if (c23808lM82224g != null && c23808lM82224g.m82179i() && str.equals(c23808lM82224g.m82194x()) && c23808lM82224g.m82191u() != null) {
            fileM81612e = c23808lM82224g.m82191u();
        } else {
            File[] fileArrListFiles = fileM81612e.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                String strM81607b = PathUtils.m81607b(str);
                File file = null;
                long jLastModified = 0;
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        File file3 = new File(file2, strM81607b);
                        if (file3.exists() && file3.lastModified() > jLastModified) {
                            jLastModified = file3.lastModified();
                            file = file2;
                        }
                    }
                }
                if (file != null) {
                    fileM81612e = file;
                }
            }
        }
        Log.m81515d("Setup.ctrl", "searchCoreDirByUpdateUrl url:" + str + ", coreDir:" + fileM81612e.getAbsoluteFile());
        return fileM81612e;
    }

    public static File getExtractDirByUrl(Context context, String str, long j, long j2) {
        return PathUtils.m81601a(context, str, j, j2);
    }

    public static File getRunningDir(Context context, boolean z) {
        return C23811o.m82213b().m82218a(context, z);
    }

    public static boolean isExtractDirReady(File file) {
        return C23808l.m82160a(file);
    }

    public static boolean isInited() {
        return C23766e.m81803f();
    }

    public static void enableLog(boolean z) {
        KLogHandler.m81653a(z);
    }

    public static void enableLog(boolean z, boolean z2) {
        GlobalSettings.set(84, z2);
        KLogHandler.m81653a(z);
    }

    @Deprecated
    public static void registerFirstCreateU4WebViewCallback(final ValueCallback<Object> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        addInitProcessCallback(new ValueCallback<Integer>() { // from class: com.uc.webview.export.extension.U4Engine.1
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(Integer num) {
                if (num.intValue() == 16384) {
                    valueCallback.onReceiveValue(null);
                }
            }
        });
    }

    public static void addInitProcessCallback(ValueCallback<Integer> valueCallback) {
        C23804h c23804h = C23811o.m82213b().f74770a;
        if (valueCallback != null) {
            c23804h.f74665a.set(true);
            C23804h.a aVar = C23804h.b.f74675a;
            synchronized (aVar.f74669a) {
                aVar.f74669a.add(valueCallback);
            }
            if (c23804h.f74666b.get() > 0) {
                for (int i = 0; i <= 14; i++) {
                    int i2 = 1 << i;
                    if (c23804h.m82123a(i2)) {
                        C23709d.m81684b("Setup.st", new Runnable() { // from class: com.uc.webview.internal.setup.h.a.1

                            /* JADX INFO: renamed from: a */
                            final /* synthetic */ ValueCallback f74670a;

                            /* JADX INFO: renamed from: b */
                            final /* synthetic */ Integer f74671b;

                            public AnonymousClass1(ValueCallback valueCallback2, Integer num) {
                                valueCallback = valueCallback2;
                                num = num;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                valueCallback.onReceiveValue(num);
                            }
                        });
                    }
                }
            }
        }
    }

    public static void setCoreLibsDeleter(final ValueCallback<File[]> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        C23768a.m81822a(new C23768a.a() { // from class: com.uc.webview.export.extension.U4Engine.2
            @Override // com.p1574uc.webview.internal.setup.C23768a.a
            /* JADX INFO: renamed from: a */
            public final void mo81709a(File[] fileArr) {
                valueCallback.onReceiveValue(fileArr);
            }
        });
    }

    public static void extractFile(Context context, File file, File file2, boolean z) {
        createExtractor().setContext(context).setASync(false).setCompressedFile(file).setSpecifiedDir(file2).start();
        if (z) {
            C23700d.m81649c("ext", file);
        }
    }

    public static boolean verifyCoreFile(File file) throws UCKnownException {
        return verifyCoreFile(file, null);
    }

    public static boolean verifyCoreFile(File file, Object[] objArr) throws UCKnownException {
        C23811o.m82213b();
        return C23811o.m82212a(file, true, objArr);
    }

    public static boolean verifyCoreFiles(File file, boolean z, Object[] objArr) throws UCKnownException {
        C23811o.m82213b();
        return C23811o.m82212a(file, z, objArr);
    }

    public static void cleanUnUsedFiles(Context context) {
        try {
            new C23768a(context, null).m81669a(C3774b.f5560a);
        } catch (Throwable th) {
            Log.m81522w(TAG, "cleanUnUsedFiles failed", th);
        }
    }

    @Deprecated
    public static boolean loadJsiSo(Context context, ClassLoader classLoader, File file) throws UCKnownException {
        return loadJsiSo(context, classLoader, null, file, false, null);
    }

    @Deprecated
    public static boolean loadJsiSo(Context context, ClassLoader classLoader, File file, File file2, boolean z, Map<String, Object> map) throws UCKnownException {
        return JSILoader.load(context, classLoader, file, file2, z, map);
    }

    public static boolean loadCoreDex(Context context, File file) throws UCKnownException {
        ClassLoader classLoaderM82230a;
        C23812p c23812pM82214c = C23811o.m82214c();
        C23808l c23808lM82234b = c23812pM82214c.m82234b(context, file);
        if (c23808lM82234b == null) {
            classLoaderM82230a = null;
        } else {
            Object[] objArr = new Object[2];
            classLoaderM82230a = c23812pM82214c.m82230a(context, c23808lM82234b, C23817d.m82272a(), objArr);
            Log.m81519i("Setup.prl", "loadCoreDex:" + classLoaderM82230a + ", " + objArr[0] + ", " + objArr[1]);
        }
        return classLoaderM82230a != null;
    }

    public static boolean loadCoreSo(Context context, File file) throws UCKnownException {
        return C23811o.m82214c().m82233a(context, file);
    }

    public static void upgradeToFullCapacityCore(UpgradingObserver upgradingObserver) {
        upgradeToSpecificCore(upgradingObserver, 1);
    }

    public static void upgradeToChromeExtensionCore(UpgradingObserver upgradingObserver) {
        upgradeToSpecificCore(upgradingObserver, 2);
    }

    public static void upgradeToSpecificCore(UpgradingObserver upgradingObserver, int i) {
        C23790t.m82019a(upgradingObserver);
        C23790t.m82017a(i);
    }

    public static void clearSwitchedCore(int i) {
        C23769b.m81833a(i);
    }

    public static void swtichCoreTo(File file) {
        C23769b.m81833a(4);
        if (file == null) {
            Log.m81521w("CoreSwitcher", "switchSpecificCore ERROR compressedLib null.");
            return;
        }
        C23810n c23810nM82201a = C23810n.m82201a(EnvInfo.getContext(), file);
        c23810nM82201a.f74758b = 3;
        c23810nM82201a.f74757a = false;
        Log.m81521w("CoreSwitcher", "switchSpecificCore compressedLib:" + file.getAbsolutePath());
        try {
            C23807k c23807k = new C23807k(c23810nM82201a);
            c23807k.f74716c = 0;
            c23807k.start();
        } catch (Throwable th) {
            Log.m81522w("CoreSwitcher", "postInit: failed", th);
        }
    }
}
