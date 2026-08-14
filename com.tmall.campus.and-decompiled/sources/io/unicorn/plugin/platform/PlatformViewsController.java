package io.unicorn.plugin.platform;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex_framework.p1469ui.UINodeRegistry;
import com.taobao.android.weex_framework.platform.SimpleComponentHolder;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import io.unicorn.embedding.android.AndroidTouchProcessor;
import io.unicorn.embedding.android.MotionEventTracker;
import io.unicorn.embedding.android.UnicornImageReaderView;
import io.unicorn.embedding.android.UnicornView;
import io.unicorn.embedding.engine.FlutterOverlaySurface;
import io.unicorn.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.unicorn.embedding.engine.mutatorsstack.UnicornMutatorView;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.script.UnicornExecutor;
import io.unicorn.embedding.engine.systemchannels.PlatformViewsChannel;
import io.unicorn.view.AccessibilityBridge;
import io.unicorn.view.TextureRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class PlatformViewsController implements PlatformViewsAccessibilityDelegate {
    private static final String TAG = "PlatformViewsController";
    private static final int TYPE_DESTROY = 5;
    private static final int TYPE_PAUSE = 3;
    private static final int TYPE_RESUME = 2;
    private static final int TYPE_START = 1;
    private static final int TYPE_STOP = 4;
    private AndroidTouchProcessor androidTouchProcessor;
    private Context context;
    private PlatformViewsChannel platformViewsChannel;
    private TextureRegistry textureRegistry;
    private UnicornView unicornView;
    private int nextOverlayLayerId = 0;
    private boolean flutterViewConvertedToImageView = false;
    private boolean viewAppearReissue = false;
    private final PlatformViewRegistryImpl registry = new PlatformViewRegistryImpl();
    private final AccessibilityEventsDelegate accessibilityEventsDelegate = new AccessibilityEventsDelegate();
    private final SparseArray<UnicornImageReaderView> overlayLayerViews = new SparseArray<>();
    private HashSet<Integer> currentFrameUsedOverlayLayerIds = new HashSet<>();
    private HashSet<Integer> currentFrameUsedPlatformViewIds = new HashSet<>();
    private final SparseArray<PlatformViewWrapper> viewWrappers = new SparseArray<>();
    private final SparseArray<PlatformView> platformViews = new SparseArray<>();
    private final HashMap<Class<? extends PlatformView>, SimpleComponentHolder> platformViewHolders = new HashMap<>();
    private final SparseArray<UnicornMutatorView> platformViewParent = new SparseArray<>();
    private final SparseArray<PlatformView> punchingOrOverlayViews = new SparseArray<>();
    private final SparseArray<Boolean> punchingOrOverlayModes = new SparseArray<>();
    private final MotionEventTracker motionEventTracker = MotionEventTracker.getInstance();
    private MethodInvokeExecutor invokeExecutor = new MethodInvokeExecutor(this);
    private boolean mIsFixMultipleActionCrash = WeexConfigUtil.getRawBoolSwitch("unicorn_fix_multiple_action", true, true);

    public enum PlatformViewsMode {
        TextureDisplay,
        HybridComposting,
        PunchingDisplay,
        OverlayDisplay
    }

    public enum UpdateType {
        UPDATE_TYPE_STYLES,
        UPDATE_TYPE_ATTRS,
        UPDATE_TYPE_EVENT
    }

    public static void preloadClass() {
    }

    private static boolean validateDirection(int i) {
        return i == 0 || i == 1;
    }

    public void onAttachedToJNI() {
    }

    @Override // io.unicorn.plugin.platform.PlatformViewsAccessibilityDelegate
    public boolean usesVirtualDisplay(int i) {
        return false;
    }

    public WeexValue CallUINodeMethod(int i, String str, WeexValue[] weexValueArr) {
        PlatformView platformView = this.platformViews.get(i);
        if (platformView == null) {
            platformView = this.punchingOrOverlayViews.get(i);
        }
        WeexValue weexValueCallUINodeMethod = null;
        if (platformView == null) {
            return null;
        }
        try {
            weexValueCallUINodeMethod = ((WeexPlatformView) platformView).CallUINodeMethod(str, weexValueArr);
        } catch (Exception e) {
            MUSLog.m78527e(TAG, e);
        }
        if ("scroll".equals(str)) {
            switchToPunchingIfNeeded(i);
        }
        return weexValueCallUINodeMethod;
    }

    public void switchToPunchingIfNeeded(int i) {
        PlatformViewWrapper platformViewWrapper = this.viewWrappers.get(i);
        if (platformViewWrapper == null || !platformViewWrapper.isCanAutoSwitch()) {
            return;
        }
        platformViewWrapper.switchToPunching();
    }

    public void switchToTextureIfNeeded(int i) {
        PlatformViewWrapper platformViewWrapper = this.viewWrappers.get(i);
        if (platformViewWrapper == null || !platformViewWrapper.isCanAutoSwitch()) {
            return;
        }
        platformViewWrapper.switchToTexture();
    }

    public void updatePlatformViewAttrs(int i, HashMap<String, String> map, int i2) {
        UpdateType updateType = UpdateType.values()[i2];
        PlatformView platformView = this.platformViews.get(i);
        if (platformView == null) {
            platformView = this.punchingOrOverlayViews.get(i);
        }
        if (platformView == null) {
            return;
        }
        try {
            if (platformView instanceof WeexPlatformView) {
                WeexPlatformView weexPlatformView = (WeexPlatformView) platformView;
                if (updateType == UpdateType.UPDATE_TYPE_ATTRS) {
                    weexPlatformView.onUpdateAttrs(map);
                    return;
                }
                if (updateType == UpdateType.UPDATE_TYPE_STYLES) {
                    weexPlatformView.onUpdateStyles(map);
                    return;
                }
                if (updateType == UpdateType.UPDATE_TYPE_EVENT) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if ("0".equals(entry.getValue())) {
                            weexPlatformView.onRemoveEvent(entry.getKey());
                        } else {
                            weexPlatformView.onAddEvent(entry.getKey());
                        }
                    }
                    return;
                }
                return;
            }
            if (updateType != UpdateType.UPDATE_TYPE_EVENT) {
                platformView.onUpdateAttrs(map);
            }
        } catch (Exception e) {
            MUSLog.m78527e(TAG, e);
        }
    }

    /* JADX INFO: renamed from: io.unicorn.plugin.platform.PlatformViewsController$2 */
    public static /* synthetic */ class C247532 {

        /* JADX INFO: renamed from: $SwitchMap$io$unicorn$plugin$platform$PlatformViewsController$PlatformViewsMode */
        static final /* synthetic */ int[] f78241x25d14207;

        static {
            int[] iArr = new int[PlatformViewsMode.values().length];
            f78241x25d14207 = iArr;
            try {
                iArr[PlatformViewsMode.TextureDisplay.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78241x25d14207[PlatformViewsMode.HybridComposting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f78241x25d14207[PlatformViewsMode.PunchingDisplay.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f78241x25d14207[PlatformViewsMode.OverlayDisplay.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public long createPlatformView(String str, int i, int i2, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        int i3 = C247532.f78241x25d14207[PlatformViewsMode.values()[i2].ordinal()];
        if (i3 == 1) {
            return createForTextureLayer(str, i, 0, map, map2, hashSet);
        }
        if (i3 == 2) {
            return createForPlatformViewLayer(str, i, 0, map, map2, hashSet);
        }
        if (i3 == 3) {
            return createPlatformViewOnPunchingDisplayMode(str, i, map, map2, hashSet);
        }
        if (i3 != 4) {
            return -1L;
        }
        return createPlatformViewOnOverylayMode(str, i, map, map2, hashSet);
    }

    public void disposePlatformView(int i, int i2) {
        PlatformViewsMode platformViewsMode = PlatformViewsMode.values()[i2];
        if (platformViewsMode == PlatformViewsMode.HybridComposting || platformViewsMode == PlatformViewsMode.TextureDisplay) {
            dispose(i);
        } else if (platformViewsMode == PlatformViewsMode.PunchingDisplay || platformViewsMode == PlatformViewsMode.OverlayDisplay) {
            disposePunchingOrOverlayDisplayMode(i);
        }
    }

    public void detachPlatformView(int i) {
        View view;
        PlatformView platformView = this.punchingOrOverlayViews.get(i);
        if (platformView == null || (view = platformView.getView()) == null || view.getParent() == null) {
            return;
        }
        ((View) view.getParent()).setVisibility(8);
    }

    public int resizePlatformView(int i, int i2, double d, double d2) {
        if (PlatformViewsMode.values()[i2] == PlatformViewsMode.TextureDisplay) {
            return resizeForTextureLayer(i, d, d2);
        }
        return 0;
    }

    private PlatformView createPlatformView(String str, int i, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        PlatformView platformViewCreate;
        PlatformViewFactory factory = this.registry.getFactory(str);
        SimpleComponentHolder simpleComponentHolder = null;
        if (factory != null) {
            platformViewCreate = factory.create(this.context, i);
            if (platformViewCreate == null) {
                HashMap<String, Object> map3 = new HashMap<>();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    map3.put(entry.getKey(), entry.getValue());
                }
                platformViewCreate = factory.create(this.context, i, str, map, map3, hashSet);
            }
        } else {
            platformViewCreate = null;
        }
        if (platformViewCreate == null) {
            simpleComponentHolder = UINodeRegistry.getPlatformViewHolder(str);
            if (simpleComponentHolder == null) {
                throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
            }
            Object objCreateInstance = simpleComponentHolder.createInstance(this.context, i);
            if (objCreateInstance != null && (objCreateInstance instanceof PlatformView)) {
                platformViewCreate = (PlatformView) objCreateInstance;
            }
        }
        if (platformViewCreate == null) {
            throw new IllegalStateException("Failed to create platform view: " + str);
        }
        if (platformViewCreate instanceof WeexPlatformView) {
            WeexPlatformView weexPlatformView = (WeexPlatformView) platformViewCreate;
            if (simpleComponentHolder == null) {
                if (this.platformViewHolders.containsKey(weexPlatformView.getClass())) {
                    simpleComponentHolder = this.platformViewHolders.get(weexPlatformView.getClass());
                } else {
                    simpleComponentHolder = new SimpleComponentHolder(weexPlatformView.getClass());
                    this.platformViewHolders.put((Class<? extends PlatformView>) weexPlatformView.getClass(), simpleComponentHolder);
                }
            }
            weexPlatformView.attach(simpleComponentHolder, this.invokeExecutor);
            weexPlatformView.bindData(map, map2, hashSet);
        }
        platformViewCreate.onFlutterViewAttached(this.unicornView);
        return platformViewCreate;
    }

    @TargetApi(19)
    public long createForPlatformViewLayer(String str, int i, int i2, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        ensureValidAndroidVersion(19);
        if (!validateDirection(i2)) {
            throw new IllegalStateException("Trying to create a view with unknown direction value: " + i2 + "(view id: " + i + ")");
        }
        PlatformView platformViewCreatePlatformView = createPlatformView(str, i, map, map2, hashSet);
        platformViewCreatePlatformView.getView().setLayoutDirection(i2);
        this.platformViews.put(i, platformViewCreatePlatformView);
        compensateResumeView(platformViewCreatePlatformView);
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    @TargetApi(23)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long createForTextureLayer(String str, int i, int i2, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        double d;
        double d2;
        double d3;
        boolean z;
        boolean z2;
        if (this.viewWrappers.get(i) != null) {
            throw new IllegalStateException("Trying to create an already created platform view, view id: " + i);
        }
        if (!validateDirection(i2)) {
            throw new IllegalStateException("Trying to create a view with unknown direction value: " + i2 + "(view id: " + i + ")");
        }
        if (this.textureRegistry == null) {
            throw new IllegalStateException("Texture registry is null. This means that platform views controller was detached, view id: " + i);
        }
        if (this.unicornView == null) {
            throw new IllegalStateException("Flutter view is null. This means the platform views controller doesn't have an attached view, view id: " + i);
        }
        PlatformView platformViewCreatePlatformView = createPlatformView(str, i, map, map2, hashSet);
        this.platformViews.put(i, platformViewCreatePlatformView);
        compensateResumeView(platformViewCreatePlatformView);
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = this.textureRegistry.createSurfaceTexture();
        PlatformViewWrapper platformViewWrapper = new PlatformViewWrapper(this.context, surfaceTextureEntryCreateSurfaceTexture);
        platformViewWrapper.setTouchProcessor(this.androidTouchProcessor);
        double d4 = 0.0d;
        try {
            if (map2.containsKey("l_width")) {
                d2 = Double.parseDouble(map2.get("l_width"));
                try {
                    map2.remove("l_width");
                } catch (Exception e) {
                    e = e;
                    d = 0.0d;
                    d3 = 0.0d;
                    z = false;
                    MUSLog.m78526e(TAG, "Illegal Argument", e);
                    z2 = z;
                    double d5 = d3;
                    double d6 = d4;
                    int physicalPixels = toPhysicalPixels(d2);
                    int physicalPixels2 = toPhysicalPixels(d5);
                    platformViewWrapper.setBufferSize(physicalPixels, physicalPixels2);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(physicalPixels, physicalPixels2);
                    int physicalPixels3 = toPhysicalPixels(d);
                    int physicalPixels4 = toPhysicalPixels(d6);
                    layoutParams.topMargin = physicalPixels3;
                    layoutParams.leftMargin = physicalPixels4;
                    platformViewWrapper.setLayoutParams(layoutParams);
                    platformViewWrapper.setLayoutDirection(i2);
                    View view = platformViewCreatePlatformView.getView();
                    view.setLayoutParams(new FrameLayout.LayoutParams(physicalPixels, physicalPixels2));
                    view.setImportantForAccessibility(4);
                    platformViewWrapper.addView(view);
                    platformViewWrapper.setAutoSwitchMode(z2);
                    if (!z2) {
                    }
                    this.viewWrappers.append(i, platformViewWrapper);
                    return surfaceTextureEntryCreateSurfaceTexture.mo86439id();
                }
            } else {
                d2 = 0.0d;
            }
            if (map2.containsKey("l_height")) {
                d3 = Double.parseDouble(map2.get("l_height"));
                try {
                    map2.remove("l_height");
                } catch (Exception e2) {
                    e = e2;
                    d = 0.0d;
                    z = false;
                    MUSLog.m78526e(TAG, "Illegal Argument", e);
                    z2 = z;
                    double d52 = d3;
                    double d62 = d4;
                    int physicalPixels5 = toPhysicalPixels(d2);
                    int physicalPixels22 = toPhysicalPixels(d52);
                    platformViewWrapper.setBufferSize(physicalPixels5, physicalPixels22);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(physicalPixels5, physicalPixels22);
                    int physicalPixels32 = toPhysicalPixels(d);
                    int physicalPixels42 = toPhysicalPixels(d62);
                    layoutParams2.topMargin = physicalPixels32;
                    layoutParams2.leftMargin = physicalPixels42;
                    platformViewWrapper.setLayoutParams(layoutParams2);
                    platformViewWrapper.setLayoutDirection(i2);
                    View view2 = platformViewCreatePlatformView.getView();
                    view2.setLayoutParams(new FrameLayout.LayoutParams(physicalPixels5, physicalPixels22));
                    view2.setImportantForAccessibility(4);
                    platformViewWrapper.addView(view2);
                    platformViewWrapper.setAutoSwitchMode(z2);
                    if (!z2) {
                    }
                    this.viewWrappers.append(i, platformViewWrapper);
                    return surfaceTextureEntryCreateSurfaceTexture.mo86439id();
                }
            } else {
                d3 = 0.0d;
            }
            if (map2.containsKey("l_top")) {
                d = Double.parseDouble(map2.get("l_top"));
                try {
                    map2.remove("l_top");
                } catch (Exception e3) {
                    e = e3;
                    z = false;
                    MUSLog.m78526e(TAG, "Illegal Argument", e);
                    z2 = z;
                    double d522 = d3;
                    double d622 = d4;
                    int physicalPixels52 = toPhysicalPixels(d2);
                    int physicalPixels222 = toPhysicalPixels(d522);
                    platformViewWrapper.setBufferSize(physicalPixels52, physicalPixels222);
                    FrameLayout.LayoutParams layoutParams22 = new FrameLayout.LayoutParams(physicalPixels52, physicalPixels222);
                    int physicalPixels322 = toPhysicalPixels(d);
                    int physicalPixels422 = toPhysicalPixels(d622);
                    layoutParams22.topMargin = physicalPixels322;
                    layoutParams22.leftMargin = physicalPixels422;
                    platformViewWrapper.setLayoutParams(layoutParams22);
                    platformViewWrapper.setLayoutDirection(i2);
                    View view22 = platformViewCreatePlatformView.getView();
                    view22.setLayoutParams(new FrameLayout.LayoutParams(physicalPixels52, physicalPixels222));
                    view22.setImportantForAccessibility(4);
                    platformViewWrapper.addView(view22);
                    platformViewWrapper.setAutoSwitchMode(z2);
                    if (!z2) {
                    }
                    this.viewWrappers.append(i, platformViewWrapper);
                    return surfaceTextureEntryCreateSurfaceTexture.mo86439id();
                }
            } else {
                d = 0.0d;
            }
            if (map2.containsKey("l_left")) {
                d4 = Double.parseDouble(map2.get("l_left"));
                map2.remove("l_left");
            }
            if (map2.containsKey("auto_switch")) {
                z = Boolean.parseBoolean(map2.get("auto_switch"));
                try {
                    map2.remove("auto_switch");
                } catch (Exception e4) {
                    e = e4;
                    MUSLog.m78526e(TAG, "Illegal Argument", e);
                }
            } else {
                z = false;
            }
        } catch (Exception e5) {
            e = e5;
            d = 0.0d;
            d2 = 0.0d;
            d3 = 0.0d;
        }
        z2 = z;
        double d5222 = d3;
        double d6222 = d4;
        int physicalPixels522 = toPhysicalPixels(d2);
        int physicalPixels2222 = toPhysicalPixels(d5222);
        platformViewWrapper.setBufferSize(physicalPixels522, physicalPixels2222);
        FrameLayout.LayoutParams layoutParams222 = new FrameLayout.LayoutParams(physicalPixels522, physicalPixels2222);
        int physicalPixels3222 = toPhysicalPixels(d);
        int physicalPixels4222 = toPhysicalPixels(d6222);
        layoutParams222.topMargin = physicalPixels3222;
        layoutParams222.leftMargin = physicalPixels4222;
        platformViewWrapper.setLayoutParams(layoutParams222);
        platformViewWrapper.setLayoutDirection(i2);
        View view222 = platformViewCreatePlatformView.getView();
        view222.setLayoutParams(new FrameLayout.LayoutParams(physicalPixels522, physicalPixels2222));
        view222.setImportantForAccessibility(4);
        platformViewWrapper.addView(view222);
        platformViewWrapper.setAutoSwitchMode(z2);
        if (!z2) {
            platformViewWrapper.setPlatformViewsChannel(i, this.platformViewsChannel);
            this.unicornView.addView(platformViewWrapper, 0);
        } else {
            this.unicornView.addView(platformViewWrapper);
        }
        this.viewWrappers.append(i, platformViewWrapper);
        return surfaceTextureEntryCreateSurfaceTexture.mo86439id();
    }

    public void dispose(int i) {
        PlatformView platformView = this.platformViews.get(i);
        if (platformView != null) {
            if (platformView instanceof WeexPlatformView) {
                this.platformViewHolders.remove(platformView.getClass());
            }
            ViewGroup viewGroup = (ViewGroup) platformView.getView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(platformView.getView());
            }
            this.platformViews.remove(i);
            platformView.dispose();
        }
        PlatformViewWrapper platformViewWrapper = this.viewWrappers.get(i);
        if (platformViewWrapper != null) {
            platformViewWrapper.release();
            platformViewWrapper.unsetOnDescendantFocusChangeListener();
            ViewGroup viewGroup2 = (ViewGroup) platformViewWrapper.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(platformViewWrapper);
            }
            this.viewWrappers.remove(i);
            return;
        }
        UnicornMutatorView unicornMutatorView = this.platformViewParent.get(i);
        if (unicornMutatorView != null) {
            unicornMutatorView.unsetOnDescendantFocusChangeListener();
            ViewGroup viewGroup3 = (ViewGroup) unicornMutatorView.getParent();
            if (viewGroup3 != null) {
                viewGroup3.removeView(unicornMutatorView);
            }
            this.platformViewParent.remove(i);
        }
    }

    public void offset(int i, double d, double d2) {
        PlatformViewWrapper platformViewWrapper = this.viewWrappers.get(i);
        if (platformViewWrapper == null) {
            Log.e(TAG, "Setting offset for unknown platform view with id: " + i);
            return;
        }
        int physicalPixels = toPhysicalPixels(d);
        int physicalPixels2 = toPhysicalPixels(d2);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) platformViewWrapper.getLayoutParams();
        layoutParams.topMargin = physicalPixels;
        layoutParams.leftMargin = physicalPixels2;
        platformViewWrapper.setLayoutParams(layoutParams);
    }

    public long createPlatformViewOnOverylayMode(String str, int i, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        PlatformView platformViewCreatePlatformView = createPlatformView(str, i, map, map2, hashSet);
        platformViewCreatePlatformView.onFlutterViewAttached(this.unicornView);
        this.punchingOrOverlayViews.put(i, platformViewCreatePlatformView);
        this.punchingOrOverlayModes.put(i, Boolean.FALSE);
        compensateResumeView(platformViewCreatePlatformView);
        return -1L;
    }

    public long createPlatformViewOnPunchingDisplayMode(String str, int i, HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        PlatformView platformViewCreatePlatformView = createPlatformView(str, i, map, map2, hashSet);
        platformViewCreatePlatformView.onFlutterViewAttached(this.unicornView);
        this.punchingOrOverlayViews.put(i, platformViewCreatePlatformView);
        this.punchingOrOverlayModes.put(i, Boolean.TRUE);
        compensateResumeView(platformViewCreatePlatformView);
        this.unicornView.setBackgroundColor(-1);
        return -1L;
    }

    public void disposePunchingOrOverlayDisplayMode(int i) {
        PlatformView platformView = this.punchingOrOverlayViews.get(i);
        if (platformView != null) {
            if (platformView instanceof WeexPlatformView) {
                this.platformViewHolders.remove(platformView.getClass());
            }
            ViewGroup viewGroup = (ViewGroup) platformView.getView().getParent();
            if (viewGroup != null) {
                viewGroup.removeView(platformView.getView());
            }
            this.punchingOrOverlayViews.remove(i);
            this.punchingOrOverlayModes.remove(i);
            platformView.dispose();
        }
        UnicornMutatorView unicornMutatorView = this.platformViewParent.get(i);
        if (unicornMutatorView != null) {
            ViewGroup viewGroup2 = (ViewGroup) unicornMutatorView.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(unicornMutatorView);
            }
            this.platformViewParent.remove(i);
        }
        if (this.unicornView == null || this.punchingOrOverlayViews.size() != 0) {
            return;
        }
        this.unicornView.setRenderSurfaceOpaque(true);
    }

    public int resizeForTextureLayer(int i, double d, double d2) {
        PlatformView platformView = this.platformViews.get(i);
        PlatformViewWrapper platformViewWrapper = this.viewWrappers.get(i);
        if (platformViewWrapper == null || platformView == null) {
            Log.e(TAG, "Resizing unknown platform view with id: " + i);
            return 0;
        }
        int physicalPixels = toPhysicalPixels(d);
        int physicalPixels2 = toPhysicalPixels(d2);
        if (physicalPixels > platformViewWrapper.getBufferWidth() || physicalPixels2 > platformViewWrapper.getBufferHeight()) {
            platformViewWrapper.setBufferSize(physicalPixels, physicalPixels2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) platformViewWrapper.getLayoutParams();
        layoutParams.width = physicalPixels;
        layoutParams.height = physicalPixels2;
        platformViewWrapper.setLayoutParams(layoutParams);
        View view = platformView.getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.width = physicalPixels;
            layoutParams2.height = physicalPixels2;
            view.setLayoutParams(layoutParams2);
        }
        return ((toLogicalPixels(platformViewWrapper.getBufferWidth()) & 65535) << 16) | (toLogicalPixels(platformViewWrapper.getBufferHeight()) & 65535);
    }

    public void onTouch(@NonNull PlatformViewsChannel.PlatformViewTouch platformViewTouch) {
        try {
            int i = platformViewTouch.viewId;
            float f = this.context.getResources().getDisplayMetrics().density;
            ensureValidAndroidVersion(20);
            if (this.platformViews.get(i) != null) {
                MotionEvent motionEvent = toMotionEvent(f, platformViewTouch, false);
                if (motionEvent == null) {
                    Log.e("PlatformView", "MotionEvent is null");
                    return;
                }
                View view = this.platformViews.get(platformViewTouch.viewId).getView();
                if (view != null) {
                    view.dispatchTouchEvent(motionEvent);
                    return;
                }
                return;
            }
            if (this.punchingOrOverlayViews.get(i) != null) {
                MotionEvent motionEvent2 = toMotionEvent(f, platformViewTouch, false);
                View view2 = this.punchingOrOverlayViews.get(platformViewTouch.viewId).getView();
                if (view2 != null) {
                    view2.dispatchTouchEvent(motionEvent2);
                    return;
                }
                return;
            }
            Log.e("PlatformView", "Sending touch to an unknown view with id:" + i);
        } catch (Exception e) {
            MUSLog.m78527e("PlatformView", e);
        }
    }

    @TargetApi(17)
    public void setDirection(int i, int i2) {
        if (!validateDirection(i2)) {
            throw new IllegalStateException("Trying to set unknown direction value: " + i2 + "(view id: " + i + ")");
        }
        if (this.platformViews.get(i) == null) {
            Log.e(TAG, "Setting direction to an unknown view with id: " + i);
            return;
        }
        ensureValidAndroidVersion(20);
        this.platformViews.get(i).getView().setLayoutDirection(i2);
    }

    public void clearFocus(int i) {
        PlatformView platformView = this.platformViews.get(i);
        if (platformView == null) {
            Log.e(TAG, "Clearing focus on an unknown view with id: " + i);
            return;
        }
        platformView.getView().clearFocus();
    }

    private void ensureValidAndroidVersion(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= i) {
            return;
        }
        throw new IllegalStateException("Trying to use platform views with API " + i2 + ", required API level is: " + i);
    }

    @VisibleForTesting
    public MotionEvent toMotionEvent(float f, PlatformViewsChannel.PlatformViewTouch platformViewTouch, boolean z) {
        MotionEvent motionEventPop = this.motionEventTracker.pop(MotionEventTracker.MotionEventId.from(platformViewTouch.motionEventId));
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) parsePointerPropertiesList(platformViewTouch.rawPointerPropertiesList, platformViewTouch.pointerCount).toArray(new MotionEvent.PointerProperties[platformViewTouch.pointerCount]);
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) parsePointerCoordsList(platformViewTouch.rawPointerCoords, f, platformViewTouch.pointerCount).toArray(new MotionEvent.PointerCoords[platformViewTouch.pointerCount]);
        if (!z && motionEventPop != null) {
            return MotionEvent.obtain(motionEventPop.getDownTime(), motionEventPop.getEventTime(), this.mIsFixMultipleActionCrash ? platformViewTouch.action : motionEventPop.getAction(), platformViewTouch.pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEventPop.getMetaState(), motionEventPop.getButtonState(), motionEventPop.getXPrecision(), motionEventPop.getYPrecision(), motionEventPop.getDeviceId(), motionEventPop.getEdgeFlags(), motionEventPop.getSource(), motionEventPop.getFlags());
        }
        return MotionEvent.obtain(platformViewTouch.downTime.longValue(), platformViewTouch.eventTime.longValue(), platformViewTouch.action, platformViewTouch.pointerCount, pointerPropertiesArr, pointerCoordsArr, platformViewTouch.metaState, platformViewTouch.buttonState, platformViewTouch.xPrecision, platformViewTouch.yPrecision, platformViewTouch.deviceId, platformViewTouch.edgeFlags, platformViewTouch.source, platformViewTouch.flags);
    }

    public void setWeexInstance(WeexInstance weexInstance) {
        this.invokeExecutor.setWeexInstance(weexInstance);
    }

    public void attach(Context context, TextureRegistry textureRegistry, @NonNull UnicornExecutor unicornExecutor) {
        if (this.context != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        this.context = context;
        this.textureRegistry = textureRegistry;
        PlatformViewsChannel platformViewsChannel = new PlatformViewsChannel(unicornExecutor);
        this.platformViewsChannel = platformViewsChannel;
        this.invokeExecutor.setPlatformViewsChannel(platformViewsChannel);
    }

    @UiThread
    public void detach() {
        this.invokeExecutor.setPlatformViewsChannel(null);
        PlatformViewsChannel platformViewsChannel = this.platformViewsChannel;
        if (platformViewsChannel != null) {
            platformViewsChannel.setPlatformViewsHandler(null);
            this.platformViewsChannel = null;
        }
        destroyOverlaySurfaces();
        this.context = null;
        this.textureRegistry = null;
    }

    public void attachToView(@NonNull UnicornView unicornView) {
        this.unicornView = unicornView;
        for (int i = 0; i < this.platformViews.size(); i++) {
            this.platformViews.valueAt(i).onFlutterViewAttached(this.unicornView);
        }
    }

    public void detachFromView() {
        for (int i = 0; i < this.platformViews.size(); i++) {
            this.platformViews.get(this.platformViews.keyAt(i)).onFlutterViewDetached();
        }
        for (int i2 = 0; i2 < this.punchingOrOverlayViews.size(); i2++) {
            this.punchingOrOverlayViews.get(this.punchingOrOverlayViews.keyAt(i2)).onFlutterViewDetached();
        }
        destroyOverlaySurfaces();
        removeOverlaySurfaces();
        flushAllViews();
        this.unicornView = null;
        this.flutterViewConvertedToImageView = false;
    }

    @Override // io.unicorn.plugin.platform.PlatformViewsAccessibilityDelegate
    public void attachAccessibilityBridge(@NonNull AccessibilityBridge accessibilityBridge) {
        this.accessibilityEventsDelegate.setAccessibilityBridge(accessibilityBridge);
    }

    @Override // io.unicorn.plugin.platform.PlatformViewsAccessibilityDelegate
    public void detachAccessibilityBridge() {
        this.accessibilityEventsDelegate.setAccessibilityBridge(null);
    }

    public PlatformViewRegistry getRegistry() {
        return this.registry;
    }

    public void onDetachedFromJNI() {
        flushAllViews();
    }

    public void onPreEngineRestart() {
        flushAllViews();
    }

    public PlatformView getEmbeddedViewById(int i) {
        PlatformView platformView = this.platformViews.get(i);
        return platformView == null ? this.punchingOrOverlayViews.get(i) : platformView;
    }

    @Override // io.unicorn.plugin.platform.PlatformViewsAccessibilityDelegate
    public View getPlatformViewById(int i) {
        PlatformView platformView = this.platformViews.get(i);
        if (platformView == null) {
            platformView = this.punchingOrOverlayViews.get(i);
        }
        if (platformView == null) {
            return null;
        }
        return platformView.getView();
    }

    private static List<MotionEvent.PointerProperties> parsePointerPropertiesList(Object obj, int i) {
        int[] iArr = (int[]) obj;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            int i3 = i2 * 2;
            pointerProperties.id = iArr[i3];
            pointerProperties.toolType = iArr[i3 + 1];
            arrayList.add(pointerProperties);
        }
        return arrayList;
    }

    private static MotionEvent.PointerProperties parsePointerProperties(Object obj) {
        List list = (List) obj;
        MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
        pointerProperties.id = ((Integer) list.get(0)).intValue();
        pointerProperties.toolType = ((Integer) list.get(1)).intValue();
        return pointerProperties;
    }

    private static List<MotionEvent.PointerCoords> parsePointerCoordsList(Object obj, float f, int i) {
        double[] dArr = (double[]) obj;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            int i3 = i2 * 9;
            pointerCoords.orientation = (float) dArr[i3];
            pointerCoords.pressure = (float) dArr[i3 + 1];
            pointerCoords.size = (float) dArr[i3 + 2];
            pointerCoords.toolMajor = ((float) dArr[i3 + 3]) * f;
            pointerCoords.toolMinor = ((float) dArr[i3 + 4]) * f;
            pointerCoords.touchMajor = ((float) dArr[i3 + 5]) * f;
            pointerCoords.touchMinor = ((float) dArr[i3 + 6]) * f;
            pointerCoords.x = ((float) dArr[i3 + 7]) * f;
            pointerCoords.y = ((float) dArr[i3 + 8]) * f;
            arrayList.add(pointerCoords);
        }
        return arrayList;
    }

    private static MotionEvent.PointerCoords parsePointerCoords(Object obj, float f) {
        List list = (List) obj;
        MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
        pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
        pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
        pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
        pointerCoords.toolMajor = ((float) ((Double) list.get(3)).doubleValue()) * f;
        pointerCoords.toolMinor = ((float) ((Double) list.get(4)).doubleValue()) * f;
        pointerCoords.touchMajor = ((float) ((Double) list.get(5)).doubleValue()) * f;
        pointerCoords.touchMinor = ((float) ((Double) list.get(6)).doubleValue()) * f;
        pointerCoords.x = ((float) ((Double) list.get(7)).doubleValue()) * f;
        pointerCoords.y = ((float) ((Double) list.get(8)).doubleValue()) * f;
        return pointerCoords;
    }

    private float getDisplayDensity() {
        return this.context.getResources().getDisplayMetrics().density;
    }

    private int toPhysicalPixels(double d) {
        return (int) Math.round(d * ((double) getDisplayDensity()));
    }

    private int toLogicalPixels(double d) {
        return (int) Math.round(d / ((double) getDisplayDensity()));
    }

    private void flushAllViews() {
        while (this.platformViews.size() > 0) {
            dispose(this.platformViews.keyAt(0));
        }
        while (this.punchingOrOverlayViews.size() > 0) {
            disposePunchingOrOverlayDisplayMode(this.punchingOrOverlayViews.keyAt(0));
        }
    }

    private void initializeRootImageViewIfNeeded() {
        if (this.flutterViewConvertedToImageView) {
            return;
        }
        this.unicornView.convertToImageView();
        this.flutterViewConvertedToImageView = true;
    }

    @VisibleForTesting
    public void initializePlatformViewIfNeeded(int i) {
        PlatformView platformView = this.platformViews.get(i);
        if (platformView == null) {
            throw new IllegalStateException("Platform view hasn't been initialized from the platform view channel.");
        }
        if (this.platformViewParent.get(i) != null) {
            return;
        }
        if (platformView.getView() == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (platformView.getView().getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        Context context = this.context;
        UnicornMutatorView unicornMutatorView = new UnicornMutatorView(context, context.getResources().getDisplayMetrics().density, this.androidTouchProcessor);
        this.platformViewParent.put(i, unicornMutatorView);
        unicornMutatorView.addView(platformView.getView());
        this.unicornView.addView(unicornMutatorView);
    }

    public void initializePunchingOrOverlayPlatformViewIfNeeded(int i) {
        PlatformView platformView = this.punchingOrOverlayViews.get(i);
        if (platformView == null) {
            throw new IllegalStateException("Platform view hasn't been initialized from the platform view channel.");
        }
        if (this.platformViewParent.get(i) != null) {
            return;
        }
        if (platformView.getView() == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (platformView.getView().getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        Context context = this.context;
        UnicornMutatorView unicornMutatorView = new UnicornMutatorView(context, context.getResources().getDisplayMetrics().density, this.androidTouchProcessor);
        this.platformViewParent.put(i, unicornMutatorView);
        unicornMutatorView.addView(platformView.getView());
        if (this.punchingOrOverlayModes.get(i).booleanValue()) {
            int childCount = this.unicornView.getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                if (this.unicornView.getChildAt(i3) instanceof UnicornMutatorView) {
                    i2++;
                }
            }
            this.unicornView.addView(unicornMutatorView, i2);
            return;
        }
        this.unicornView.addView(unicornMutatorView);
    }

    public void attachToFlutterRenderer(FlutterRenderer flutterRenderer) {
        this.androidTouchProcessor = new AndroidTouchProcessor(flutterRenderer, true);
    }

    public void onDisplayPlatformView(int i, int i2, int i3, int i4, int i5, int i6, int i7, FlutterMutatorsStack flutterMutatorsStack, int i8) {
        PlatformView platformView = this.platformViews.get(i);
        if (platformView == null) {
            PlatformView platformView2 = this.punchingOrOverlayViews.get(i);
            if (platformView2 != null) {
                UnicornView unicornView = this.unicornView;
                if (unicornView != null) {
                    unicornView.setRenderSurfaceOpaque(false);
                }
                initializePunchingOrOverlayPlatformViewIfNeeded(i);
                UnicornMutatorView unicornMutatorView = this.platformViewParent.get(i);
                unicornMutatorView.readyToDisplay(flutterMutatorsStack, i2, i3, i4, i5);
                unicornMutatorView.setVisibility(0);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i7);
                View view = platformView2.getView();
                if (view != null) {
                    view.setLayoutParams(layoutParams);
                    view.bringToFront();
                }
                if (i8 > 0) {
                    this.currentFrameUsedPlatformViewIds.add(Integer.valueOf(i));
                    return;
                }
                return;
            }
            return;
        }
        PlatformViewWrapper platformViewWrapper = this.viewWrappers.get(i);
        if (platformViewWrapper != null) {
            platformViewWrapper.tryToFinishToTexture(i8);
            platformViewWrapper.readyToDisplay(flutterMutatorsStack, i2, i3, i4, i5);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i6, i7);
            View view2 = platformView.getView();
            if (view2 != null) {
                view2.setLayoutParams(layoutParams2);
                view2.bringToFront();
                return;
            }
            return;
        }
        initializeRootImageViewIfNeeded();
        initializePlatformViewIfNeeded(i);
        UnicornMutatorView unicornMutatorView2 = this.platformViewParent.get(i);
        unicornMutatorView2.readyToDisplay(flutterMutatorsStack, i2, i3, i4, i5);
        unicornMutatorView2.setVisibility(0);
        unicornMutatorView2.bringToFront();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i6, i7);
        View view3 = this.platformViews.get(i).getView();
        if (view3 != null) {
            view3.setLayoutParams(layoutParams3);
            view3.bringToFront();
        }
        this.currentFrameUsedPlatformViewIds.add(Integer.valueOf(i));
    }

    public void onDisplayOverlaySurface(int i, int i2, int i3, int i4, int i5) {
        if (this.overlayLayerViews.get(i) == null) {
            throw new IllegalStateException("The overlay surface (id:" + i + ") doesn't exist");
        }
        initializeRootImageViewIfNeeded();
        UnicornImageReaderView unicornImageReaderView = this.overlayLayerViews.get(i);
        if (unicornImageReaderView.getParent() == null) {
            this.unicornView.addView(unicornImageReaderView);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i4, i5);
        layoutParams.leftMargin = i2;
        layoutParams.topMargin = i3;
        unicornImageReaderView.setLayoutParams(layoutParams);
        unicornImageReaderView.setVisibility(0);
        unicornImageReaderView.bringToFront();
        this.currentFrameUsedOverlayLayerIds.add(Integer.valueOf(i));
    }

    public void onBeginFrame() {
        this.currentFrameUsedOverlayLayerIds.clear();
        this.currentFrameUsedPlatformViewIds.clear();
    }

    public void onEndFrame() {
        boolean z = false;
        if (this.flutterViewConvertedToImageView && this.currentFrameUsedPlatformViewIds.isEmpty()) {
            this.flutterViewConvertedToImageView = false;
            this.unicornView.revertImageView(new Runnable() { // from class: io.unicorn.plugin.platform.PlatformViewsController.1
                @Override // java.lang.Runnable
                public void run() {
                    PlatformViewsController.this.finishFrame(false);
                }
            });
        } else {
            if (this.flutterViewConvertedToImageView && this.unicornView.acquireLatestImageViewFrame()) {
                z = true;
            }
            finishFrame(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishFrame(boolean z) {
        for (int i = 0; i < this.overlayLayerViews.size(); i++) {
            int iKeyAt = this.overlayLayerViews.keyAt(i);
            UnicornImageReaderView unicornImageReaderViewValueAt = this.overlayLayerViews.valueAt(i);
            if (this.currentFrameUsedOverlayLayerIds.contains(Integer.valueOf(iKeyAt))) {
                this.unicornView.attachOverlaySurfaceToRender(unicornImageReaderViewValueAt);
                z &= unicornImageReaderViewValueAt.acquireLatestImage();
            } else {
                if (!this.flutterViewConvertedToImageView) {
                    unicornImageReaderViewValueAt.detachFromRenderer();
                }
                unicornImageReaderViewValueAt.setVisibility(8);
            }
        }
        for (int i2 = 0; i2 < this.platformViewParent.size(); i2++) {
            int iKeyAt2 = this.platformViewParent.keyAt(i2);
            UnicornMutatorView unicornMutatorView = this.platformViewParent.get(iKeyAt2);
            boolean z2 = this.punchingOrOverlayViews.get(iKeyAt2) != null && this.punchingOrOverlayModes.get(iKeyAt2, Boolean.FALSE).booleanValue();
            if ((z || z2) && this.currentFrameUsedPlatformViewIds.contains(Integer.valueOf(iKeyAt2))) {
                unicornMutatorView.setVisibility(0);
            } else {
                unicornMutatorView.setVisibility(8);
            }
        }
    }

    @TargetApi(19)
    @VisibleForTesting
    public FlutterOverlaySurface createOverlaySurface(@NonNull UnicornImageReaderView unicornImageReaderView) {
        int i = this.nextOverlayLayerId;
        this.nextOverlayLayerId = i + 1;
        this.overlayLayerViews.put(i, unicornImageReaderView);
        return new FlutterOverlaySurface(i, unicornImageReaderView.getSurface());
    }

    @TargetApi(19)
    public FlutterOverlaySurface createOverlaySurface() {
        return createOverlaySurface(new UnicornImageReaderView(this.unicornView.getContext(), this.unicornView.getWidth(), this.unicornView.getHeight(), UnicornImageReaderView.SurfaceKind.overlay));
    }

    public void destroyOverlaySurfaces() {
        for (int i = 0; i < this.overlayLayerViews.size(); i++) {
            UnicornImageReaderView unicornImageReaderViewValueAt = this.overlayLayerViews.valueAt(i);
            unicornImageReaderViewValueAt.detachFromRenderer();
            unicornImageReaderViewValueAt.closeImageReader();
        }
    }

    private void removeOverlaySurfaces() {
        if (this.unicornView == null) {
            Log.e(TAG, "removeOverlaySurfaces called while flutter view is null");
            return;
        }
        for (int i = 0; i < this.overlayLayerViews.size(); i++) {
            this.unicornView.removeView(this.overlayLayerViews.valueAt(i));
        }
        this.overlayLayerViews.clear();
    }

    public void invalidate() {
        for (int i = 0; i < this.viewWrappers.size(); i++) {
            this.viewWrappers.valueAt(i).invalidateSurface();
        }
    }

    public void onActivityStart() {
        onActivityLifeCycle(1);
        for (int i = 0; i < this.viewWrappers.size(); i++) {
            this.viewWrappers.valueAt(i).viewInvalidate();
        }
    }

    public void onActivityPause() {
        this.viewAppearReissue = false;
        onActivityLifeCycle(3);
    }

    public void onActivityResume() {
        this.viewAppearReissue = true;
        onActivityLifeCycle(2);
    }

    public void onActivityStop() {
        onActivityLifeCycle(4);
    }

    public void onActivityDestroy() {
        onActivityLifeCycle(5);
    }

    private void onActivityLifeCycle(int i) {
        for (int i2 = 0; i2 < this.platformViews.size(); i2++) {
            platformViewLifeCycle(this.platformViews.valueAt(i2), i);
        }
        for (int i3 = 0; i3 < this.punchingOrOverlayViews.size(); i3++) {
            platformViewLifeCycle(this.punchingOrOverlayViews.valueAt(i3), i);
        }
    }

    private void platformViewLifeCycle(PlatformView platformView, int i) {
        if (i == 1) {
            platformView.onActivityStart();
            return;
        }
        if (i == 2) {
            platformView.onActivityResume();
            return;
        }
        if (i == 3) {
            platformView.onActivityPause();
        } else if (i == 4) {
            platformView.onActivityStop();
        } else {
            if (i != 5) {
                return;
            }
            platformView.onActivityDestroy();
        }
    }

    private void compensateResumeView(PlatformView platformView) {
        if (this.viewAppearReissue) {
            platformViewLifeCycle(platformView, 1);
            platformViewLifeCycle(platformView, 2);
        }
    }
}
