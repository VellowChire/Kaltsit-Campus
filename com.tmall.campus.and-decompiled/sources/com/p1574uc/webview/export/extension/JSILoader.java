package com.p1574uc.webview.export.extension;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.p1574uc.webview.base.C23689c;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.ErrorCode;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.internal.setup.C23769b;
import java.io.File;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public final class JSILoader {
    public static final String EXTRA_PARAM_SPECIFIED_DIR = "specifiedDir";
    private static final String TAG = "jsi";
    private static boolean sLoaded = false;
    private static File sUsingDir;

    public static synchronized File getUsingDir() {
        return sUsingDir;
    }

    public static boolean load(Context context, File file, boolean z) throws UCKnownException {
        return load(context, file, null, z);
    }

    public static boolean load(Context context, File file, File file2, boolean z) throws UCKnownException {
        return loadImpl(context, getClassLoader(), file2, file, null, z, null);
    }

    public static boolean load(Context context, File file) throws UCKnownException {
        return load(context, file, (File) null);
    }

    public static boolean load(Context context, File file, File file2) throws UCKnownException {
        return loadImpl(context, getClassLoader(), file2, null, file, true, null);
    }

    public static boolean load(Context context, ClassLoader classLoader, File file, File file2, boolean z, Map<String, Object> map) throws UCKnownException {
        String str = map != null ? (String) map.get(EXTRA_PARAM_SPECIFIED_DIR) : null;
        return loadImpl(context, classLoader, file, file2, TextUtils.isEmpty(str) ? null : new File(str), z, map);
    }

    private static synchronized boolean loadImpl(Context context, ClassLoader classLoader, File file, File file2, File file3, boolean z, Map<String, Object> map) throws UCKnownException {
        File runningDir;
        try {
            boolean z2 = sLoaded;
            if (z2) {
                return z2;
            }
            Class<?> jSEngineClass = getJSEngineClass(classLoader);
            if (jSEngineClass == null) {
                ErrorCode.JSI_JSENGINE_NOT_FOUND.report();
            }
            if (file3 != null) {
                Log.m81519i(TAG, "loadJsiBySpecifiedDir:" + file3.getPath());
                boolean zLoadJsi = loadJsi(context, jSEngineClass, file, file3);
                sLoaded = zLoadJsi;
                sUsingDir = file3;
                return zLoadJsi;
            }
            if (!z && (runningDir = U4Engine.getRunningDir(context, false)) != null) {
                try {
                    Log.m81519i(TAG, "loadJsiByRunningDir:" + runningDir.getPath());
                    boolean zLoadJsi2 = loadJsi(context, jSEngineClass, file, runningDir);
                    sLoaded = zLoadJsi2;
                    sUsingDir = runningDir;
                    return zLoadJsi2;
                } catch (UCKnownException e) {
                    if (!ErrorCode.JSI_JSENGINE_INCOMPATIBLE_CORE.equals(e)) {
                        sLoaded = false;
                        throw e;
                    }
                }
            }
            File fileExtractCore = extractCore(context, file2);
            if (fileExtractCore == null) {
                ErrorCode.JSI_U4ENGINE_EXTRACT_FAILED.report();
            }
            Log.m81519i(TAG, "loadJsiByCompressedFile:" + fileExtractCore.getPath());
            boolean zLoadJsi3 = loadJsi(context, jSEngineClass, file, fileExtractCore);
            sLoaded = zLoadJsi3;
            sUsingDir = fileExtractCore;
            return zLoadJsi3;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static Class<?> getJSEngineClass(ClassLoader classLoader) {
        if (classLoader == null) {
            try {
                classLoader = JSILoader.class.getClassLoader();
            } catch (Throwable th) {
                Log.m81518e(TAG, "reflect JSEngine failed", th);
                return null;
            }
        }
        return Class.forName("com.alibaba.jsi.standard.JSEngine", false, classLoader);
    }

    private static boolean loadJsi(Context context, Class cls, File file, File file2) {
        try {
            C23689c c23689c = new C23689c();
            File dirCoreLib = PathUtils.getDirCoreLib(file2);
            if (file == null) {
                file = PathUtils.getFileJsiLib(dirCoreLib);
            }
            if (file == null || !file.exists()) {
                file = PathUtils.getFileJsiLib(new File(context.getApplicationInfo().nativeLibraryDir));
            }
            if (file == null || !file.exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append("JSEngine.loadSo ");
                sb.append("invalid jsi so:");
                sb.append(file != null ? file.getPath() : "null");
                Log.m81519i(TAG, sb.toString());
                ErrorCode.JSI_JSENGINE_INVALID_JSI_SO_FILE.report();
            }
            File fileCoreLib = PathUtils.getFileCoreLib(dirCoreLib);
            if (fileCoreLib == null || !fileCoreLib.exists()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("JSEngine.loadSo ");
                sb2.append("invalid jsi so:");
                sb2.append(fileCoreLib != null ? fileCoreLib.getPath() : "null");
                Log.m81519i(TAG, sb2.toString());
                ErrorCode.JSI_JSENGINE_INVALID_CORE_SO_FILE.report();
            }
            Bundle bundle = new Bundle();
            bundle.putString("jsiSoPath", file.getPath());
            bundle.putString("jsEngineSoPath", fileCoreLib.getPath());
            Log.m81519i(TAG, "JSEngine.loadSo args: " + bundle);
            boolean zBooleanValue = ((Boolean) C23693f.m81556a((Class<?>) cls, "loadSo", new Class[]{Context.class, Bundle.class}, new Object[]{context, bundle})).booleanValue();
            Log.m81519i(TAG, "JSEngine.loadSo " + zBooleanValue + ", " + c23689c.toString());
            return zBooleanValue;
        } catch (UCKnownException e) {
            Log.m81518e(TAG, "JSEngine.loadSo failed:", e);
            throw e;
        } catch (Throwable th) {
            Log.m81518e(TAG, "JSEngine.loadSo failed:", th);
            ErrorCode.JSI_JSENGINE_INCOMPATIBLE_CORE.report(th);
            ErrorCode.JSI_JSENGINE_LOADSO_FAILED.report(th);
            return false;
        }
    }

    private static ClassLoader getClassLoader() {
        return JSILoader.class.getClassLoader();
    }

    private static File extractCore(Context context, File file) {
        boolean z;
        C23689c c23689c = new C23689c();
        if (file == null) {
            file = PathUtils.m81609c(context);
        }
        if (file == null || !file.exists()) {
            ErrorCode.JSI_JSENGINE_INVALID_COMPRESSED_FILE.report();
        }
        C23769b.a aVarM81832a = C23769b.m81832a(context);
        if (aVarM81832a != null) {
            Log.m81515d(TAG, "use local-core for jsi init");
            file = new File(aVarM81832a.mo81837c());
            z = false;
        } else {
            z = true;
        }
        final File[] fileArr = {null};
        U4Engine.createExtractor().setContext(context).setCompressedFile(file).setForceVerification(z).setASync(false).setClient(new U4Engine.Extractor.Client() { // from class: com.uc.webview.export.extension.JSILoader.1
            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onExists(File file2, File file3) {
                Log.m81519i(JSILoader.TAG, "extract.exists: " + file2.getPath() + ", " + file3.getPath());
                fileArr[0] = file3;
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final boolean onStart(File file2, File file3) {
                Log.m81519i(JSILoader.TAG, "extract.start: " + file2.getPath() + ", " + file3.getPath());
                return true;
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onSuccess(File file2) {
                Log.m81519i(JSILoader.TAG, "extract.success: " + file2.getPath());
                fileArr[0] = file2;
            }

            @Override // com.uc.webview.export.extension.U4Engine.Extractor.Client
            public final void onFailed(UCKnownException uCKnownException) {
                Log.m81518e(JSILoader.TAG, "extract.failed:", uCKnownException);
            }
        }).start();
        Log.m81519i(TAG, "extract.finish, " + c23689c.toString());
        return fileArr[0];
    }
}
