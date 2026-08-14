package com.tmall.campus.p1499ui.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.TextUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteOptionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J7\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\tH\u0002J9\u0010!\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u000b\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/ui/widget/VoteOptionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clVoteOption", "ivCorner", "Landroid/widget/ImageView;", "progressBar", "Landroid/widget/ProgressBar;", "tvOptionCount", "Landroid/widget/TextView;", "tvOptionTitle", "voteOption", "Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "initView", "", "setData", "data", "totalCount", "voteEnd", "", "displayResult", "isPlay", "(Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;ILjava/lang/Boolean;Ljava/lang/Boolean;Z)V", "setProgressWithAnimation", "targetProgress", "updateView", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVoteOptionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoteOptionView.kt\ncom/tmall/campus/ui/widget/VoteOptionView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
public final class VoteOptionView extends ConstraintLayout {
    public ConstraintLayout clVoteOption;
    public ImageView ivCorner;
    public ProgressBar progressBar;
    public TextView tvOptionCount;
    public TextView tvOptionTitle;

    @Nullable
    public PostInfo.VoteOptions voteOption;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoteOptionView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoteOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_post_vote_option, (ViewGroup) this, true);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        View viewFindViewById = viewGroup.findViewById(R$id.progressBar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.progressBar = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R$id.iv_corner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivCorner = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R$id.tv_option_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvOptionTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewGroup.findViewById(R$id.tv_option_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvOptionCount = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewGroup.findViewById(R$id.cl_vote_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clVoteOption = (ConstraintLayout) viewFindViewById5;
    }

    public final void setData(@NotNull PostInfo.VoteOptions data, int totalCount, @Nullable Boolean voteEnd, @Nullable Boolean displayResult, boolean isPlay) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.voteOption = data;
        updateView(data, totalCount, voteEnd, displayResult, isPlay);
    }

    public final void updateView(PostInfo.VoteOptions data, int totalCount, Boolean voteEnd, Boolean displayResult, boolean isPlay) {
        String voteCount;
        Resource resource;
        int i;
        Resource resource2;
        int i2;
        Integer intOrNull;
        Resource resource3;
        int i3;
        Resource resource4;
        int i4;
        Resource resource5;
        int i5;
        Resource resource6;
        int i6;
        Integer intOrNull2;
        String voteOptionTitle = data.getVoteOptionTitle();
        ProgressBar progressBar = null;
        if (voteOptionTitle != null) {
            TextView textView = this.tvOptionTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOptionTitle");
                textView = null;
            }
            textView.setText(voteOptionTitle);
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(displayResult, bool) || Intrinsics.areEqual(voteEnd, bool)) {
            TextView textView2 = this.tvOptionCount;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOptionCount");
                textView2 = null;
            }
            ViewExtensionsKt.visible(textView2);
            TextView textView3 = this.tvOptionCount;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOptionCount");
                textView3 = null;
            }
            String votedCount = data.getVotedCount();
            if (votedCount == null || StringsKt__StringsJVMKt.isBlank(votedCount)) {
                voteCount = "0";
            } else {
                TextUtil textUtil = TextUtil.INSTANCE;
                String votedCount2 = data.getVotedCount();
                voteCount = textUtil.formatVoteCount((votedCount2 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount2)) == null) ? 0 : intOrNull2.intValue());
            }
            textView3.setText(voteCount);
            String userVoted = data.getUserVoted();
            if (userVoted != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(userVoted), bool)) {
                ImageView imageView = this.ivCorner;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCorner");
                    imageView = null;
                }
                ViewExtensionsKt.visible(imageView);
                ImageView imageView2 = this.ivCorner;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCorner");
                    imageView2 = null;
                }
                if (Intrinsics.areEqual(voteEnd, bool)) {
                    resource3 = Resource.INSTANCE;
                    i3 = R$drawable.ic_vote_option_corner_end;
                } else {
                    resource3 = Resource.INSTANCE;
                    i3 = R$drawable.ic_vote_option_corner;
                }
                imageView2.setImageDrawable(resource3.getDrawable(i3));
                TextView textView4 = this.tvOptionTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvOptionTitle");
                    textView4 = null;
                }
                if (Intrinsics.areEqual(voteEnd, bool)) {
                    resource4 = Resource.INSTANCE;
                    i4 = R$color.color_999999;
                } else {
                    resource4 = Resource.INSTANCE;
                    i4 = R$color.ct_official_tag;
                }
                textView4.setTextColor(resource4.getColor(i4));
                TextView textView5 = this.tvOptionCount;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvOptionCount");
                    textView5 = null;
                }
                if (Intrinsics.areEqual(voteEnd, bool)) {
                    resource5 = Resource.INSTANCE;
                    i5 = R$color.color_999999;
                } else {
                    resource5 = Resource.INSTANCE;
                    i5 = R$color.ct_official_tag;
                }
                textView5.setTextColor(resource5.getColor(i5));
                ProgressBar progressBar2 = this.progressBar;
                if (progressBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBar2 = null;
                }
                if (Intrinsics.areEqual(voteEnd, bool)) {
                    resource6 = Resource.INSTANCE;
                    i6 = R$drawable.bg_post_vote_option_gray;
                } else {
                    resource6 = Resource.INSTANCE;
                    i6 = R$drawable.bg_post_vote_option_red;
                }
                progressBar2.setProgressDrawable(resource6.getDrawable(i6));
            } else {
                ImageView imageView3 = this.ivCorner;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCorner");
                    imageView3 = null;
                }
                ViewExtensionsKt.gone(imageView3);
                TextView textView6 = this.tvOptionTitle;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvOptionTitle");
                    textView6 = null;
                }
                if (Intrinsics.areEqual(voteEnd, bool)) {
                    resource = Resource.INSTANCE;
                    i = R$color.color_999999;
                } else {
                    resource = Resource.INSTANCE;
                    i = R$color.color_666666;
                }
                textView6.setTextColor(resource.getColor(i));
                TextView textView7 = this.tvOptionCount;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvOptionCount");
                    textView7 = null;
                }
                if (Intrinsics.areEqual(voteEnd, bool)) {
                    resource2 = Resource.INSTANCE;
                    i2 = R$color.color_999999;
                } else {
                    resource2 = Resource.INSTANCE;
                    i2 = R$color.color_666666;
                }
                textView7.setTextColor(resource2.getColor(i2));
                ProgressBar progressBar3 = this.progressBar;
                if (progressBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                    progressBar3 = null;
                }
                progressBar3.setProgressDrawable(Resource.INSTANCE.getDrawable(R$drawable.bg_post_vote_option_gray));
            }
            if (totalCount == 0) {
                ProgressBar progressBar4 = this.progressBar;
                if (progressBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBar = progressBar4;
                }
                progressBar.setProgress(0);
                return;
            }
            String votedCount3 = data.getVotedCount();
            int iIntValue = (votedCount3 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount3)) == null) ? 0 : intOrNull.intValue();
            if (iIntValue == 0) {
                ProgressBar progressBar5 = this.progressBar;
                if (progressBar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    progressBar = progressBar5;
                }
                progressBar.setProgress(0);
                return;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(MathKt__MathJVMKt.roundToInt((iIntValue / totalCount) * 100), 1);
            if (isPlay) {
                setProgressWithAnimation(iCoerceAtLeast);
                return;
            }
            ProgressBar progressBar6 = this.progressBar;
            if (progressBar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                progressBar = progressBar6;
            }
            progressBar.setProgress(iCoerceAtLeast);
            return;
        }
        TextView textView8 = this.tvOptionCount;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOptionCount");
            textView8 = null;
        }
        ViewExtensionsKt.gone(textView8);
        ProgressBar progressBar7 = this.progressBar;
        if (progressBar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            progressBar = progressBar7;
        }
        progressBar.setProgressDrawable(Resource.INSTANCE.getDrawable(R$drawable.bg_post_vote_option_white));
    }

    private final void setProgressWithAnimation(int targetProgress) {
        ProgressBar progressBar = this.progressBar;
        ProgressBar progressBar2 = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        int[] iArr = new int[2];
        ProgressBar progressBar3 = this.progressBar;
        if (progressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            progressBar2 = progressBar3;
        }
        iArr[0] = progressBar2.getProgress();
        iArr[1] = targetProgress;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar, "progress", iArr);
        objectAnimatorOfInt.setDuration(200L);
        objectAnimatorOfInt.start();
    }
}
