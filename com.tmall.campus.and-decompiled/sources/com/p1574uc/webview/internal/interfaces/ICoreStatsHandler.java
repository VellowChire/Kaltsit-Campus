package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Interface;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public abstract class ICoreStatsHandler implements IExtender {
    public static String CATEGORY = "core";
    public static String EVENT_CATEGORY = "u4";

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public abstract void stat(String str, String str2, String str3, Map<String, String> map);

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public static final class Instance {
        private static volatile ICoreStatsHandler sInstance;

        public static void set(ICoreStatsHandler iCoreStatsHandler) {
            sInstance = iCoreStatsHandler;
        }

        public static ICoreStatsHandler get() {
            return sInstance;
        }
    }
}
