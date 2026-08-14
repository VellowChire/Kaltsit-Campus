package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class ICoreVersion implements IExtender {
    public abstract int apiLevel();

    public abstract String buildTimestamp();

    public abstract String cpuArch();

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public abstract String lastCommitAuthor();

    public abstract String lastCommitRevision();

    public abstract String minSupportVersion();

    public abstract boolean supportInspector();

    public abstract String version();

    public int getCoreFeature() {
        Object objInvoke = invoke(1, null);
        if (objInvoke instanceof Integer) {
            return ((Integer) objInvoke).intValue();
        }
        return 0;
    }

    public String chromeVersion() {
        Object objInvoke = invoke(1992344604, null);
        return objInvoke instanceof String ? (String) objInvoke : "";
    }

    public boolean isCoreFeatureSupported(int i) {
        return i == (getCoreFeature() & i);
    }

    public boolean isFullCapacitySupported() {
        return isCoreFeatureSupported(1);
    }

    public boolean isChromeExtensionSupported() {
        return isCoreFeatureSupported(2);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile ICoreVersion sInstance;

        public static final ICoreVersion get() {
            return sInstance;
        }

        public static final void set(ICoreVersion iCoreVersion) {
            if (sInstance != null) {
                return;
            }
            sInstance = iCoreVersion;
        }
    }

    public String toString() {
        return version() + "." + buildTimestamp();
    }
}
