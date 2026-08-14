package com.tmall.campus.scancode.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanCallback;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.BQCScanResult;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.alipay.mobile.bqcscanservice.Constants;
import com.alipay.mobile.bqcscanservice.MPaasScanService;
import com.alipay.mobile.bqcscanservice.impl.MPaasScanServiceImpl;
import com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo;
import com.alipay.mobile.mascanengine.MaScanCallback;
import com.alipay.mobile.mascanengine.MaScanResult;
import com.alipay.mobile.mascanengine.MultiMaScanResult;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.scancode.R$id;
import com.tmall.campus.scancode.R$layout;
import com.tmall.campus.scancode.ScanEngine;
import com.tmall.campus.scancode.ScanExecutor;
import com.tmall.campus.scancode.ScanHandler;
import com.tmall.campus.scancode.util.ZoomOperator;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CameraView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u0002:\u0002\u0083\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b}\u0010\u0007B\u001c\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u007f\u001a\u0004\u0018\u00010~¢\u0006\u0005\b}\u0010\u0080\u0001B%\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u007f\u001a\u0004\u0018\u00010~\u0012\u0007\u0010\u0081\u0001\u001a\u00020*¢\u0006\u0005\b}\u0010\u0082\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ'\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\tJ\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\tJ\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\tJ\u0019\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\tJ\u0015\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u000f¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0002052\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0005¢\u0006\u0004\b8\u0010\tJ\r\u00109\u001a\u00020\u0005¢\u0006\u0004\b9\u0010\tJ\r\u0010:\u001a\u00020\u0005¢\u0006\u0004\b:\u0010\tR\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010_\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010`\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010^R\u0016\u0010e\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010^R\u0016\u0010i\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010^R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010fR\u0016\u0010j\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010k\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010hR\u001b\u0010p\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010U\u001a\u0004\bn\u0010oR0\u0010r\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0005\u0018\u00010q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010x\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010^\u001a\u0004\bx\u0010\u0014\"\u0004\by\u00100R\u0014\u0010{\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006\u0084\u0001"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/CameraView;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/scancode/ScanHandler$ScanResultCallbackProducer;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "init", "(Landroid/content/Context;)V", "initView", "()V", "configPreviewAndRecognitionEngine", "Lcom/tmall/campus/scancode/widget/ScanType;", "scanType", "Lcom/alipay/mobile/bqcscanservice/BQCCameraParam$MaEngineType;", "engineType", "", "firstAutoStarted", "setScanType", "(Lcom/tmall/campus/scancode/widget/ScanType;Lcom/alipay/mobile/bqcscanservice/BQCCameraParam$MaEngineType;Z)V", "isSkiaGlOpen", "()Z", "autoStartScan", "startPreview", "realStopPreview", "restartScan", "", "", "", "initCameraControlParams", "()Ljava/util/Map;", "resumeInner", "initScanRect", "Lcom/alipay/mobile/bqcscanservice/BQCScanResult;", "multiMaScanResult", "setScanResult", "(Lcom/alipay/mobile/bqcscanservice/BQCScanResult;)V", "type", "scanResult", "onScanResult", "(Ljava/lang/String;Ljava/lang/String;)V", "startDelayRunnable", "cancelDelayRunnable", "", Constants.EXT_INFO_KEY_ZOOM, "setZoom", "(I)V", DAttrConstant.VIEW_EVENT_FLAG, "setTorch", "(Z)V", "", "interval", "updateInterval", "(J)V", "Lcom/alipay/mobile/bqcscanservice/BQCScanEngine$EngineCallback;", "makeScanResultCallback", "(Lcom/tmall/campus/scancode/widget/ScanType;)Lcom/alipay/mobile/bqcscanservice/BQCScanEngine$EngineCallback;", "onResume", MessageID.onPause, MessageID.onDestroy, "Landroid/view/View;", "rootViewGroup", "Landroid/view/View;", "Lcom/tmall/campus/scancode/widget/APTextureView;", "textureView", "Lcom/tmall/campus/scancode/widget/APTextureView;", "Landroid/view/SurfaceView;", "surfaceView", "Landroid/view/SurfaceView;", "Lcom/alipay/mobile/bqcscanservice/MPaasScanService;", "bqcScanService", "Lcom/alipay/mobile/bqcscanservice/MPaasScanService;", "Lcom/alipay/mobile/bqcscanservice/CameraHandler;", "cameraScanHandler", "Lcom/alipay/mobile/bqcscanservice/CameraHandler;", "Lcom/tmall/campus/scancode/ScanHandler;", "scanHandler", "Lcom/tmall/campus/scancode/ScanHandler;", "Landroid/view/SurfaceHolder;", "mSurfaceHolder", "Landroid/view/SurfaceHolder;", "Lcom/tmall/campus/scancode/util/ZoomOperator;", "autoZoomOperator", "Lcom/tmall/campus/scancode/util/ZoomOperator;", "Lcom/tmall/campus/scancode/widget/ScanRectCalculator;", "rectCalculator$delegate", "Lkotlin/Lazy;", "getRectCalculator", "()Lcom/tmall/campus/scancode/widget/ScanRectCalculator;", "rectCalculator", "mScanType", "Lcom/tmall/campus/scancode/widget/ScanType;", "mEngineType", "Lcom/alipay/mobile/bqcscanservice/BQCCameraParam$MaEngineType;", "mUseNewSurface", "Z", "bqcServiceSetup", "scanSuccess", "Landroid/graphics/Rect;", "scanRect", "Landroid/graphics/Rect;", "albumRecognizing", "postcode", "J", "pauseOrResume", "I", "isTorchOn", "scanWidth", "scanHeight", "Landroid/os/Handler;", "mHandler$delegate", "getMHandler", "()Landroid/os/Handler;", "mHandler", "Lkotlin/Function1;", "onScanResultListener", "Lkotlin/jvm/functions/Function1;", "getOnScanResultListener", "()Lkotlin/jvm/functions/Function1;", "setOnScanResultListener", "(Lkotlin/jvm/functions/Function1;)V", "isDestroyed", "setDestroyed", "Lcom/alipay/mobile/bqcscanservice/BQCScanCallback;", "bqcCallback", "Lcom/alipay/mobile/bqcscanservice/BQCScanCallback;", "<init>", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCameraView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraView.kt\ncom/tmall/campus/scancode/widget/CameraView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n1#2:452\n*E\n"})
public final class CameraView extends FrameLayout implements ScanHandler.ScanResultCallbackProducer {
    public boolean albumRecognizing;
    public ZoomOperator autoZoomOperator;

