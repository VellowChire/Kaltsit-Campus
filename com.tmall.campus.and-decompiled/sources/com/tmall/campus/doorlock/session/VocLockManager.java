package com.tmall.campus.doorlock.session;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.doorlock.ActivateCallback;
import com.tmall.campus.doorlock.BatteryCallback;
import com.tmall.campus.doorlock.DisconnectCallback;
import com.tmall.campus.doorlock.JSBParams;
import com.tmall.campus.doorlock.ResetCallback;
import com.tmall.campus.doorlock.UnlockCallback;
import com.tmall.campus.doorlock.VOCError;
import com.tmall.campus.doorlock.VocLogger;
import com.tmall.campus.doorlock.VocStatistics;
import com.tmall.campus.doorlock.session.VocLockSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VocLockManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0005*\u00016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b9\u0010+J'\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010!¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u0004\u0018\u00010\u00152\b\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010\u0017J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010+R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, m86443d2 = {"Lcom/tmall/campus/doorlock/session/VocLockManager;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Lcom/tmall/campus/doorlock/JSBParams;", "params", "Lcom/tmall/campus/doorlock/UnlockCallback;", "callback", "", "unlock", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/UnlockCallback;)Ljava/lang/String;", "Lcom/tmall/campus/doorlock/ActivateCallback;", "activate", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/ActivateCallback;)Ljava/lang/String;", "Lcom/tmall/campus/doorlock/ResetCallback;", DXBindingXConstant.RESET, "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/ResetCallback;)Ljava/lang/String;", "Lcom/tmall/campus/doorlock/BatteryCallback;", "battery", "(Landroid/content/Context;Lcom/tmall/campus/doorlock/JSBParams;Lcom/tmall/campus/doorlock/BatteryCallback;)Ljava/lang/String;", ChannelProtocol.SessionId, "Lcom/tmall/campus/doorlock/session/VocLockSession;", "getSession", "(Ljava/lang/String;)Lcom/tmall/campus/doorlock/session/VocLockSession;", "removeSession", "", "completeSession", "(Ljava/lang/String;)V", "Lcom/tmall/campus/doorlock/VOCError;", "error", "message", "failSession", "(Ljava/lang/String;Lcom/tmall/campus/doorlock/VOCError;Ljava/lang/String;)V", "Lcom/tmall/campus/doorlock/DisconnectCallback;", "disconnect", "(Ljava/lang/String;Lcom/tmall/campus/doorlock/DisconnectCallback;)V", "disconnectAll", "(Lcom/tmall/campus/doorlock/DisconnectCallback;)V", Constants.KYE_MAC_ADDRESS, "findActiveSessionByMac", "generateSessionId", "()Ljava/lang/String;", "ensureCleanupTaskRunning", "()V", "cleanupExpiredSessions", "Ljava/util/concurrent/ConcurrentHashMap;", "sessions", "Ljava/util/concurrent/ConcurrentHashMap;", "Landroid/os/Handler;", "cleanupHandler", "Landroid/os/Handler;", "", "isCleanupTaskRunning", "Z", "com/tmall/campus/doorlock/session/VocLockManager$cleanupRunnable$1", "cleanupRunnable", "Lcom/tmall/campus/doorlock/session/VocLockManager$cleanupRunnable$1;", "<init>", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVocLockManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VocLockManager.kt\ncom/tmall/campus/doorlock/session/VocLockManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,366:1\n766#2:367\n857#2,2:368\n1855#2,2:370\n766#2:372\n857#2,2:373\n1855#2,2:375\n1774#2,4:377\n1855#2,2:381\n*S KotlinDebug\n*F\n+ 1 VocLockManager.kt\ncom/tmall/campus/doorlock/session/VocLockManager\n*L\n280#1:367\n280#1:368,2\n289#1:370,2\n326#1:372\n326#1:373,2\n332#1:375,2\n346#1:377,4\n360#1:381,2\n*E\n"})
public final class VocLockManager {
    public static boolean isCleanupTaskRunning;

    @NotNull
    public static final VocLockManager INSTANCE = new VocLockManager();

    @NotNull
    public static final ConcurrentHashMap<String, VocLockSession> sessions = new ConcurrentHashMap<>();

