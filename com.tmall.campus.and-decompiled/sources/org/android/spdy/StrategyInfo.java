package org.android.spdy;

/* JADX INFO: loaded from: classes8.dex */
public class StrategyInfo {
    private int seq;
    private StrategyStatus status;
    private String tunnelHost;
    private int tunnelPort;

    public StrategyInfo(String str, int i, int i2) {
        this.status = StrategyStatus.UNUSED;
        this.tunnelPort = 443;
        this.tunnelHost = str;
        if (i > 0) {
            this.tunnelPort = i;
        }
        this.seq = i2 < 0 ? -i2 : i2;
    }

    public StrategyInfo(StrategyInfo strategyInfo) {
        this.status = StrategyStatus.UNUSED;
        this.tunnelPort = 443;
        if (strategyInfo != null) {
            this.tunnelHost = strategyInfo.tunnelHost;
            this.tunnelPort = strategyInfo.tunnelPort;
            this.seq = strategyInfo.seq;
            this.status = strategyInfo.status;
        }
    }

    public String infoToString() {
        return this.tunnelHost + "_" + this.tunnelPort + "_" + this.seq;
    }

    public void setStrategyStatus(int i) {
        this.status.setStrategyStatus(i);
    }

    public String getTunnelStrategyHost() {
        return this.tunnelHost;
    }

    public int getTunnelStrategySeq() {
        return this.seq;
    }

    public int getTunnelStrategyPort() {
        return this.tunnelPort;
    }

    public StrategyStatus getTunnelStrategyStatus() {
        return this.status;
    }

    public enum StrategyStatus {
        UNUSED(0),
        SUCCESS(1),
        FAIL(2);

        private int strategyStatus;

        StrategyStatus(int i) {
            this.strategyStatus = i;
        }

        public int getStrategyStatusInt() {
            return this.strategyStatus;
        }

        public void setStrategyStatus(int i) {
            this.strategyStatus = i;
        }

        public static StrategyStatus valueOf(int i) {
            if (i == 1) {
                return SUCCESS;
            }
            if (i == 2) {
                return FAIL;
            }
            return UNUSED;
        }
    }
}
