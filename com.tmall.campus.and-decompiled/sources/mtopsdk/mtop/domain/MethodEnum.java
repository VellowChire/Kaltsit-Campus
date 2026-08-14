package mtopsdk.mtop.domain;

/* JADX INFO: loaded from: classes8.dex */
public enum MethodEnum {
    GET("GET"),
    POST("POST"),
    HEAD("HEAD"),
    PATCH("PATCH");

    private String method;

    public String getMethod() {
        return this.method;
    }

    MethodEnum(String str) {
        this.method = str;
    }
}
