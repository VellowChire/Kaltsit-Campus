package com.tmall.campus.mesh;

import com.tmall.campus.mesh.bean.ProvisionedDeviceInfo;
import com.tmall.campus.mesh.constant.MeshError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MeshCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/mesh/ProvisionResultCallback;", "", "onFailed", "", "error", "Lcom/tmall/campus/mesh/constant/MeshError;", "message", "", "onSuccess", "provisionedDeviceInfo", "Lcom/tmall/campus/mesh/bean/ProvisionedDeviceInfo;", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface ProvisionResultCallback {
    void onFailed(@NotNull MeshError error, @NotNull String message);

    void onSuccess(@NotNull ProvisionedDeviceInfo provisionedDeviceInfo);
}