    @NotNull
    public static final Handler cleanupHandler = new Handler(Looper.getMainLooper());

    @NotNull
    public static final VocLockManager$cleanupRunnable$1 cleanupRunnable = new Runnable() { // from class: com.tmall.campus.doorlock.session.VocLockManager$cleanupRunnable$1
        @Override // java.lang.Runnable
        public void run() {
            VocLockManager.INSTANCE.cleanupExpiredSessions();
            if (!VocLockManager.sessions.isEmpty()) {
                VocLockManager.cleanupHandler.postDelayed(this, VocStatistics.INSTANCE.getCLEAN_UP_INTERVAL());
            } else {
                VocLockManager.isCleanupTaskRunning = false;
            }
        }
    };

    @Nullable
    public final String unlock(@NotNull Context context, @NotNull JSBParams params, @NotNull UnlockCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VocLockSession vocLockSessionFindActiveSessionByMac = findActiveSessionByMac(params.getMacAddress());
        if (vocLockSessionFindActiveSessionByMac != null) {
            Log.d("VocLockManager", "unlock: terminating existing session " + vocLockSessionFindActiveSessionByMac.getSessionId() + " for new unlock task");
            VocLogger.INSTANCE.report("job", "terminate existing session");
            String sessionId = vocLockSessionFindActiveSessionByMac.getSessionId();
            VOCError vOCError = VOCError.TASK_ABORTED;
            failSession(sessionId, vOCError, vOCError.getMessage());
        }
        String strGenerateSessionId = generateSessionId();
        VocLockSession vocLockSession = new VocLockSession(strGenerateSessionId, context, params, VocLockSession.OperationType.UNLOCK);
        vocLockSession.setUnlockCallback(callback);
        vocLockSession.getWorkflow().addAll(VocStatistics.INSTANCE.getUNLOCK_WORK_FLOW());
        vocLockSession.setTotalStartTime(System.currentTimeMillis());
        sessions.put(strGenerateSessionId, vocLockSession);
        ensureCleanupTaskRunning();
        return strGenerateSessionId;
    }

    @Nullable
    public final String activate(@NotNull Context context, @NotNull JSBParams params, @NotNull ActivateCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VocLockSession vocLockSessionFindActiveSessionByMac = findActiveSessionByMac(params.getMacAddress());
        if (vocLockSessionFindActiveSessionByMac != null) {
            Log.d("VocLockManager", "activate: terminating existing session " + vocLockSessionFindActiveSessionByMac.getSessionId() + " for new activate task");
            VocLogger.INSTANCE.report("job", "terminate existing session");
            String sessionId = vocLockSessionFindActiveSessionByMac.getSessionId();
            VOCError vOCError = VOCError.TASK_ABORTED;
            failSession(sessionId, vOCError, vOCError.getMessage());
        }
        String strGenerateSessionId = generateSessionId();
        VocLockSession vocLockSession = new VocLockSession(strGenerateSessionId, context, params, VocLockSession.OperationType.ACTIVATE);
        vocLockSession.setActivateCallback(callback);
        vocLockSession.getWorkflow().addAll(VocStatistics.INSTANCE.getACTIVATE_WORK_FLOW());
        vocLockSession.setTotalStartTime(System.currentTimeMillis());
        sessions.put(strGenerateSessionId, vocLockSession);
        ensureCleanupTaskRunning();
        return strGenerateSessionId;
    }

    @Nullable
    public final String reset(@NotNull Context context, @NotNull JSBParams params, @NotNull ResetCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VocLockSession vocLockSessionFindActiveSessionByMac = findActiveSessionByMac(params.getMacAddress());
        if (vocLockSessionFindActiveSessionByMac != null) {
            Log.d("VocLockManager", "reset: terminating existing session " + vocLockSessionFindActiveSessionByMac.getSessionId() + " for new reset task");
            VocLogger.INSTANCE.report("job", "terminate existing session");
            String sessionId = vocLockSessionFindActiveSessionByMac.getSessionId();
            VOCError vOCError = VOCError.TASK_ABORTED;
            failSession(sessionId, vOCError, vOCError.getMessage());
        }
        String strGenerateSessionId = generateSessionId();
        VocLockSession vocLockSession = new VocLockSession(strGenerateSessionId, context, params, VocLockSession.OperationType.RESET);
        vocLockSession.setResetCallback(callback);
        vocLockSession.getWorkflow().addAll(VocStatistics.INSTANCE.getRESET_WORK_FLOW());
        vocLockSession.setTotalStartTime(System.currentTimeMillis());
        sessions.put(strGenerateSessionId, vocLockSession);
        ensureCleanupTaskRunning();
        return strGenerateSessionId;
    }

