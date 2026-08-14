package com.alibaba.android.split.status;

import android.text.TextUtils;
import com.alibaba.android.split.executor.SplitTaskExecutor;
import com.alibaba.android.split.status.FeaturesStatusObserver;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class FeatureStatusRegistry implements IFeatureRegistry, StatusObserveble {
    public Map<String, Integer> mFeatureStatusCache = new ConcurrentHashMap();
    public SplitTaskExecutor splitTaskExecutor = SplitTaskExecutor.getInstance();
    public Map<String, FeaturesStatusObserver> mObservers = new HashMap();

    @Override // com.alibaba.android.split.status.IFeatureRegistry
    public void registerObserver(String str, FeaturesStatusObserver.FeatureStatusObserver featureStatusObserver, Executor executor) {
        StatusObserverWrapper statusObserverWrapper = new StatusObserverWrapper(str, featureStatusObserver, null, executor);
        synchronized (this.mObservers) {
            try {
                this.mObservers.put(featureStatusObserver.getClass().getName(), statusObserverWrapper);
                if (this.mFeatureStatusCache.containsKey(str)) {
                    statusObserverWrapper.onFeaturesStatusChange(str, this.mFeatureStatusCache.get(str).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public class StatusObserverWrapper implements Runnable, FeaturesStatusObserver {
        public FeaturesStatusObserver.FeatureStatusObserver featureStatusObserver;
        public FeaturesStatusObserver featuresStatusObserver;
        public final Executor mExecutor;
        public String mFatureName;
        public int mStatus;
        public String updateFeatureName;

        public StatusObserverWrapper(String str, FeaturesStatusObserver.FeatureStatusObserver featureStatusObserver, FeaturesStatusObserver featuresStatusObserver, Executor executor) {
            this.featureStatusObserver = featureStatusObserver;
            this.featuresStatusObserver = featuresStatusObserver;
            this.mFatureName = str;
            this.mExecutor = executor;
        }

        @Override // com.alibaba.android.split.status.FeaturesStatusObserver
        public void onFeaturesStatusChange(String str, int i) {
            this.updateFeatureName = str;
            this.mStatus = i;
            Executor executor = this.mExecutor;
            if (executor == null) {
                FeatureStatusRegistry.this.splitTaskExecutor.executeOnDiskIO(this);
            } else {
                executor.execute(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(this.mFatureName) && this.mFatureName.equals(this.updateFeatureName)) {
                this.featureStatusObserver.onFeatureStatusChange(this.mStatus);
                return;
            }
            FeaturesStatusObserver featuresStatusObserver = this.featuresStatusObserver;
            if (featuresStatusObserver != null) {
                featuresStatusObserver.onFeaturesStatusChange(this.updateFeatureName, this.mStatus);
            }
        }
    }
}
