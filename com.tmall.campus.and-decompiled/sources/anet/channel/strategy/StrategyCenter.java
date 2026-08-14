package anet.channel.strategy;

/* JADX INFO: loaded from: classes.dex */
public class StrategyCenter {
    public static volatile IStrategyInstance instance;

    public static IStrategyInstance getInstance() {
        if (instance == null) {
            synchronized (StrategyCenter.class) {
                try {
                    if (instance == null) {
                        instance = new StrategyInstance();
                    }
                } finally {
                }
            }
        }
        return instance;
    }
}
