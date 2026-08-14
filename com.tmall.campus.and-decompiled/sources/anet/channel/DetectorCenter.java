package anet.channel;

import anet.channel.detect.HttpStrategyDetector;
import anet.channel.detect.Ipv6Detector;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.util.Inet64Util;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class DetectorCenter {
    public static AtomicBoolean isInit = new AtomicBoolean(false);

    public static void init() {
        if (isInit.compareAndSet(false, true)) {
            if (GlobalAppRuntimeInfo.isTargetProcess()) {
                if (AwcnConfig.isDetectCenterEnable()) {
                    Http3ConnectionDetector.registerListener();
                }
                if (AwcnConfig.isHttpDetectEnable()) {
                    HttpStrategyDetector.init();
                }
            }
            Ipv6Detector.registerListener();
            Inet64Util.registerListener();
        }
    }
}
