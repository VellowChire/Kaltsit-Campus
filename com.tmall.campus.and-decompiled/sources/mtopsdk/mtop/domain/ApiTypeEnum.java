package mtopsdk.mtop.domain;

/* JADX INFO: loaded from: classes8.dex */
public enum ApiTypeEnum {
    ISV_OPEN_API("isv_open_api");

    private String apiType;

    public String getApiType() {
        return this.apiType;
    }

    ApiTypeEnum(String str) {
        this.apiType = str;
    }
}
