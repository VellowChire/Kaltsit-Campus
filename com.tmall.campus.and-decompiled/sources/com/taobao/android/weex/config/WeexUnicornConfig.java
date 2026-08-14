package com.taobao.android.weex.config;

import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class WeexUnicornConfig {
    private Integer mBackgroundSurfaceColor;
    private ISplashView mSplashView;
    private boolean mTransparent = false;
    private RenderMode mRenderMode = RenderMode.surface;
    private final HashMap<String, String> mEngineParams = new HashMap<>();
    private boolean mPreLayout = false;

    public enum RenderMode {
        surface,
        texture,
        image,
        offscreen
    }

    public boolean isPreLayout() {
        return this.mPreLayout;
    }

    public void setPreLayout(boolean z) {
        this.mPreLayout = z;
    }

    public void setTransparent(boolean z) {
        this.mTransparent = z;
    }

    public boolean isTransparent() {
        return this.mTransparent;
    }

    public RenderMode getRenderMode() {
        return this.mRenderMode;
    }

    public void setRenderMode(RenderMode renderMode) {
        this.mRenderMode = renderMode;
    }

    @NonNull
    public HashMap<String, String> getEngineParams() {
        return this.mEngineParams;
    }

    public ISplashView getSplashView() {
        return this.mSplashView;
    }

    public void setSplashView(ISplashView iSplashView) {
        this.mSplashView = iSplashView;
    }

    public Integer getBackgroundSurfaceColor() {
        return this.mBackgroundSurfaceColor;
    }

    public void setBackgroundSurfaceColor(Integer num) {
        this.mBackgroundSurfaceColor = num;
    }
}
