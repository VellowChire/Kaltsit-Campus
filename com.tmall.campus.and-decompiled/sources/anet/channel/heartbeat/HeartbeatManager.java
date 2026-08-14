package anet.channel.heartbeat;

/* JADX INFO: loaded from: classes.dex */
public class HeartbeatManager {
    public static IHeartbeat getDefaultHeartbeat() {
        return new DefaultHeartbeatImpl();
    }

    public static IHeartbeat getDefaultBackgroundAccsHeartbeat() {
        return new DefaultBgAccsHeartbeatImpl();
    }
}
