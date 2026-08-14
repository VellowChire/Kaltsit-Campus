package io.unicorn.embedding.engine;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.util.WeexTracing;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.unicorn.embedding.engine.renderer.FlutterUiDisplayListener;
import io.unicorn.embedding.engine.renderer.SurfaceTextureWrapper;
import io.unicorn.embedding.engine.script.PlatformMessageHandler;
import io.unicorn.embedding.engine.systemchannels.PlatformViewsChannel;
import io.unicorn.plugin.common.StandardMessageCodec;
import io.unicorn.plugin.platform.PlatformViewsController;
import io.unicorn.util.Preconditions;
import io.unicorn.view.AccessibilityBridge;
import io.unicorn.view.FlutterCallbackInformation;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";

    @Nullable
    private static AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate = null;
    private static boolean loadLibraryCalled = false;

    @Nullable
    private static String observatoryUri = null;
    private static float refreshRateFPS = 60.0f;

    @Nullable
    private AccessibilityDelegate accessibilityDelegate;

    @Nullable
    private OnFrameAvailableListener mUpdateListener;

    @Nullable
    private Long nativePlatformUniqueId;

    @Nullable
    private Long nativeShellHolderId;

    @Nullable
    private PlatformMessageHandler platformMessageHandler;

    @Nullable
    private PlatformViewsController platformViewsController;
    private ShellSetupListener shellSetupListener;

    @NonNull
    private final Set<FlutterEngine.EngineLifecycleListener> engineLifecycleListeners = new CopyOnWriteArraySet();

    @NonNull
    private final Set<FlutterUiDisplayListener> flutterUiDisplayListeners = new CopyOnWriteArraySet();

    @NonNull
    private final Looper mainLooper = Looper.getMainLooper();

    public interface AccessibilityDelegate {
        void updateCustomAccessibilityActions(@NonNull ByteBuffer byteBuffer, @NonNull String[] strArr);

        void updateSemantics(@NonNull ByteBuffer byteBuffer, @NonNull String[] strArr, @NonNull ByteBuffer[] byteBufferArr);
    }

    public interface AsyncWaitForVsyncDelegate {
        void asyncWaitForVsync(long j);
    }

    public interface OnFrameAvailableListener {
        void onFrameAvailable();
    }

    public interface ShellSetupListener {
        void onReady();
    }

    private native long nativeAttach(@NonNull FlutterJNI flutterJNI, String[] strArr);

    private native void nativeCleanOrRestoreImages(long j, boolean z);

    private native void nativeClearEngineCache(long j);

    private native void nativeDestroy(long j, long j2);

    private native void nativeDestroyImageByteBuffer(long j);

    private native void nativeDetach(long j);

    private native void nativeDispatchEmptyPlatformMessage(long j, @NonNull String str, int i);

    private native void nativeDispatchPlatformMessage(long j, @NonNull String str, @Nullable ByteBuffer byteBuffer, int i, int i2);

    private native void nativeDispatchPointerDataPacket(long j, @NonNull ByteBuffer byteBuffer, int i);

    private native void nativeDispatchSemanticsAction(long j, int i, int i2, @Nullable ByteBuffer byteBuffer, int i3);

    private native int nativeGetAverageFPS(long j);

    private native Bitmap nativeGetBitmap(long j, boolean z);

    private native ByteBuffer nativeGetImageByteBuffer(long j);

    private native String nativeGetScreenshotPixelCheckInfo(long j);

    private native long nativeGetUnicornFirstScreenTimeInterval(long j);

    private native long nativeGetUnicornFirstScreenTimeStamp(long j);

    public static native void nativeInit(@NonNull Context context, @NonNull String[] strArr, @Nullable String str, @NonNull String str2, @NonNull String str3, long j);

    public static native void nativeInstallFlutterExternalAdapterImageProvider();

    public static native void nativeInstallFlutterExternalAdapterNetworkProvider();

    private native void nativeInvalidGlContext(long j);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j, int i);

    private native void nativeInvokePlatformMessageResponseCallback(long j, int i, @Nullable ByteBuffer byteBuffer, int i2);

    @NonNull
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j);

    private native void nativeMarkTextureFrameAvailable(long j, long j2);

    private native void nativeNotifyLowMemoryWarning(long j);

    public static native void nativeOnVsync(long j, long j2, long j3);

    private native long nativePlatformUniqueId(long j);

    public static native void nativePrefetchDefaultFontManager(boolean z);

    private native long nativeReattach(long j, String[] strArr);

    private native void nativeRegisterPlatformView(String str, long j);

    private native void nativeRegisterTexture(long j, long j2, @NonNull WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRegsiterFonts(long j, HashMap<String, String> map);

    private native void nativeSetAccessibilityFeatures(long j, int i);

    private native void nativeSetAssetManager(long j, AssetManager assetManager);

    public static native void nativeSetDarkModeColorMap(Map<Integer, Integer> map);

    private native void nativeSetSemanticsEnabled(long j, boolean z);

    private native void nativeSetViewportMetrics(long j, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16);

    private native FlutterJNI nativeSpawn(long j, String[] strArr);

    private native void nativeSurfaceChanged(long j, int i, int i2);

    private native void nativeSurfaceCreated(long j, @NonNull Surface surface, boolean z);

    private native void nativeSurfaceDestroyed(long j);

    private native void nativeSurfaceWindowChanged(long j, @NonNull Surface surface, boolean z);

    public static native void nativeSwitchTraceState(boolean z);

    private native void nativeSyncForceBeginFrame(long j);

    private native void nativeUnregisterTexture(long j, long j2);

    private static native void nativeUpdateRefreshRate(float f);

    public native boolean nativeFlutterTextUtilsIsEmoji(int i);

    public native boolean nativeFlutterTextUtilsIsEmojiModifier(int i);

    public native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i);

    public native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i);

    public native boolean nativeFlutterTextUtilsIsVariationSelector(int i);

    @Nullable
    public static String getObservatoryUri() {
        return observatoryUri;
    }

    public static void onLoadedLibrary() {
        loadLibraryCalled = true;
    }

    public static void setRefreshRateFPS(float f) {
        if (refreshRateFPS != f) {
            refreshRateFPS = f;
            updateRefreshRate();
        }
    }

    public static void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public static void setAsyncWaitForVsyncDelegate(@Nullable AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate2) {
        asyncWaitForVsyncDelegate = asyncWaitForVsyncDelegate2;
    }

    private static void asyncWaitForVsync(long j) {
        AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate2 = asyncWaitForVsyncDelegate;
        if (asyncWaitForVsyncDelegate2 != null) {
            asyncWaitForVsyncDelegate2.asyncWaitForVsync(j);
            return;
        }
        throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    @UiThread
    public void attachToNative(String[] strArr) {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        Long lValueOf = Long.valueOf(performNativeAttach(this, strArr));
        this.nativeShellHolderId = lValueOf;
        this.nativePlatformUniqueId = Long.valueOf(nativePlatformUniqueId(lValueOf.longValue()));
    }

    @UiThread
    public void reattachToNative(String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.nativePlatformUniqueId = Long.valueOf(nativeReattach(this.nativeShellHolderId.longValue(), strArr));
    }

    @UiThread
    public void detachToNative() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDetach(this.nativeShellHolderId.longValue());
    }

    @UiThread
    public void setAssetManager(@NonNull AssetManager assetManager) {
        nativeSetAssetManager(this.nativeShellHolderId.longValue(), assetManager);
    }

    public long getUnicornEngineId() {
        Long l = this.nativePlatformUniqueId;
        if (l == null || l.longValue() == 0) {
            return -1L;
        }
        return this.nativePlatformUniqueId.longValue();
    }

    public long getUnicornFirstScreenTimeStamp() {
        Long l = this.nativePlatformUniqueId;
        if (l == null || l.longValue() == 0) {
            return -1L;
        }
        return nativeGetUnicornFirstScreenTimeStamp(this.nativePlatformUniqueId.longValue());
    }

    public long getUnicornFirstScreenTimeInterval() {
        Long l = this.nativePlatformUniqueId;
        if (l == null || l.longValue() == 0) {
            return -1L;
        }
        return nativeGetUnicornFirstScreenTimeInterval(this.nativePlatformUniqueId.longValue());
    }

    @VisibleForTesting
    public long performNativeAttach(@NonNull FlutterJNI flutterJNI, String[] strArr) {
        return nativeAttach(flutterJNI, strArr);
    }

    @NonNull
    @UiThread
    public FlutterJNI spawn(String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), strArr);
        Long l = flutterJNINativeSpawn.nativeShellHolderId;
        Preconditions.checkState((l == null || l.longValue() == 0) ? false : true, "Failed to spawn new JNI connected shell from existing shell.");
        return flutterJNINativeSpawn;
    }

    @UiThread
    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDestroy(this.nativeShellHolderId.longValue(), this.nativePlatformUniqueId.longValue());
        this.nativeShellHolderId = null;
    }

    public void invalidGlContext() {
        nativeInvalidGlContext(this.nativeShellHolderId.longValue());
    }

    public void cleanOrRestoreImages(boolean z) {
        nativeCleanOrRestoreImages(this.nativeShellHolderId.longValue(), z);
    }

    public void clearEngineCache() {
        nativeClearEngineCache(this.nativeShellHolderId.longValue());
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    @UiThread
    public void addIsDisplayingFlutterUiListener(@NonNull FlutterUiDisplayListener flutterUiDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(flutterUiDisplayListener);
    }

    @UiThread
    public void addShellSetupListener(@NonNull ShellSetupListener shellSetupListener) {
        ensureRunningOnMainThread();
        this.shellSetupListener = shellSetupListener;
    }

    @UiThread
    public void removeIsDisplayingFlutterUiListener(@NonNull FlutterUiDisplayListener flutterUiDisplayListener) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(flutterUiDisplayListener);
    }

    @UiThread
    @VisibleForTesting
    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<FlutterUiDisplayListener> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterUiDisplayed();
        }
    }

    @UiThread
    @VisibleForTesting
    public void onShellSetupReady() {
        ensureRunningOnMainThread();
        WeexTracing.begin("onShellSetupReady");
        ShellSetupListener shellSetupListener = this.shellSetupListener;
        if (shellSetupListener != null) {
            shellSetupListener.onReady();
            this.shellSetupListener = null;
        }
        WeexTracing.end("onShellSetupReady");
    }

    @UiThread
    @VisibleForTesting
    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<FlutterUiDisplayListener> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFlutterUiNoLongerDisplayed();
        }
    }

    @UiThread
    public void sendTouchEvents(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, float f2, int i8, int i9, int i10, int i11, long j, Object obj, Object obj2) {
        ensureRunningOnMainThread();
        PlatformViewsChannel.PlatformViewTouch platformViewTouch = new PlatformViewsChannel.PlatformViewTouch(i, Integer.valueOf(i2), Integer.valueOf(i3), i4, i5, obj, obj2, i6, i7, f, f2, i8, i9, i10, i11, j);
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            platformViewsController.onTouch(platformViewTouch);
        }
    }

    @UiThread
    public WeexValue CallUINodeMethod(int i, String str, WeexValue[] weexValueArr) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            return platformViewsController.CallUINodeMethod(i, str, weexValueArr);
        }
        return null;
    }

    @UiThread
    public void updatePlatformViewAttrs(int i, HashMap<String, String> map, int i2) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            platformViewsController.updatePlatformViewAttrs(i, map, i2);
        }
    }

    @UiThread
    public long createPlatformView(String str, int i, int i2, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            return platformViewsController.createPlatformView(str, i, i2, map, map2, hashSet);
        }
        return -1L;
    }

    @UiThread
    public long createPlatformView(String str, int i, int i2, WeexValue weexValue, WeexValue weexValue2, HashSet<String> hashSet) {
        ensureRunningOnMainThread();
        if (this.platformViewsController == null) {
            return -1L;
        }
        return this.platformViewsController.createPlatformView(str, i, i2, WeexUtils.convertStringMap(weexValue), WeexUtils.convertStringMap(weexValue2), hashSet);
    }

    @UiThread
    public void updatePlatformViewAttrs(int i, WeexValue weexValue, int i2) {
        ensureRunningOnMainThread();
        if (this.platformViewsController != null) {
            this.platformViewsController.updatePlatformViewAttrs(i, WeexUtils.convertStringMap(weexValue), i2);
        }
    }

    @UiThread
    public void disposePlatformView(int i, int i2) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            platformViewsController.disposePlatformView(i, i2);
        }
    }

    @UiThread
    public void detachPlatformView(int i) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            platformViewsController.detachPlatformView(i);
        }
    }

    @UiThread
    public int resizePlatformView(int i, int i2, double d, double d2) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            return platformViewsController.resizePlatformView(i, i2, d, d2);
        }
        return 0;
    }

    @UiThread
    public void offsetPlatformView(int i, int i2, double d, double d2) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController != null) {
            platformViewsController.offset(i, d, d2);
        }
    }

    @UiThread
    public void registerPlatformView(String str) {
        nativeRegisterPlatformView(str, this.nativePlatformUniqueId.longValue());
    }

    public void syncForceBeginFrame() {
        nativeSyncForceBeginFrame(this.nativeShellHolderId.longValue());
    }

    @UiThread
    public void onSurfaceCreated(@NonNull Surface surface) {
        onSurfaceCreated(surface, false);
    }

    @UiThread
    public void onSurfaceCreated(@NonNull Surface surface, boolean z) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface, z);
    }

    @UiThread
    public void onSurfaceWindowChanged(@NonNull Surface surface, boolean z) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface, z);
    }

    @UiThread
    public void onSurfaceChanged(int i, int i2) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i, i2);
    }

    @UiThread
    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    @UiThread
    public String getScreenshotPixelCheckInfo() {
        return nativeGetScreenshotPixelCheckInfo(this.nativeShellHolderId.longValue());
    }

    public int getAverageFPS() {
        return nativeGetAverageFPS(this.nativeShellHolderId.longValue());
    }

    public void regsiterFonts(HashMap<String, String> map) {
        nativeRegsiterFonts(this.nativeShellHolderId.longValue(), map);
    }

    @UiThread
    public void setViewportMetrics(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16);
    }

    @UiThread
    public void dispatchPointerDataPacket(@NonNull ByteBuffer byteBuffer, int i) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i);
    }

    @UiThread
    public void setPlatformViewsController(@NonNull PlatformViewsController platformViewsController) {
        ensureRunningOnMainThread();
        this.platformViewsController = platformViewsController;
    }

    @UiThread
    public void setAccessibilityDelegate(@Nullable AccessibilityDelegate accessibilityDelegate) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = accessibilityDelegate;
    }

    @UiThread
    private void updateSemantics(@NonNull ByteBuffer byteBuffer, @NonNull String[] strArr, @NonNull ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate = this.accessibilityDelegate;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.updateSemantics(byteBuffer, strArr, byteBufferArr);
        }
    }

    @UiThread
    private void updateCustomAccessibilityActions(@NonNull ByteBuffer byteBuffer, @NonNull String[] strArr) {
        ensureRunningOnMainThread();
        AccessibilityDelegate accessibilityDelegate = this.accessibilityDelegate;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.updateCustomAccessibilityActions(byteBuffer, strArr);
        }
    }

    public void dispatchSemanticsAction(int i, @NonNull AccessibilityBridge.Action action) {
        dispatchSemanticsAction(i, action, null);
    }

    public void dispatchSemanticsAction(int i, @NonNull AccessibilityBridge.Action action, @Nullable Object obj) {
        ByteBuffer byteBufferEncodeMessage;
        int iPosition;
        ensureAttachedToNative();
        if (obj != null) {
            byteBufferEncodeMessage = StandardMessageCodec.INSTANCE.encodeMessage(obj);
            iPosition = byteBufferEncodeMessage.position();
        } else {
            byteBufferEncodeMessage = null;
            iPosition = 0;
        }
        dispatchSemanticsAction(i, action.value, byteBufferEncodeMessage, iPosition);
    }

    @UiThread
    public void dispatchSemanticsAction(int i, int i2, @Nullable ByteBuffer byteBuffer, int i3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i, i2, byteBuffer, i3);
    }

    @UiThread
    public void setSemanticsEnabled(boolean z) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z);
    }

    @UiThread
    public void setAccessibilityFeatures(int i) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i);
    }

    @UiThread
    public void registerTexture(long j, @NonNull SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j, new WeakReference<>(surfaceTextureWrapper));
    }

    @UiThread
    public void markTextureFrameAvailable(long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j);
    }

    @UiThread
    public void unregisterTexture(long j) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j);
    }

    @UiThread
    public void setPlatformMessageHandler(@Nullable PlatformMessageHandler platformMessageHandler) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = platformMessageHandler;
    }

    @VisibleForTesting
    public void handlePlatformMessage(@NonNull String str, byte[] bArr, int i) {
        PlatformMessageHandler platformMessageHandler = this.platformMessageHandler;
        if (platformMessageHandler != null) {
            platformMessageHandler.handleMessageFromScript(str, bArr, i);
        }
    }

    private void handlePlatformMessageResponse(int i, byte[] bArr) {
        PlatformMessageHandler platformMessageHandler = this.platformMessageHandler;
        if (platformMessageHandler != null) {
            platformMessageHandler.handlePlatformMessageResponse(i, bArr);
        }
    }

    @UiThread
    public void dispatchEmptyPlatformMessage(@NonNull String str, int i) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i);
            return;
        }
        Log.m86433w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i);
    }

    @UiThread
    public void dispatchPlatformMessage(@NonNull String str, @Nullable ByteBuffer byteBuffer, int i, int i2) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i, i2);
            return;
        }
        Log.m86433w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i2);
    }

    @UiThread
    public void invokePlatformMessageEmptyResponseCallback(int i) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i);
            return;
        }
        Log.m86433w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i);
    }

    @UiThread
    public void invokePlatformMessageResponseCallback(int i, @Nullable ByteBuffer byteBuffer, int i2) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i, byteBuffer, i2);
            return;
        }
        Log.m86433w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i);
    }

    @UiThread
    public void addEngineLifecycleListener(@NonNull FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(engineLifecycleListener);
    }

    @UiThread
    public void removeEngineLifecycleListener(@NonNull FlutterEngine.EngineLifecycleListener engineLifecycleListener) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(engineLifecycleListener);
    }

    private void onPreEngineRestart() {
        Iterator<FlutterEngine.EngineLifecycleListener> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreEngineRestart();
        }
    }

    @UiThread
    public void onDisplayOverlaySurface(int i, int i2, int i3, int i4, int i5) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        platformViewsController.onDisplayOverlaySurface(i, i2, i3, i4, i5);
    }

    @UiThread
    public void onBeginFrame() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        platformViewsController.onBeginFrame();
    }

    @UiThread
    public void onEndFrame() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        platformViewsController.onEndFrame();
    }

    @UiThread
    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        return platformViewsController.createOverlaySurface();
    }

    @UiThread
    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        platformViewsController.destroyOverlaySurfaces();
    }

    @UiThread
    public void onDisplayPlatformView(int i, int i2, int i3, int i4, int i5, int i6, int i7, FlutterMutatorsStack flutterMutatorsStack, int i8) {
        ensureRunningOnMainThread();
        PlatformViewsController platformViewsController = this.platformViewsController;
        if (platformViewsController == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        platformViewsController.onDisplayPlatformView(i, i2, i3, i4, i5, i6, i7, flutterMutatorsStack, i8);
    }

    @UiThread
    public ByteBuffer getImageByteBuffer() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetImageByteBuffer(this.nativeShellHolderId.longValue());
    }

    @UiThread
    public void destroyImageByteBuffer() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDestroyImageByteBuffer(this.nativeShellHolderId.longValue());
    }

    @UiThread
    public Bitmap getBitmap(boolean z) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue(), z);
    }

    @UiThread
    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void setOnFrameAvailableListener(@Nullable OnFrameAvailableListener onFrameAvailableListener) {
        this.mUpdateListener = onFrameAvailableListener;
    }

    @UiThread
    @VisibleForTesting
    public void onNewFrameAvailable() {
        OnFrameAvailableListener onFrameAvailableListener = this.mUpdateListener;
        if (onFrameAvailableListener != null) {
            onFrameAvailableListener.onFrameAvailable();
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }
}
