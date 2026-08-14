package anet.channel.entity;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.strategy.ConnProtocol;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import java.util.HashMap;
import java.util.Map;
import org.android.spdy.SpdyProtocol;

/* JADX INFO: loaded from: classes.dex */
public class ConnType {
    public static ConnType HTTP = new ConnType("http");
    public static ConnType HTTPS = new ConnType("https");
    public static Map<ConnProtocol, ConnType> connTypeMap = new HashMap();
    public String name;
    public String publicKey;
    public int spdyProtocol;

    @Deprecated
    public enum TypeLevel {
        SPDY,
        HTTP
    }

    public ConnType(String str) {
        this.name = str;
    }

    public static ConnType valueOf(ConnProtocol connProtocol) {
        if (connProtocol == null) {
            return null;
        }
        if ("http".equalsIgnoreCase(connProtocol.protocol)) {
            return HTTP;
        }
        if ("https".equalsIgnoreCase(connProtocol.protocol)) {
            return HTTPS;
        }
        synchronized (connTypeMap) {
            try {
                if (connTypeMap.containsKey(connProtocol)) {
                    return connTypeMap.get(connProtocol);
                }
                ConnType connType = new ConnType(connProtocol.toString());
                connType.publicKey = connProtocol.publicKey;
                if ("http2".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol |= 8;
                } else if ("spdy".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol |= 2;
                } else if ("h2s".equals(connProtocol.protocol)) {
                    connType.spdyProtocol = 40;
                } else if (LiveConfigKey.QUIC.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 12;
                } else if ("quicplain".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 32780;
                } else if ("http3".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 256;
                } else if ("http3_1rtt".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 8448;
                } else if ("http3plain".equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = SpdyProtocol.HTTP3_PLAIN;
                }
                if (connType.spdyProtocol == 0) {
                    return null;
                }
                if (!TextUtils.isEmpty(connProtocol.publicKey)) {
                    connType.spdyProtocol |= 128;
                    if ("1rtt".equalsIgnoreCase(connProtocol.rtt)) {
                        connType.spdyProtocol |= 8192;
                    } else {
                        if (!"0rtt".equalsIgnoreCase(connProtocol.rtt)) {
                            return null;
                        }
                        connType.spdyProtocol |= 4096;
                    }
                }
                connTypeMap.put(connProtocol, connType);
                return connType;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getTnetConType() {
        return this.spdyProtocol;
    }

    public int getTnetPublicKey(boolean z) {
        if ("cdn".equals(this.publicKey)) {
            return 1;
        }
        if (GlobalAppRuntimeInfo.getEnv() == ENV.TEST) {
            return 0;
        }
        if ("open".equals(this.publicKey)) {
            return z ? 11 : 10;
        }
        if ("acs".equals(this.publicKey)) {
            return z ? 4 : 3;
        }
        return -1;
    }

    public boolean isPublicKeyAuto() {
        return "auto".equals(this.publicKey);
    }

    public boolean isH2() {
        return (this.spdyProtocol & 8) != 0;
    }

    public boolean isH2S() {
        return this.spdyProtocol == 40;
    }

    public boolean isQuic() {
        return (this.spdyProtocol & 4) != 0;
    }

    public boolean isHTTP3() {
        int i = this.spdyProtocol;
        return i == 256 || i == 8448 || i == 33024;
    }

    public boolean is1RttHTTP3() {
        return isHTTP3() && (this.spdyProtocol & 8192) != 0;
    }

    public boolean isHttpType() {
        return equals(HTTP) || equals(HTTPS);
    }

    public boolean isSSL() {
        int i = this.spdyProtocol;
        return (i & 128) != 0 || (i & 32) != 0 || i == 12 || i == 256 || i == 8448 || equals(HTTPS);
    }

    public String toString() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ConnType)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.name.equals(((ConnType) obj).name);
    }

    @Deprecated
    public TypeLevel getTypeLevel() {
        if (isHttpType()) {
            return TypeLevel.HTTP;
        }
        return TypeLevel.SPDY;
    }

    public int getType() {
        if (equals(HTTP) || equals(HTTPS)) {
            return SessionType.SHORT_LINK;
        }
        return SessionType.LONG_LINK;
    }

    public int getProtocolType() {
        if (isHTTP3()) {
            return ProtocolType.UDP;
        }
        return ProtocolType.TCP;
    }

    public final int getPriority() {
        int i = this.spdyProtocol;
        if ((i & 8) != 0) {
            return 0;
        }
        return (i & 2) != 0 ? 1 : 2;
    }

    public static int compare(ConnType connType, ConnType connType2) {
        return connType.getPriority() - connType2.getPriority();
    }
}
