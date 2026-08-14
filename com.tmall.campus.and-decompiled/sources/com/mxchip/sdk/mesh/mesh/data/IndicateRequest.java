package com.mxchip.sdk.mesh.mesh.data;

import com.mobile.auth.gatewayauth.Constant;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IndicateRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/data/IndicateRequest;", "Lcom/mxchip/sdk/mesh/mesh/data/IRequest;", Constant.API_PARAMS_KEY_ENABLE, "", "serviceUUID", "Ljava/util/UUID;", "indicateUUID", "(ZLjava/util/UUID;Ljava/util/UUID;)V", "getIndicateUUID", "()Ljava/util/UUID;", "()Z", "getServiceUUID", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0}, m86447xi = 48)
public final class IndicateRequest implements IRequest {

    @NotNull
    public final UUID indicateUUID;
    public final boolean isEnable;

    @NotNull
    public final UUID serviceUUID;

    public IndicateRequest(boolean z, @NotNull UUID serviceUUID, @NotNull UUID indicateUUID) {
        Intrinsics.checkNotNullParameter(serviceUUID, "serviceUUID");
        Intrinsics.checkNotNullParameter(indicateUUID, "indicateUUID");
        this.isEnable = z;
        this.serviceUUID = serviceUUID;
        this.indicateUUID = indicateUUID;
    }

    /* JADX INFO: renamed from: isEnable, reason: from getter */
    public final boolean getIsEnable() {
        return this.isEnable;
    }

    @NotNull
    public final UUID getServiceUUID() {
        return this.serviceUUID;
    }

    @NotNull
    public final UUID getIndicateUUID() {
        return this.indicateUUID;
    }
}
