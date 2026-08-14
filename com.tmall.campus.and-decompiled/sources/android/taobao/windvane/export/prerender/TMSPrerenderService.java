package android.taobao.windvane.export.prerender;

import android.taobao.windvane.export.prerender.PrerenderRequestParams;
import com.alibaba.fastjson.JSON;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSPrerenderService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\t\u001a\u00020\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Landroid/taobao/windvane/export/prerender/TMSPrerenderService;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "success", "", "callback", "start", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroid/taobao/windvane/export/prerender/TMSPrerenderModel;", "tmsPrerenderModel", "Landroid/taobao/windvane/export/prerender/TMSPrerenderModel;", "<init>", "()V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class TMSPrerenderService {

    @NotNull
    public static final TMSPrerenderService INSTANCE = new TMSPrerenderService();
    public static AtomicBoolean hasInitialized = new AtomicBoolean(false);
    public static TMSPrerenderModel tmsPrerenderModel;

    public final void start(@NotNull Function1<? super Boolean, Unit> callback) {
        Object next;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!hasInitialized.get()) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        TMSPrerenderModel tMSPrerenderModel = tmsPrerenderModel;
        if (tMSPrerenderModel != null) {
            if (!tMSPrerenderModel.getEnable()) {
                RVLLog.build(RVLLevel.Error, "Themis/Performance/Prerender").event("start").append("msg", "config.enable is false").done();
                callback.invoke(Boolean.FALSE);
                return;
            }
            Iterator<T> it = tMSPrerenderModel.getTasks().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (tMSPrerenderModel.isMatchCondition((TMSPrerenderTaskModel) next)) {
                        break;
                    }
                }
            }
            TMSPrerenderTaskModel tMSPrerenderTaskModel = (TMSPrerenderTaskModel) next;
            if (tMSPrerenderTaskModel != null) {
                RVLLog.build(RVLLevel.Error, "Themis/Performance/Prerender").event("start").append(WeexContainerFragment.KEY_CONFIG, JSON.toJSONString(tMSPrerenderTaskModel)).done();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PrerenderRequestParams.Builder builder = new PrerenderRequestParams.Builder();
                    String url = tMSPrerenderTaskModel.getUrl();
                    Intrinsics.checkNotNull(url);
                    PrerenderRequestParams.Builder spmBValues = builder.setUrl(url).setPreRenderType(1).setSpmBValues(tMSPrerenderTaskModel.getSpmBVerifyValue());
                    Long delayNextTime = tMSPrerenderTaskModel.getDelayNextTime();
                    PrerenderManager.INSTANCE.preRender(spmBValues.setDelayNextTime(delayNextTime != null ? delayNextTime.longValue() : -1L).build(), callback);
                    Result.m87511constructorimpl(Unit.INSTANCE);
                    return;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m87511constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
        }
        callback.invoke(Boolean.FALSE);
    }
}
