package anet.channel;

import anet.channel.entity.ProtocolType;
import anet.channel.entity.SessionType;

/* JADX INFO: loaded from: classes.dex */
public class SessionParamStat {
    public int forceCellType;
    public boolean isNoStrategy;
    public boolean isRetry;
    public int protocolType;
    public String req;
    public UseRetryType retryType;
    public int sessionFlag;
    public int sessionType;

    public enum UseConnectType {
        DEFAULT,
        IPV6,
        H3,
        INVALID_STRATEGY,
        UNIT,
        ACCESS_POINT,
        DEF_NIC
    }

    public enum UseRetryType {
        SHORT_LINK,
        LONG_LINK,
        AMDC_LONG_LINK,
        VALID_AMDC_LONG_LINK
    }

    public SessionParamStat(int i) {
        this.req = "";
        this.isRetry = false;
        this.retryType = UseRetryType.SHORT_LINK;
        this.sessionFlag = UseConnectType.DEFAULT.ordinal();
        this.isNoStrategy = false;
        this.forceCellType = -1;
        this.sessionType = SessionType.ALL;
        this.protocolType = ProtocolType.ALL;
        this.sessionFlag = i;
    }

    public SessionParamStat(String str, boolean z, int i, int i2) {
        this.req = "";
        this.isRetry = false;
        this.retryType = UseRetryType.SHORT_LINK;
        this.sessionFlag = UseConnectType.DEFAULT.ordinal();
        this.isNoStrategy = false;
        this.forceCellType = -1;
        this.sessionType = SessionType.ALL;
        this.protocolType = ProtocolType.ALL;
        this.req = str;
        this.isRetry = z;
        this.forceCellType = i2;
        if (i < 0 || i >= UseConnectType.values().length) {
            return;
        }
        this.retryType = UseRetryType.values()[i];
    }
}
