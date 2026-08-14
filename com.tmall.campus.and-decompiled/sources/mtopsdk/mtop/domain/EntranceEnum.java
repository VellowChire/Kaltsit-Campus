package mtopsdk.mtop.domain;

/* JADX INFO: loaded from: classes8.dex */
public enum EntranceEnum {
    GW_INNER("gw"),
    GW_OPEN("gw-open");

    private String entrance;

    public String getEntrance() {
        return this.entrance;
    }

    EntranceEnum(String str) {
        this.entrance = str;
    }
}
