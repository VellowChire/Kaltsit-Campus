package com.tmall.campus.weex2.platformview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.taobao.android.weex_framework.platform.WXComponentProp;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import io.unicorn.plugin.platform.WeexPlatformView;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WeexAdPlatformView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\b\u0010\u0013\u001a\u00020\u0011H\u0014J$\u0010\u0014\u001a\u00020\u00112\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/weex2/platformview/WeexAdPlatformView;", "Lio/unicorn/plugin/platform/WeexPlatformView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "viewId", "", "(Landroid/content/Context;I)V", "hasClickEvent", "", "node", "", "programNode", "rootView", "Landroid/widget/FrameLayout;", "getView", "Landroid/view/View;", "initAdView", "", "onCreated", "onDispose", "onUpdateEvents", "events", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "setNode", "value", "setProgramNode", "Companion", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WeexAdPlatformView extends WeexPlatformView {

    @NotNull
    private static final String EVENT_AD_CLOSE = "onAdClose";

    @NotNull
    private static final String EVENT_CLICK = "click";

    @NotNull
    private static final String TAG = "WeexAdPlatformView";
    private boolean hasClickEvent;

    @Nullable
    private String node;

    @Nullable
    private String programNode;

    @NotNull
    private final FrameLayout rootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeexAdPlatformView(@NotNull Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rootView = new FrameLayout(context);
    }

    @WXComponentProp(name = "node")
    public final void setNode(@Nullable String value) {
        Logger.d$default(Logger.INSTANCE, TAG, "setNode: " + value, null, 4, null);
        this.node = value;
    }

    @WXComponentProp(name = "programNode")
    public final void setProgramNode(@Nullable String value) {
        Logger.d$default(Logger.INSTANCE, TAG, "setProgramNode: " + value, null, 4, null);
        this.programNode = value;
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView
    public void onUpdateEvents(@Nullable HashSet<String> events) {
        super.onUpdateEvents(events);
        if (events == null) {
            return;
        }
        this.hasClickEvent = events.contains("click");
        Logger.d$default(Logger.INSTANCE, TAG, "onUpdateEvents: hasClickEvent = " + this.hasClickEvent, null, 4, null);
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView
    public void onCreated() {
        super.onCreated();
        Logger.d$default(Logger.INSTANCE, TAG, "onCreated: node = " + this.node + ", programNode = " + this.programNode, null, 4, null);
        initAdView();
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView, io.unicorn.plugin.platform.PlatformView
    @NotNull
    public View getView() {
        return this.rootView;
    }

    @Override // io.unicorn.plugin.platform.WeexPlatformView
    public void onDispose() {
        super.onDispose();
        Logger.d$default(Logger.INSTANCE, TAG, "onDispose", null, 4, null);
        this.rootView.removeAllViews();
        this.node = null;
        this.programNode = null;
    }

    private final void initAdView() {
        try {
            this.rootView.removeAllViews();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CampusAd.showMixAd(context, this.rootView, this.node, this.programNode, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.weex2.platformview.WeexAdPlatformView.initAdView.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        WeexAdPlatformView.this.fireEvent(WeexAdPlatformView.EVENT_AD_CLOSE);
                        String str = WeexAdPlatformView.this.node;
                        if (str == null) {
                            return;
                        }
                        ProgramConfigUtils.handleCloseStatus$default(str, null, 2, null);
                        WeexAdPlatformView.this.rootView.removeAllViews();
                    }
                }
            });
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, TAG, "initAdView error: " + e.getMessage(), null, 4, null);
            e.printStackTrace();
        }
    }
}