    @Nullable
    public final String battery(@NotNull Context context, @NotNull JSBParams params, @NotNull BatteryCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VocLockSession vocLockSessionFindActiveSessionByMac = findActiveSessionByMac(params.getMacAddress());
        if (vocLockSessionFindActiveSessionByMac != null) {
            Log.d("VocLockManager", "battery: terminating existing session " + vocLockSessionFindActiveSessionByMac.getSessionId() + " for new battery task");
            VocLogger.INSTANCE.report("job", "terminate existing session");
            String sessionId = vocLockSessionFindActiveSessionByMac.getSessionId();
            VOCError vOCError = VOCError.TASK_ABORTED;
            failSession(sessionId, vOCError, vOCError.getMessage());
        }
        String strGenerateSessionId = generateSessionId();
        VocLockSession vocLockSession = new VocLockSession(strGenerateSessionId, context, params, VocLockSession.OperationType.BATTERY);
        vocLockSession.setBatteryCallback(callback);
        vocLockSession.getWorkflow().addAll(VocStatistics.INSTANCE.getBATTERY_WORK_FLOW());
        vocLockSession.setTotalStartTime(System.currentTimeMillis());
        sessions.put(strGenerateSessionId, vocLockSession);
        ensureCleanupTaskRunning();
        return strGenerateSessionId;
    }

    @Nullable
    public final VocLockSession getSession(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return sessions.get(sessionId);
    }

    @Nullable
    public final VocLockSession removeSession(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        StringBuilder sb = new StringBuilder();
        sb.append("removeSession: ");
        ConcurrentHashMap<String, VocLockSession> concurrentHashMap = sessions;
        sb.append(concurrentHashMap.size());
        sb.append(' ');
        sb.append(sessionId);
        Log.d("VocLockManager", sb.toString());
        VocLockSession vocLockSessionRemove = concurrentHashMap.remove(sessionId);
        if (vocLockSessionRemove != null) {
            vocLockSessionRemove.cleanup();
        }
        return vocLockSessionRemove;
    }

    public final void completeSession(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        VocLockSession vocLockSession = sessions.get(sessionId);
        if (vocLockSession != null) {
            vocLockSession.updateState(VocLockSession.SessionState.COMPLETED);
        }
        removeSession(sessionId);
    }

    public static /* synthetic */ void failSession$default(VocLockManager vocLockManager, String str, VOCError vOCError, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        vocLockManager.failSession(str, vOCError, str2);
    }

