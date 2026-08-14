package android.taobao.windvane.export.prerender;

import android.taobao.windvane.prerender.DefaultPrerenderChecker;
import android.taobao.windvane.prerender.IPrerenderChecker;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrerenderRequestParams.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 B1\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006!"}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "url", "Ljava/lang/String;", "getUrl", "preRenderType", "I", "getPreRenderType", "Landroid/taobao/windvane/prerender/IPrerenderChecker;", "prerenderChecker", "Landroid/taobao/windvane/prerender/IPrerenderChecker;", "getPrerenderChecker", "()Landroid/taobao/windvane/prerender/IPrerenderChecker;", "", "delayNextTime", "J", "getDelayNextTime", "()J", RemoteMessageConst.TTL, "getTtl", "<init>", "(Ljava/lang/String;ILandroid/taobao/windvane/prerender/IPrerenderChecker;JJ)V", "Builder", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final /* data */ class PrerenderRequestParams {
    public final long delayNextTime;
    public final int preRenderType;

    @NotNull
    public final IPrerenderChecker prerenderChecker;
    public final long ttl;

    @NotNull
    public final String url;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrerenderRequestParams)) {
            return false;
        }
        PrerenderRequestParams prerenderRequestParams = (PrerenderRequestParams) other;
        return Intrinsics.areEqual(this.url, prerenderRequestParams.url) && this.preRenderType == prerenderRequestParams.preRenderType && Intrinsics.areEqual(this.prerenderChecker, prerenderRequestParams.prerenderChecker) && this.delayNextTime == prerenderRequestParams.delayNextTime && this.ttl == prerenderRequestParams.ttl;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.preRenderType) * 31;
        IPrerenderChecker iPrerenderChecker = this.prerenderChecker;
        int iHashCode2 = (iHashCode + (iPrerenderChecker != null ? iPrerenderChecker.hashCode() : 0)) * 31;
        long j = this.delayNextTime;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.ttl;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    @NotNull
    public String toString() {
        return "PrerenderRequestParams(url=" + this.url + ", preRenderType=" + this.preRenderType + ", prerenderChecker=" + this.prerenderChecker + ", delayNextTime=" + this.delayNextTime + ", ttl=" + this.ttl + ")";
    }

    public PrerenderRequestParams(@NotNull String url, int i, @NotNull IPrerenderChecker prerenderChecker, long j, long j2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(prerenderChecker, "prerenderChecker");
        this.url = url;
        this.preRenderType = i;
        this.prerenderChecker = prerenderChecker;
        this.delayNextTime = j;
        this.ttl = j2;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getPreRenderType() {
        return this.preRenderType;
    }

    @NotNull
    public final IPrerenderChecker getPrerenderChecker() {
        return this.prerenderChecker;
    }

    public final long getDelayNextTime() {
        return this.delayNextTime;
    }

    public final long getTtl() {
        return this.ttl;
    }

    /* JADX INFO: compiled from: PrerenderRequestParams.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010\u0019J\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001c\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u0012\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006 "}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/PrerenderRequestParams$Builder;", "", "", "url", "setUrl", "(Ljava/lang/String;)Landroid/taobao/windvane/export/prerender/PrerenderRequestParams$Builder;", "", "preRenderType", "setPreRenderType", "(I)Landroid/taobao/windvane/export/prerender/PrerenderRequestParams$Builder;", "", "spmBValues", "setSpmBValues", "(Ljava/util/List;)Landroid/taobao/windvane/export/prerender/PrerenderRequestParams$Builder;", "", "delayNextTime", "setDelayNextTime", "(J)Landroid/taobao/windvane/export/prerender/PrerenderRequestParams$Builder;", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "build", "()Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "J", "Ljava/lang/String;", "I", "getPreRenderType$annotations", "()V", "Landroid/taobao/windvane/prerender/IPrerenderChecker;", "prerenderChecker", "Landroid/taobao/windvane/prerender/IPrerenderChecker;", "queryIgnores", "Ljava/util/List;", "<init>", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Builder {
        public int preRenderType;
        public final IPrerenderChecker prerenderChecker;
        public List<String> queryIgnores;
        public List<String> spmBValues;
        public long delayNextTime = -1;
        public String url = "";

        @NotNull
        public final Builder setUrl(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            return this;
        }

        @NotNull
        public final Builder setPreRenderType(int preRenderType) {
            this.preRenderType = preRenderType;
            return this;
        }

        @NotNull
        public final Builder setSpmBValues(@Nullable List<String> spmBValues) {
            this.spmBValues = spmBValues;
            return this;
        }

        @NotNull
        public final Builder setDelayNextTime(long delayNextTime) {
            this.delayNextTime = delayNextTime;
            return this;
        }

        @NotNull
        public final PrerenderRequestParams build() {
            int i = this.preRenderType;
            long j = i != 1 ? 60000L : 10800000L;
            String str = this.url;
            IPrerenderChecker defaultPrerenderChecker = this.prerenderChecker;
            if (defaultPrerenderChecker == null) {
                defaultPrerenderChecker = new DefaultPrerenderChecker(i, this.spmBValues, this.queryIgnores);
            }
            return new PrerenderRequestParams(str, i, defaultPrerenderChecker, this.delayNextTime, j);
        }
    }
}