    @NotNull
    public final BQCScanCallback bqcCallback;
    public MPaasScanService bqcScanService;
    public boolean bqcServiceSetup;
    public CameraHandler cameraScanHandler;
    public boolean firstAutoStarted;
    public long interval;
    public boolean isDestroyed;
    public boolean isTorchOn;

    @NotNull
    public BQCCameraParam.MaEngineType mEngineType;

    /* JADX INFO: renamed from: mHandler$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mHandler;

    @NotNull
    public ScanType mScanType;

    @Nullable
    public SurfaceHolder mSurfaceHolder;
    public boolean mUseNewSurface;

    @Nullable
    public Function1<? super String, Unit> onScanResultListener;
    public int pauseOrResume;
    public long postcode;

    /* JADX INFO: renamed from: rectCalculator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rectCalculator;
    public View rootViewGroup;
    public ScanHandler scanHandler;
    public int scanHeight;

    @Nullable
    public Rect scanRect;
    public boolean scanSuccess;
    public int scanWidth;
    public SurfaceView surfaceView;
    public APTextureView textureView;

    private final ScanRectCalculator getRectCalculator() {
        return (ScanRectCalculator) this.rectCalculator.getValue();
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler.getValue();
    }

    @Nullable
    public final Function1<String, Unit> getOnScanResultListener() {
        return this.onScanResultListener;
    }

    public final void setOnScanResultListener(@Nullable Function1<? super String, Unit> function1) {
        this.onScanResultListener = function1;
    }

    /* JADX INFO: renamed from: isDestroyed, reason: from getter */
    public final boolean getIsDestroyed() {
        return this.isDestroyed;
    }

