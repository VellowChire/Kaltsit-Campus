package com.tmall.campus.player;

import android.content.Context;
import com.didi.drouter.api.DRouter;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.UserCookieKV;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExoPlayerPool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018RT\u0010\u001c\u001aB\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00060\u0006 \u001a* \u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u001b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/player/ExoPlayerPool;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "url", "Lcom/tmall/campus/player/ExoPlayerPool$PooledPlayer;", "getPlayer", "(Landroid/content/Context;Ljava/lang/String;)Lcom/tmall/campus/player/ExoPlayerPool$PooledPlayer;", "", "releasePlayerByUrl", "(Ljava/lang/String;)V", "createPooledPlayer", "(Landroid/content/Context;)Lcom/tmall/campus/player/ExoPlayerPool$PooledPlayer;", "pooledPlayer", "scheduleDelayedRelease", "(Ljava/lang/String;Lcom/tmall/campus/player/ExoPlayerPool$PooledPlayer;)V", "Lcom/google/android/exoplayer2/source/DefaultMediaSourceFactory;", "createMediaSourceFactory", "(Landroid/content/Context;)Lcom/google/android/exoplayer2/source/DefaultMediaSourceFactory;", "getPoolStatus", "()Ljava/lang/String;", "", "POOL_SIZE", "I", "", "kotlin.jvm.PlatformType", "", "urlToPlayerMap", "Ljava/util/Map;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/Job;", "pendingReleaseJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "PooledPlayer", "campus_player_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nExoPlayerPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoPlayerPool.kt\ncom/tmall/campus/player/ExoPlayerPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
public final class ExoPlayerPool {

    @NotNull
    public static final ExoPlayerPool INSTANCE = new ExoPlayerPool();
    public static int POOL_SIZE = ConfigUtils.readIntConfig("exoplayer_pool_size", 3);
    public static final Map<String, PooledPlayer> urlToPlayerMap = Collections.synchronizedMap(new LinkedHashMap());

    @NotNull
    public static final ConcurrentHashMap<String, Job> pendingReleaseJobs = new ConcurrentHashMap<>();

