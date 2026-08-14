package anet.channel.strategy;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class ConnEvent {
    public boolean isSuccess = false;
    public long connTime = LongCompanionObject.MAX_VALUE;
    public boolean isAccs = false;
    public boolean isTunnel = false;
    public boolean isForceCell = false;
    public ProxyStrategy useProxyStrategy = null;

    public String toString() {
        return this.isSuccess ? "ConnEvent#Success" : "ConnEvent#Fail";
    }
}
