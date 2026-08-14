package com.tmall.campus.mesh.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MeshError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b&\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/mesh/constant/MeshError;", "", "message", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "UNKNOWN", "DEVICE_NOT_SUPPORT", "BLUETOOTH_DISABLED", "PROVISIONED_DEVICE_NOT_FOUND", "PROVISION_EMPTY_UUID", "NOT_INIT", "FAIL", "TIME_OUT", "SUCCESS", "CONNECTING", "CONNECTED", "DISCOVERED_SERVICE", "DISCONNECTED", "DEVICE_BONDED", "PROVISIONING_DEVICE_NOT_FOUND", "PROVISIONING_GET_DEVICE_FAILED", "PROVISIONING_UNICAST_ADDRESS_IS_NULL", "PROVISIONING_UNICAST_ADDRESS_INVALID", "PROVISIONING_UNICAST_ADDRESS_USED", "PROVISIONING_AUTHENTICATION_INPUT_WAITING", "PROVISIONING_CONFIRMATION_RECEIVED", "PROVISIONING_RANDOM_RECEIVED", "PROVISIONING_BIND_APP_KEY_FAILED", "PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED", "DEVICE_EMPTY", "PARAMETER_EMPTY", "NODE_NOT_EXIST", "ELEMENT_NOT_EXIST", "MODEL_NOT_EXIST", "MODEL_NOT_BOUND_APP_KEY", "NET_KEY_NOT_EXIST", "APP_KEY_NOT_EXIST", "NET_KEY_EXIST", "APP_KEY_EXIST", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MeshError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MeshError[] $VALUES;

    @NotNull
    private final String message;
    public static final MeshError UNKNOWN = new MeshError("UNKNOWN", 0, "服务异常");
    public static final MeshError DEVICE_NOT_SUPPORT = new MeshError("DEVICE_NOT_SUPPORT", 1, "该设备不支持蓝牙");
    public static final MeshError BLUETOOTH_DISABLED = new MeshError("BLUETOOTH_DISABLED", 2, "蓝牙功能未开启哦");
    public static final MeshError PROVISIONED_DEVICE_NOT_FOUND = new MeshError("PROVISIONED_DEVICE_NOT_FOUND", 3, "未找到代理节点");
    public static final MeshError PROVISION_EMPTY_UUID = new MeshError("PROVISION_EMPTY_UUID", 4, "参数错误，UUID为空");
    public static final MeshError NOT_INIT = new MeshError("NOT_INIT", 5, "Mesh Sdk没有初始化");
    public static final MeshError FAIL = new MeshError("FAIL", 6, "通常错误，失败");
    public static final MeshError TIME_OUT = new MeshError("TIME_OUT", 7, "操作超时");
    public static final MeshError SUCCESS = new MeshError("SUCCESS", 8, "操作成功");
    public static final MeshError CONNECTING = new MeshError("CONNECTING", 9, "连接中");
    public static final MeshError CONNECTED = new MeshError("CONNECTED", 10, "蓝牙已连接");
    public static final MeshError DISCOVERED_SERVICE = new MeshError("DISCOVERED_SERVICE", 11, "已发现服务");
    public static final MeshError DISCONNECTED = new MeshError("DISCONNECTED", 12, "连接已断开");
    public static final MeshError DEVICE_BONDED = new MeshError("DEVICE_BONDED", 13, "设备已绑定");
    public static final MeshError PROVISIONING_DEVICE_NOT_FOUND = new MeshError("PROVISIONING_DEVICE_NOT_FOUND", 14, "未找到未配网设备");
    public static final MeshError PROVISIONING_GET_DEVICE_FAILED = new MeshError("PROVISIONING_GET_DEVICE_FAILED", 15, "获取设备BluetoothDevice对象失败");
    public static final MeshError PROVISIONING_UNICAST_ADDRESS_IS_NULL = new MeshError("PROVISIONING_UNICAST_ADDRESS_IS_NULL", 16, "单播地址为空");
    public static final MeshError PROVISIONING_UNICAST_ADDRESS_INVALID = new MeshError("PROVISIONING_UNICAST_ADDRESS_INVALID", 17, "单播地址范围不正确");
    public static final MeshError PROVISIONING_UNICAST_ADDRESS_USED = new MeshError("PROVISIONING_UNICAST_ADDRESS_USED", 18, "单播地址已经被占用");
    public static final MeshError PROVISIONING_AUTHENTICATION_INPUT_WAITING = new MeshError("PROVISIONING_AUTHENTICATION_INPUT_WAITING", 19, "等待输入验证");
    public static final MeshError PROVISIONING_CONFIRMATION_RECEIVED = new MeshError("PROVISIONING_CONFIRMATION_RECEIVED", 20, "收到设备确认认证");
    public static final MeshError PROVISIONING_RANDOM_RECEIVED = new MeshError("PROVISIONING_RANDOM_RECEIVED", 21, "received device random authentication");
    public static final MeshError PROVISIONING_BIND_APP_KEY_FAILED = new MeshError("PROVISIONING_BIND_APP_KEY_FAILED", 22, "绑定App Key失败");
    public static final MeshError PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED = new MeshError("PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED", 23, "composition date 配置失败");
    public static final MeshError DEVICE_EMPTY = new MeshError("DEVICE_EMPTY", 24, "蓝牙设备为空");
    public static final MeshError PARAMETER_EMPTY = new MeshError("PARAMETER_EMPTY", 25, "输入参数为空");
    public static final MeshError NODE_NOT_EXIST = new MeshError("NODE_NOT_EXIST", 26, "节点不存在");
    public static final MeshError ELEMENT_NOT_EXIST = new MeshError("ELEMENT_NOT_EXIST", 27, "元素不存在");
    public static final MeshError MODEL_NOT_EXIST = new MeshError("MODEL_NOT_EXIST", 28, "模型不存在");
    public static final MeshError MODEL_NOT_BOUND_APP_KEY = new MeshError("MODEL_NOT_BOUND_APP_KEY", 29, "模型未绑定到APP KEY");
    public static final MeshError NET_KEY_NOT_EXIST = new MeshError("NET_KEY_NOT_EXIST", 30, "Net Key不存在");
    public static final MeshError APP_KEY_NOT_EXIST = new MeshError("APP_KEY_NOT_EXIST", 31, "App Key不存在");
    public static final MeshError NET_KEY_EXIST = new MeshError("NET_KEY_EXIST", 32, "Net Key 已经存在了");
    public static final MeshError APP_KEY_EXIST = new MeshError("APP_KEY_EXIST", 33, "App Key 已经存在了");

    private static final /* synthetic */ MeshError[] $values() {
        return new MeshError[]{UNKNOWN, DEVICE_NOT_SUPPORT, BLUETOOTH_DISABLED, PROVISIONED_DEVICE_NOT_FOUND, PROVISION_EMPTY_UUID, NOT_INIT, FAIL, TIME_OUT, SUCCESS, CONNECTING, CONNECTED, DISCOVERED_SERVICE, DISCONNECTED, DEVICE_BONDED, PROVISIONING_DEVICE_NOT_FOUND, PROVISIONING_GET_DEVICE_FAILED, PROVISIONING_UNICAST_ADDRESS_IS_NULL, PROVISIONING_UNICAST_ADDRESS_INVALID, PROVISIONING_UNICAST_ADDRESS_USED, PROVISIONING_AUTHENTICATION_INPUT_WAITING, PROVISIONING_CONFIRMATION_RECEIVED, PROVISIONING_RANDOM_RECEIVED, PROVISIONING_BIND_APP_KEY_FAILED, PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED, DEVICE_EMPTY, PARAMETER_EMPTY, NODE_NOT_EXIST, ELEMENT_NOT_EXIST, MODEL_NOT_EXIST, MODEL_NOT_BOUND_APP_KEY, NET_KEY_NOT_EXIST, APP_KEY_NOT_EXIST, NET_KEY_EXIST, APP_KEY_EXIST};
    }

    @NotNull
    public static EnumEntries<MeshError> getEntries() {
        return $ENTRIES;
    }

    public static MeshError valueOf(String str) {
        return (MeshError) Enum.valueOf(MeshError.class, str);
    }

    public static MeshError[] values() {
        return (MeshError[]) $VALUES.clone();
    }

    private MeshError(String str, int i, String str2) {
        this.message = str2;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    static {
        MeshError[] meshErrorArr$values = $values();
        $VALUES = meshErrorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(meshErrorArr$values);
    }
}
