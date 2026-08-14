package com.tmall.campus.mesh;

import android.os.Handler;
import android.os.Looper;
import com.mxchip.scanner.MxScan;
import com.mxchip.scanner.bean.MxBluetoothDevice;
import com.mxchip.scanner.callback.MxScanListener;
import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.mesh.constant.MeshLightStatistics;
import com.tmall.campus.utils.BaseMapper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshProxyHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010\u000fJ\u001b\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u0006J\r\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u000fR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/mesh/MeshProxyHelper;", "", "Lkotlin/Function0;", "", "listener", "addDisconnectListener", "(Lkotlin/jvm/functions/Function0;)V", "removeDisconnectListener", "Lcom/tmall/campus/mesh/ProxyConnectCallback;", "callback", "scanAndConnectProxy", "(Lcom/tmall/campus/mesh/ProxyConnectCallback;)V", "onDeviceFound", "startScanProxy", "stopScanProxy", "()V", "registerConnectStateCallback", "disconnect", "", "isConnected", "()Z", "startScanTimeout", "cancelScanTimeout", "startConnectTimeout", "cancelConnectTimeout", "Lcom/mxchip/scanner/callback/MxScanListener;", "scanProxyListener", "Lcom/mxchip/scanner/callback/MxScanListener;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "scanTimeoutRunnable", "Ljava/lang/Runnable;", "connectTimeoutRunnable", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "disconnectListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMeshProxyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshProxyHelper.kt\ncom/tmall/campus/mesh/MeshProxyHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
public final class MeshProxyHelper {

    @Nullable
    public static Runnable connectTimeoutRunnable;

    @Nullable
    public static MxScanListener scanProxyListener;

    @Nullable
    public static Runnable scanTimeoutRunnable;

    @NotNull
    public static final MeshProxyHelper INSTANCE = new MeshProxyHelper();

    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    @NotNull
    public static final MeshErrorMapper errorMapper = new MeshErrorMapper();

    @NotNull
    public static final CopyOnWriteArrayList<Function0<Unit>> disconnectListeners = new CopyOnWriteArrayList<>();

