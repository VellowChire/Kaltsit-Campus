package anet.channel.monitor;

import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.alipay.sdk.p048m.p087u.C3774b;

/* JADX INFO: loaded from: classes.dex */
public class BandWidthSampler {
    public static volatile boolean isNetworkMeterStarted = false;
    public static long mKalmanDataSize = 0;
    public static long mKalmanTimeUsed = 0;
    public static int mReceivedDataCount = 0;
    public static long mReceivedRequestFinishedTimePre = 0;
    public static long mReceivedRequestStartTimePre = 0;
    public static long mSpeedKalmanCount = 0;
    public static double speed = 0.0d;
    public static double speedPre = 0.0d;
    public static double speedPrePre = 0.0d;
    public static double speedThreshold = 40.0d;
    public int currentNetworkSpeed;
    public NetWorkKalmanFilter mNetWorkKalmanFilter;
    public int mSinceLastNotification;

    public static class StaticHolder {
        public static BandWidthSampler instance = new BandWidthSampler();
    }

    public static /* synthetic */ int access$208(BandWidthSampler bandWidthSampler) {
        int i = bandWidthSampler.mSinceLastNotification;
        bandWidthSampler.mSinceLastNotification = i + 1;
        return i;
    }

    public static BandWidthSampler getInstance() {
        return StaticHolder.instance;
    }

    public BandWidthSampler() {
        this.currentNetworkSpeed = 5;
        this.mSinceLastNotification = 0;
        this.mNetWorkKalmanFilter = new NetWorkKalmanFilter();
        NetworkStatusHelper.addStatusChangeListener(new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.monitor.BandWidthSampler.1
            @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
            public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
                BandWidthSampler.this.mNetWorkKalmanFilter.ResetKalmanParams();
                BandWidthSampler.mSpeedKalmanCount = 0L;
                BandWidthSampler.this.startNetworkMeter();
            }
        });
    }

    public int getNetworkSpeed() {
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            return 1;
        }
        return this.currentNetworkSpeed;
    }

    public synchronized void startNetworkMeter() {
        try {
            ALog.m357i("awcn.BandWidthSampler", "[startNetworkMeter]", null, "NetworkStatus", NetworkStatusHelper.getStatus());
        } catch (Exception e) {
            ALog.m358w("awcn.BandWidthSampler", "startNetworkMeter fail.", null, e, new Object[0]);
        }
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.G2) {
            isNetworkMeterStarted = false;
        } else {
            isNetworkMeterStarted = true;
        }
    }

    public void onDataReceived(final long j, final long j2, final long j3) {
        if (isNetworkMeterStarted) {
            if (ALog.isPrintLog(1)) {
                ALog.m354d("awcn.BandWidthSampler", "onDataReceived", null, "mRequestStartTime", Long.valueOf(j), "mRequestFinishedTime", Long.valueOf(j2), "mRequestDataSize", Long.valueOf(j3));
            }
            if (j3 <= C3774b.f5560a || j >= j2) {
                return;
            }
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.monitor.BandWidthSampler.2
                @Override // java.lang.Runnable
                public void run() {
                    BandWidthSampler.mReceivedDataCount++;
                    BandWidthSampler.mKalmanDataSize += j3;
                    if (BandWidthSampler.mReceivedDataCount == 1) {
                        BandWidthSampler.mKalmanTimeUsed = j2 - j;
                    }
                    int i = BandWidthSampler.mReceivedDataCount;
                    if (i >= 2 && i <= 3) {
                        long j4 = j;
                        long j5 = BandWidthSampler.mReceivedRequestFinishedTimePre;
                        if (j4 >= j5) {
                            BandWidthSampler.mKalmanTimeUsed += j2 - j4;
                        } else if (j4 < j5) {
                            long j6 = j2;
                            if (j6 >= j5) {
                                long j7 = BandWidthSampler.mKalmanTimeUsed + (j6 - j4);
                                BandWidthSampler.mKalmanTimeUsed = j7;
                                BandWidthSampler.mKalmanTimeUsed = j7 - (BandWidthSampler.mReceivedRequestFinishedTimePre - j4);
                            }
                        }
                    }
                    BandWidthSampler.mReceivedRequestStartTimePre = j;
                    BandWidthSampler.mReceivedRequestFinishedTimePre = j2;
                    if (BandWidthSampler.mReceivedDataCount == 3) {
                        BandWidthSampler.speed = (long) BandWidthSampler.this.mNetWorkKalmanFilter.addMeasurement(BandWidthSampler.mKalmanDataSize, BandWidthSampler.mKalmanTimeUsed);
                        BandWidthSampler.mSpeedKalmanCount++;
                        BandWidthSampler.access$208(BandWidthSampler.this);
                        if (BandWidthSampler.mSpeedKalmanCount > 30) {
                            BandWidthSampler.this.mNetWorkKalmanFilter.ResetKalmanParams();
                            BandWidthSampler.mSpeedKalmanCount = 3L;
                        }
                        double d = (BandWidthSampler.speed * 0.68d) + (BandWidthSampler.speedPre * 0.27d) + (BandWidthSampler.speedPrePre * 0.05d);
                        BandWidthSampler.speedPrePre = BandWidthSampler.speedPre;
                        BandWidthSampler.speedPre = BandWidthSampler.speed;
                        if (BandWidthSampler.speed < BandWidthSampler.speedPrePre * 0.65d || BandWidthSampler.speed > BandWidthSampler.speedPrePre * 2.0d) {
                            BandWidthSampler.speed = d;
                        }
                        if (ALog.isPrintLog(1)) {
                            ALog.m354d("awcn.BandWidthSampler", "NetworkSpeed", null, "mKalmanDataSize", Long.valueOf(BandWidthSampler.mKalmanDataSize), "mKalmanTimeUsed", Long.valueOf(BandWidthSampler.mKalmanTimeUsed), "speed", Double.valueOf(BandWidthSampler.speed), "mSpeedKalmanCount", Long.valueOf(BandWidthSampler.mSpeedKalmanCount));
                        }
                        if (BandWidthSampler.this.mSinceLastNotification > 5 || BandWidthSampler.mSpeedKalmanCount == 2) {
                            BandWidthListenerHelper.getInstance().onNetworkSpeedValueNotify(BandWidthSampler.speed);
                            BandWidthSampler.this.mSinceLastNotification = 0;
                            BandWidthSampler.this.currentNetworkSpeed = BandWidthSampler.speed >= BandWidthSampler.speedThreshold ? 5 : 1;
                            ALog.m357i("awcn.BandWidthSampler", "NetworkSpeed notification!", null, "Send Network quality notification.");
                        }
                        BandWidthSampler.mKalmanTimeUsed = 0L;
                        BandWidthSampler.mKalmanDataSize = 0L;
                        BandWidthSampler.mReceivedDataCount = 0;
                    }
                }
            });
        }
    }
}
