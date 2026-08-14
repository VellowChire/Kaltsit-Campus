package android.taobao.windvane.extra.p001uc.pool;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PreCreateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Landroid/taobao/windvane/extra/uc/pool/PreCreateInfo;", "", "createStartTime", "", "createEndTime", "isFirst", "", "loadUrlStartTime", "loadUrlEndTime", "(JJZLjava/lang/Long;Ljava/lang/Long;)V", "getCreateEndTime", "()J", "getCreateStartTime", "()Z", "getLoadUrlEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLoadUrlStartTime", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class PreCreateInfo {
    public final long createEndTime;
    public final long createStartTime;
    public final boolean isFirst;

    @Nullable
    public final Long loadUrlEndTime;

    @Nullable
    public final Long loadUrlStartTime;

    public PreCreateInfo(long j, long j2, boolean z, @Nullable Long l, @Nullable Long l2) {
        this.createStartTime = j;
        this.createEndTime = j2;
        this.isFirst = z;
        this.loadUrlStartTime = l;
        this.loadUrlEndTime = l2;
    }

    public final long getCreateStartTime() {
        return this.createStartTime;
    }

    public final long getCreateEndTime() {
        return this.createEndTime;
    }

    /* JADX INFO: renamed from: isFirst, reason: from getter */
    public final boolean getIsFirst() {
        return this.isFirst;
    }

    @Nullable
    public final Long getLoadUrlStartTime() {
        return this.loadUrlStartTime;
    }

    @Nullable
    public final Long getLoadUrlEndTime() {
        return this.loadUrlEndTime;
    }
}