    public final void setDestroyed(boolean z) {
        this.isDestroyed = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rectCalculator = LazyKt__LazyJVMKt.lazy(new Function0<ScanRectCalculator>() { // from class: com.tmall.campus.scancode.widget.CameraView$rectCalculator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ScanRectCalculator invoke() {
                return new ScanRectCalculator();
            }
        });
        this.mScanType = ScanType.SCAN_MA;
        this.mEngineType = BQCCameraParam.MaEngineType.DEFAULT;
        this.postcode = -1L;
        this.interval = 2000L;
        this.mHandler = LazyKt__LazyJVMKt.lazy(new Function0<Handler>() { // from class: com.tmall.campus.scancode.widget.CameraView$mHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.bqcCallback = new CameraView$bqcCallback$1(this);
        init(context);
    }

    private final void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_camera, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootViewGroup = viewInflate;
        this.mUseNewSurface = isSkiaGlOpen();
        ScanExecutor.open();
        this.autoZoomOperator = new ZoomOperator(this);
        MPaasScanServiceImpl mPaasScanServiceImpl = new MPaasScanServiceImpl();
        this.bqcScanService = mPaasScanServiceImpl;
        MPaasScanService mPaasScanService = null;
        mPaasScanServiceImpl.serviceInit(null);
        HashMap map = new HashMap();
        map.put(BQCCameraParam.ServicePropertyParam.USE_NEW_SURFACE, this.mUseNewSurface ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO);
        MPaasScanService mPaasScanService2 = this.bqcScanService;
        if (mPaasScanService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService2 = null;
        }
        mPaasScanService2.setServiceParameters(map);
        MPaasScanService mPaasScanService3 = this.bqcScanService;
        if (mPaasScanService3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService3 = null;
        }
        CameraHandler cameraHandler = mPaasScanService3.getCameraHandler();
        Intrinsics.checkNotNullExpressionValue(cameraHandler, "getCameraHandler(...)");
        this.cameraScanHandler = cameraHandler;
        ScanHandler scanHandler = new ScanHandler();
        this.scanHandler = scanHandler;
        MPaasScanService mPaasScanService4 = this.bqcScanService;
        if (mPaasScanService4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
        } else {
            mPaasScanService = mPaasScanService4;
        }
        scanHandler.setBqcScanService(mPaasScanService);
        initView();
    }

