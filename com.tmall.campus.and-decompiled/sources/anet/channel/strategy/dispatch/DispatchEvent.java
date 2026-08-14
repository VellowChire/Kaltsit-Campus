package anet.channel.strategy.dispatch;

import anet.channel.statist.AmdcStatistic;

/* JADX INFO: loaded from: classes.dex */
public class DispatchEvent {
    public String accessPoint = "def";
    public AmdcStatistic amdcStatistic;
    public final int eventType;
    public final Object extraObject;

    public DispatchEvent(int i, Object obj, AmdcStatistic amdcStatistic) {
        this.eventType = i;
        this.extraObject = obj;
        this.amdcStatistic = amdcStatistic;
    }

    public synchronized void setAccessPoint(String str) {
        if (str != null) {
            if (!"".equalsIgnoreCase(str) && !str.isEmpty()) {
                this.accessPoint = str;
            }
        }
    }
}
