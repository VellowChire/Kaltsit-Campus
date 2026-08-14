package com.alibaba.android.split.status;

import com.alibaba.android.split.status.FeaturesStatusObserver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class FeatureStatusManager {
    public final IFeatureRegistry mFeatureStatusRegistry;
    public final StatusObserveble mStatusObserveble;

    public FeatureStatusManager() {
        FeatureStatusRegistry featureStatusRegistry = new FeatureStatusRegistry();
        this.mFeatureStatusRegistry = featureStatusRegistry;
        this.mStatusObserveble = new StatusObservebleInternal(featureStatusRegistry);
    }

    public static FeatureStatusManager getInstance() {
        return Holder.sFeatureStatusManager;
    }

    public static class Holder {
        public static FeatureStatusManager sFeatureStatusManager = new FeatureStatusManager();
    }

    public void registerObserver(String str, FeaturesStatusObserver.FeatureStatusObserver featureStatusObserver, Executor executor) {
        this.mFeatureStatusRegistry.registerObserver(str, featureStatusObserver, executor);
    }
}
