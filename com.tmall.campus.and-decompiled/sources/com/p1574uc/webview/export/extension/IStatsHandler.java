package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class IStatsHandler implements IExtender {
    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public abstract boolean stat(String str);

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static final class Instance {
        private static volatile IStatsHandler sInstance;

        public static void set(IStatsHandler iStatsHandler) {
            sInstance = iStatsHandler;
        }

        public static IStatsHandler get() {
            return sInstance;
        }
    }
}
