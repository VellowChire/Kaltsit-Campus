package android.taobao.windvane.prerender;

import android.taobao.windvane.export.prerender.PrerenderRequestParams;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrerenderItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Landroid/taobao/windvane/prerender/PrerenderItem;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/taobao/windvane/extra/uc/WVUCWebView;", "webview", "Landroid/taobao/windvane/extra/uc/WVUCWebView;", "getWebview", "()Landroid/taobao/windvane/extra/uc/WVUCWebView;", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "prerenderRequestParams", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "getPrerenderRequestParams", "()Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "isReady", "Z", "()Z", "setReady", "(Z)V", "<init>", "(Landroid/taobao/windvane/extra/uc/WVUCWebView;Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;Z)V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final /* data */ class PrerenderItem {
    public boolean isReady;

    @NotNull
    public final PrerenderRequestParams prerenderRequestParams;

    @NotNull
    public final WVUCWebView webview;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrerenderItem)) {
            return false;
        }
        PrerenderItem prerenderItem = (PrerenderItem) other;
        return Intrinsics.areEqual(this.webview, prerenderItem.webview) && Intrinsics.areEqual(this.prerenderRequestParams, prerenderItem.prerenderRequestParams) && this.isReady == prerenderItem.isReady;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        WVUCWebView wVUCWebView = this.webview;
        int iHashCode = (wVUCWebView != null ? wVUCWebView.hashCode() : 0) * 31;
        PrerenderRequestParams prerenderRequestParams = this.prerenderRequestParams;
        int iHashCode2 = (iHashCode + (prerenderRequestParams != null ? prerenderRequestParams.hashCode() : 0)) * 31;
        boolean z = this.isReady;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    @NotNull
    public String toString() {
        return "PrerenderItem(webview=" + this.webview + ", prerenderRequestParams=" + this.prerenderRequestParams + ", isReady=" + this.isReady + ")";
    }

    public PrerenderItem(@NotNull WVUCWebView webview, @NotNull PrerenderRequestParams prerenderRequestParams, boolean z) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(prerenderRequestParams, "prerenderRequestParams");
        this.webview = webview;
        this.prerenderRequestParams = prerenderRequestParams;
        this.isReady = z;
    }

    @NotNull
    public final WVUCWebView getWebview() {
        return this.webview;
    }

    @NotNull
    public final PrerenderRequestParams getPrerenderRequestParams() {
        return this.prerenderRequestParams;
    }

    /* JADX INFO: renamed from: isReady, reason: from getter */
    public final boolean getIsReady() {
        return this.isReady;
    }

    public final void setReady(boolean z) {
        this.isReady = z;
    }
}
