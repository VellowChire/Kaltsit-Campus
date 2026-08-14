package anet.channel.status;

import android.content.Context;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.HandoverSignalStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.p1574uc.webview.base.cyclone.BSError;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class HandoverSignalMonitor {
    public static CopyOnWriteArraySet<HandoverSignalListener> listeners = new CopyOnWriteArraySet<>();
    public static Context mContext = null;
    public static PhoneStateListener mPhoneStateListener = null;
    public static TelephonyManager mTelephonyManager = null;
    public static int signalDBM = Integer.MIN_VALUE;

    public interface HandoverSignalListener {
        void onServiceStateChanged(boolean z);

        void onSignalStrengthsChanged(int i, int i2);
    }

    public static int dueToGsmSignalCall(int i) {
        if (i == Integer.MAX_VALUE) {
            return -2;
        }
        return i;
    }

    public static int dueToSignalLevelCall(int i) {
        if (i < 0 || i > 5) {
            return -2;
        }
        return i;
    }

    public static void initialize(Context context) {
        if (AwcnConfig.isHandoverSignalOpened()) {
            handoverSignalListener(context);
        }
    }

    public static void handoverSignalListener(Context context) {
        final HandoverSignalStatistic handoverSignalStatistic = new HandoverSignalStatistic("handover_signal");
        try {
            mContext = context;
            if (mTelephonyManager == null) {
                if (context == null) {
                    Context context2 = GlobalAppRuntimeInfo.getContext();
                    mContext = context2;
                    if (context2 == null) {
                        return;
                    }
                }
                mTelephonyManager = (TelephonyManager) mContext.getSystemService("phone");
            }
            if (mPhoneStateListener == null) {
                mPhoneStateListener = new PhoneStateListener() { // from class: anet.channel.status.HandoverSignalMonitor.1
                    @Override // android.telephony.PhoneStateListener
                    public void onSignalStrengthsChanged(final SignalStrength signalStrength) {
                        super.onSignalStrengthsChanged(signalStrength);
                        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.HandoverSignalMonitor.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                handoverSignalStatistic.isSignalChanged = 1;
                                handoverSignalStatistic.brand = Build.BRAND;
                                handoverSignalStatistic.oriSignalLevel = signalStrength.getLevel();
                                HandoverSignalStatistic handoverSignalStatistic2 = handoverSignalStatistic;
                                handoverSignalStatistic2.signalLevel = HandoverSignalMonitor.dueToSignalLevelCall(handoverSignalStatistic2.oriSignalLevel);
                                handoverSignalStatistic.oriGsmSignalLevel = signalStrength.getGsmSignalStrength();
                                int unused = HandoverSignalMonitor.signalDBM = (handoverSignalStatistic.oriGsmSignalLevel * 2) + BSError.BSDIFF_OLD_FILE_SIZE_MISMATCA;
                                HandoverSignalStatistic handoverSignalStatistic3 = handoverSignalStatistic;
                                handoverSignalStatistic3.gsmSignalLevel = HandoverSignalMonitor.dueToGsmSignalCall(handoverSignalStatistic3.oriGsmSignalLevel);
                                HandoverSignalMonitor.onSignalChanged(handoverSignalStatistic.signalLevel, handoverSignalStatistic.gsmSignalLevel);
                                ALog.m356e("awcn.HandoverSignalMonitor", "onSignalStrengthsChanged", null, "globalSignalLevel", Integer.valueOf(handoverSignalStatistic.gsmSignalLevel));
                                AppMonitor.getInstance().commitStat(handoverSignalStatistic);
                            }
                        });
                    }

                    @Override // android.telephony.PhoneStateListener
                    public void onServiceStateChanged(final ServiceState serviceState) {
                        super.onServiceStateChanged(serviceState);
                        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.HandoverSignalMonitor.1.2
                            /* JADX WARN: Type inference failed for: r1v1 */
                            /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r1v4 */
                            @Override // java.lang.Runnable
                            public void run() {
                                HandoverSignalStatistic handoverSignalStatistic2 = new HandoverSignalStatistic("handover_signal_state");
                                handoverSignalStatistic2.handoverSignalState = 1;
                                handoverSignalStatistic2.brand = Build.BRAND;
                                ?? r1 = serviceState.getState() != 0 ? 0 : 1;
                                handoverSignalStatistic2.isServiceState = r1;
                                HandoverSignalMonitor.onServiceChanged(r1);
                                AppMonitor.getInstance().commitStat(handoverSignalStatistic2);
                            }
                        });
                    }
                };
            }
            mTelephonyManager.listen(mPhoneStateListener, 257);
        } catch (Exception e) {
            handoverSignalStatistic.errorMsg = "handover_error";
            ALog.m356e("awcn.HandoverSignalMonitor", "handoverSignalListener fail, e=" + e.toString(), null, new Object[0]);
            AppMonitor.getInstance().commitStat(handoverSignalStatistic);
        }
    }

    public static void onServiceChanged(final boolean z) {
        ALog.m356e("awcn.HandoverSignalMonitor", "onServiceStateChanged", null, "serviceState", Boolean.valueOf(z));
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.HandoverSignalMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = HandoverSignalMonitor.listeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((HandoverSignalListener) it.next()).onServiceStateChanged(z);
                    } catch (Exception e) {
                        ALog.m355e("awcn.HandoverSignalMonitor", "onServiceChanged exception.", null, e, new Object[0]);
                    }
                }
            }
        });
    }

    public static void onSignalChanged(final int i, final int i2) {
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.status.HandoverSignalMonitor.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = HandoverSignalMonitor.listeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((HandoverSignalListener) it.next()).onSignalStrengthsChanged(i, i2);
                    } catch (Exception e) {
                        ALog.m355e("awcn.HandoverSignalMonitor", "onSignalChanged exception.", null, e, new Object[0]);
                    }
                }
            }
        });
    }

    public static int signalDBM() {
        ALog.m356e("awcn.HandoverSignalMonitor", "[RUM] ", null, "signalDBM", Integer.valueOf(signalDBM));
        return signalDBM;
    }
}
