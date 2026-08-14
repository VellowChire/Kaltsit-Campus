package android.taobao.windvane.prerender;

import android.taobao.windvane.export.prerender.PrerenderRequestParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrerenderFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m86443d2 = {"Landroid/taobao/windvane/prerender/PrerenderFactory;", "", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "params", "Lkotlin/Function1;", "Landroid/taobao/windvane/prerender/PrerenderItem;", "", "callback", "createPrerenderItem", "(Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;Lkotlin/jvm/functions/Function1;)V", "Landroid/taobao/windvane/prerender/SnapShotPrerenderFactory;", "snapShotPrerenderFactory", "Landroid/taobao/windvane/prerender/SnapShotPrerenderFactory;", "Landroid/taobao/windvane/prerender/ClientPrerenderFactory;", "clientPrerenderFactory", "Landroid/taobao/windvane/prerender/ClientPrerenderFactory;", "<init>", "()V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class PrerenderFactory {

    @NotNull
    public static final PrerenderFactory INSTANCE = new PrerenderFactory();
    public static final SnapShotPrerenderFactory snapShotPrerenderFactory = new SnapShotPrerenderFactory();
    public static final ClientPrerenderFactory clientPrerenderFactory = new ClientPrerenderFactory();

    public void createPrerenderItem(@NotNull PrerenderRequestParams params, @NotNull Function1<? super PrerenderItem, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.getPreRenderType() == 0) {
            callback.invoke(null);
        } else if (params.getPreRenderType() == 1) {
            clientPrerenderFactory.createPrerenderItem(params, callback);
        } else if (params.getPreRenderType() == 2) {
            snapShotPrerenderFactory.createPrerenderItem(params, callback);
        }
    }
}
