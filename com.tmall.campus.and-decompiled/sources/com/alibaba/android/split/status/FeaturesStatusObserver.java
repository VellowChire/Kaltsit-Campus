package com.alibaba.android.split.status;

/* JADX INFO: loaded from: classes2.dex */
public interface FeaturesStatusObserver {

    public interface FeatureStatusObserver {
        void onFeatureStatusChange(int i);
    }

    void onFeaturesStatusChange(String str, int i);
}
