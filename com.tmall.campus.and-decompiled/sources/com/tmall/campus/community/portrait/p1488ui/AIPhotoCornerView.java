package com.tmall.campus.community.portrait.p1488ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.portrait.AIPhotoUtils;
import com.tmall.campus.community.portrait.OnTaskStateListener;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.bean.MyAITaskList;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIPhotoCornerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0017J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIPhotoCornerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tmall/campus/community/portrait/OnTaskStateListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cardView", "Landroidx/cardview/widget/CardView;", "ivBgPortrait", "Landroid/widget/ImageView;", "ivFailedCorner", "ivRecord", "lastMyAITaskList", "Lcom/tmall/campus/community/portrait/bean/MyAITaskList;", "myAITaskList", "tvProgress", "Landroid/widget/TextView;", "tvSuccessCorner", "init", "", "onTaskStateChanged", "taskInfo", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "showFailedUI", "showNonStatusUI", "showOngoingUI", "showSuccessUI", "updateMyAITaskList", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIPhotoCornerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPhotoCornerView.kt\ncom/tmall/campus/community/portrait/ui/AIPhotoCornerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
public final class AIPhotoCornerView extends ConstraintLayout implements OnTaskStateListener {
    public CardView cardView;
    public ImageView ivBgPortrait;
    public ImageView ivFailedCorner;
    public ImageView ivRecord;

    @Nullable
    public MyAITaskList lastMyAITaskList;

    @Nullable
    public MyAITaskList myAITaskList;
    public TextView tvProgress;
    public TextView tvSuccessCorner;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPhotoCornerView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AIPhotoCornerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPhotoCornerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public final void updateMyAITaskList(@NotNull MyAITaskList myAITaskList) {
        Integer successTaskCount;
        Integer failTaskCount;
        Intrinsics.checkNotNullParameter(myAITaskList, "myAITaskList");
        this.myAITaskList = myAITaskList;
        this.lastMyAITaskList = AIPhotoUtils.INSTANCE.getLastMyTaskList();
        Integer failTaskCount2 = myAITaskList.getFailTaskCount();
        int iIntValue = 0;
        int iIntValue2 = failTaskCount2 != null ? failTaskCount2.intValue() : 0;
        MyAITaskList myAITaskList2 = this.lastMyAITaskList;
        if (iIntValue2 > ((myAITaskList2 == null || (failTaskCount = myAITaskList2.getFailTaskCount()) == null) ? 0 : failTaskCount.intValue())) {
            showFailedUI();
            return;
        }
        Integer successTaskCount2 = myAITaskList.getSuccessTaskCount();
        int iIntValue3 = successTaskCount2 != null ? successTaskCount2.intValue() : 0;
        MyAITaskList myAITaskList3 = this.lastMyAITaskList;
        if (myAITaskList3 != null && (successTaskCount = myAITaskList3.getSuccessTaskCount()) != null) {
            iIntValue = successTaskCount.intValue();
        }
        if (iIntValue3 > iIntValue) {
            showSuccessUI();
        } else {
            showNonStatusUI();
        }
    }

