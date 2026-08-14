package com.tmall.campus.mesh.plugin;

import com.tmall.campus.mesh.bean.ProvisionedDeviceInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MeshJSBCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/mesh/plugin/ProvisionJSCallback;", "", "onProvisionFailed", "", "error", "Lcom/tmall/campus/mesh/plugin/MeshJSBErrorCode;", "onProvisionSuccess", "provisionedDeviceInfo", "Lcom/tmall/campus/mesh/bean/ProvisionedDeviceInfo;", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface ProvisionJSCallback {
    void onProvisionFailed(@NotNull MeshJSBErrorCode error);

    void onProvisionSuccess(@NotNull ProvisionedDeviceInfo provisionedDeviceInfo);
}
