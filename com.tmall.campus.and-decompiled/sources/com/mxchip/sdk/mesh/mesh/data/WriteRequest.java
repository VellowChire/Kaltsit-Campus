package com.mxchip.sdk.mesh.mesh.data;

import java.util.UUID;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WriteRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/data/WriteRequest;", "Lcom/mxchip/sdk/mesh/mesh/data/IRequest;", "Ljava/util/UUID;", "serviceUUID", "Ljava/util/UUID;", "getServiceUUID", "()Ljava/util/UUID;", "writeUUID", "getWriteUUID", "", "data", "[B", "getData", "()[B", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class WriteRequest implements IRequest {

    @NotNull
    public final byte[] data;

    @NotNull
    public final UUID serviceUUID;

    @NotNull
    public final UUID writeUUID;

    @NotNull
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    public final UUID getServiceUUID() {
        return this.serviceUUID;
    }

    @NotNull
    public final UUID getWriteUUID() {
        return this.writeUUID;
    }
}
