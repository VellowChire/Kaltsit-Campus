package com.mxchip.sdk.mesh.mesh.data;

import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WriteMeshRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/mxchip/sdk/mesh/mesh/data/WriteMeshRequest;", "Lcom/mxchip/sdk/mesh/mesh/data/IRequest;", MUSConstants.DATE, "", "([B)V", AtomString.ATOM_EXT_getDate, "()[B", "lib-mesh_release"}, m86444k = 1, m86445mv = {1, 8, 0}, m86447xi = 48)
public final class WriteMeshRequest implements IRequest {

    @NotNull
    public final byte[] date;

    public WriteMeshRequest(@NotNull byte[] date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.date = date;
    }

    @NotNull
    public final byte[] getDate() {
        return this.date;
    }
}
