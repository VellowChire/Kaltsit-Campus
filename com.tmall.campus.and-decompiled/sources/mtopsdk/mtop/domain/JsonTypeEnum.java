package mtopsdk.mtop.domain;

/* JADX INFO: loaded from: classes8.dex */
public enum JsonTypeEnum {
    JSON("json"),
    ORIGINALJSON("originaljson");

    private String jsonType;

    public String getJsonType() {
        return this.jsonType;
    }

    JsonTypeEnum(String str) {
        this.jsonType = str;
    }
}
