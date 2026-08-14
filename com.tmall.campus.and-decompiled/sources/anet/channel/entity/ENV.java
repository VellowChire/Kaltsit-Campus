package anet.channel.entity;

/* JADX INFO: loaded from: classes.dex */
public enum ENV {
    ONLINE(0),
    PREPARE(1),
    TEST(2);

    private int envMode;

    public int getEnvMode() {
        return this.envMode;
    }

    public void setEnvMode(int i) {
        this.envMode = i;
    }

    public static ENV valueOf(int i) {
        if (i == 1) {
            return PREPARE;
        }
        if (i == 2) {
            return TEST;
        }
        return ONLINE;
    }

    ENV(int i) {
        this.envMode = i;
    }
}
