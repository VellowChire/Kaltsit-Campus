package com.tmall.campus.p1481ad.plugin;

import android.content.Context;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.embed.WVEVManager;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.utils.extensions.EmbedViewExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EmbedAdView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(2)
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ad/plugin/EmbedAdView;", "Landroid/taobao/windvane/embed/BaseEmbedView;", "()V", IReward.AD_VIEW, "Lcom/tmall/campus/ad/plugin/AdView;", "generateView", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getViewType", "", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nEmbedAdView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbedAdView.kt\ncom/tmall/campus/ad/plugin/EmbedAdView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
public final class EmbedAdView extends BaseEmbedView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public AdView adView;

    /* JADX INFO: compiled from: EmbedAdView.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ad/plugin/EmbedAdView$Companion;", "", "()V", "EVENT_AD_CLOSE", "", "KEY_NODE", "KEY_PROGRAM_NODE", "KEY_RESULT", "TAG", "TYPE", "VALUE_NULL", "register", "", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void register() {
            WVEVManager.registerEmbedView("adRender", EmbedAdView.class, false);
        }
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    @NotNull
    public String getViewType() {
        return "adRender";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    @Override // android.taobao.windvane.embed.BaseEmbedView
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View generateView(@NotNull Context context) {
        String str;
        final String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        String stringParams = EmbedViewExtensionsKt.parseStringParams(this, "node");
        if (stringParams == null) {
            str = "";
        } else {
            if (!(!Intrinsics.areEqual(stringParams, "null"))) {
                stringParams = null;
            }
            if (stringParams != null) {
                str = stringParams;
            }
        }
        String stringParams2 = EmbedViewExtensionsKt.parseStringParams(this, "programNode");
        if (stringParams2 == null) {
            str2 = "";
        } else {
            String str3 = Intrinsics.areEqual(stringParams2, "null") ^ true ? stringParams2 : null;
            if (str3 != null) {
                str2 = str3;
            }
        }
        AdView adView = new AdView(context, null, 0, str, str2, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ad.plugin.EmbedAdView.generateView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z && (!StringsKt__StringsJVMKt.isBlank(str2))) {
                    ProgramConfigUtils.handleCloseStatus$default(str2, null, 2, null);
                }
                HashMap map = new HashMap();
                map.put("result", Boolean.TRUE);
                WVStandardEventCenter.postNotificationToJS(this.webView, "onAdClose", JSON.toJSONString(map));
            }
        }, 6, null);
        this.adView = adView;
        return adView;
    }
}
