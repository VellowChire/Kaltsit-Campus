package anet.channel;

import anet.channel.heartbeat.IHeartbeat;
import anet.channel.session.TnetSpdySession;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SessionInfo {
    public final IAuth auth;
    public final CustomDataFrameCb customDataFrameCb;

    @Deprecated
    public final DataFrameCb dataFrameCb;
    public final IHeartbeat heartbeat;
    public final String host;
    public final boolean isAccs;
    public final boolean isKeepAlive;

    @Deprecated
    public static SessionInfo create(String str, boolean z, boolean z2, IAuth iAuth, IHeartbeat iHeartbeat, DataFrameCb dataFrameCb) {
        return new SessionInfo(str, z, z2, iAuth, iHeartbeat, dataFrameCb);
    }

    public static SessionInfo create(String str, boolean z, boolean z2, IAuth iAuth, IHeartbeat iHeartbeat, CustomDataFrameCb customDataFrameCb) {
        return new SessionInfo(str, z, z2, iAuth, iHeartbeat, null, customDataFrameCb);
    }

    public SessionInfo(String str, boolean z, boolean z2, IAuth iAuth, IHeartbeat iHeartbeat, final DataFrameCb dataFrameCb) {
        this(str, z, z2, iAuth, iHeartbeat, dataFrameCb, dataFrameCb == null ? null : new CustomDataFrameCb() { // from class: anet.channel.SessionInfo.1
            @Override // anet.channel.CustomDataFrameCb
            public void onDataReceive(TnetSpdySession tnetSpdySession, byte[] bArr, int i, int i2, int i3, Map<String, Object> map) {
                dataFrameCb.onDataReceive(tnetSpdySession, bArr, i, i2);
            }

            @Override // anet.channel.CustomDataFrameCb
            public void onException(int i, int i2, boolean z3, String str2, Map<String, Object> map) {
                dataFrameCb.onException(i, i2, z3, str2);
            }
        });
    }

    public SessionInfo(String str, boolean z, boolean z2, IAuth iAuth, IHeartbeat iHeartbeat, DataFrameCb dataFrameCb, CustomDataFrameCb customDataFrameCb) {
        this.host = str;
        this.isAccs = z2;
        this.auth = iAuth;
        this.isKeepAlive = z;
        this.heartbeat = iHeartbeat;
        this.dataFrameCb = dataFrameCb;
        this.customDataFrameCb = customDataFrameCb;
    }
}
