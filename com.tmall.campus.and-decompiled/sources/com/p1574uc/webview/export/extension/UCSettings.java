package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.interfaces.IWebSettingsExtension;
import java.util.Map;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class UCSettings {
    public static final int FORCE_USER_SCALABLE_DEFAULT = 0;
    public static final int FORCE_USER_SCALABLE_DISABLE = 2;
    public static final int FORCE_USER_SCALABLE_ENABLE = 1;
    private IWebSettingsExtension mImpl;

    @Deprecated
    public void setBusinessMode(int i) {
    }

    @Deprecated
    public void setEnableFastScroller(boolean z) {
    }

    public UCSettings(IWebSettingsExtension iWebSettingsExtension) {
        this.mImpl = iWebSettingsExtension;
    }

    public void setKeywordHyperlinkEnabled(boolean z) {
        this.mImpl.setKeywordHyperlinkEnabled(z);
    }

    public boolean getKeywordHyperlinkEnabled() {
        return this.mImpl.getKeywordHyperlinkEnabled();
    }

    public void setExportWebViewHashCode(int i) {
        this.mImpl.setExportWebViewHashCode(i);
    }

    public void setForceUserSelect(boolean z) {
        this.mImpl.setForceUserSelect(z);
    }

    public void setExposeMainFrameCallingStack(boolean z) {
        this.mImpl.setExposeMainFrameCallingStack(z);
    }

    public void setWebCompassInfo(boolean z, String str) {
        this.mImpl.setWebCompassInfo(z, str);
    }

    public void setDisableBlinkFeatureStopInBackground(boolean z) {
        this.mImpl.setDisableBlinkFeatureStopInBackground(z);
    }

    public void setBlockNavigationPattern(int i, String str) {
        this.mImpl.setBlockNavigationPattern(i, str);
    }

    public void setDisableHistoryCorsLimit(boolean z) {
        this.mImpl.invoke(IWebSettingsExtension.IExtenderID.SET_DISABLE_HISTORY_CORS_LIMIT, new Boolean[]{Boolean.valueOf(z)});
    }

    public void setRenderProcStrategy(int i) {
        this.mImpl.invoke(1, new Integer[]{Integer.valueOf(i)});
    }

    public void setTracingInfo(Map<String, String> map) {
        try {
            this.mImpl.invoke(IWebSettingsExtension.IExtenderID.SET_TRACING_INFO, new Object[]{map});
        } catch (Exception e) {
            Log.m81518e("UCSettings", "setTracingInfo", e);
        }
    }

    public void setEnableBizInspector(boolean z) {
        try {
            this.mImpl.invoke(IWebSettingsExtension.IExtenderID.SET_ENABLE_BIZ_INSPECTOR, new Object[]{Boolean.valueOf(z)});
        } catch (Exception e) {
            Log.m81518e("UCSettings", "setEnableBizInspector", e);
        }
    }

    @Deprecated
    public static void updateBussinessInfo(int i, int i2, String str, Object obj) {
        if ("crwp_hybrid_render_embed_view_enable_list".equals(str)) {
            str = SettingKeys.EmbedViewHybridRenderEnableList;
        } else if ("crwp_embed_surface_embed_view_enable_list".equals(str)) {
            str = SettingKeys.EmbedViewEmbedSurfaceEnableList;
        }
        if (obj instanceof String[]) {
            GlobalSettings.setValue(str, (String[]) obj);
        } else if (obj instanceof String) {
            GlobalSettings.setValue(str, (String) obj);
        }
    }

    @Deprecated
    public static void setGlobalBoolValue(String str, boolean z) {
        Log.m81516d("UCSettings", "setGlobalBoolValue  " + str + " = " + z, new Throwable());
    }

    @Deprecated
    public static void setGlobalStringValue(String str, String str2) {
        Log.m81516d("UCSettings", "setGlobalStringValue  " + str + " = " + str2, new Throwable());
    }
}
