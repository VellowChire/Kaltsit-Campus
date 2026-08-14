package com.tmall.campus.doorlock.session;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.doorlock.ActivateCallback;
import com.tmall.campus.doorlock.BatteryCallback;
import com.tmall.campus.doorlock.JSBParams;
import com.tmall.campus.doorlock.ResetCallback;
import com.tmall.campus.doorlock.UnlockCallback;
import com.tmall.campus.doorlock.VOCError;
import com.tmall.campus.doorlock.VocJSBErrorCode;
import com.tmall.campus.doorlock.VocStatistics;
import com.tmall.campus.doorlock.bluetooth.VocCommandType;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VocLockSession.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0004Ä\u0001Å\u0001B)\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R$\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010Z\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010a\u001a\u0004\u0018\u00010`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010h\u001a\u0004\u0018\u00010g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010o\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR$\u0010u\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010\u0015\u001a\u0004\bv\u0010\u0017\"\u0004\bw\u0010xR$\u0010y\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010\u0015\u001a\u0004\bz\u0010\u0017\"\u0004\b{\u0010xR%\u0010}\u001a\u00020|8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R,\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R(\u0010\u008a\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010\u0015\u001a\u0005\b\u008b\u0001\u0010\u0017\"\u0005\b\u008c\u0001\u0010xR(\u0010\u008d\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010\u0015\u001a\u0005\b\u008e\u0001\u0010\u0017\"\u0005\b\u008f\u0001\u0010xR,\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R(\u0010\u0097\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0005\b\u0097\u0001\u0010\t\"\u0006\b\u0099\u0001\u0010\u009a\u0001R#\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020|0\u009b\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R\u001d\u0010¨\u0001\u001a\u00030§\u00018\u0006¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R,\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R*\u0010´\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010º\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bº\u0001\u0010µ\u0001\u001a\u0006\b»\u0001\u0010·\u0001\"\u0006\b¼\u0001\u0010¹\u0001R*\u0010½\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010µ\u0001\u001a\u0006\b¾\u0001\u0010·\u0001\"\u0006\b¿\u0001\u0010¹\u0001R\u001d\u0010À\u0001\u001a\u00030³\u00018\u0006¢\u0006\u0010\n\u0006\bÀ\u0001\u0010µ\u0001\u001a\u0006\bÁ\u0001\u0010·\u0001¨\u0006Æ\u0001"}, m86443d2 = {"Lcom/tmall/campus/doorlock/session/VocLockSession;", "", "Lcom/tmall/campus/doorlock/session/VocLockSession$SessionState;", "newState", "", "updateState", "(Lcom/tmall/campus/doorlock/session/VocLockSession$SessionState;)V", "", "isActive", "()Z", "isFinished", "Lcom/tmall/campus/doorlock/VOCError;", "error", "", "message", "recordError", "(Lcom/tmall/campus/doorlock/VOCError;Ljava/lang/String;)V", "callErrorCallback", "()V", "cleanup", ChannelProtocol.SessionId, "Ljava/lang/String;", "getSessionId", "()Ljava/lang/String;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/tmall/campus/doorlock/JSBParams;", "params", "Lcom/tmall/campus/doorlock/JSBParams;", "getParams", "()Lcom/tmall/campus/doorlock/JSBParams;", "Lcom/tmall/campus/doorlock/session/VocLockSession$OperationType;", "operationType", "Lcom/tmall/campus/doorlock/session/VocLockSession$OperationType;", "getOperationType", "()Lcom/tmall/campus/doorlock/session/VocLockSession$OperationType;", "<set-?>", "state", "Lcom/tmall/campus/doorlock/session/VocLockSession$SessionState;", "getState", "()Lcom/tmall/campus/doorlock/session/VocLockSession$SessionState;", "Landroid/bluetooth/BluetoothGatt;", "bluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "getBluetoothGatt", "()Landroid/bluetooth/BluetoothGatt;", "setBluetoothGatt", "(Landroid/bluetooth/BluetoothGatt;)V", "Landroid/bluetooth/BluetoothGattCharacteristic;", "writeCharacteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "getWriteCharacteristic", "()Landroid/bluetooth/BluetoothGattCharacteristic;", "setWriteCharacteristic", "(Landroid/bluetooth/BluetoothGattCharacteristic;)V", "notifyCharacteristic", "getNotifyCharacteristic", "setNotifyCharacteristic", "Landroid/bluetooth/le/ScanCallback;", "scanCallback", "Landroid/bluetooth/le/ScanCallback;", "getScanCallback", "()Landroid/bluetooth/le/ScanCallback;", "setScanCallback", "(Landroid/bluetooth/le/ScanCallback;)V", "Landroid/bluetooth/le/BluetoothLeScanner;", "leScanner", "Landroid/bluetooth/le/BluetoothLeScanner;", "getLeScanner", "()Landroid/bluetooth/le/BluetoothLeScanner;", "setLeScanner", "(Landroid/bluetooth/le/BluetoothLeScanner;)V", "Lkotlin/collections/ArrayDeque;", "Lcom/tmall/campus/doorlock/bluetooth/VocCommandType;", "workflow", "Lkotlin/collections/ArrayDeque;", "getWorkflow", "()Lkotlin/collections/ArrayDeque;", "setWorkflow", "(Lkotlin/collections/ArrayDeque;)V", "currentCommand", "Lcom/tmall/campus/doorlock/bluetooth/VocCommandType;", "getCurrentCommand", "()Lcom/tmall/campus/doorlock/bluetooth/VocCommandType;", "setCurrentCommand", "(Lcom/tmall/campus/doorlock/bluetooth/VocCommandType;)V", "Lcom/tmall/campus/doorlock/UnlockCallback;", "unlockCallback", "Lcom/tmall/campus/doorlock/UnlockCallback;", "getUnlockCallback", "()Lcom/tmall/campus/doorlock/UnlockCallback;", "setUnlockCallback", "(Lcom/tmall/campus/doorlock/UnlockCallback;)V", "Lcom/tmall/campus/doorlock/ActivateCallback;", "activateCallback", "Lcom/tmall/campus/doorlock/ActivateCallback;", "getActivateCallback", "()Lcom/tmall/campus/doorlock/ActivateCallback;", "setActivateCallback", "(Lcom/tmall/campus/doorlock/ActivateCallback;)V", "Lcom/tmall/campus/doorlock/ResetCallback;", "resetCallback", "Lcom/tmall/campus/doorlock/ResetCallback;", "getResetCallback", "()Lcom/tmall/campus/doorlock/ResetCallback;", "setResetCallback", "(Lcom/tmall/campus/doorlock/ResetCallback;)V", "Lcom/tmall/campus/doorlock/BatteryCallback;", "batteryCallback", "Lcom/tmall/campus/doorlock/BatteryCallback;", "getBatteryCallback", "()Lcom/tmall/campus/doorlock/BatteryCallback;", "setBatteryCallback", "(Lcom/tmall/campus/doorlock/BatteryCallback;)V", "randomNumber", "getRandomNumber", "setRandomNumber", "(Ljava/lang/String;)V", "activationKey", "getActivationKey", "setActivationKey", "", "establishAck", "[B", "getEstablishAck", "()[B", "setEstablishAck", "([B)V", "", "battery", "Ljava/lang/Integer;", "getBattery", "()Ljava/lang/Integer;", "setBattery", "(Ljava/lang/Integer;)V", "resetAck", "getResetAck", "setResetAck", "vocErrorMsg", "getVocErrorMsg", "setVocErrorMsg", "Lcom/tmall/campus/doorlock/VocJSBErrorCode;", "jsbErrorCode", "Lcom/tmall/campus/doorlock/VocJSBErrorCode;", "getJsbErrorCode", "()Lcom/tmall/campus/doorlock/VocJSBErrorCode;", "setJsbErrorCode", "(Lcom/tmall/campus/doorlock/VocJSBErrorCode;)V", "isWriting", "Z", "setWriting", "(Z)V", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "writeQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "getWriteQueue", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/io/ByteArrayOutputStream;", "messageBuffer", "Ljava/io/ByteArrayOutputStream;", "getMessageBuffer", "()Ljava/io/ByteArrayOutputStream;", "setMessageBuffer", "(Ljava/io/ByteArrayOutputStream;)V", "Landroid/os/Handler;", "timeOutHandler", "Landroid/os/Handler;", "getTimeOutHandler", "()Landroid/os/Handler;", "Ljava/lang/Runnable;", "communicationTimeoutRunnable", "Ljava/lang/Runnable;", "getCommunicationTimeoutRunnable", "()Ljava/lang/Runnable;", "setCommunicationTimeoutRunnable", "(Ljava/lang/Runnable;)V", "", "scanTime", "J", "getScanTime", "()J", "setScanTime", "(J)V", "connectTime", "getConnectTime", "setConnectTime", "totalStartTime", "getTotalStartTime", "setTotalStartTime", "createTime", "getCreateTime", "<init>", "(Ljava/lang/String;Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/session/VocLockSession$OperationType;)V", "OperationType", "SessionState", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class VocLockSession {

    @Nullable
    public ActivateCallback activateCallback;

    @Nullable
    public String activationKey;

    @Nullable
    public Integer battery;

    @Nullable
    public BatteryCallback batteryCallback;

    @Nullable
    public BluetoothGatt bluetoothGatt;

    @Nullable
    public Runnable communicationTimeoutRunnable;
    public long connectTime;

    @NotNull
    public final Context context;
    public final long createTime;

    @Nullable
    public VocCommandType currentCommand;

    @NotNull
    public byte[] establishAck;
    public boolean isWriting;

    @Nullable
    public VocJSBErrorCode jsbErrorCode;

    @Nullable
    public BluetoothLeScanner leScanner;

    @NotNull
    public ByteArrayOutputStream messageBuffer;

    @Nullable
    public BluetoothGattCharacteristic notifyCharacteristic;

    @NotNull
    public final OperationType operationType;

    @NotNull
    public final JSBParams params;

    @Nullable
    public String randomNumber;

    @Nullable
    public String resetAck;

    @Nullable
    public ResetCallback resetCallback;

    @Nullable
    public ScanCallback scanCallback;
    public long scanTime;

    @NotNull
    public final String sessionId;

    @NotNull
    public volatile SessionState state;

    @NotNull
    public final Handler timeOutHandler;
    public long totalStartTime;

    @Nullable
    public UnlockCallback unlockCallback;

    @Nullable
    public String vocErrorMsg;

    @NotNull
    public ArrayDeque<VocCommandType> workflow;

    @Nullable
    public BluetoothGattCharacteristic writeCharacteristic;

    @NotNull
    public final ConcurrentLinkedQueue<byte[]> writeQueue;

    /* JADX INFO: compiled from: VocLockSession.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.UNLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.ACTIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.RESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OperationType.BATTERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VOCError.values().length];
            try {
                iArr2[VOCError.SCAN_TIMEOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VOCError.BLUETOOTH_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VOCError.DEVICE_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VOCError.DEVICE_NOT_SUPPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VOCError.CONNECT_TIMEOUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VOCError.CONNECT_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[VOCError.SERVICE_NOT_FOUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[VOCError.CHARACTERISTIC_NOT_FOUND.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[VOCError.ENABLE_NOTIFICATION_FAILED.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[VOCError.TASK_ABORTED.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public VocLockSession(@NotNull String sessionId, @NotNull Context context, @NotNull JSBParams params, @NotNull OperationType operationType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        this.sessionId = sessionId;
        this.context = context;
        this.params = params;
        this.operationType = operationType;
        this.state = SessionState.CREATED;
        this.workflow = new ArrayDeque<>();
        this.activationKey = params.getActivationKey();
        this.establishAck = new byte[0];
        this.battery = 0;
        this.writeQueue = new ConcurrentLinkedQueue<>();
        this.messageBuffer = new ByteArrayOutputStream();
        this.timeOutHandler = new Handler(Looper.getMainLooper());
        this.createTime = System.currentTimeMillis();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final OperationType getOperationType() {
        return this.operationType;
    }

    @NotNull
    public final JSBParams getParams() {
        return this.params;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: VocLockSession.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/doorlock/session/VocLockSession$OperationType;", "", "(Ljava/lang/String;I)V", "UNLOCK", "ACTIVATE", "RESET", "BATTERY", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class OperationType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OperationType[] $VALUES;
        public static final OperationType UNLOCK = new OperationType("UNLOCK", 0);
        public static final OperationType ACTIVATE = new OperationType("ACTIVATE", 1);
        public static final OperationType RESET = new OperationType("RESET", 2);
        public static final OperationType BATTERY = new OperationType("BATTERY", 3);

        private static final /* synthetic */ OperationType[] $values() {
            return new OperationType[]{UNLOCK, ACTIVATE, RESET, BATTERY};
        }

        @NotNull
        public static EnumEntries<OperationType> getEntries() {
            return $ENTRIES;
        }

        public static OperationType valueOf(String str) {
            return (OperationType) Enum.valueOf(OperationType.class, str);
        }

        public static OperationType[] values() {
            return (OperationType[]) $VALUES.clone();
        }

        private OperationType(String str, int i) {
        }

        static {
            OperationType[] operationTypeArr$values = $values();
            $VALUES = operationTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr$values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: VocLockSession.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/doorlock/session/VocLockSession$SessionState;", "", "(Ljava/lang/String;I)V", "CREATED", "SCANNING", "CONNECTING", "CONNECTED", "COMMUNICATING", "COMPLETED", "FAILED", "TIMEOUT", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class SessionState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SessionState[] $VALUES;
        public static final SessionState CREATED = new SessionState("CREATED", 0);
        public static final SessionState SCANNING = new SessionState("SCANNING", 1);
        public static final SessionState CONNECTING = new SessionState("CONNECTING", 2);
        public static final SessionState CONNECTED = new SessionState("CONNECTED", 3);
        public static final SessionState COMMUNICATING = new SessionState("COMMUNICATING", 4);
        public static final SessionState COMPLETED = new SessionState("COMPLETED", 5);
        public static final SessionState FAILED = new SessionState("FAILED", 6);
        public static final SessionState TIMEOUT = new SessionState("TIMEOUT", 7);

        private static final /* synthetic */ SessionState[] $values() {
            return new SessionState[]{CREATED, SCANNING, CONNECTING, CONNECTED, COMMUNICATING, COMPLETED, FAILED, TIMEOUT};
        }

        @NotNull
        public static EnumEntries<SessionState> getEntries() {
            return $ENTRIES;
        }

        public static SessionState valueOf(String str) {
            return (SessionState) Enum.valueOf(SessionState.class, str);
        }

        public static SessionState[] values() {
            return (SessionState[]) $VALUES.clone();
        }

        private SessionState(String str, int i) {
        }

        static {
            SessionState[] sessionStateArr$values = $values();
            $VALUES = sessionStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sessionStateArr$values);
        }
    }

    @NotNull
    public final SessionState getState() {
        return this.state;
    }

    @Nullable
    public final BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }

    public final void setBluetoothGatt(@Nullable BluetoothGatt bluetoothGatt) {
        this.bluetoothGatt = bluetoothGatt;
    }

    @Nullable
    public final BluetoothGattCharacteristic getWriteCharacteristic() {
        return this.writeCharacteristic;
    }

    public final void setWriteCharacteristic(@Nullable BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.writeCharacteristic = bluetoothGattCharacteristic;
    }

    @Nullable
    public final BluetoothGattCharacteristic getNotifyCharacteristic() {
        return this.notifyCharacteristic;
    }

    public final void setNotifyCharacteristic(@Nullable BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.notifyCharacteristic = bluetoothGattCharacteristic;
    }

    @Nullable
    public final ScanCallback getScanCallback() {
        return this.scanCallback;
    }

    public final void setScanCallback(@Nullable ScanCallback scanCallback) {
        this.scanCallback = scanCallback;
    }

    @Nullable
    public final BluetoothLeScanner getLeScanner() {
        return this.leScanner;
    }

    public final void setLeScanner(@Nullable BluetoothLeScanner bluetoothLeScanner) {
        this.leScanner = bluetoothLeScanner;
    }

    @NotNull
    public final ArrayDeque<VocCommandType> getWorkflow() {
        return this.workflow;
    }

    @Nullable
    public final VocCommandType getCurrentCommand() {
        return this.currentCommand;
    }

    public final void setCurrentCommand(@Nullable VocCommandType vocCommandType) {
        this.currentCommand = vocCommandType;
    }

    @Nullable
    public final UnlockCallback getUnlockCallback() {
        return this.unlockCallback;
    }

    public final void setUnlockCallback(@Nullable UnlockCallback unlockCallback) {
        this.unlockCallback = unlockCallback;
    }

    @Nullable
    public final ActivateCallback getActivateCallback() {
        return this.activateCallback;
    }

    public final void setActivateCallback(@Nullable ActivateCallback activateCallback) {
        this.activateCallback = activateCallback;
    }

    @Nullable
    public final ResetCallback getResetCallback() {
        return this.resetCallback;
    }

    public final void setResetCallback(@Nullable ResetCallback resetCallback) {
        this.resetCallback = resetCallback;
    }

    @Nullable
    public final BatteryCallback getBatteryCallback() {
        return this.batteryCallback;
    }

    public final void setBatteryCallback(@Nullable BatteryCallback batteryCallback) {
        this.batteryCallback = batteryCallback;
    }

    @Nullable
    public final String getRandomNumber() {
        return this.randomNumber;
    }

    public final void setRandomNumber(@Nullable String str) {
        this.randomNumber = str;
    }

    @Nullable
    public final String getActivationKey() {
        return this.activationKey;
    }

    public final void setActivationKey(@Nullable String str) {
        this.activationKey = str;
    }

    @NotNull
    public final byte[] getEstablishAck() {
        return this.establishAck;
    }

    public final void setEstablishAck(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.establishAck = bArr;
    }

    @Nullable
    public final Integer getBattery() {
        return this.battery;
    }

    public final void setBattery(@Nullable Integer num) {
        this.battery = num;
    }

    @Nullable
    public final String getResetAck() {
        return this.resetAck;
    }

    public final void setResetAck(@Nullable String str) {
        this.resetAck = str;
    }

    @Nullable
    public final String getVocErrorMsg() {
        return this.vocErrorMsg;
    }

    /* JADX INFO: renamed from: isWriting, reason: from getter */
    public final boolean getIsWriting() {
        return this.isWriting;
    }

    public final void setWriting(boolean z) {
        this.isWriting = z;
    }

    @NotNull
    public final ConcurrentLinkedQueue<byte[]> getWriteQueue() {
        return this.writeQueue;
    }

    @NotNull
    public final ByteArrayOutputStream getMessageBuffer() {
        return this.messageBuffer;
    }

    @NotNull
    public final Handler getTimeOutHandler() {
        return this.timeOutHandler;
    }

    @Nullable
    public final Runnable getCommunicationTimeoutRunnable() {
        return this.communicationTimeoutRunnable;
    }

    public final void setCommunicationTimeoutRunnable(@Nullable Runnable runnable) {
        this.communicationTimeoutRunnable = runnable;
    }

    public final long getScanTime() {
        return this.scanTime;
    }

    public final void setScanTime(long j) {
        this.scanTime = j;
    }

    public final long getConnectTime() {
        return this.connectTime;
    }

    public final void setConnectTime(long j) {
        this.connectTime = j;
    }

    public final long getTotalStartTime() {
        return this.totalStartTime;
    }

    public final void setTotalStartTime(long j) {
        this.totalStartTime = j;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final void updateState(@NotNull SessionState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.state = newState;
    }

    public final boolean isActive() {
        return SetsKt__SetsKt.setOf((Object[]) new SessionState[]{SessionState.SCANNING, SessionState.CONNECTING, SessionState.CONNECTED, SessionState.COMMUNICATING}).contains(this.state);
    }

    public final boolean isFinished() {
        return SetsKt__SetsKt.setOf((Object[]) new SessionState[]{SessionState.COMPLETED, SessionState.FAILED, SessionState.TIMEOUT}).contains(this.state);
    }

    public static /* synthetic */ void recordError$default(VocLockSession vocLockSession, VOCError vOCError, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        vocLockSession.recordError(vOCError, str);
    }

    public final void recordError(@NotNull VOCError error, @Nullable String message) {
        VocJSBErrorCode vocJSBErrorCode;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error != VOCError.UNKNOWN) {
            message = error.getMessage();
        }
        this.vocErrorMsg = message;
        switch (WhenMappings.$EnumSwitchMapping$1[error.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                vocJSBErrorCode = VocJSBErrorCode.DEVICE_NOT_FOUND;
                break;
            case 5:
                vocJSBErrorCode = VocJSBErrorCode.CONNECT_TIMEOUT;
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                vocJSBErrorCode = VocJSBErrorCode.CONNECT_FAILED;
                break;
            case 10:
                vocJSBErrorCode = VocJSBErrorCode.TASK_ABORTED;
                break;
            default:
                int i = WhenMappings.$EnumSwitchMapping$0[this.operationType.ordinal()];
                if (i == 1) {
                    vocJSBErrorCode = VocJSBErrorCode.UNLOCK_FAILED;
                } else if (i == 2) {
                    vocJSBErrorCode = VocJSBErrorCode.ACTIVATE_FAILED;
                } else if (i == 3) {
                    vocJSBErrorCode = VocJSBErrorCode.RESET_FAILED;
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    vocJSBErrorCode = VocJSBErrorCode.BATTERY_FAILED;
                }
                break;
        }
        this.jsbErrorCode = vocJSBErrorCode;
        updateState(SessionState.FAILED);
    }

    public final void callErrorCallback() {
        final String strName;
        VocJSBErrorCode vocJSBErrorCode = this.jsbErrorCode;
        if (vocJSBErrorCode == null || (strName = vocJSBErrorCode.name()) == null) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.operationType.ordinal()];
            if (i == 1) {
                strName = "UNLOCK_FAILED";
            } else if (i == 2) {
                strName = "ACTIVATE_FAILED";
            } else if (i == 3) {
                strName = "RESET_FAILED";
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                strName = "BATTERY_FAILED";
            }
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.operationType.ordinal()];
        if (i2 == 1) {
            this.timeOutHandler.postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.session.VocLockSession$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockSession.callErrorCallback$lambda$0(this.f$0, strName);
                }
            }, VocStatistics.INSTANCE.getRESET_INTERVAL());
            return;
        }
        if (i2 == 2) {
            this.timeOutHandler.postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.session.VocLockSession$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockSession.callErrorCallback$lambda$1(this.f$0, strName);
                }
            }, VocStatistics.INSTANCE.getRESET_INTERVAL());
        } else if (i2 == 3) {
            this.timeOutHandler.postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.session.VocLockSession$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockSession.callErrorCallback$lambda$2(this.f$0, strName);
                }
            }, VocStatistics.INSTANCE.getRESET_INTERVAL());
        } else {
            if (i2 != 4) {
                return;
            }
            this.timeOutHandler.postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.session.VocLockSession$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    VocLockSession.callErrorCallback$lambda$3(this.f$0, strName);
                }
            }, VocStatistics.INSTANCE.getRESET_INTERVAL());
        }
    }

    public static final void callErrorCallback$lambda$0(VocLockSession this$0, String errorCode) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(errorCode, "$errorCode");
        UnlockCallback unlockCallback = this$0.unlockCallback;
        if (unlockCallback != null) {
            unlockCallback.onUnlockFailed(errorCode, this$0.vocErrorMsg);
        }
    }

    public static final void callErrorCallback$lambda$1(VocLockSession this$0, String errorCode) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(errorCode, "$errorCode");
        ActivateCallback activateCallback = this$0.activateCallback;
        if (activateCallback != null) {
            activateCallback.onActivateFailed(errorCode, this$0.vocErrorMsg);
        }
    }

    public static final void callErrorCallback$lambda$2(VocLockSession this$0, String errorCode) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(errorCode, "$errorCode");
        ResetCallback resetCallback = this$0.resetCallback;
        if (resetCallback != null) {
            resetCallback.onResetFailed(errorCode, this$0.vocErrorMsg);
        }
    }

    public static final void callErrorCallback$lambda$3(VocLockSession this$0, String errorCode) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(errorCode, "$errorCode");
        BatteryCallback batteryCallback = this$0.batteryCallback;
        if (batteryCallback != null) {
            batteryCallback.onBatteryFailed(errorCode, this$0.vocErrorMsg);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void cleanup() {
        BluetoothLeScanner bluetoothLeScanner;
        ScanCallback scanCallback = this.scanCallback;
        if (scanCallback != null && (bluetoothLeScanner = this.leScanner) != null) {
            bluetoothLeScanner.stopScan(scanCallback);
        }
        this.scanCallback = null;
        this.leScanner = null;
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
        this.bluetoothGatt = null;
        this.timeOutHandler.removeCallbacksAndMessages(null);
        this.communicationTimeoutRunnable = null;
        this.messageBuffer.reset();
        this.writeQueue.clear();
        this.workflow.clear();
    }
}
