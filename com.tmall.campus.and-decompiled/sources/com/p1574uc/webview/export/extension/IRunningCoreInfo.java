package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23766e;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class IRunningCoreInfo implements IExtender {

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface FailedInfo {
        int errorCode();

        UCKnownException exception();

        String reason();
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface IntegrationType {
        public static final int NORMAL = 1;
        public static final int THICK = 3;
        public static final int THIN = 2;
        public static final int UNKNOWN = 0;
        public static final int UPDATE = 4;
    }

    public abstract ClassLoader coreClassLoader();

    public abstract ICoreVersion coreVersion();

    public abstract FailedInfo failedInfo();

    public abstract int integrationType();

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public abstract boolean isFirstUsed();

    public abstract boolean isReUsed();

    public abstract String libPath();

    public abstract String path();

    public abstract ClassLoader sdkClassLoader();

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile IRunningCoreInfo sInstance;

        public static final IRunningCoreInfo get() {
            C23766e.m81795a();
            return sInstance;
        }

        public static final void set(IRunningCoreInfo iRunningCoreInfo) {
            sInstance = iRunningCoreInfo;
        }
    }
}