    private final void initView() {
        APTextureView aPTextureView = null;
        SurfaceView surfaceView = null;
        if (this.mUseNewSurface) {
            View view = this.rootViewGroup;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootViewGroup");
                view = null;
            }
            View viewFindViewById = view.findViewById(R$id.surfaceView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            SurfaceView surfaceView2 = (SurfaceView) viewFindViewById;
            this.surfaceView = surfaceView2;
            if (surfaceView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                surfaceView2 = null;
            }
            surfaceView2.setVisibility(0);
            SurfaceView surfaceView3 = this.surfaceView;
            if (surfaceView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            } else {
                surfaceView = surfaceView3;
            }
            SurfaceHolder holder = surfaceView.getHolder();
            if (holder != null) {
                holder.addCallback(new SurfaceHolder.Callback() { // from class: com.tmall.campus.scancode.widget.CameraView.initView.1
                    @Override // android.view.SurfaceHolder.Callback
                    public void surfaceChanged(@NotNull SurfaceHolder holder2, int format, int width, int height) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public void surfaceCreated(@NotNull SurfaceHolder holder2) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        CameraView.this.mSurfaceHolder = holder2;
                        CameraView.this.configPreviewAndRecognitionEngine();
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public void surfaceDestroyed(@NotNull SurfaceHolder holder2) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        CameraView.this.mSurfaceHolder = null;
                    }
                });
            }
        } else {
            View view2 = this.rootViewGroup;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootViewGroup");
                view2 = null;
            }
            View viewFindViewById2 = view2.findViewById(R$id.textureView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            APTextureView aPTextureView2 = (APTextureView) viewFindViewById2;
            this.textureView = aPTextureView2;
            if (aPTextureView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
            } else {
                aPTextureView = aPTextureView2;
            }
            aPTextureView.setVisibility(0);
        }
        configPreviewAndRecognitionEngine();
    }

    public final void setZoom(int zoom) {
        MPaasScanService mPaasScanService = this.bqcScanService;
        if (mPaasScanService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService = null;
        }
        mPaasScanService.setZoom(zoom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configPreviewAndRecognitionEngine() {
        ScanHandler scanHandler = null;
        if (!this.mUseNewSurface) {
            if (this.bqcServiceSetup) {
                MPaasScanService mPaasScanService = this.bqcScanService;
                if (mPaasScanService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
                    mPaasScanService = null;
                }
                APTextureView aPTextureView = this.textureView;
                if (aPTextureView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textureView");
                    aPTextureView = null;
                }
                mPaasScanService.setDisplay(aPTextureView);
                CameraHandler cameraHandler = this.cameraScanHandler;
                if (cameraHandler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cameraScanHandler");
                    cameraHandler = null;
                }
                cameraHandler.onSurfaceViewAvailable();
                ScanHandler scanHandler2 = this.scanHandler;
                if (scanHandler2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
                } else {
                    scanHandler = scanHandler2;
                }
                scanHandler.registerAllEngine();
                setScanType(this.mScanType, this.mEngineType, true);
                return;
            }
            return;
        }
        if (!this.bqcServiceSetup || this.mSurfaceHolder == null) {
            return;
        }
        MPaasScanService mPaasScanService2 = this.bqcScanService;
        if (mPaasScanService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService2 = null;
        }
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            surfaceView = null;
        }
        mPaasScanService2.setDisplay(surfaceView);
        CameraHandler cameraHandler2 = this.cameraScanHandler;
        if (cameraHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraScanHandler");
            cameraHandler2 = null;
        }
        cameraHandler2.onSurfaceViewAvailable();
        ScanHandler scanHandler3 = this.scanHandler;
        if (scanHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
        } else {
            scanHandler = scanHandler3;
        }
        scanHandler.registerAllEngine();
        setScanType(this.mScanType, this.mEngineType, true);
    }

    private final void setScanType(ScanType scanType, BQCCameraParam.MaEngineType engineType, boolean firstAutoStarted) {
        if (firstAutoStarted || this.mScanType != scanType) {
            ScanHandler scanHandler = this.scanHandler;
            ScanHandler scanHandler2 = null;
            if (scanHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
                scanHandler = null;
            }
            scanHandler.disableScan();
            this.mScanType = scanType;
            this.mEngineType = engineType;
            ScanHandler scanHandler3 = this.scanHandler;
            if (scanHandler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
                scanHandler3 = null;
            }
            scanHandler3.setScanType(this.mScanType, this.mEngineType);
            if (this.albumRecognizing || this.scanSuccess) {
                return;
            }
            ScanHandler scanHandler4 = this.scanHandler;
            if (scanHandler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            } else {
                scanHandler2 = scanHandler4;
            }
            scanHandler2.enableScan();
        }
    }

    @SuppressLint({"PrivateApi"})
    public final boolean isSkiaGlOpen() {
        String str = null;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "debug.hwui.renderer");
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            str = (String) objInvoke;
        } catch (ClassNotFoundException unused) {
            Log.e("skiaGlUsedDetect", "ClassNotFoundException error");
        } catch (IllegalAccessException unused2) {
            Log.e("skiaGlUsedDetect", "IllegalAccessException error");
        } catch (NoSuchMethodException unused3) {
            Log.e("skiaGlUsedDetect", "NoSuchMethodException error");
        } catch (InvocationTargetException unused4) {
            Log.e("skiaGlUsedDetect", "InvocationTargetException error");
        }
        return !TextUtils.isEmpty(str) && TextUtils.equals(str, "skiagl");
    }

    private final void autoStartScan() {
        post(new Runnable() { // from class: com.tmall.campus.scancode.widget.CameraView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CameraView.autoStartScan$lambda$0(this.f$0);
            }
        });
    }

    public static final void autoStartScan$lambda$0(CameraView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Point point = new Point(this$0.getWidth(), this$0.getHeight());
        MPaasScanService mPaasScanService = this$0.bqcScanService;
        ScanHandler scanHandler = null;
        if (mPaasScanService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService = null;
        }
        mPaasScanService.setScanRegion(this$0.scanRect, point);
        CameraHandler cameraHandler = this$0.cameraScanHandler;
        if (cameraHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraScanHandler");
            cameraHandler = null;
        }
        cameraHandler.init(this$0.getContext(), this$0.bqcCallback);
        ScanHandler scanHandler2 = this$0.scanHandler;
        if (scanHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
        } else {
            scanHandler = scanHandler2;
        }
        scanHandler.setContext(this$0.getContext(), this$0);
        this$0.startPreview();
    }

    private final void startPreview() {
        Map<String, Object> mapInitCameraControlParams = initCameraControlParams();
        mapInitCameraControlParams.put(BQCCameraParam.ConfigParam.KEY_SUPPORT_FRAME_CALLBACK, BQCCameraParam.VALUE_YES);
        CameraHandler cameraHandler = this.cameraScanHandler;
        MPaasScanService mPaasScanService = null;
        if (cameraHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraScanHandler");
            cameraHandler = null;
        }
        cameraHandler.configAndOpenCamera(mapInitCameraControlParams);
        if (this.albumRecognizing) {
            return;
        }
        MPaasScanService mPaasScanService2 = this.bqcScanService;
        if (mPaasScanService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
        } else {
            mPaasScanService = mPaasScanService2;
        }
        mPaasScanService.setScanEnable(true);
    }

    private final void realStopPreview() {
        Log.i("CameraView", "Real stop preview called ! ");
        CameraHandler cameraHandler = this.cameraScanHandler;
        ScanHandler scanHandler = null;
        if (cameraHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraScanHandler");
            cameraHandler = null;
        }
        cameraHandler.closeCamera();
        ScanHandler scanHandler2 = this.scanHandler;
        if (scanHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
        } else {
            scanHandler = scanHandler2;
        }
        scanHandler.disableScan();
    }

    private final void restartScan() {
        ScanHandler scanHandler = this.scanHandler;
        if (scanHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            scanHandler = null;
        }
        scanHandler.enableScan();
        this.scanSuccess = false;
    }

    public final void setTorch(boolean on) {
        this.isTorchOn = on;
        MPaasScanService mPaasScanService = this.bqcScanService;
        if (mPaasScanService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService = null;
        }
        mPaasScanService.setTorch(on);
    }

    public final void updateInterval(long interval) {
        this.interval = interval;
    }

    private final Map<String, Object> initCameraControlParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(BQCCameraParam.ConfigParam.KEY_SUPPORT_PICTURE_SIZE, BQCCameraParam.VALUE_NO);
        linkedHashMap.put(BQCCameraParam.ConfigParam.KEY_ENABLE_COMPATIBLE, BQCCameraParam.VALUE_NO);
        linkedHashMap.get(BQCCameraParam.ConfigParam.KEY_STOP_CANCEL_FOCUS);
        linkedHashMap.put(BQCCameraParam.ConfigParam.KEY_MERGE_CAMERA_PARAM, ",,,,yes,,yes,c_picture,,");
        return linkedHashMap;
    }

    private final void resumeInner() {
        if (this.firstAutoStarted || this.scanSuccess) {
            return;
        }
        try {
            autoStartScan();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initScanRect() {
        int width;
        int height;
        MPaasScanService mPaasScanService = null;
        if (!this.mUseNewSurface) {
            APTextureView aPTextureView = this.textureView;
            if (aPTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                aPTextureView = null;
            }
            width = aPTextureView.getWidth();
            APTextureView aPTextureView2 = this.textureView;
            if (aPTextureView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                aPTextureView2 = null;
            }
            height = aPTextureView2.getHeight();
        } else {
            SurfaceView surfaceView = this.surfaceView;
            if (surfaceView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                surfaceView = null;
            }
            width = surfaceView.getWidth();
            SurfaceView surfaceView2 = this.surfaceView;
            if (surfaceView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                surfaceView2 = null;
            }
            height = surfaceView2.getHeight();
        }
        int i = width;
        int i2 = height;
        if (this.scanRect == null) {
            int i3 = this.scanWidth;
            int i4 = i3 > 0 ? i3 : i;
            int i5 = this.scanHeight;
            int i6 = i5 > 0 ? i5 : i2;
            int i7 = (i - i4) / 2;
            int i8 = (i2 - i6) / 2;
            ScanRectCalculator rectCalculator = getRectCalculator();
            MPaasScanService mPaasScanService2 = this.bqcScanService;
            if (mPaasScanService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
                mPaasScanService2 = null;
            }
            this.scanRect = rectCalculator.getScanRect(mPaasScanService2.getCamera(), i, i2, i7, i8, i4, i6);
        }
        MPaasScanService mPaasScanService3 = this.bqcScanService;
        if (mPaasScanService3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService3 = null;
        }
        mPaasScanService3.setScanRegion(this.scanRect);
        Rect scanRegion = getRectCalculator().getScanRegion();
        if (scanRegion != null) {
            MPaasScanService mPaasScanService4 = this.bqcScanService;
            if (mPaasScanService4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            } else {
                mPaasScanService = mPaasScanService4;
            }
            mPaasScanService.setFocusArea(scanRegion);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.scancode.widget.CameraView$makeScanResultCallback$1 */
    /* JADX INFO: compiled from: CameraView.kt */
    @Metadata(m86442d1 = {"\u0000/\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m86443d2 = {"com/tmall/campus/scancode/widget/CameraView$makeScanResultCallback$1", "", "Lcom/alipay/mobile/mascanengine/MultiMaScanResult;", "maScanResult", "", "onResultMa", "(Lcom/alipay/mobile/mascanengine/MultiMaScanResult;)V", "", "v", "onGetMaProportion", "(F)V", "", "i", "onGetMaProportionAndSource", "(FI)V", "onGetAvgGray", "(I)V", "onGetRecognizeStage", "globalStd", "localStd", "", "whetherBlur", "onGetWhetherFrameBlur", "(FFZ)V", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class C228291 implements MaScanCallback, IOnMaSDKDecodeInfo {
        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetAvgGray(int i) {
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetMaProportion(float v) {
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetMaProportionAndSource(float v, int i) {
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetRecognizeStage(int i) {
        }

        @Override // com.alipay.mobile.mascanengine.IOnMaSDKDecodeInfo
        public void onGetWhetherFrameBlur(float globalStd, float localStd, boolean whetherBlur) {
        }

        public C228291() {
        }

        @Override // com.alipay.mobile.mascanengine.MaScanCallback
        public void onResultMa(@NotNull MultiMaScanResult maScanResult) {
            Intrinsics.checkNotNullParameter(maScanResult, "maScanResult");
            if (CameraView.this.getIsDestroyed()) {
                return;
            }
            CameraView.this.scanSuccess = true;
            ScanHandler scanHandler = CameraView.this.scanHandler;
            ScanHandler scanHandler2 = null;
            if (scanHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
                scanHandler = null;
            }
            scanHandler.disableScan();
            ScanHandler scanHandler3 = CameraView.this.scanHandler;
            if (scanHandler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            } else {
                scanHandler2 = scanHandler3;
            }
            scanHandler2.shootSound();
            CameraView.this.setScanResult(maScanResult);
        }
    }

    @Override // com.tmall.campus.scancode.ScanHandler.ScanResultCallbackProducer
    @NotNull
    public BQCScanEngine.EngineCallback makeScanResultCallback(@Nullable ScanType type) {
        C228291 c228291 = type == ScanType.SCAN_MA ? new C228291() : null;
        Intrinsics.checkNotNull(c228291);
        return c228291;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:7:0x0014, B:10:0x001b, B:14:0x002c, B:16:0x002f, B:20:0x0044, B:22:0x0048), top: B:27:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setScanResult(BQCScanResult multiMaScanResult) {
        String text;
        MPaasScanService mPaasScanService = this.bqcScanService;
        if (mPaasScanService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService = null;
        }
        mPaasScanService.setTorch(false);
        String string = "UNKNOWN";
        String str = "";
        if (multiMaScanResult != null) {
            try {
                if (multiMaScanResult instanceof MultiMaScanResult) {
                    MaScanResult[] maScanResults = ((MultiMaScanResult) multiMaScanResult).maScanResults;
                    Intrinsics.checkNotNullExpressionValue(maScanResults, "maScanResults");
                    if (!(maScanResults.length == 0)) {
                        MaScanResult maScanResult = ((MultiMaScanResult) multiMaScanResult).maScanResults[0];
                        string = maScanResult.type.toString();
                        text = maScanResult.text;
                        Intrinsics.checkNotNullExpressionValue(text, "text");
                    } else if (multiMaScanResult instanceof MaScanResult) {
                        string = ((MaScanResult) multiMaScanResult).type.toString();
                        text = ((MaScanResult) multiMaScanResult).text;
                        Intrinsics.checkNotNullExpressionValue(text, "text");
                    }
                    str = text;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        onScanResult(string, str);
    }

    private final void onScanResult(final String type, final String scanResult) {
        Log.d("CameraView", "onScanResult: " + scanResult);
        post(new Runnable() { // from class: com.tmall.campus.scancode.widget.CameraView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CameraView.onScanResult$lambda$2(type, scanResult, this);
            }
        });
    }

    public static final void onScanResult$lambda$2(String type, String scanResult, CameraView this$0) {
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(scanResult, "$scanResult");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ScanEngine.getOnScanResultListener();
        Function1<? super String, Unit> function1 = this$0.onScanResultListener;
        if (function1 != null) {
            function1.invoke(scanResult);
        }
        this$0.startDelayRunnable();
    }

    public static final void startDelayRunnable$lambda$3(CameraView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.restartScan();
    }

    public final void startDelayRunnable() {
        getMHandler().postDelayed(new Runnable() { // from class: com.tmall.campus.scancode.widget.CameraView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CameraView.startDelayRunnable$lambda$3(this.f$0);
            }
        }, this.interval);
    }

    public final void cancelDelayRunnable() {
        getMHandler().removeCallbacksAndMessages(null);
    }

    public final void onResume() {
        this.pauseOrResume = 1;
        restartScan();
        resumeInner();
        Logger.d$default(Logger.INSTANCE, "CameraView", "onResume", null, 4, null);
    }

    public final void onPause() {
        this.pauseOrResume = -1;
        this.firstAutoStarted = false;
        ScanHandler scanHandler = this.scanHandler;
        ScanHandler scanHandler2 = null;
        if (scanHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            scanHandler = null;
        }
        scanHandler.disableScan();
        realStopPreview();
        CameraHandler cameraHandler = this.cameraScanHandler;
        if (cameraHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraScanHandler");
            cameraHandler = null;
        }
        cameraHandler.release(this.postcode);
        ScanHandler scanHandler3 = this.scanHandler;
        if (scanHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
        } else {
            scanHandler2 = scanHandler3;
        }
        scanHandler2.reset();
        cancelDelayRunnable();
        Logger.d$default(Logger.INSTANCE, "CameraView", MessageID.onPause, null, 4, null);
    }

    public final void onDestroy() {
        this.isDestroyed = true;
        ScanHandler scanHandler = this.scanHandler;
        ZoomOperator zoomOperator = null;
        if (scanHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            scanHandler = null;
        }
        scanHandler.disableScan();
        ScanHandler scanHandler2 = this.scanHandler;
        if (scanHandler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            scanHandler2 = null;
        }
        scanHandler2.removeContext();
        ScanHandler scanHandler3 = this.scanHandler;
        if (scanHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanHandler");
            scanHandler3 = null;
        }
        scanHandler3.destroy();
        MPaasScanService mPaasScanService = this.bqcScanService;
        if (mPaasScanService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bqcScanService");
            mPaasScanService = null;
        }
        mPaasScanService.serviceOut(null);
        cancelDelayRunnable();
        ZoomOperator zoomOperator2 = this.autoZoomOperator;
        if (zoomOperator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoZoomOperator");
        } else {
            zoomOperator = zoomOperator2;
        }
        zoomOperator.detachCameraView();
        ScanExecutor.close();
        Logger.d$default(Logger.INSTANCE, "CameraView", MessageID.onDestroy, null, 4, null);
    }
}
