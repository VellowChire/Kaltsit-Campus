package com.tmall.campus.assistant.chat.card;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$drawable;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.chat.card.ListCardView;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.route.INavigator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SimpleCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0014\u0010\"\u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$R#\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0016\u001a\n \f*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u001b\u001a\n \f*\u0004\u0018\u00010\u00170\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001c\u0010\u0019¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/SimpleCardView;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/assistant/chat/card/IAICardView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ivLogo", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getIvLogo", "()Landroid/widget/ImageView;", "ivLogo$delegate", "Lkotlin/Lazy;", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "tvButton", "Landroid/widget/TextView;", "getTvButton", "()Landroid/widget/TextView;", "tvButton$delegate", "tvTitle", "getTvTitle", "tvTitle$delegate", "refresh", "", "item", "", "setData", "data", "", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardItem;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSimpleCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleCardView.kt\ncom/tmall/campus/assistant/chat/card/SimpleCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class SimpleCardView extends FrameLayout implements IAICardView {

    /* JADX INFO: renamed from: ivLogo$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivLogo;

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator;

    /* JADX INFO: renamed from: tvButton$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvButton;

    /* JADX INFO: renamed from: tvTitle$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SimpleCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SimpleCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SimpleCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tvButton = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.assistant.chat.card.SimpleCardView$tvButton$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.tv_button);
            }
        });
        this.ivLogo = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.assistant.chat.card.SimpleCardView$ivLogo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ImageView invoke() {
                return (ImageView) this.this$0.findViewById(R$id.iv_logo);
            }
        });
        this.tvTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.assistant.chat.card.SimpleCardView$tvTitle$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.tv_title);
            }
        });
        this.navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.assistant.chat.card.SimpleCardView$navigator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final INavigator invoke() {
                return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            }
        });
        View.inflate(context, R$layout.view_card_simple, this);
    }

    public /* synthetic */ SimpleCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final TextView getTvButton() {
        return (TextView) this.tvButton.getValue();
    }

    private final ImageView getIvLogo() {
        return (ImageView) this.ivLogo.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.tvTitle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    public final void setData(@NotNull List<ListCardView.ListCardItem> data) {
        Unit unit;
        Intrinsics.checkNotNullParameter(data, "data");
        final ListCardView.ListCardItem listCardItem = (ListCardView.ListCardItem) CollectionsKt___CollectionsKt.firstOrNull((List) data);
        if (listCardItem != null) {
            String icon = listCardItem.getIcon();
            if (icon != null) {
                ImageView ivLogo = getIvLogo();
                Intrinsics.checkNotNullExpressionValue(ivLogo, "<get-ivLogo>(...)");
                ImageViewExtensionsKt.load(ivLogo, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.ic_simple_card, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String title = listCardItem.getTitle();
            if (title != null) {
                getTvTitle().setText(title);
            }
            ListCardView.ActionButton mainButton = listCardItem.getMainButton();
            if (mainButton != null) {
                TextView tvButton = getTvButton();
                Intrinsics.checkNotNullExpressionValue(tvButton, "<get-tvButton>(...)");
                ViewExtensionsKt.visible(tvButton);
                getTvButton().setText(mainButton.getText());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                TextView tvButton2 = getTvButton();
                Intrinsics.checkNotNullExpressionValue(tvButton2, "<get-tvButton>(...)");
                ViewExtensionsKt.gone(tvButton2);
            }
            TextView tvButton3 = getTvButton();
            Intrinsics.checkNotNullExpressionValue(tvButton3, "<get-tvButton>(...)");
            ViewExtensionsKt.setOnThrottleClickListener(tvButton3, new Function0<Unit>() { // from class: com.tmall.campus.assistant.chat.card.SimpleCardView$setData$1$4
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
                    String url;
                    ListCardView.ActionButton mainButton2 = listCardItem.getMainButton();
                    if (mainButton2 == null || (url = mainButton2.getUrl()) == null) {
                        return;
                    }
                    SimpleCardView simpleCardView = this;
                    INavigator navigator = simpleCardView.getNavigator();
                    if (navigator != null) {
                        Context context = simpleCardView.getContext();
                        Uri uri = Uri.parse(url);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                        navigator.openPage(context, uri);
                    }
                }
            });
        }
    }

    @Override // com.tmall.campus.assistant.chat.card.IAICardView
    public void refresh(@Nullable String item) {
        List<ListCardView.ListCardItem> array;
        if (item == null || (array = JSON.parseArray(item, ListCardView.ListCardItem.class)) == null) {
            return;
        }
        setData(array);
    }
}
