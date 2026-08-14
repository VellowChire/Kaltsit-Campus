package com.tmall.campus.mesh.constant;

import com.tmall.campus.configcenter.ConfigUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MeshLightStatistics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/mesh/constant/MeshLightStatistics;", "", "", "MESH_SCAN_TIME_OUT", "J", "getMESH_SCAN_TIME_OUT", "()J", "CONNECT_TIMEOUT_MS", "getCONNECT_TIMEOUT_MS", "", "ACK_GROUP_ADDRESS_LIST", "Ljava/lang/String;", "getACK_GROUP_ADDRESS_LIST", "()Ljava/lang/String;", "DISCONNECT_DELAY_TIME", "getDISCONNECT_DELAY_TIME", "CONTROL_TIMEOUT_MS", "getCONTROL_TIMEOUT_MS", "<init>", "()V", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MeshLightStatistics {

    @NotNull
    public static final MeshLightStatistics INSTANCE = new MeshLightStatistics();
    public static final long MESH_SCAN_TIME_OUT = ConfigUtils.readLongConfig("meshlight_scan_timeout", 15000);
    public static final long CONNECT_TIMEOUT_MS = ConfigUtils.readLongConfig("meshlight_connect_timeout", 15000);

    @NotNull
    public static final String ACK_GROUP_ADDRESS_LIST = ConfigUtils.readStringConfig("meshlight_ack_group_list", "");
    public static final long DISCONNECT_DELAY_TIME = ConfigUtils.readLongConfig("meshlight_disconnect_delay_time", 500);
    public static final long CONTROL_TIMEOUT_MS = ConfigUtils.readLongConfig("meshlight_control_timeout", 5000);

    public final long getMESH_SCAN_TIME_OUT() {
        return MESH_SCAN_TIME_OUT;
    }

    public final long getCONNECT_TIMEOUT_MS() {
        return CONNECT_TIMEOUT_MS;
    }

    @NotNull
    public final String getACK_GROUP_ADDRESS_LIST() {
        return ACK_GROUP_ADDRESS_LIST;
    }

    public final long getCONTROL_TIMEOUT_MS() {
        return CONTROL_TIMEOUT_MS;
    }
}
