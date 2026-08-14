package com.tmall.campus.mesh;

import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DeviceProvisionHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<anonymous>", "", "state", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
final class DeviceProvisionHelper$ensureNetworkKeyExists$1 extends Lambda implements Function1<MeshState, Unit> {
    final /* synthetic */ Function2<Boolean, String, Unit> $callback;
    final /* synthetic */ String $networkKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DeviceProvisionHelper$ensureNetworkKeyExists$1(String str, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$networkKey = str;
        this.$callback = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MeshState meshState) {
        invoke2(meshState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull MeshState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == MeshState.SUCCESS) {
            MXMesh.INSTANCE.setUseNetworkKey(this.$networkKey);
            Logger.d$default(Logger.INSTANCE, "MeshProvisionHelper", "NetworkKey 创建并设置成功: " + this.$networkKey, null, 4, null);
            Function2<Boolean, String, Unit> function2 = this.$callback;
            if (function2 != null) {
                function2.mo86887invoke(Boolean.TRUE, "NetworkKey created successfully");
                return;
            }
            return;
        }
        Logger.e$default(Logger.INSTANCE, "MeshProvisionHelper", "NetworkKey 创建失败: " + state.getMsg(), null, 4, null);
        Function2<Boolean, String, Unit> function22 = this.$callback;
        if (function22 != null) {
            function22.mo86887invoke(Boolean.FALSE, state.getMsg());
        }
    }
}
