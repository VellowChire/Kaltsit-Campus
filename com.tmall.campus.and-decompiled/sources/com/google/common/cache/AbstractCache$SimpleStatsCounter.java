package com.google.common.cache;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AbstractCache$SimpleStatsCounter implements AbstractCache$StatsCounter {
    public final LongAddable hitCount = LongAddables.create();
    public final LongAddable missCount = LongAddables.create();
    public final LongAddable loadSuccessCount = LongAddables.create();
    public final LongAddable loadExceptionCount = LongAddables.create();
    public final LongAddable totalLoadTime = LongAddables.create();
    public final LongAddable evictionCount = LongAddables.create();

    public static long negativeToMaxValue(long j) {
        return j >= 0 ? j : LongCompanionObject.MAX_VALUE;
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordHits(int i) {
        this.hitCount.add(i);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordMisses(int i) {
        this.missCount.add(i);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordLoadSuccess(long j) {
        this.loadSuccessCount.increment();
        this.totalLoadTime.add(j);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordLoadException(long j) {
        this.loadExceptionCount.increment();
        this.totalLoadTime.add(j);
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public void recordEviction() {
        this.evictionCount.increment();
    }

    @Override // com.google.common.cache.AbstractCache$StatsCounter
    public CacheStats snapshot() {
        return new CacheStats(negativeToMaxValue(this.hitCount.sum()), negativeToMaxValue(this.missCount.sum()), negativeToMaxValue(this.loadSuccessCount.sum()), negativeToMaxValue(this.loadExceptionCount.sum()), negativeToMaxValue(this.totalLoadTime.sum()), negativeToMaxValue(this.evictionCount.sum()));
    }

    public void incrementBy(AbstractCache$StatsCounter abstractCache$StatsCounter) {
        CacheStats cacheStatsSnapshot = abstractCache$StatsCounter.snapshot();
        this.hitCount.add(cacheStatsSnapshot.hitCount());
        this.missCount.add(cacheStatsSnapshot.missCount());
        this.loadSuccessCount.add(cacheStatsSnapshot.loadSuccessCount());
        this.loadExceptionCount.add(cacheStatsSnapshot.loadExceptionCount());
        this.totalLoadTime.add(cacheStatsSnapshot.totalLoadTime());
        this.evictionCount.add(cacheStatsSnapshot.evictionCount());
    }
}
