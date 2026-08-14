package com.mxchip.sdk.mesh.bean.provision;

import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProvisionerProgress.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/bean/provision/ProvisionerProgress;", "", "Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;", "state", "Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;", "getState", "()Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;", AtomString.ATOM_EXT_setState, "(Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;)V", "", "data", "[B", "getData", "()[B", "<init>", "(Lcom/mxchip/sdk/nordicmesh/provisionerstates/ProvisioningState$States;[B)V", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class ProvisionerProgress {

    @Nullable
    public final byte[] data;

    @NotNull
    public ProvisioningState.States state;

    public ProvisionerProgress(@NotNull ProvisioningState.States state, @Nullable byte[] bArr) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.data = bArr;
    }

    public /* synthetic */ ProvisionerProgress(ProvisioningState.States states, byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(states, (i & 2) != 0 ? null : bArr);
    }

    @NotNull
    public final ProvisioningState.States getState() {
        return this.state;
    }

    @Nullable
    public final byte[] getData() {
        return this.data;
    }
}
