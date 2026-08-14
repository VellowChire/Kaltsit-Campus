package com.tmall.campus.members.paymethod;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.members.R$id;
import com.tmall.campus.members.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PayMethodItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002:;B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u00106\u001a\u00020,H\u0002J\u000e\u00107\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u0018J\u000e\u00109\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0010\u001a\u0004\b%\u0010&R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010.\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0010\u001a\u0004\b/\u0010!R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u0010\u001a\u0004\b3\u00104¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/members/paymethod/PayMethodItemView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bindCardView", "Landroid/view/View;", "getBindCardView", "()Landroid/view/View;", "bindCardView$delegate", "Lkotlin/Lazy;", "checkBox", "Landroid/widget/CheckBox;", "getCheckBox", "()Landroid/widget/CheckBox;", "checkBox$delegate", "emptyGuideClickListener", "Lkotlin/Function1;", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "", "getEmptyGuideClickListener", "()Lkotlin/jvm/functions/Function1;", "setEmptyGuideClickListener", "(Lkotlin/jvm/functions/Function1;)V", "groupContainer", "Landroid/view/ViewGroup;", "getGroupContainer", "()Landroid/view/ViewGroup;", "groupContainer$delegate", "iconIv", "Landroid/widget/ImageView;", "getIconIv", "()Landroid/widget/ImageView;", "iconIv$delegate", "itemClickListener", "Lcom/tmall/campus/members/paymethod/PayMethodItemView$OnItemClickListener;", "itemViewHolderList", "Ljava/util/ArrayList;", "Lcom/tmall/campus/members/paymethod/PayMethodItemView$SubViewHolder;", "Lkotlin/collections/ArrayList;", "subContainer", "getSubContainer", "subContainer$delegate", "titleTv", "Landroid/widget/TextView;", "getTitleTv", "()Landroid/widget/TextView;", "titleTv$delegate", "createSubItemViewHolder", "refresh", "itemInfo", "setOnItemClickListener", "OnItemClickListener", "SubViewHolder", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPayMethodItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayMethodItemView.kt\ncom/tmall/campus/members/paymethod/PayMethodItemView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1855#2,2:133\n*S KotlinDebug\n*F\n+ 1 PayMethodItemView.kt\ncom/tmall/campus/members/paymethod/PayMethodItemView\n*L\n82#1:133,2\n*E\n"})
public final class PayMethodItemView extends FrameLayout {

