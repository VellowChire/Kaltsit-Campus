package com.tmall.campus.doorlock;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VOCError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/doorlock/VOCError;", "", "message", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "UNKNOWN", "DEVICE_NOT_SUPPORT", "BLUETOOTH_DISABLED", "DEVICE_NOT_FOUND", "SERVICE_NOT_FOUND", "CHARACTERISTIC_NOT_FOUND", "ENABLE_NOTIFICATION_FAILED", "EMPTY_MAC_ADDRESS", "EMPTY_ACTIVATION_KEY", "UNSUPPORTED_COMMAND", "COMMUNICATION_TIMEOUT", "ESTABLISH_ENCRYPT_LINK_FAILED", "ACTIVATE_FAILED", "UNLOCK_FAILED", "REQUEST_BATTERY_FAILED", "EMPTY_BATTERY", "SCAN_TIMEOUT", "JOB_IS_RUNNING", "CONNECT_TIMEOUT", "CONNECT_FAILED", "TASK_ABORTED", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VOCError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VOCError[] $VALUES;

    @NotNull
    private final String message;
    public static final VOCError UNKNOWN = new VOCError("UNKNOWN", 0, "服务异常");
    public static final VOCError DEVICE_NOT_SUPPORT = new VOCError("DEVICE_NOT_SUPPORT", 1, "该设备不支持蓝牙~");
    public static final VOCError BLUETOOTH_DISABLED = new VOCError("BLUETOOTH_DISABLED", 2, "蓝牙功能未开启哦~");
    public static final VOCError DEVICE_NOT_FOUND = new VOCError("DEVICE_NOT_FOUND", 3, "未找到目标门锁");
    public static final VOCError SERVICE_NOT_FOUND = new VOCError("SERVICE_NOT_FOUND", 4, "蓝牙服务暂不可用~");
    public static final VOCError CHARACTERISTIC_NOT_FOUND = new VOCError("CHARACTERISTIC_NOT_FOUND", 5, "蓝牙服务暂不可用~");
    public static final VOCError ENABLE_NOTIFICATION_FAILED = new VOCError("ENABLE_NOTIFICATION_FAILED", 6, "蓝牙服务暂不可用~");
    public static final VOCError EMPTY_MAC_ADDRESS = new VOCError("EMPTY_MAC_ADDRESS", 7, "参数错误，mac地址为空");
    public static final VOCError EMPTY_ACTIVATION_KEY = new VOCError("EMPTY_ACTIVATION_KEY", 8, "参数错误，激活密钥为空");
    public static final VOCError UNSUPPORTED_COMMAND = new VOCError("UNSUPPORTED_COMMAND", 9, "不支持的通信命令");
    public static final VOCError COMMUNICATION_TIMEOUT = new VOCError("COMMUNICATION_TIMEOUT", 10, "门锁连接超时");
    public static final VOCError ESTABLISH_ENCRYPT_LINK_FAILED = new VOCError("ESTABLISH_ENCRYPT_LINK_FAILED", 11, "加密链路建立失败");
    public static final VOCError ACTIVATE_FAILED = new VOCError("ACTIVATE_FAILED", 12, "门锁激活失败");
    public static final VOCError UNLOCK_FAILED = new VOCError("UNLOCK_FAILED", 13, "开锁失败");
    public static final VOCError REQUEST_BATTERY_FAILED = new VOCError("REQUEST_BATTERY_FAILED", 14, "读取电量失败");
    public static final VOCError EMPTY_BATTERY = new VOCError("EMPTY_BATTERY", 15, "电量为空");
    public static final VOCError SCAN_TIMEOUT = new VOCError("SCAN_TIMEOUT", 16, "扫描超时，未发现门锁");
    public static final VOCError JOB_IS_RUNNING = new VOCError("JOB_IS_RUNNING", 17, "任务执行中，请稍等");
    public static final VOCError CONNECT_TIMEOUT = new VOCError("CONNECT_TIMEOUT", 18, "门锁连接超时");
    public static final VOCError CONNECT_FAILED = new VOCError("CONNECT_FAILED", 19, "蓝牙连接失败");
    public static final VOCError TASK_ABORTED = new VOCError("TASK_ABORTED", 20, "新任务到来，取消该任务");

    private static final /* synthetic */ VOCError[] $values() {
        return new VOCError[]{UNKNOWN, DEVICE_NOT_SUPPORT, BLUETOOTH_DISABLED, DEVICE_NOT_FOUND, SERVICE_NOT_FOUND, CHARACTERISTIC_NOT_FOUND, ENABLE_NOTIFICATION_FAILED, EMPTY_MAC_ADDRESS, EMPTY_ACTIVATION_KEY, UNSUPPORTED_COMMAND, COMMUNICATION_TIMEOUT, ESTABLISH_ENCRYPT_LINK_FAILED, ACTIVATE_FAILED, UNLOCK_FAILED, REQUEST_BATTERY_FAILED, EMPTY_BATTERY, SCAN_TIMEOUT, JOB_IS_RUNNING, CONNECT_TIMEOUT, CONNECT_FAILED, TASK_ABORTED};
    }

    @NotNull
    public static EnumEntries<VOCError> getEntries() {
        return $ENTRIES;
    }

    public static VOCError valueOf(String str) {
        return (VOCError) Enum.valueOf(VOCError.class, str);
    }

    public static VOCError[] values() {
        return (VOCError[]) $VALUES.clone();
    }

    private VOCError(String str, int i, String str2) {
        this.message = str2;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    static {
        VOCError[] vOCErrorArr$values = $values();
        $VALUES = vOCErrorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vOCErrorArr$values);
    }
}
