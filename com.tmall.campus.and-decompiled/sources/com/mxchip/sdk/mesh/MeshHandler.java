package com.mxchip.sdk.mesh;

import android.os.Handler;
import android.os.HandlerThread;
import com.mxchip.sdk.mesh.MeshHandler;
import com.mxchip.sdk.mesh.bean.MeshMsgSender;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R'\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R'\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001a0\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006!"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/MeshHandler;", "", "", "method", "", "removeRunnable", "(Ljava/lang/String;)V", "Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "meshMsgSender", "addRunnable", "(Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;)V", "meshMsgSenderKey", "getMeshMsgSender", "(Ljava/lang/String;)Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/HandlerThread;", "", "requestMaps$delegate", "Lkotlin/Lazy;", "getRequestMaps", "()Ljava/util/Map;", "requestMaps", "Lcom/mxchip/sdk/mesh/MeshHandler$TimeOutRunnable;", "runnableMaps$delegate", "getRunnableMaps", "runnableMaps", "<init>", "()V", "TimeOutRunnable", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class MeshHandler {

    @NotNull
    public static final MeshHandler INSTANCE = new MeshHandler();

    @NotNull
    public static final HandlerThread handlerThread;

    @NotNull
    public static Handler mHandler;

    /* JADX INFO: renamed from: requestMaps$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy requestMaps;

    /* JADX INFO: renamed from: runnableMaps$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy runnableMaps;

    static {
        HandlerThread handlerThread2 = new HandlerThread("BLEMeshModule");
        handlerThread = handlerThread2;
        requestMaps = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, MeshMsgSender>>() { // from class: com.mxchip.sdk.mesh.MeshHandler$requestMaps$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, MeshMsgSender> invoke() {
                return new LinkedHashMap();
            }
        });
        runnableMaps = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, TimeOutRunnable>>() { // from class: com.mxchip.sdk.mesh.MeshHandler$runnableMaps$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, MeshHandler.TimeOutRunnable> invoke() {
                return new LinkedHashMap();
            }
        });
        handlerThread2.start();
        mHandler = new Handler(handlerThread2.getLooper());
    }

    public final Map<String, MeshMsgSender> getRequestMaps() {
        return (Map) requestMaps.getValue();
    }

    public final Map<String, TimeOutRunnable> getRunnableMaps() {
        return (Map) runnableMaps.getValue();
    }

    public final synchronized void removeRunnable(@NotNull String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        getRequestMaps().remove(method);
        TimeOutRunnable timeOutRunnable = getRunnableMaps().get(method);
        if (timeOutRunnable != null) {
            mHandler.removeCallbacks(timeOutRunnable);
            timeOutRunnable.getMeshMsgSender().setRetry(false);
            INSTANCE.getRunnableMaps().remove(timeOutRunnable.getMeshMsgSender().getKey());
            MeshLogger.info("MeshHandler", "remove callback key: " + method);
        }
    }

    public final synchronized void addRunnable(@NotNull MeshMsgSender meshMsgSender) {
        Intrinsics.checkNotNullParameter(meshMsgSender, "meshMsgSender");
        if (meshMsgSender.getCallback() == null) {
            return;
        }
        removeRunnable(meshMsgSender.getKey());
        getRequestMaps().put(meshMsgSender.getKey(), meshMsgSender);
        if (meshMsgSender.getIsTimeout()) {
            TimeOutRunnable timeOutRunnable = new TimeOutRunnable(meshMsgSender);
            getRunnableMaps().put(meshMsgSender.getKey(), timeOutRunnable);
            mHandler.postDelayed(timeOutRunnable, meshMsgSender.getTimeoutMillis());
            MeshLogger.info("MeshHandler", "add callback key: " + meshMsgSender.getKey());
        }
    }

    @Nullable
    public final MeshMsgSender getMeshMsgSender(@NotNull String meshMsgSenderKey) {
        Intrinsics.checkNotNullParameter(meshMsgSenderKey, "meshMsgSenderKey");
        return getRequestMaps().get(meshMsgSenderKey);
    }

    /* JADX INFO: compiled from: MeshHandler.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/MeshHandler$TimeOutRunnable;", "Ljava/lang/Runnable;", "", "run", "()V", "Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "meshMsgSender", "Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "getMeshMsgSender", "()Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;", "setMeshMsgSender", "(Lcom/mxchip/sdk/mesh/bean/MeshMsgSender;)V", "<init>", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
    public static final class TimeOutRunnable implements Runnable {

        @NotNull
        public MeshMsgSender meshMsgSender;

        public TimeOutRunnable(@NotNull MeshMsgSender meshMsgSender) {
            Intrinsics.checkNotNullParameter(meshMsgSender, "meshMsgSender");
            this.meshMsgSender = meshMsgSender;
        }

        @NotNull
        public final MeshMsgSender getMeshMsgSender() {
            return this.meshMsgSender;
        }

        @Override // java.lang.Runnable
        public void run() {
            Function2<MeshState, Map<String, ? extends Object>, Unit> callback;
            if (!this.meshMsgSender.getIsRetry()) {
                MeshLogger.error("MeshHandler", "mesh timeout key: " + this.meshMsgSender.getKey());
                MeshHandler meshHandler = MeshHandler.INSTANCE;
                MeshMsgSender meshMsgSender = (MeshMsgSender) meshHandler.getRequestMaps().get(this.meshMsgSender.getKey());
                if (meshMsgSender != null && (callback = meshMsgSender.getCallback()) != null) {
                    callback.mo86887invoke(MeshState.TIME_OUT, null);
                }
                if (this.meshMsgSender.getIsAutoRemoveCallback()) {
                    meshHandler.removeRunnable(this.meshMsgSender.getKey());
                    return;
                }
                return;
            }
            MeshLogger.warn("MeshHandler", "mesh retry key: " + this.meshMsgSender.getKey());
            MXMesh.sendMessage$lib_mesh_release$default(MXMesh.INSTANCE, this.meshMsgSender.getKey(), this.meshMsgSender.getDst(), this.meshMsgSender.getMessage(), null, false, false, 0L, false, false, 496, null);
            this.meshMsgSender.setRetry(false);
            MeshHandler.mHandler.postDelayed(this, this.meshMsgSender.getTimeoutMillis());
        }
    }
}
