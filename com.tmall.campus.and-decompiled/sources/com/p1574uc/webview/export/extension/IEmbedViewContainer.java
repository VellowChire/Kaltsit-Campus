package com.p1574uc.webview.export.extension;

import android.view.Surface;
import android.webkit.ValueCallback;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class IEmbedViewContainer implements IExtender {

    /* JADX INFO: compiled from: U4Source */
    @Api
    public static abstract class EmbedViewContainerWrapper extends IEmbedViewContainer {
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface OnParamChangedListener {
        void onParamChanged(String[] strArr, String[] strArr2);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface OnStateChangedListener {
        void onAttachedToWebView();

        void onDestroy();

        void onDetachedFromWebView();
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface OnVisibilityChangedListener {
        void onVisibilityChanged(int i);
    }

    /* JADX INFO: compiled from: U4Source */
    @Api
    public interface SurfaceListener {
        void onSurfaceAvailable(Surface surface, int i, int i2, ValueCallback<Integer> valueCallback);

        boolean onSurfaceDestroyed(Surface surface);

        void onSurfaceSizeChanged(Surface surface, int i, int i2);
    }

    public abstract void changeViewSize(int i, int i2);

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public abstract void notifyEnterFullScreen();

    public abstract void notifyExitFullScreen();

    public abstract void sendViewData(String str);

    public abstract void setOnParamChangedListener(OnParamChangedListener onParamChangedListener);

    public abstract void setOnStateChangedListener(OnStateChangedListener onStateChangedListener);

    public abstract void setOnVisibilityChangedListener(OnVisibilityChangedListener onVisibilityChangedListener);

    public abstract void setPosterUrl(String str);

    public abstract void setSurfaceListener(SurfaceListener surfaceListener);
}
