package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Interface;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IWebSettingsExtension extends IExtender {

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public interface IExtenderID {
        public static final int SET_BUSINESS_MODE = 2;
        public static final int SET_DISABLE_HISTORY_CORS_LIMIT = 1037774376;
        public static final int SET_ENABLE_BIZ_INSPECTOR = -1561496404;
        public static final int SET_RENDER_PROC_STRATEGY = 1;
        public static final int SET_TRACING_INFO = 1104114440;
    }

    boolean getKeywordHyperlinkEnabled();

    void setBlockNavigationPattern(int i, String str);

    void setDisableBlinkFeatureStopInBackground(boolean z);

    void setExportWebViewHashCode(int i);

    void setExposeMainFrameCallingStack(boolean z);

    void setForceUserSelect(boolean z);

    void setKeywordHyperlinkEnabled(boolean z);

    void setWebCompassInfo(boolean z, String str);
}
