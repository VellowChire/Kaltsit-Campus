package anet.channel.detect;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class NetworkDetector {
    public static HorseRaceDetector horseRaceDetector = new HorseRaceDetector();
    public static ExceptionDetector exceptionDetector = new ExceptionDetector();
    public static MTUDetector mtuDetector = new MTUDetector();
    public static AtomicBoolean isInit = new AtomicBoolean(false);
    public static RTTDetector rttDetector = new RTTDetector();

    public static void registerListener() {
        try {
            if (isInit.compareAndSet(false, true)) {
                ALog.m357i("awcn.NetworkDetector", "registerListener", null, new Object[0]);
                horseRaceDetector.register();
                exceptionDetector.register();
                mtuDetector.register();
                rttDetector.register();
            }
        } catch (Exception e) {
            ALog.m355e("awcn.NetworkDetector", "[registerListener]error", null, e, new Object[0]);
        }
    }

    public static void commitDetect(RequestStatistic requestStatistic) {
        if (isInit.get()) {
            exceptionDetector.commitDetect(requestStatistic);
        }
    }

    public static int getAvailableMTU() {
        int availableMTU = mtuDetector.getAvailableMTU();
        int availableMTU2 = exceptionDetector.getAvailableMTU();
        if (availableMTU <= 0 || availableMTU2 <= 0) {
            return availableMTU > 0 ? availableMTU : availableMTU2;
        }
        return Math.min(availableMTU, availableMTU2);
    }

    public static IRTTDetector getRTTDetector() {
        return rttDetector;
    }
}
