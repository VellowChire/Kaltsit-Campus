package android.taobao.windvane.export.prerender;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.prerender.PrerenderFactory;
import android.taobao.windvane.prerender.PrerenderItem;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.themis.kernel.utils.CommonExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrerenderManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J:\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/PrerenderManager;", "", "Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;", "params", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "success", "", "callback", "preRender", "(Landroid/taobao/windvane/export/prerender/PrerenderRequestParams;Lkotlin/jvm/functions/Function1;)V", "Landroid/taobao/windvane/export/prerender/PrerenderAcquireParams;", "Landroid/taobao/windvane/extra/uc/WVUCWebView;", "acquirePrerenderWebView", "(Landroid/taobao/windvane/export/prerender/PrerenderAcquireParams;)Landroid/taobao/windvane/extra/uc/WVUCWebView;", "", "Landroid/taobao/windvane/prerender/PrerenderItem;", "mPrerenderItems", "Ljava/util/List;", "<init>", "()V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class PrerenderManager {

    @NotNull
    public static final PrerenderManager INSTANCE = new PrerenderManager();
    public static final List<PrerenderItem> mPrerenderItems = new ArrayList();

    /* JADX INFO: renamed from: android.taobao.windvane.export.prerender.PrerenderManager$preRender$1 */
    /* JADX INFO: compiled from: PrerenderManager.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 4, 1})
    public static final class C00501 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ PrerenderRequestParams $params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00501(Function1 function1, PrerenderRequestParams prerenderRequestParams) {
            super(0);
            this.$callback = function1;
            this.$params = prerenderRequestParams;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object next;
            int i = WVCommonConfig.commonConfig.preRenderPoolSizeLimit;
            PrerenderManager prerenderManager = PrerenderManager.INSTANCE;
            if (PrerenderManager.access$getMPrerenderItems$p(prerenderManager).size() >= i) {
                RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "exceed prerender size limit");
                this.$callback.invoke(Boolean.FALSE);
                return;
            }
            Iterator it = PrerenderManager.access$getMPrerenderItems$p(prerenderManager).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PrerenderRequestParams prerenderRequestParams = ((PrerenderItem) next).getPrerenderRequestParams();
                if (prerenderRequestParams.getPrerenderChecker().hit(prerenderRequestParams.getUrl(), this.$params.getUrl())) {
                    break;
                }
            }
            if (((PrerenderItem) next) != null) {
                RVLLog.log(RVLLevel.Info, "Themis/Performance/Prerender", "found existing prerender webview");
                this.$callback.invoke(Boolean.FALSE);
            } else {
                PrerenderFactory.INSTANCE.createPrerenderItem(this.$params, new Function1<PrerenderItem, Unit>() { // from class: android.taobao.windvane.export.prerender.PrerenderManager.preRender.1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PrerenderItem prerenderItem) {
                        invoke2(prerenderItem);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable final PrerenderItem prerenderItem) {
                        if (prerenderItem == null) {
                            RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "failed to create prerender webview");
                            C00501.this.$callback.invoke(Boolean.FALSE);
                        } else {
                            CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: android.taobao.windvane.export.prerender.PrerenderManager.preRender.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    PrerenderManager.access$getMPrerenderItems$p(PrerenderManager.INSTANCE).add(prerenderItem);
                                    CommonExtKt.runInMainThreadDelay(new Runnable() { // from class: android.taobao.windvane.export.prerender.PrerenderManager.preRender.1.1.1.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (PrerenderManager.access$getMPrerenderItems$p(PrerenderManager.INSTANCE).remove(prerenderItem)) {
                                                RVLLog.log(RVLLevel.Info, "Themis/Performance/Prerender", "prerender webview expired");
                                            }
                                        }
                                    }, C00501.this.$params.getTtl());
                                    RVLLog.log(RVLLevel.Error, "Themis/Performance/Prerender", "start preRendering, url: " + C00501.this.$params.getUrl() + ", preRenderType: " + C00501.this.$params.getPreRenderType());
                                    C00501.this.$callback.invoke(Boolean.TRUE);
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    public static final /* synthetic */ List access$getMPrerenderItems$p(PrerenderManager prerenderManager) {
        return mPrerenderItems;
    }

    public void preRender(@NotNull PrerenderRequestParams params, @NotNull Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CommonExtKt.runInMainThread(new C00501(callback, params));
    }

    @Nullable
    public WVUCWebView acquirePrerenderWebView(@NotNull PrerenderAcquireParams params) {
        Object next;
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<T> it = mPrerenderItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PrerenderItem prerenderItem = (PrerenderItem) next;
            PrerenderRequestParams prerenderRequestParams = prerenderItem.getPrerenderRequestParams();
            if (prerenderItem.getIsReady() && params.getPreRenderType() == prerenderRequestParams.getPreRenderType() && prerenderRequestParams.getPrerenderChecker().hit(prerenderRequestParams.getUrl(), params.getUrl())) {
                break;
            }
        }
        PrerenderItem prerenderItem2 = (PrerenderItem) next;
        if (prerenderItem2 == null) {
            return null;
        }
        RVLLog.log(RVLLevel.Info, "Themis/Performance/Prerender", "hit prerender webview");
        mPrerenderItems.remove(prerenderItem2);
        prerenderItem2.getWebview().setOuterContext(params.getContext());
        if (prerenderItem2.getPrerenderRequestParams().getDelayNextTime() > 0) {
            CommonExtKt.runInMainThreadDelay(new Runnable() { // from class: android.taobao.windvane.export.prerender.PrerenderManager.acquirePrerenderWebView.1
                @Override // java.lang.Runnable
                public final void run() {
                    TMSPrerenderService.INSTANCE.start(new Function1<Boolean, Unit>() { // from class: android.taobao.windvane.export.prerender.PrerenderManager.acquirePrerenderWebView.1.1
                        public final void invoke(boolean z) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }
                    });
                }
            }, prerenderItem2.getPrerenderRequestParams().getDelayNextTime());
        }
        return prerenderItem2.getWebview();
    }
}
