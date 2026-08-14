package mtopsdk.mtop.domain;

/* JADX INFO: loaded from: classes8.dex */
public enum EnvModeEnum {
    ONLINE(0),
    PREPARE(1),
    TEST(2),
    TEST_SANDBOX(3);

    private int envMode;

    public int getEnvMode() {
        return this.envMode;
    }

    EnvModeEnum(int i) {
        this.envMode = i;
    }
}