    @NotNull
    public static final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getMain()));

    /* JADX INFO: compiled from: ExoPlayerPool.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/player/ExoPlayerPool$PooledPlayer;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/android/exoplayer2/ExoPlayer;", "player", "Lcom/google/android/exoplayer2/ExoPlayer;", "getPlayer", "()Lcom/google/android/exoplayer2/ExoPlayer;", "url", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "<init>", "(Lcom/google/android/exoplayer2/ExoPlayer;Ljava/lang/String;)V", "campus_player_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class PooledPlayer {

        @NotNull
        public final ExoPlayer player;

        @Nullable
        public String url;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PooledPlayer)) {
                return false;
            }
            PooledPlayer pooledPlayer = (PooledPlayer) other;
            return Intrinsics.areEqual(this.player, pooledPlayer.player) && Intrinsics.areEqual(this.url, pooledPlayer.url);
        }

        public int hashCode() {
            int iHashCode = this.player.hashCode() * 31;
            String str = this.url;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PooledPlayer(player=" + this.player + ", url=" + this.url + DinamicTokenizer.TokenRPR;
        }

        public PooledPlayer(@NotNull ExoPlayer player, @Nullable String str) {
            Intrinsics.checkNotNullParameter(player, "player");
            this.player = player;
            this.url = str;
        }

        public /* synthetic */ PooledPlayer(ExoPlayer exoPlayer, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(exoPlayer, (i & 2) != 0 ? null : str);
        }

        @NotNull
        public final ExoPlayer getPlayer() {
            return this.player;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final void setUrl(@Nullable String str) {
            this.url = str;
        }
    }

    @NotNull
    public final PooledPlayer getPlayer(@NotNull Context context, @NotNull String url) {
        PooledPlayer pooledPlayerCreatePooledPlayer;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        synchronized (this) {
            try {
                ConcurrentHashMap<String, Job> concurrentHashMap = pendingReleaseJobs;
                Job job = concurrentHashMap.get(url);
                if (job != null) {
                    Intrinsics.checkNotNull(job);
                    Job.DefaultImpls.cancel$default(job, null, 1, null);
                    concurrentHashMap.remove(url);
                    PlayerTracker.INSTANCE.m78663d("取消延迟释放播放器，URL: " + url);
                }
                Map<String, PooledPlayer> urlToPlayerMap2 = urlToPlayerMap;
                PooledPlayer pooledPlayer = urlToPlayerMap2.get(url);
                if (pooledPlayer != null) {
                    PlayerTracker.INSTANCE.m78663d("复用现有播放器，URL: " + url);
                    return pooledPlayer;
                }
                if (urlToPlayerMap2.size() < POOL_SIZE) {
                    pooledPlayerCreatePooledPlayer = INSTANCE.createPooledPlayer(context);
                    PlayerTracker.INSTANCE.m78663d("创建新播放器，池大小: " + (urlToPlayerMap2.size() + 1) + DXTemplateNamePathUtil.DIR + POOL_SIZE);
                } else {
                    Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.first(urlToPlayerMap2.entrySet());
                    String str = (String) entry.getKey();
                    pooledPlayerCreatePooledPlayer = (PooledPlayer) entry.getValue();
                    urlToPlayerMap2.remove(str);
                    Job job2 = concurrentHashMap.get(str);
                    if (job2 != null) {
                        Intrinsics.checkNotNull(job2);
                        Job.DefaultImpls.cancel$default(job2, null, 1, null);
                    }
                    concurrentHashMap.remove(str);
                    PlayerTracker.INSTANCE.m78663d("复用LRU播放器（从: " + str + " 到: " + url + "），池大小: " + (urlToPlayerMap2.size() + 1) + DXTemplateNamePathUtil.DIR + POOL_SIZE);
                }
                Intrinsics.checkNotNullExpressionValue(urlToPlayerMap2, "urlToPlayerMap");
                urlToPlayerMap2.put(url, pooledPlayerCreatePooledPlayer);
                PlayerTracker.INSTANCE.m78663d("分配播放器成功，URL: " + url);
                Intrinsics.checkNotNull(pooledPlayerCreatePooledPlayer);
                return pooledPlayerCreatePooledPlayer;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void releasePlayerByUrl(@Nullable String url) {
        if (url == null) {
            return;
        }
        synchronized (this) {
            PooledPlayer pooledPlayer = urlToPlayerMap.get(url);
            if (pooledPlayer == null) {
                PlayerTracker.INSTANCE.m78663d(url + "，releasePlayerByUrl忽略释放请求");
                return;
            }
            INSTANCE.scheduleDelayedRelease(url, pooledPlayer);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void scheduleDelayedRelease(String url, PooledPlayer pooledPlayer) {
        ConcurrentHashMap<String, Job> concurrentHashMap = pendingReleaseJobs;
        Job job = concurrentHashMap.get(url);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        concurrentHashMap.put(url, BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ExoPlayerPool$scheduleDelayedRelease$releaseJob$1(this, url, pooledPlayer, null), 3, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final PooledPlayer createPooledPlayer(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(context.getApplicationContext()).setMediaSourceFactory(createMediaSourceFactory(context)).build();
        Intrinsics.checkNotNullExpressionValue(exoPlayerBuild, "build(...)");
        return new PooledPlayer(exoPlayerBuild, null, 2, 0 == true ? 1 : 0);
    }

    public final DefaultMediaSourceFactory createMediaSourceFactory(Context context) {
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        try {
            IUserCenter iUserCenter = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
            if (iUserCenter != null) {
                UserCookieKV userCookieKV = UserCookieKV.INSTANCE;
                String uIDSync = iUserCenter.getUIDSync();
                if (uIDSync == null) {
                    uIDSync = "";
                }
                String cookie = userCookieKV.getCookie(uIDSync);
                if (cookie.length() > 0) {
                    factory.setDefaultRequestProperties(MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("Cookie", "dd_sid=" + cookie)));
                }
            }
        } catch (Exception e) {
            PlayerTracker.INSTANCE.m78664e("设置Cookie失败: " + e.getMessage());
        }
        CacheDataSource.Factory flags = new CacheDataSource.Factory().setCache(CacheManager.INSTANCE.getCache()).setUpstreamDataSourceFactory(new DefaultDataSource.Factory(context, factory)).setFlags(2);
        Intrinsics.checkNotNullExpressionValue(flags, "setFlags(...)");
        return new DefaultMediaSourceFactory(flags);
    }

    public final String getPoolStatus() {
        String str;
        synchronized (this) {
            str = "播放器池状态 - 总数: " + urlToPlayerMap.size() + DXTemplateNamePathUtil.DIR + POOL_SIZE + ", 待释放: " + pendingReleaseJobs.size();
        }
        return str;
    }
}
