package com.alibaba.analytics.core.network;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.UTMCDevice;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkOperatorUtil {
    public static String mCurrentNetworkOperator = "Unknown";
    public static SubscriptionManager mSubscriptionManager;

    public static synchronized String getCurrentNetworkOperatorName() {
        return mCurrentNetworkOperator;
    }

    public static synchronized void registerSIMCardChangedInHandler(final Context context) throws Exception {
        if (mSubscriptionManager == null) {
            new NetworkOperatorHandler(Looper.getMainLooper()).postTask(new Runnable() { // from class: com.alibaba.analytics.core.network.NetworkOperatorUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    NetworkOperatorUtil.registerSIMCardChanged(context);
                }
            });
        }
    }

    @TargetApi(22)
    public static synchronized void registerSIMCardChanged(final Context context) {
        if (mSubscriptionManager == null) {
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                mSubscriptionManager = subscriptionManager;
                if (subscriptionManager == null) {
                    Logger.m1865d("NetworkOperatorUtil", "SubscriptionManager is null");
                } else {
                    mSubscriptionManager.addOnSubscriptionsChangedListener(new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.alibaba.analytics.core.network.NetworkOperatorUtil.2
                        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
                        public void onSubscriptionsChanged() {
                            super.onSubscriptionsChanged();
                            Logger.m1865d("NetworkOperatorUtil", "onSubscriptionsChanged");
                            NetworkOperatorUtil.updateNetworkOperatorName(context);
                            Logger.m1865d("NetworkOperatorUtil", "CurrentNetworkOperator", NetworkOperatorUtil.mCurrentNetworkOperator);
                            UTMCDevice.updateUTMCDeviceNetworkStatus(context);
                        }
                    });
                    Logger.m1865d("NetworkOperatorUtil", "addOnSubscriptionsChangedListener");
                }
            } catch (Throwable th) {
                Logger.m1867e("NetworkOperatorUtil", th, new Object[0]);
            }
        }
    }

    public static synchronized void updateNetworkOperatorName(Context context) {
        TelephonyManager telephonyManager;
        Logger.m1871sd("NetworkOperatorUtil", "updateNetworkOperatorName");
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Exception e) {
            Logger.m1867e("NetworkOperatorUtil", e, new Object[0]);
        }
        if (telephonyManager == null) {
            mCurrentNetworkOperator = "Unknown";
            return;
        }
        if (telephonyManager.getSimState() == 5) {
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator)) {
                String simOperatorName = telephonyManager.getSimOperatorName();
                if (TextUtils.isEmpty(simOperatorName)) {
                    mCurrentNetworkOperator = "Unknown";
                    return;
                } else {
                    mCurrentNetworkOperator = simOperatorName;
                    return;
                }
            }
            if (!simOperator.equals("46000") && !simOperator.equals("46002") && !simOperator.equals("46007") && !simOperator.equals("46008")) {
                if (!simOperator.equals("46001") && !simOperator.equals("46006") && !simOperator.equals("46009")) {
                    if (!simOperator.equals("46003") && !simOperator.equals("46005") && !simOperator.equals("46011")) {
                        String simOperatorName2 = telephonyManager.getSimOperatorName();
                        if (TextUtils.isEmpty(simOperatorName2)) {
                            mCurrentNetworkOperator = "Unknown";
                            return;
                        } else {
                            mCurrentNetworkOperator = simOperatorName2;
                            return;
                        }
                    }
                    mCurrentNetworkOperator = "中国电信";
                    return;
                }
                mCurrentNetworkOperator = "中国联通";
                return;
            }
            mCurrentNetworkOperator = "中国移动";
            return;
        }
        mCurrentNetworkOperator = "Unknown";
    }

    public static class NetworkOperatorHandler extends Handler {
        public NetworkOperatorHandler(Looper looper) {
            super(looper);
        }

        public void postTask(Runnable runnable) {
            Logger.m1870sd();
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    try {
                        ((Runnable) obj).run();
                    } catch (Throwable th) {
                        Logger.m1867e("NetworkOperatorUtil", th, new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                Logger.m1867e("NetworkOperatorUtil", th2, new Object[0]);
            }
            super.handleMessage(message);
        }
    }
}
