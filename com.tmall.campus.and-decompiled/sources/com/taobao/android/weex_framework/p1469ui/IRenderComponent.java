package com.taobao.android.weex_framework.p1469ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.WeexExternalEvent;
import com.taobao.android.weex.WeexExternalEventCheckException;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex_framework.common.SurfaceTextureWrapper;
import com.taobao.android.weex_framework.listeners.IWeexUiDisplayListener;
import com.taobao.android.weex_framework.listeners.IWeexUnicornListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface IRenderComponent {

    public interface GestureEventListener {
        void gestureResult(boolean z, String str);
    }

    public interface OverscrollListener {
        void onOverscroll(double d, double d2, String str, JSONObject jSONObject);
    }

    public interface SurfaceTextureListener {
        void onFrameAvailable(SurfaceTextureWrapper surfaceTextureWrapper);

        void onSurfaceTextureCreated(SurfaceTextureWrapper surfaceTextureWrapper);

        void onSurfaceTextureDestroyed(SurfaceTextureWrapper surfaceTextureWrapper);
    }

    void addOnFirstFrameRenderedListener(IWeexUiDisplayListener iWeexUiDisplayListener);

    Map<String, String> checkPlatformViewWhiteScreen(int i);

    void clearEngineCache();

    void clearImageCache();

    void convertToSurfaceView();

    void convertToTextureView();

    void dispatchExternalEvent(@NonNull WeexExternalEvent weexExternalEvent) throws WeexExternalEventCheckException;

    void forceBeginFrame();

    int forcePreRender();

    int getAverageFPS();

    String getEngineTimeline(int i);

    long getFirstScreenAreaCoverage(int i);

    HashMap<String, String> getFirstScreenInfo(int i);

    HashMap<String, Long> getFirstScreenTimeInfo(int i);

    long getFirstScreenTimeStamp(int i);

    HashMap<String, String> getPerformanceInfo(int i);

    String getScreenshotPixelCheckInfo();

    long getUnicornEngineId();

    void invalidGlContext();

    void invalidRenderSurface();

    void invokeMethod(@NonNull String str, @Nullable Object obj);

    void offScreenRendering();

    void onActivityCreated();

    void onAttach(@NonNull Context context, WeexInstanceImpl weexInstanceImpl);

    View onCreateView();

    void onDestroyView();

    void onDetach();

    void onPause();

    void onPreRendering(int i, int i2);

    void onResume();

    void onScreenRendering();

    void onStart();

    void onStop();

    void onTouchEvent(@NonNull MotionEvent motionEvent);

    void onTrimMemory(int i);

    void onViewAppear();

    void onViewDisappear();

    void recoverEngineCache();

    void recoverImages();

    void refreshPixelCheckTime();

    void regsiterFonts(HashMap<String, String> map);

    void removeOnFirstFrameRenderedListener(@NonNull IWeexUiDisplayListener iWeexUiDisplayListener);

    void setEventConsumptionMode(boolean z, @Nullable GestureStateListener gestureStateListener, GestureEventListener gestureEventListener);

    void setOnOverscrollListener(OverscrollListener overscrollListener);

    void setOnSurfaceTextureListener(SurfaceTextureListener surfaceTextureListener);

    void setRenderSurfaceSize(int i, int i2);

    void setSplashView(ISplashView iSplashView);

    void setWeexUnicornListener(IWeexUnicornListener iWeexUnicornListener);

    void showRecoverSurface();

    void stopPixelCheck();

    void updateScreenSize(float f, float f2);

    void updateViewport();

    void validRenderSurface();
}
