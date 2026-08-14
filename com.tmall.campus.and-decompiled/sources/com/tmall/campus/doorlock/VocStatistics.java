package com.tmall.campus.doorlock;

import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.doorlock.bluetooth.VocCommandType;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VocStatistics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/doorlock/VocStatistics;", "", "", "COMMUNICATION_TIMEOUT", "J", "getCOMMUNICATION_TIMEOUT", "()J", "SCAN_TIMEOUT", "getSCAN_TIMEOUT", "CONNECT_TIMEOUT", "getCONNECT_TIMEOUT", "RESET_INTERVAL", "getRESET_INTERVAL", "", "SERVICE_UUID", "Ljava/lang/String;", "getSERVICE_UUID", "()Ljava/lang/String;", "", "SCAN_NEED_RETRY", "Z", "getSCAN_NEED_RETRY", "()Z", "CLEAN_UP_INTERVAL", "getCLEAN_UP_INTERVAL", "DEFAULT_SESSION_TIMEOUT", "getDEFAULT_SESSION_TIMEOUT", "SESSION_TIMEOUT", "getSESSION_TIMEOUT", "Lkotlin/collections/ArrayDeque;", "Lcom/tmall/campus/doorlock/bluetooth/VocCommandType;", "UNLOCK_WORK_FLOW", "Lkotlin/collections/ArrayDeque;", "getUNLOCK_WORK_FLOW", "()Lkotlin/collections/ArrayDeque;", "ACTIVATE_WORK_FLOW", "getACTIVATE_WORK_FLOW", "RESET_WORK_FLOW", "getRESET_WORK_FLOW", "BATTERY_WORK_FLOW", "getBATTERY_WORK_FLOW", "<init>", "()V", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class VocStatistics {

    @NotNull
    public static final ArrayDeque<VocCommandType> ACTIVATE_WORK_FLOW;

    @NotNull
    public static final ArrayDeque<VocCommandType> BATTERY_WORK_FLOW;
    public static final long CLEAN_UP_INTERVAL;
    public static final long DEFAULT_SESSION_TIMEOUT;

    @NotNull
    public static final ArrayDeque<VocCommandType> RESET_WORK_FLOW;
    public static final boolean SCAN_NEED_RETRY;
    public static final long SESSION_TIMEOUT;

    @NotNull
    public static final ArrayDeque<VocCommandType> UNLOCK_WORK_FLOW;

    @NotNull
    public static final VocStatistics INSTANCE = new VocStatistics();
    public static final long COMMUNICATION_TIMEOUT = ConfigUtils.readLongConfig("voc_communication_confirm_interval", 10000);
    public static final long SCAN_TIMEOUT = ConfigUtils.readLongConfig("voclock_scan_timeout", 10000);
    public static final long CONNECT_TIMEOUT = ConfigUtils.readLongConfig("voclock_connect_timeout", 10000);
    public static final long RESET_INTERVAL = ConfigUtils.readLongConfig("voc_lock_reset_interval", 1000);

    @NotNull
    public static final String SERVICE_UUID = ConfigUtils.readStringConfig("voclock_service_id", "00002760-08c2-11e1-9073-0e8ac72e1001");

    static {
        boolean boolConfig = ConfigUtils.readBoolConfig("voclock_scan_need_retry", true);
        SCAN_NEED_RETRY = boolConfig;
        CLEAN_UP_INTERVAL = ConfigUtils.readLongConfig("voc_lock_cleanup_interval", 20000L);
        long j = boolConfig ? 50000L : 35000L;
        DEFAULT_SESSION_TIMEOUT = j;
        SESSION_TIMEOUT = ConfigUtils.readLongConfig("voc_lock_session_timeout", j);
        ArrayDeque<VocCommandType> arrayDeque = new ArrayDeque<>();
        VocCommandType vocCommandType = VocCommandType.REQUEST_RANDOM_NUMBER;
        arrayDeque.add(vocCommandType);
        VocCommandType vocCommandType2 = VocCommandType.ENCRYPTED_LINK_ESTABLISH;
        arrayDeque.add(vocCommandType2);
        arrayDeque.add(VocCommandType.UNLOCK);
        arrayDeque.add(VocCommandType.UNLOCK_FINISH);
        UNLOCK_WORK_FLOW = arrayDeque;
        ArrayDeque<VocCommandType> arrayDeque2 = new ArrayDeque<>();
        arrayDeque2.add(vocCommandType);
        arrayDeque2.add(vocCommandType2);
        arrayDeque2.add(VocCommandType.GENERATE_KEY);
        arrayDeque2.add(VocCommandType.DISCONNECT_FOR_RECONNECT);
        arrayDeque2.add(VocCommandType.RECONNECT);
        arrayDeque2.add(vocCommandType);
        arrayDeque2.add(vocCommandType2);
        arrayDeque2.add(VocCommandType.ACTIVATE);
        arrayDeque2.add(VocCommandType.ACTIVATE_FINISH);
        ACTIVATE_WORK_FLOW = arrayDeque2;
        ArrayDeque<VocCommandType> arrayDeque3 = new ArrayDeque<>();
        arrayDeque3.add(vocCommandType);
        arrayDeque3.add(vocCommandType2);
        arrayDeque3.add(VocCommandType.RESET);
        arrayDeque3.add(VocCommandType.RESET_FINISH);
        RESET_WORK_FLOW = arrayDeque3;
        ArrayDeque<VocCommandType> arrayDeque4 = new ArrayDeque<>();
        arrayDeque4.add(vocCommandType);
        arrayDeque4.add(vocCommandType2);
        arrayDeque4.add(VocCommandType.BATTERY_LEVEL);
        arrayDeque4.add(VocCommandType.BATTERY_FINISH);
        BATTERY_WORK_FLOW = arrayDeque4;
    }

    public final long getCOMMUNICATION_TIMEOUT() {
        return COMMUNICATION_TIMEOUT;
    }

    public final long getSCAN_TIMEOUT() {
        return SCAN_TIMEOUT;
    }

    public final long getCONNECT_TIMEOUT() {
        return CONNECT_TIMEOUT;
    }

    public final long getRESET_INTERVAL() {
        return RESET_INTERVAL;
    }

    @NotNull
    public final String getSERVICE_UUID() {
        return SERVICE_UUID;
    }

    public final boolean getSCAN_NEED_RETRY() {
        return SCAN_NEED_RETRY;
    }

    public final long getCLEAN_UP_INTERVAL() {
        return CLEAN_UP_INTERVAL;
    }

    public final long getSESSION_TIMEOUT() {
        return SESSION_TIMEOUT;
    }

    @NotNull
    public final ArrayDeque<VocCommandType> getUNLOCK_WORK_FLOW() {
        return UNLOCK_WORK_FLOW;
    }

    @NotNull
    public final ArrayDeque<VocCommandType> getACTIVATE_WORK_FLOW() {
        return ACTIVATE_WORK_FLOW;
    }

    @NotNull
    public final ArrayDeque<VocCommandType> getRESET_WORK_FLOW() {
        return RESET_WORK_FLOW;
    }

    @NotNull
    public final ArrayDeque<VocCommandType> getBATTERY_WORK_FLOW() {
        return BATTERY_WORK_FLOW;
    }
}
