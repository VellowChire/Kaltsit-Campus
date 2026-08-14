package android.taobao.windvane.export.prerender;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrerenderAcquireParams.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0019"}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/PrerenderAcquireParams;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "url", "Ljava/lang/String;", "getUrl", "preRenderType", "I", "getPreRenderType", "<init>", "(Landroid/content/Context;Ljava/lang/String;I)V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final /* data */ class PrerenderAcquireParams {

    @NotNull
    public final Context context;
    public final int preRenderType;

    @NotNull
    public final String url;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrerenderAcquireParams)) {
            return false;
        }
        PrerenderAcquireParams prerenderAcquireParams = (PrerenderAcquireParams) other;
        return Intrinsics.areEqual(this.context, prerenderAcquireParams.context) && Intrinsics.areEqual(this.url, prerenderAcquireParams.url) && this.preRenderType == prerenderAcquireParams.preRenderType;
    }

    public int hashCode() {
        Context context = this.context;
        int iHashCode = (context != null ? context.hashCode() : 0) * 31;
        String str = this.url;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.preRenderType;
    }

    @NotNull
    public String toString() {
        return "PrerenderAcquireParams(context=" + this.context + ", url=" + this.url + ", preRenderType=" + this.preRenderType + ")";
    }

    public PrerenderAcquireParams(@NotNull Context context, @NotNull String url, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.context = context;
        this.url = url;
        this.preRenderType = i;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getPreRenderType() {
        return this.preRenderType;
    }
}