    private final void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_portrait_corner, this);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_bg_portrait);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivBgPortrait = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvProgress = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_success_corner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvSuccessCorner = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_portrait_failed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivFailedCorner = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.iv_record);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivRecord = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.card_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.cardView = (CardView) viewFindViewById6;
        showNonStatusUI();
    }

    @Override // com.tmall.campus.community.portrait.OnTaskStateListener
    @SuppressLint({"SetTextI18n"})
    public void onTaskStateChanged(@NotNull AIPhotoDetailResource.AIPhotoDetailInfo taskInfo) {
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        if (Intrinsics.areEqual(taskInfo.getStatus(), "FAILED") || Intrinsics.areEqual(taskInfo.getStatus(), "SUCCESS")) {
            return;
        }
        showOngoingUI();
        String generateProgress = taskInfo.getGenerateProgress();
        ImageView imageView = null;
        if (generateProgress != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(generateProgress)) != null) {
            float fFloatValue = floatOrNull.floatValue();
            TextView textView = this.tvProgress;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
                textView = null;
            }
            textView.setText(String.valueOf((int) (fFloatValue * 100)));
        }
        String originalImage = taskInfo.getOriginalImage();
        if (originalImage != null) {
            RequestOptions requestOptionsOverride = new RequestOptions().transform(new CenterCrop(), new RoundedCorners(DimensionExtensionsKt.getMargin4())).override(DimensionExtensionsKt.getMargin24(), DimensionExtensionsKt.getMargin24());
            Intrinsics.checkNotNullExpressionValue(requestOptionsOverride, "override(...)");
            RequestBuilder<Drawable> requestBuilderApply = Glide.with(this).load(originalImage).apply((BaseRequestOptions<?>) requestOptionsOverride);
            ImageView imageView2 = this.ivBgPortrait;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivBgPortrait");
            } else {
                imageView = imageView2;
            }
            requestBuilderApply.into(imageView);
        }
    }

    public final void showFailedUI() {
        ImageView imageView = this.ivRecord;
        CardView cardView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRecord");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        ImageView imageView2 = this.ivFailedCorner;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFailedCorner");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        TextView textView = this.tvSuccessCorner;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSuccessCorner");
            textView = null;
        }
        ViewExtensionsKt.invisible(textView);
        CardView cardView2 = this.cardView;
        if (cardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
        } else {
            cardView = cardView2;
        }
        ViewExtensionsKt.gone(cardView);
    }

    public final void showSuccessUI() {
        Integer successTaskCount;
        Integer successTaskCount2;
        ImageView imageView = this.ivRecord;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRecord");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        TextView textView2 = this.tvSuccessCorner;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSuccessCorner");
            textView2 = null;
        }
        ViewExtensionsKt.visible(textView2);
        ImageView imageView2 = this.ivFailedCorner;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFailedCorner");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        CardView cardView = this.cardView;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
            cardView = null;
        }
        ViewExtensionsKt.gone(cardView);
        MyAITaskList myAITaskList = this.myAITaskList;
        if (myAITaskList == null || myAITaskList.getSuccessTaskCount() == null) {
            return;
        }
        MyAITaskList myAITaskList2 = this.myAITaskList;
        int iIntValue = 0;
        int iIntValue2 = (myAITaskList2 == null || (successTaskCount2 = myAITaskList2.getSuccessTaskCount()) == null) ? 0 : successTaskCount2.intValue();
        MyAITaskList myAITaskList3 = this.lastMyAITaskList;
        if (myAITaskList3 != null && (successTaskCount = myAITaskList3.getSuccessTaskCount()) != null) {
            iIntValue = successTaskCount.intValue();
        }
        int i = iIntValue2 - iIntValue;
        if (i <= 0) {
            return;
        }
        TextView textView3 = this.tvSuccessCorner;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSuccessCorner");
            textView3 = null;
        }
        textView3.setBackground(Resource.INSTANCE.getDrawable(i < 10 ? R$drawable.bg_circle_portrait_corner : R$drawable.bg_portrait_corner));
        Object objValueOf = i > 99 ? "99+" : Integer.valueOf(i);
        TextView textView4 = this.tvSuccessCorner;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSuccessCorner");
        } else {
            textView = textView4;
        }
        textView.setText(objValueOf.toString());
    }

    public final void showOngoingUI() {
        CardView cardView = this.cardView;
        ImageView imageView = null;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
            cardView = null;
        }
        ViewExtensionsKt.visible(cardView);
        ImageView imageView2 = this.ivRecord;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRecord");
            imageView2 = null;
        }
        ViewExtensionsKt.gone(imageView2);
        TextView textView = this.tvSuccessCorner;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSuccessCorner");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        ImageView imageView3 = this.ivFailedCorner;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFailedCorner");
        } else {
            imageView = imageView3;
        }
        ViewExtensionsKt.gone(imageView);
    }

    public final void showNonStatusUI() {
        ImageView imageView = this.ivRecord;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRecord");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        CardView cardView = this.cardView;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
            cardView = null;
        }
        ViewExtensionsKt.gone(cardView);
        TextView textView = this.tvSuccessCorner;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSuccessCorner");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        ImageView imageView3 = this.ivFailedCorner;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFailedCorner");
        } else {
            imageView2 = imageView3;
        }
        ViewExtensionsKt.gone(imageView2);
    }
}
