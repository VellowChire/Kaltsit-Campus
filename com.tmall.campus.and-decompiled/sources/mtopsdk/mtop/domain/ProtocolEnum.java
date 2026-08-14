package mtopsdk.mtop.domain;

/* JADX INFO: loaded from: classes8.dex */
public enum ProtocolEnum {
    HTTP("http://"),
    HTTPSECURE("https://");

    private String protocol;

    public String getProtocol() {
        return this.protocol;
    }

    ProtocolEnum(String str) {
        this.protocol = str;
    }
}