    public final void addDisconnectListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        disconnectListeners.add(listener);
    }

    public final void removeDisconnectListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        disconnectListeners.remove(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tmall.campus.mesh.MeshProxyHelper$scanAndConnectProxy$wrappedCallback$1, com.tmall.campus.mesh.ProxyConnectCallback] */
    public final void scanAndConnectProxy(@NotNull final ProxyConnectCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ?? r0 = new ProxyConnectCallback() { // from class: com.tmall.campus.mesh.MeshProxyHelper$scanAndConnectProxy$wrappedCallback$1
            @Override // com.tmall.campus.mesh.ProxyConnectCallback
            public void onConnected() {
                MeshProxyHelper.INSTANCE.cancelConnectTimeout();
                callback.onConnected();
            }

            @Override // com.tmall.campus.mesh.ProxyConnectCallback
            public void onDisconnected(@NotNull MeshError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MeshProxyHelper.INSTANCE.cancelConnectTimeout();
                callback.onDisconnected(error);
            }

            @Override // com.tmall.campus.mesh.ProxyConnectCallback
            public void onScanTimeout() {
                MeshProxyHelper.INSTANCE.cancelConnectTimeout();
                callback.onScanTimeout();
            }

            @Override // com.tmall.campus.mesh.ProxyConnectCallback
            public void onConnectTimeout() {
                callback.onConnectTimeout();
            }
        };
        registerConnectStateCallback(r0);
        startScanProxy(new Function0<Unit>() { // from class: com.tmall.campus.mesh.MeshProxyHelper.scanAndConnectProxy.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MeshProxyHelper.INSTANCE.startConnectTimeout(r0);
            }
        });
        startScanTimeout(r0);
    }

    public final void startScanTimeout(final ProxyConnectCallback callback) {
        cancelScanTimeout();
        Runnable runnable = new Runnable() { // from class: com.tmall.campus.mesh.MeshProxyHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MeshProxyHelper.startScanTimeout$lambda$0(callback);
            }
        };
        scanTimeoutRunnable = runnable;
        mainHandler.postDelayed(runnable, MeshLightStatistics.INSTANCE.getMESH_SCAN_TIME_OUT());
    }

    public static final void startScanTimeout$lambda$0(ProxyConnectCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Logger.w$default(Logger.INSTANCE, "MeshProxyHelper", "代理节点扫描超时，" + MeshLightStatistics.INSTANCE.getMESH_SCAN_TIME_OUT() + "ms 内未发现设备", null, 4, null);
        INSTANCE.stopScanProxy();
        callback.onScanTimeout();
    }

    public final void cancelScanTimeout() {
        Runnable runnable = scanTimeoutRunnable;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        scanTimeoutRunnable = null;
    }

    public final void startConnectTimeout(final ProxyConnectCallback callback) {
        cancelConnectTimeout();
        Runnable runnable = new Runnable() { // from class: com.tmall.campus.mesh.MeshProxyHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MeshProxyHelper.startConnectTimeout$lambda$2(callback);
            }
        };
        connectTimeoutRunnable = runnable;
        mainHandler.postDelayed(runnable, MeshLightStatistics.INSTANCE.getCONNECT_TIMEOUT_MS());
    }

    public static final void startConnectTimeout$lambda$2(ProxyConnectCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        MeshLogger.INSTANCE.report("connect", 6020, false, "连接断开", "error=连接超时");
        INSTANCE.stopScanProxy();
        MXMesh.disConnect$default(MXMesh.INSTANCE, null, 1, null);
        callback.onConnectTimeout();
    }

    public final void cancelConnectTimeout() {
        Runnable runnable = connectTimeoutRunnable;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        connectTimeoutRunnable = null;
    }

    public final void startScanProxy(@Nullable final Function0<Unit> onDeviceFound) {
        MeshInitHelper.INSTANCE.checkScanNetworkKeyId();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        MxScanListener mxScanListener = new MxScanListener() { // from class: com.tmall.campus.mesh.MeshProxyHelper.startScanProxy.1
            @Override // com.mxchip.scanner.callback.MxScanListener
            public void onScanResultReceived(@NotNull MxBluetoothDevice mxBluetoothDevice) {
                Intrinsics.checkNotNullParameter(mxBluetoothDevice, "mxBluetoothDevice");
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.element) {
                    return;
                }
                booleanRef2.element = true;
                Logger logger = Logger.INSTANCE;
                Logger.d$default(logger, "MeshProxyHelper", "扫描到代理节点:", null, 4, null);
                Logger.d$default(logger, "MeshProxyHelper", "  - 名称: " + mxBluetoothDevice.getName(), null, 4, null);
                Logger.d$default(logger, "MeshProxyHelper", "  - 地址: " + mxBluetoothDevice.getAddress(), null, 4, null);
                Logger.d$default(logger, "MeshProxyHelper", "  - UUID: " + mxBluetoothDevice.getUuid(), null, 4, null);
                MeshProxyHelper.INSTANCE.cancelScanTimeout();
                MxScan.INSTANCE.stopScan();
                Logger.d$default(logger, "MeshProxyHelper", "onScanResultReceived: 开始连接代理", null, 4, null);
                MXMesh.INSTANCE.connectProxy(mxBluetoothDevice.getDevice());
                Function0<Unit> function0 = onDeviceFound;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        scanProxyListener = mxScanListener;
        MxScan.INSTANCE.addScanDataListener(mxScanListener);
        MxScan mxScan = MxScan.INSTANCE;
        mxScan.startScan(CollectionsKt__CollectionsJVMKt.listOf(mxScan.getSERVICE_MESH_PROXY()));
        Logger.d$default(Logger.INSTANCE, "MeshProxyHelper", "开始扫描代理节点", null, 4, null);
    }

    public final void stopScanProxy() {
        MxScan mxScan = MxScan.INSTANCE;
        mxScan.stopScan();
        MxScanListener mxScanListener = scanProxyListener;
        if (mxScanListener != null) {
            mxScan.removeScanDataListener(mxScanListener);
        }
        scanProxyListener = null;
        Logger.d$default(Logger.INSTANCE, "MeshProxyHelper", "停止扫描代理节点", null, 4, null);
    }

    public final void registerConnectStateCallback(@NotNull final ProxyConnectCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MXMesh.INSTANCE.setMeshConnectStateCallback(new Function1<MeshState, Unit>() { // from class: com.tmall.campus.mesh.MeshProxyHelper.registerConnectStateCallback.1

            /* JADX INFO: renamed from: com.tmall.campus.mesh.MeshProxyHelper$registerConnectStateCallback$1$WhenMappings */
            /* JADX INFO: compiled from: MeshProxyHelper.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MeshState.values().length];
                    try {
                        iArr[MeshState.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[MeshState.DISCONNECTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
                invoke2(meshState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState connectState) {
                Intrinsics.checkNotNullParameter(connectState, "connectState");
                int i = WhenMappings.$EnumSwitchMapping$0[connectState.ordinal()];
                if (i == 1) {
                    MeshLogger.INSTANCE.report("connect", 6020, true, "连接成功");
                    MeshUtils.INSTANCE.subscribeProxyGroups(callback);
                    return;
                }
                if (i == 2) {
                    MeshLogger.INSTANCE.report("connect", 6020, false, "连接断开");
                    callback.onDisconnected((MeshError) BaseMapper.transform$default(MeshProxyHelper.errorMapper, connectState, 0, 2, null));
                    Iterator it = MeshProxyHelper.disconnectListeners.iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    return;
                }
                Logger.d$default(Logger.INSTANCE, "MeshProxyHelper", "未处理的连接状态: " + connectState.getMsg(), null, 4, null);
            }
        });
    }

    public final void disconnect() {
        MxScan.INSTANCE.stopScan();
        MXMesh.disConnect$default(MXMesh.INSTANCE, null, 1, null);
    }

    public final boolean isConnected() {
        return MXMesh.INSTANCE.isConnected();
    }
}
