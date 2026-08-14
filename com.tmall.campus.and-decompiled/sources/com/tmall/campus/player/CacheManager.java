package com.tmall.campus.player;

import com.google.android.exoplayer2.database.StandaloneDatabaseProvider;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.tmall.campus.utils.AppInfo;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CacheManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u0007J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/player/CacheManager;", "", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "getCache", "()Lcom/google/android/exoplayer2/upstream/cache/Cache;", "", "releaseCache", "()V", "cacheInstance", "Lcom/google/android/exoplayer2/upstream/cache/Cache;", "<init>", "campus_player_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CacheManager {

    @NotNull
    public static final CacheManager INSTANCE = new CacheManager();

    @Nullable
    public static volatile Cache cacheInstance;

    @NotNull
    public final Cache getCache() {
        SimpleCache simpleCache;
        Cache cache = cacheInstance;
        if (cache == null) {
            synchronized (this) {
                cache = cacheInstance;
                if (cache == null) {
                    CacheManager cacheManager = INSTANCE;
                    try {
                        simpleCache = new SimpleCache(new File(AppInfo.getAppContext().getCacheDir(), "video_cache"), new LeastRecentlyUsedCacheEvictor(209715200L), new StandaloneDatabaseProvider(AppInfo.getAppContext()));
                        cacheInstance = simpleCache;
                        PlayerTracker.INSTANCE.m78663d("Video cache initialized " + simpleCache);
                    } catch (Exception e) {
                        PlayerTracker playerTracker = PlayerTracker.INSTANCE;
                        playerTracker.m78664e("Failed to initialize video cache: " + e.getMessage());
                        cacheManager.releaseCache();
                        simpleCache = new SimpleCache(new File(AppInfo.getAppContext().getCacheDir(), "video_cache" + Random.INSTANCE.nextInt()), new LeastRecentlyUsedCacheEvictor(209715200L), new StandaloneDatabaseProvider(AppInfo.getAppContext()));
                        cacheInstance = simpleCache;
                        playerTracker.m78663d("Video cache initialized " + simpleCache);
                    }
                    cache = simpleCache;
                }
            }
        }
        return cache;
    }

    public final void releaseCache() {
        synchronized (this) {
            Cache cache = cacheInstance;
            if (cache != null) {
                try {
                    try {
                        cache.release();
                        PlayerTracker.INSTANCE.m78663d("Video cache released successfully");
                    } catch (Exception e) {
                        PlayerTracker.INSTANCE.m78664e("Failed to release video cache: " + e.getMessage());
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    cacheInstance = null;
                }
            }
        }
    }
}
