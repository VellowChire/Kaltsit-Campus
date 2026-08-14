package com.tmall.campus.mesh.plugin;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MeshJSBErrorCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/mesh/plugin/MeshJSBErrorCode;", "", "(Ljava/lang/String;I)V", "SUCCESS", "CONFIG_IMPORT_FAILED", "DEVICE_NOT_SUPPORT", "BLUETOOTH_DISABLED", "PROVISIONING_DEVICE_NOT_FOUND", "PROVISIONING_FAILED", "PROVISIONED_DEVICE_NOT_FOUND", "PROXY_DISCONNECTED", "PROXY_CONNECT_FAILED", "OPERATION_FAILED", "OPERATION_TIMEOUT", "LOCATION_PERMISSION_DENIED", "LOCATION_SERVICE_DISABLED", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MeshJSBErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MeshJSBErrorCode[] $VALUES;
    public static final MeshJSBErrorCode SUCCESS = new MeshJSBErrorCode("SUCCESS", 0);
    public static final MeshJSBErrorCode CONFIG_IMPORT_FAILED = new MeshJSBErrorCode("CONFIG_IMPORT_FAILED", 1);
    public static final MeshJSBErrorCode DEVICE_NOT_SUPPORT = new MeshJSBErrorCode("DEVICE_NOT_SUPPORT", 2);
    public static final MeshJSBErrorCode BLUETOOTH_DISABLED = new MeshJSBErrorCode("BLUETOOTH_DISABLED", 3);
    public static final MeshJSBErrorCode PROVISIONING_DEVICE_NOT_FOUND = new MeshJSBErrorCode("PROVISIONING_DEVICE_NOT_FOUND", 4);
    public static final MeshJSBErrorCode PROVISIONING_FAILED = new MeshJSBErrorCode("PROVISIONING_FAILED", 5);
    public static final MeshJSBErrorCode PROVISIONED_DEVICE_NOT_FOUND = new MeshJSBErrorCode("PROVISIONED_DEVICE_NOT_FOUND", 6);
    public static final MeshJSBErrorCode PROXY_DISCONNECTED = new MeshJSBErrorCode("PROXY_DISCONNECTED", 7);
    public static final MeshJSBErrorCode PROXY_CONNECT_FAILED = new MeshJSBErrorCode("PROXY_CONNECT_FAILED", 8);
    public static final MeshJSBErrorCode OPERATION_FAILED = new MeshJSBErrorCode("OPERATION_FAILED", 9);
    public static final MeshJSBErrorCode OPERATION_TIMEOUT = new MeshJSBErrorCode("OPERATION_TIMEOUT", 10);
    public static final MeshJSBErrorCode LOCATION_PERMISSION_DENIED = new MeshJSBErrorCode("LOCATION_PERMISSION_DENIED", 11);
    public static final MeshJSBErrorCode LOCATION_SERVICE_DISABLED = new MeshJSBErrorCode("LOCATION_SERVICE_DISABLED", 12);

    private static final /* synthetic */ MeshJSBErrorCode[] $values() {
        return new MeshJSBErrorCode[]{SUCCESS, CONFIG_IMPORT_FAILED, DEVICE_NOT_SUPPORT, BLUETOOTH_DISABLED, PROVISIONING_DEVICE_NOT_FOUND, PROVISIONING_FAILED, PROVISIONED_DEVICE_NOT_FOUND, PROXY_DISCONNECTED, PROXY_CONNECT_FAILED, OPERATION_FAILED, OPERATION_TIMEOUT, LOCATION_PERMISSION_DENIED, LOCATION_SERVICE_DISABLED};
    }

    @NotNull
    public static EnumEntries<MeshJSBErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static MeshJSBErrorCode valueOf(String str) {
        return (MeshJSBErrorCode) Enum.valueOf(MeshJSBErrorCode.class, str);
    }

    public static MeshJSBErrorCode[] values() {
        return (MeshJSBErrorCode[]) $VALUES.clone();
    }

    private MeshJSBErrorCode(String str, int i) {
    }

    static {
        MeshJSBErrorCode[] meshJSBErrorCodeArr$values = $values();
        $VALUES = meshJSBErrorCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(meshJSBErrorCodeArr$values);
    }
}