    public final void failSession(@NotNull final String sessionId, @NotNull VOCError error, @Nullable String message) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(error, "error");
        VocLockSession vocLockSession = sessions.get(sessionId);
        if (vocLockSession == null) {
            return;
        }
        VocLogger vocLogger = VocLogger.INSTANCE;
        String[] strArr = new String[4];
        strArr[0] = vocLockSession.getOperationType().name();
        strArr[1] = error.name();
        strArr[2] = message == null ? "" : message;
        String macAddress = vocLockSession.getParams().getMacAddress();
        strArr[3] = macAddress != null ? macAddress : "";
        vocLogger.report("error", strArr);
        vocLockSession.recordError(error, message);
        vocLockSession.callErrorCallback();
        cleanupHandler.postDelayed(new Runnable() { // from class: com.tmall.campus.doorlock.session.VocLockManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VocLockManager.failSession$lambda$4(sessionId);
            }
        }, VocStatistics.INSTANCE.getRESET_INTERVAL() + ((long) 200));
    }

    public static final void failSession$lambda$4(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "$sessionId");
        INSTANCE.removeSession(sessionId);
    }

    @SuppressLint({"MissingPermission"})
    public final void disconnect(@NotNull String sessionId, @Nullable DisconnectCallback callback) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        VocLockSession vocLockSession = sessions.get(sessionId);
        if (vocLockSession == null) {
            if (callback != null) {
                callback.onDisconnectFailed();
                return;
            }
            return;
        }
        Log.d("VocLockManager", "disconnect session: " + sessionId);
        try {
            vocLockSession.getTimeOutHandler().removeCallbacksAndMessages(null);
            BluetoothGatt bluetoothGatt = vocLockSession.getBluetoothGatt();
            if (bluetoothGatt != null) {
                bluetoothGatt.disconnect();
            }
            BluetoothGatt bluetoothGatt2 = vocLockSession.getBluetoothGatt();
            if (bluetoothGatt2 != null) {
                bluetoothGatt2.close();
            }
            vocLockSession.setBluetoothGatt(null);
            vocLockSession.updateState(VocLockSession.SessionState.COMPLETED);
            removeSession(sessionId);
            if (callback != null) {
                callback.onDisconnectSuccess();
            }
        } catch (Exception e) {
            Log.e("VocLockManager", "disconnect bluetooth error: " + e.getMessage());
            vocLockSession.updateState(VocLockSession.SessionState.COMPLETED);
            removeSession(sessionId);
            if (callback != null) {
                callback.onDisconnectFailed();
            }
        }
    }

    public final void disconnectAll(@Nullable DisconnectCallback callback) {
        Collection<VocLockSession> collectionValues = sessions.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((VocLockSession) obj).isActive()) {
                arrayList.add(obj);
            }
        }
        Log.d("VocLockManager", "disconnectAll: found " + arrayList.size() + " active sessions");
        if (arrayList.isEmpty()) {
            if (callback != null) {
                callback.onDisconnectSuccess();
            }
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                INSTANCE.disconnect(((VocLockSession) it.next()).getSessionId(), callback);
            }
        }
    }

    public final VocLockSession findActiveSessionByMac(String macAddress) {
        Object obj = null;
        if (macAddress == null || StringsKt__StringsJVMKt.isBlank(macAddress)) {
            return null;
        }
        Collection<VocLockSession> collectionValues = sessions.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            VocLockSession vocLockSession = (VocLockSession) next;
            String macAddress2 = vocLockSession.getParams().getMacAddress();
            if (macAddress2 != null && StringsKt__StringsJVMKt.equals(macAddress2, macAddress, true) && vocLockSession.isActive()) {
                obj = next;
                break;
            }
        }
        return (VocLockSession) obj;
    }

    public final String generateSessionId() {
        StringBuilder sb = new StringBuilder();
        sb.append("voc_");
        sb.append(System.currentTimeMillis());
        sb.append('_');
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(StringsKt___StringsKt.take(string, 8));
        return sb.toString();
    }

    public final void ensureCleanupTaskRunning() {
        if (isCleanupTaskRunning || !(!sessions.isEmpty())) {
            return;
        }
        isCleanupTaskRunning = true;
        cleanupHandler.postDelayed(cleanupRunnable, VocStatistics.INSTANCE.getCLEAN_UP_INTERVAL());
    }

    public final void cleanupExpiredSessions() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Collection<VocLockSession> collectionValues = sessions.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList<VocLockSession> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            VocLockSession vocLockSession = (VocLockSession) obj;
            if ((jCurrentTimeMillis - vocLockSession.getCreateTime() > VocStatistics.INSTANCE.getSESSION_TIMEOUT() && vocLockSession.isActive()) || (vocLockSession.isFinished() && jCurrentTimeMillis - vocLockSession.getCreateTime() > 5000)) {
                arrayList.add(obj);
            }
        }
        for (VocLockSession vocLockSession2 : arrayList) {
            if (vocLockSession2.isActive()) {
                Intrinsics.checkNotNull(vocLockSession2);
                VocLockSession.recordError$default(vocLockSession2, VOCError.COMMUNICATION_TIMEOUT, null, 2, null);
                vocLockSession2.callErrorCallback();
            }
            INSTANCE.removeSession(vocLockSession2.getSessionId());
        }
    }
}