    /* JADX INFO: renamed from: bindCardView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy bindCardView;

    /* JADX INFO: renamed from: checkBox$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy checkBox;

    @Nullable
    public Function1<? super PayMethodInfo, Unit> emptyGuideClickListener;

    /* JADX INFO: renamed from: groupContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy groupContainer;

    /* JADX INFO: renamed from: iconIv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy iconIv;

    @Nullable
    public OnItemClickListener itemClickListener;

    @NotNull
    public final ArrayList<SubViewHolder> itemViewHolderList;

    /* JADX INFO: renamed from: subContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy subContainer;

    /* JADX INFO: renamed from: titleTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleTv;

    /* JADX INFO: compiled from: PayMethodItemView.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/members/paymethod/PayMethodItemView$OnItemClickListener;", "", "onItemClick", "", "payMethodInfo", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnItemClickListener {
        void onItemClick(@NotNull PayMethodInfo payMethodInfo);
    }

    private final ImageView getIconIv() {
        return (ImageView) this.iconIv.getValue();
    }

    private final TextView getTitleTv() {
        return (TextView) this.titleTv.getValue();
    }

    private final CheckBox getCheckBox() {
        return (CheckBox) this.checkBox.getValue();
    }

    private final ViewGroup getGroupContainer() {
        return (ViewGroup) this.groupContainer.getValue();
    }

    private final ViewGroup getSubContainer() {
        return (ViewGroup) this.subContainer.getValue();
    }

    private final View getBindCardView() {
        return (View) this.bindCardView.getValue();
    }

    @Nullable
    public final Function1<PayMethodInfo, Unit> getEmptyGuideClickListener() {
        return this.emptyGuideClickListener;
    }

    public final void setEmptyGuideClickListener(@Nullable Function1<? super PayMethodInfo, Unit> function1) {
        this.emptyGuideClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PayMethodItemView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PayMethodItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayMethodItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.iconIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$iconIv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ImageView invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.icon_iv);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ImageView) viewFindViewById;
            }
        });
        this.titleTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$titleTv$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TextView invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.title_tv);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (TextView) viewFindViewById;
            }
        });
        this.checkBox = LazyKt__LazyJVMKt.lazy(new Function0<CheckBox>() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$checkBox$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CheckBox invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.method_check_box);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (CheckBox) viewFindViewById;
            }
        });
        this.groupContainer = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$groupContainer$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewGroup invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.group_container);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ViewGroup) viewFindViewById;
            }
        });
        this.subContainer = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$subContainer$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewGroup invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.sub_list_container);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return (ViewGroup) viewFindViewById;
            }
        });
        this.bindCardView = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$bindCardView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final View invoke() {
                View viewFindViewById = this.this$0.findViewById(R$id.bind_card_view);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                return viewFindViewById;
            }
        });
        this.itemViewHolderList = new ArrayList<>();
        View.inflate(context, R$layout.dialog_item_pay_method, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    }

    public final void refresh(@NotNull final PayMethodInfo itemInfo) {
        Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
        String icon = itemInfo.getIcon();
        if (icon == null || icon.length() == 0) {
            ViewExtensionsKt.gone(getIconIv());
        } else {
            ImageViewExtensionsKt.load(getIconIv(), icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            ViewExtensionsKt.visible(getIconIv());
        }
        getTitleTv().setText(itemInfo.getTitle());
        CheckBox checkBox = getCheckBox();
        Boolean selected = itemInfo.getSelected();
        checkBox.setChecked(selected != null ? selected.booleanValue() : false);
        Boolean selectable = itemInfo.getSelectable();
        if (selectable != null && selectable.booleanValue()) {
            getGroupContainer().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PayMethodItemView.refresh$lambda$0(this.f$0, itemInfo, view);
                }
            });
        }
        List<PayMethodInfo> sublist = itemInfo.getSublist();
        if (sublist != null && sublist.isEmpty()) {
            ViewExtensionsKt.visible(getBindCardView());
            getBindCardView().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PayMethodItemView.refresh$lambda$1(this.f$0, itemInfo, view);
                }
            });
        }
        List<PayMethodInfo> list = sublist;
        if (list == null || list.isEmpty()) {
            ViewExtensionsKt.gone(getSubContainer());
            getSubContainer().removeAllViews();
            return;
        }
        this.itemViewHolderList.clear();
        ViewExtensionsKt.visible(getSubContainer());
        getSubContainer().removeAllViews();
        ViewExtensionsKt.gone(getBindCardView());
        for (final PayMethodInfo payMethodInfo : sublist) {
            if (payMethodInfo != null) {
                final SubViewHolder subViewHolderCreateSubItemViewHolder = createSubItemViewHolder();
                View itemView = subViewHolderCreateSubItemViewHolder.getItemView();
                getSubContainer().addView(itemView);
                this.itemViewHolderList.add(subViewHolderCreateSubItemViewHolder);
                subViewHolderCreateSubItemViewHolder.bind(payMethodInfo);
                itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.members.paymethod.PayMethodItemView$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PayMethodItemView.refresh$lambda$4$lambda$3$lambda$2(subViewHolderCreateSubItemViewHolder, this, payMethodInfo, view);
                    }
                });
            }
        }
    }

    public static final void refresh$lambda$0(PayMethodItemView this$0, PayMethodInfo itemInfo, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
        this$0.getCheckBox().setChecked(true);
        OnItemClickListener onItemClickListener = this$0.itemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(itemInfo);
        }
    }

    public static final void refresh$lambda$1(PayMethodItemView this$0, PayMethodInfo itemInfo, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
        Function1<? super PayMethodInfo, Unit> function1 = this$0.emptyGuideClickListener;
        if (function1 != null) {
            function1.invoke(itemInfo);
        }
    }

    public static final void refresh$lambda$4$lambda$3$lambda$2(SubViewHolder itemViewHolder, PayMethodItemView this$0, PayMethodInfo it, View view) {
        Intrinsics.checkNotNullParameter(itemViewHolder, "$itemViewHolder");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        itemViewHolder.getSubCheckBox().setChecked(true);
        OnItemClickListener onItemClickListener = this$0.itemClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(it);
        }
    }

    /* JADX INFO: compiled from: PayMethodItemView.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/members/paymethod/PayMethodItemView$SubViewHolder;", "", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "getItemView", "()Landroid/view/View;", "subCheckBox", "Landroid/widget/CheckBox;", "getSubCheckBox", "()Landroid/widget/CheckBox;", "setSubCheckBox", "(Landroid/widget/CheckBox;)V", "subIconIv", "Landroid/widget/ImageView;", "subTitleTv", "Landroid/widget/TextView;", "bind", "", "itemInfo", "Lcom/tmall/campus/members/paymethod/PayMethodInfo;", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class SubViewHolder {

        @NotNull
        public final View itemView;
        public CheckBox subCheckBox;
        public ImageView subIconIv;
        public TextView subTitleTv;

        public SubViewHolder(@NotNull View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.itemView = itemView;
        }

        @NotNull
        public final View getItemView() {
            return this.itemView;
        }

        @NotNull
        public final CheckBox getSubCheckBox() {
            CheckBox checkBox = this.subCheckBox;
            if (checkBox != null) {
                return checkBox;
            }
            Intrinsics.throwUninitializedPropertyAccessException("subCheckBox");
            return null;
        }

        public final void setSubCheckBox(@NotNull CheckBox checkBox) {
            Intrinsics.checkNotNullParameter(checkBox, "<set-?>");
            this.subCheckBox = checkBox;
        }

        public final void bind(@NotNull PayMethodInfo itemInfo) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            View viewFindViewById = this.itemView.findViewById(R$id.icon_iv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.subIconIv = (ImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R$id.title_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.subTitleTv = (TextView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R$id.checked_cb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            setSubCheckBox((CheckBox) viewFindViewById3);
            String icon = itemInfo.getIcon();
            TextView textView = null;
            if (icon == null || icon.length() == 0) {
                ImageView imageView = this.subIconIv;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subIconIv");
                    imageView = null;
                }
                ViewExtensionsKt.gone(imageView);
            } else {
                ImageView imageView2 = this.subIconIv;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subIconIv");
                    imageView2 = null;
                }
                ViewExtensionsKt.visible(imageView2);
                ImageView imageView3 = this.subIconIv;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subIconIv");
                    imageView3 = null;
                }
                ImageViewExtensionsKt.load(imageView3, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String title = itemInfo.getTitle();
            TextView textView2 = this.subTitleTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subTitleTv");
            } else {
                textView = textView2;
            }
            textView.setText(title);
            CheckBox subCheckBox = getSubCheckBox();
            Boolean selected = itemInfo.getSelected();
            subCheckBox.setChecked(selected != null ? selected.booleanValue() : false);
        }
    }

    public final SubViewHolder createSubItemViewHolder() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.dialog_subitem_pay_method, getSubContainer(), false);
        Intrinsics.checkNotNull(viewInflate);
        return new SubViewHolder(viewInflate);
    }

    public final void setOnItemClickListener(@NotNull OnItemClickListener itemClickListener) {
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.itemClickListener = itemClickListener;
    }
}
