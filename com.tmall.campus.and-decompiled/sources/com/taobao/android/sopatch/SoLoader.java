package com.taobao.android.sopatch;

import androidx.annotation.Keep;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.sopatch.common.Switcher;
import com.taobao.android.sopatch.core.SoPatchGroupPool;
import com.taobao.android.sopatch.exception.VerifyErrorException;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.model.SoPatch;
import com.taobao.android.sopatch.model.SoPatchGroup;
import com.taobao.android.sopatch.p1461tb.env.SoPatchMonitor;
import com.taobao.android.sopatch.utils.SoPatchUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class SoLoader {
    private static final String TAG = "SoLoader";
    private static final Map<String, LoadedObject> loadedObjectMap = new HashMap();
    private static final Object DEFAULT_LOADED_OBJECT = new Object();

    @Keep
    public static void load(final String str) {
        if (!Switcher.value(Constants.NEED_SO_PATCH, false)) {
            System.load(str);
            Logger.m78500e(TAG, "before so patch start", str);
        } else {
            innerLoad(str, new Runnable() { // from class: com.taobao.android.sopatch.SoLoader.1
                @Override // java.lang.Runnable
                public void run() {
                    System.load(str);
                    Logger.m78499d(SoLoader.TAG, "system load success", str);
                }
            });
        }
    }

    @Keep
    public static void loadLibrary(final String str) {
        if (!Switcher.value(Constants.NEED_SO_PATCH, false)) {
            System.loadLibrary(str);
            Logger.m78500e(TAG, "before so patch start", str);
        } else {
            innerLoad(str, new Runnable() { // from class: com.taobao.android.sopatch.SoLoader.2
                @Override // java.lang.Runnable
                public void run() {
                    System.loadLibrary(str);
                    Logger.m78499d(SoLoader.TAG, "system load success", str);
                }
            });
        }
    }

    private static void innerLoad(String str, Runnable runnable) {
        String fullLibName = getFullLibName(str);
        LoadedObject loadedObject = getLoadedObject(str);
        SoPatchGroup patchGroup = null;
        if (loadedObject.loadedObject == null) {
            synchronized (loadedObjectMap) {
                try {
                    if (loadedObject.loadedObject == null) {
                        patchGroup = SoPatchGroupPool.instance().getPatchGroup(fullLibName);
                        loadedObject.loadedObject = matchBrothersPatchMode(patchGroup, fullLibName);
                    }
                } finally {
                }
            }
        }
        if (patchGroup != null) {
            Object obj = loadedObject.loadedObject;
            Object obj2 = DEFAULT_LOADED_OBJECT;
            if (obj != obj2) {
                SoPatch patch = patchGroup.getPatch(fullLibName);
                if (patch != null) {
                    try {
                        loadSoPatch(patch);
                        SoPatchMonitor.commit(true, patchGroup.mode(), Constants.Stage.EFFECTIVE, 0L, 0, patchGroup.toString(), patchGroup.patchVersion());
                        Logger.m78500e(TAG, "patch load success", patch.toString());
                        return;
                    } catch (Throwable th) {
                        SoPatchMonitor.commit(false, patchGroup.mode(), Constants.Stage.EFFECTIVE, 0L, -1, patchGroup.toString(), patchGroup.patchVersion());
                        Logger.m78500e(TAG, "patch load fail", th.getMessage());
                        runnable.run();
                        loadedObject.loadedObject = DEFAULT_LOADED_OBJECT;
                        return;
                    }
                }
                runnable.run();
                loadedObject.loadedObject = obj2;
                return;
            }
        }
        runnable.run();
    }

    private static Object matchBrothersPatchMode(SoPatchGroup soPatchGroup, String str) {
        LoadedObject loadedObject;
        if (soPatchGroup == null) {
            return DEFAULT_LOADED_OBJECT;
        }
        for (String str2 : soPatchGroup.getSoPatches().keySet()) {
            if (!str.equals(str2) && (loadedObject = loadedObjectMap.get(str2)) != null && loadedObject.loadedObject != soPatchGroup) {
                return ((loadedObject.loadedObject instanceof SoPatchGroup) && ((SoPatchGroup) loadedObject.loadedObject).getPatch(str) == null) ? soPatchGroup : loadedObject.loadedObject;
            }
        }
        return soPatchGroup;
    }

    private static void loadSoPatch(SoPatch soPatch) throws UnsatisfiedLinkError, VerifyErrorException {
        if (Switcher.value("forceVerify", false) && !SoPatchUtils.isPatchValid(soPatch)) {
            throw new VerifyErrorException();
        }
        System.load(soPatch.patchFilePath());
    }

    private static String getFullLibName(String str) {
        int i;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1 && str.length() > (i = iLastIndexOf + 1)) {
            return str.substring(i);
        }
        if (str.endsWith(".so")) {
            return str;
        }
        return "lib" + str + ".so";
    }

    private static LoadedObject getLoadedObject(String str) {
        LoadedObject loadedObject;
        Map<String, LoadedObject> map = loadedObjectMap;
        synchronized (map) {
            try {
                loadedObject = map.get(str);
                if (loadedObject == null) {
                    loadedObject = new LoadedObject();
                    map.put(str, loadedObject);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return loadedObject;
    }

    public static class LoadedObject {
        private volatile Object loadedObject;

        private LoadedObject() {
        }
    }
}
