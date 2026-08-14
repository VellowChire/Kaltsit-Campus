package com.p1574uc.webview.export.extension;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.webkit.ValueCallback;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.devtools.DevTools;
import com.p1574uc.webview.internal.interfaces.IWebView;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.p1574uc.webview.internal.stats.C23822b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class UCExtension {
    public static final int COORDINATE_BASE_MAIN_DOCUMENT = 1;
    public static final int COORDINATE_BASE_WEBVIEW = 0;

    @Deprecated(forRemoval = true, since = "u4 5.0")
    public static final int CORE_STATUS_CHILD_PROCESS_INFO = 2;

    @Deprecated(forRemoval = true, since = "u4 5.0")
    public static final int CORE_STATUS_PROCESS_MODE = 1;
    public static final int EXTEND_INPUT_TYPE_DIGIT = 16777216;
    public static final int EXTEND_INPUT_TYPE_IDCARD = 33554432;
    public static final int EXTEND_INPUT_TYPE_MASK = -16777216;
    public static final int LAYOUT_STYLE_ADAPT_SCREEN = 2;
    public static final int LAYOUT_STYLE_MOBILE_OPTIMUM = 4;
    public static final int LAYOUT_STYLE_ZOOM_OPTIMUM = 1;
    public static final String MOVE_CURSOR_KEY_NEXT_ENABLE = "next_enable";
    public static final String MOVE_CURSOR_KEY_PREVIOUS_ENABLE = "previous_enable";
    public static final String MOVE_CURSOR_KEY_SUCCEED = "succeed";
    public static final int PERFORMANCE_TIMINGS_DATAFORMAT_JSON = 1;
    public static final int PERFORMANCE_TIMINGS_DATAFORMAT_KEY_VALUE = 0;
    public static final int PERFORMANCE_TIMINGS_TYPE_FIRST_SCREEN = 2;
    public static final int PERFORMANCE_TIMINGS_TYPE_STARTUP = 1;
    private static final String TAG = "UCExtension";
    public static final int TYPE_PAGE_STORAGE_ALL = 2;
    public static final int TYPE_PAGE_STORAGE_MHTML = 3;
    public static final int TYPE_PAGE_STORAGE_ONLY_HTML = 0;
    public static final int TYPE_PAGE_STORAGE_PDF = 4;
    public static final int TYPE_PAGE_STORAGE_TEXT = 1;
    public static final int WEB_VIEW_TYPE_EMBEDDED = 1;
    public static final int WEB_VIEW_TYPE_HIDDEN = 5;
    public static final int WEB_VIEW_TYPE_HOME_PAGE = 2;
    public static final int WEB_VIEW_TYPE_NORMAL = 0;
    public static final int WEB_VIEW_TYPE_POPLAYER = 6;
    public static final int WEB_VIEW_TYPE_WEB_WINDOW_PAGE = 4;
    private IWebViewExtension mImpl;
    private PrerenderHandler mPrerenderHandler;
    private TextSelectionExtension mTextSelectionExtension;
    private UCSettings mUCSettings;

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface InjectJSProvider {
        public static final int TYPE_HEAD_START = 1;
        public static final int TYPE_HEAD_START_NODES = 16;

        String getJS(int i, String str);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    @Deprecated
    public interface OnSoftKeyboardListener {
        boolean displaySoftKeyboard(String str, int i, ValueCallback<String> valueCallback);

        boolean hideSoftKeyboard();

        boolean onFinishComposingText();
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface TnOptions {
        public static final int BIZ_COMMIT_PRERENDER = 8;
        public static final int BIZ_IS_PRERENDERING = 4;
        public static final int BIZ_NORMAL_LOADING = 16;
        public static final int FIX_START = 32;
        public static final int FIX_T1 = 1;
        public static final int FIX_URL = 2;
        public static final int NONE = 0;
    }

    @Deprecated(forRemoval = true, since = "u4 5.0")
    public void getCoreStatus(int i, ValueCallback<Object> valueCallback) {
    }

    public TextSelectionExtension getTextSelectionExtension() {
        return this.mTextSelectionExtension;
    }

    public UCExtension(IWebView iWebView) {
        IWebViewExtension extension = iWebView.getExtension();
        this.mImpl = extension;
        this.mUCSettings = new UCSettings(extension.getSettingsExtension());
        this.mTextSelectionExtension = new TextSelectionExtension(this.mImpl);
        this.mPrerenderHandler = new PrerenderHandler(this.mImpl);
    }

    public IWebViewExtension impl() {
        return this.mImpl;
    }

    public void setClient(UCClient uCClient) {
        this.mImpl.setClient(uCClient);
    }

    public UCSettings getUCSettings() {
        return this.mUCSettings;
    }

    public void setInjectJSProvider(InjectJSProvider injectJSProvider, int i) {
        StringBuilder sb = new StringBuilder("UCExtension#setInjectJSProvider, type=");
        sb.append(i);
        sb.append(", provider=");
        sb.append(injectJSProvider != null ? injectJSProvider.hashCode() : -1);
        Log.m81519i("U4_INJECT_JS", sb.toString());
        this.mImpl.setInjectJSProvider(injectJSProvider, i);
    }

    public void setSoftKeyboardListener(ISoftKeyboardListener iSoftKeyboardListener) {
        this.mImpl.setSoftKeyboardListener(iSoftKeyboardListener);
    }

    public boolean isLoadFromCachedPage() {
        return this.mImpl.isLoadFromCachedPage();
    }

    public boolean getCurrentPageSnapshot(Rect rect, Rect rect2, Bitmap bitmap, boolean z, int i) {
        return this.mImpl.getCurrentPageSnapshot(rect, rect2, bitmap, z, i);
    }

    public boolean getCurrentPageFullSnapshot(Bitmap.Config config, int i, int i2, ValueCallback<Bitmap> valueCallback) {
        return this.mImpl.getCurrentPageFullSnapshot(config, i, i2, valueCallback);
    }

    public boolean getCurrentPageFullSnapshot(Bitmap.Config config, ValueCallback<Bitmap> valueCallback) {
        return this.mImpl.getCurrentPageFullSnapshot(config, -1, 20000, valueCallback);
    }

    public boolean saveWebPage(int i, boolean z, int i2, int i3, ValueCallback<byte[]> valueCallback) {
        if (i == 4) {
            return this.mImpl.saveWebPage(i, z, i2, i3, valueCallback);
        }
        return false;
    }

    public boolean getDomSnapshot(String str, Bitmap.Config config, ValueCallback<Bitmap> valueCallback) {
        return this.mImpl.getDomSnapshot(str, config, valueCallback);
    }

    public void createContextSnapshot(ValueCallback<Boolean> valueCallback) {
        try {
            this.mImpl.invoke(1, new Object[]{valueCallback});
        } catch (Exception e) {
            Log.m81518e("v8snapshot", "createContextSnapshot", e);
        }
    }

    public void setIsPreRender(boolean z) {
        this.mImpl.setIsPreRender(z);
    }

    public WebChromeClient getWebChromeClient() {
        return this.mImpl.getWebChromeClient();
    }

    public void notifyPreRenderLoadStart() {
        this.mImpl.notifyPreRenderLoadStart();
    }

    public void serializePerformanceTimings(int i, int i2, ValueCallback<String> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        C23822b.m82305a(i, i2, valueCallback, this);
    }

    public PrerenderHandler getPrerenderHandler() {
        return this.mPrerenderHandler;
    }

    public DevTools getDevTools() {
        try {
            return (DevTools) this.mImpl.invoke(2, new Object[0]);
        } catch (Exception e) {
            Log.m81518e("u4 devtools", "getDevTools", e);
            return null;
        }
    }

    public void evaluateJavascriptInAllFrame(String str, ValueCallback<String> valueCallback) {
        this.mImpl.evaluateJavascriptInAllFrame(str, valueCallback);
    }

    public void markTnStart(long j, int i) {
        if (j < 0 || i < 0) {
            return;
        }
        HashMap map = new HashMap();
        if (j > 0) {
            map.put("FIX_START", String.valueOf(j));
        }
        setStatOptions(i, map);
    }

    public void setStatOptions(int i, Map<String, String> map) {
        long jCurrentTimeMillis;
        if (i < 0) {
            return;
        }
        if (map == null) {
            try {
                map = new HashMap<>();
            } catch (Exception e) {
                Log.m81518e("stat", "setStatOptions", e);
                return;
            }
        }
        if (this.mImpl.invoke(4, new Object[]{Integer.valueOf(i), map}) == null) {
            if (map.containsKey("FIX_START")) {
                try {
                    jCurrentTimeMillis = Long.parseLong(map.get("FIX_START"));
                } catch (NumberFormatException unused) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            if ((i & 16) != 0 && (i & 8) == 0) {
                i |= 8;
            }
            this.mImpl.markTnStart(jCurrentTimeMillis, i);
        }
    }

    public void setPageBizMode(int i, int i2) {
        this.mImpl.invoke(IWebViewExtension.IExtenderID.SET_PAGE_BIZ_MODE, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
    }

    public int getPageBizMode() {
        try {
            Integer num = (Integer) this.mImpl.invoke(IWebViewExtension.IExtenderID.GET_PAGE_BIZ_MODE, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public int getCurrentPageId() {
        try {
            Integer num = (Integer) this.mImpl.invoke(IWebViewExtension.IExtenderID.GET_CURRENT_PAGE_ID, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Deprecated
    public void getStartupPerformanceStatistics(ValueCallback<String> valueCallback) {
        Log.m81516d(TAG, "igetStartupPerformanceStatistics", new Throwable());
        serializePerformanceTimings(3, 0, valueCallback);
    }

    @Deprecated
    public void setSoftKeyboardListener(final OnSoftKeyboardListener onSoftKeyboardListener) {
        setSoftKeyboardListener(new ISoftKeyboardListener() { // from class: com.uc.webview.export.extension.UCExtension.1
            @Override // com.p1574uc.webview.export.extension.ISoftKeyboardListener
            public final boolean displaySoftKeyboard(String str, int i, ValueCallback<String> valueCallback) {
                return onSoftKeyboardListener.displaySoftKeyboard(str, i, valueCallback);
            }

            @Override // com.p1574uc.webview.export.extension.ISoftKeyboardListener
            public final boolean hideSoftKeyboard() {
                return onSoftKeyboardListener.hideSoftKeyboard();
            }

            @Override // com.p1574uc.webview.export.extension.ISoftKeyboardListener
            public final boolean onFinishComposingText() {
                return onSoftKeyboardListener.onFinishComposingText();
            }
        });
    }

    @Deprecated
    public void setSoftKeyboardListener(final com.p1574uc.webview.export.extension.OnSoftKeyboardListener onSoftKeyboardListener) {
        setSoftKeyboardListener(new ISoftKeyboardListener() { // from class: com.uc.webview.export.extension.UCExtension.2
            @Override // com.p1574uc.webview.export.extension.ISoftKeyboardListener
            public final boolean displaySoftKeyboard(String str, int i, ValueCallback<String> valueCallback) {
                return onSoftKeyboardListener.displaySoftKeyboard(str, i, valueCallback);
            }

            @Override // com.p1574uc.webview.export.extension.ISoftKeyboardListener
            public final boolean hideSoftKeyboard() {
                return onSoftKeyboardListener.hideSoftKeyboard();
            }

            @Override // com.p1574uc.webview.export.extension.ISoftKeyboardListener
            public final boolean onFinishComposingText() {
                return onSoftKeyboardListener.onFinishComposingText();
            }
        });
    }
}
