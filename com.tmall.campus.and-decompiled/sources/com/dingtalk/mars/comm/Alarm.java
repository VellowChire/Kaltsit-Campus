package com.dingtalk.mars.comm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Process;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.dingtalk.bifrost.Bifrost;
import com.dingtalk.bifrost.BifrostEnvUtils;
import com.dingtalk.mobile.common.transport.utils.BifrostLogCatUtil;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class Alarm extends BroadcastReceiver {
    private static final String KEXTRA_ID = "ID";
    private static final String KEXTRA_PID = "PID";
    private static final String TAG = "bifrost.Alarm";
    private static TreeSet<Object[]> alarm_waiting_set = new TreeSet<>(new ComparatorAlarm());
    private static Alarm bc_alarm;
    private static WakerLock wakerlock;

    public enum TSetData {
        ID,
        WAITTIME,
        PENDINGINTENT
    }

    private native void onAlarm(long j);

    public static class ComparatorAlarm implements Comparator<Object[]> {
        private ComparatorAlarm() {
        }

        @Override // java.util.Comparator
        public int compare(Object[] objArr, Object[] objArr2) {
            TSetData tSetData = TSetData.ID;
            return (int) (((Long) objArr[tSetData.ordinal()]).longValue() - ((Long) objArr2[tSetData.ordinal()]).longValue());
        }
    }

    public static void resetAlarm(Context context) {
        synchronized (alarm_waiting_set) {
            if (context == null) {
                try {
                    context = BifrostEnvUtils.getContext();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator<Object[]> it = alarm_waiting_set.iterator();
            while (it.hasNext()) {
                cancelAlarmMgr(context, (PendingIntent) it.next()[TSetData.PENDINGINTENT.ordinal()]);
            }
            alarm_waiting_set.clear();
            Alarm alarm = bc_alarm;
            if (alarm != null) {
                context.unregisterReceiver(alarm);
                bc_alarm = null;
            }
        }
    }

    public static boolean start(long j, int i, Context context) {
        try {
            if (!Bifrost.getSwchmng().enableBifrostUseAlarm()) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (i < 0) {
                return false;
            }
            if (context == null) {
                context = BifrostEnvUtils.getContext();
            }
            if (context == null) {
                return false;
            }
            synchronized (alarm_waiting_set) {
                try {
                    if (wakerlock == null) {
                        wakerlock = new WakerLock(context);
                        BifrostLogCatUtil.info(TAG, "start new wakerlock");
                    }
                    if (bc_alarm == null) {
                        Alarm alarm = new Alarm();
                        bc_alarm = alarm;
                        context.registerReceiver(alarm, new IntentFilter("ALARM_ACTION(" + String.valueOf(Process.myPid()) + ")"));
                    }
                    Iterator<Object[]> it = alarm_waiting_set.iterator();
                    while (it.hasNext()) {
                        if (((Long) it.next()[TSetData.ID.ordinal()]).longValue() == j) {
                            return false;
                        }
                    }
                    if (i >= 0) {
                        jElapsedRealtime += (long) i;
                    }
                    PendingIntent alarmMgr = setAlarmMgr(j, jElapsedRealtime, context);
                    if (alarmMgr == null) {
                        return false;
                    }
                    alarm_waiting_set.add(new Object[]{Long.valueOf(j), Long.valueOf(jElapsedRealtime), alarmMgr});
                    return true;
                } finally {
                }
            }
        } catch (Throwable th) {
            BifrostLogCatUtil.error(TAG, "start error", th);
            return false;
        }
    }

    public static boolean stop(long j, Context context) {
        if (context == null) {
            try {
                context = BifrostEnvUtils.getContext();
            } catch (Throwable th) {
                BifrostLogCatUtil.error(TAG, "stop error", th);
            }
        }
        if (context == null) {
            BifrostLogCatUtil.error(TAG, "context==null");
            return false;
        }
        synchronized (alarm_waiting_set) {
            try {
                if (wakerlock == null) {
                    wakerlock = new WakerLock(context);
                    BifrostLogCatUtil.info(TAG, "stop new wakerlock");
                }
                if (bc_alarm == null) {
                    bc_alarm = new Alarm();
                    context.registerReceiver(bc_alarm, new IntentFilter());
                    BifrostLogCatUtil.info(TAG, "stop new Alarm");
                }
                Iterator<Object[]> it = alarm_waiting_set.iterator();
                while (it.hasNext()) {
                    Object[] next = it.next();
                    if (((Long) next[TSetData.ID.ordinal()]).longValue() == j) {
                        cancelAlarmMgr(context, (PendingIntent) next[TSetData.PENDINGINTENT.ordinal()]);
                        it.remove();
                        return true;
                    }
                }
                return false;
            } finally {
            }
        }
    }

    private static PendingIntent setAlarmMgr(long j, long j2, Context context) {
        if (context == null) {
            try {
                context = BifrostEnvUtils.getContext();
            } catch (Throwable th) {
                BifrostLogCatUtil.error(TAG, "setAlarmMgr error", th);
                return null;
            }
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            BifrostLogCatUtil.error(TAG, "am == null");
            return null;
        }
        Intent intent = new Intent();
        intent.setAction("ALARM_ACTION(" + String.valueOf(Process.myPid()) + ")");
        intent.putExtra(KEXTRA_ID, j);
        intent.putExtra(KEXTRA_PID, Process.myPid());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) j, intent, 335544320);
        try {
            alarmManager.setExact(2, j2, broadcast);
        } catch (Throwable unused) {
            alarmManager.set(2, j2, broadcast);
        }
        return broadcast;
    }

    private static boolean cancelAlarmMgr(Context context, PendingIntent pendingIntent) {
        if (context == null) {
            try {
                context = BifrostEnvUtils.getContext();
            } catch (Throwable th) {
                BifrostLogCatUtil.error(TAG, "cancelAlarmMgr error", th);
                return false;
            }
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager == null) {
            BifrostLogCatUtil.error(TAG, "am == null");
            return false;
        }
        if (pendingIntent == null) {
            BifrostLogCatUtil.error(TAG, "pendingIntent == null");
            return false;
        }
        alarmManager.cancel(pendingIntent);
        pendingIntent.cancel();
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        try {
            long longExtra = intent.getLongExtra(KEXTRA_ID, 0L);
            Long lValueOf = Long.valueOf(longExtra);
            boolean z = false;
            int intExtra = intent.getIntExtra(KEXTRA_PID, 0);
            if (0 == longExtra || intExtra == 0 || intExtra != Process.myPid()) {
                return;
            }
            synchronized (alarm_waiting_set) {
                try {
                    Iterator<Object[]> it = alarm_waiting_set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((Long) it.next()[TSetData.ID.ordinal()]).equals(lValueOf)) {
                            it.remove();
                            z = true;
                            break;
                        }
                    }
                } finally {
                }
            }
            WakerLock wakerLock = wakerlock;
            if (wakerLock != null) {
                wakerLock.lock(200L);
            }
            if (z) {
                onAlarm(longExtra);
            }
        } catch (Throwable th) {
            BifrostLogCatUtil.error(TAG, "onReceive error", th);
        }
    }
}
