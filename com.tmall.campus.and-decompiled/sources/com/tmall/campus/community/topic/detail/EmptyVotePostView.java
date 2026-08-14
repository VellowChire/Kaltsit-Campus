package com.tmall.campus.community.topic.detail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.topic.bean.VotePostType;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EmptyVotePostView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/EmptyVotePostView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "votePostType", "Lcom/tmall/campus/community/topic/bean/VotePostType;", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/tmall/campus/community/topic/bean/VotePostType;)V", "ivEmpty", "Landroid/widget/ImageView;", "rootView", "Landroid/view/View;", "tvTip", "Landroid/widget/TextView;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class EmptyVotePostView extends LinearLayout {

    @NotNull
    public final ImageView ivEmpty;

    @NotNull
    public final View rootView;

    @NotNull
    public final TextView tvTip;

    @NotNull
    public final VotePostType votePostType;

    /* JADX INFO: compiled from: EmptyVotePostView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VotePostType.values().length];
            try {
                iArr[VotePostType.SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VotePostType.VOTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VotePostType.DISCUSS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VotePostType.RANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmptyVotePostView(@NotNull Context context) {
        this(context, null, 0, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmptyVotePostView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmptyVotePostView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ EmptyVotePostView(Context context, AttributeSet attributeSet, int i, VotePostType votePostType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? VotePostType.VOTE : votePostType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EmptyVotePostView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, @NotNull VotePostType votePostType) {
        int i2;
        String string;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(votePostType, "votePostType");
        this.votePostType = votePostType;
        setOrientation(1);
        setGravity(17);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_empty_vote_post, (ViewGroup) this, true);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) Resource.getDimens(R$dimen.dp_350)));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        this.rootView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R$id.tv_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.tvTip = textView;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.ivEmpty = imageView;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i3 = iArr[votePostType.ordinal()];
        if (i3 == 1) {
            i2 = R$drawable.ic_no_search_content;
        } else {
            if (i3 != 2 && i3 != 3 && i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R$drawable.ic_empty_vote_post;
        }
        imageView.setImageResource(i2);
        int i4 = iArr[votePostType.ordinal()];
        if (i4 == 1) {
            string = Resource.getString(R$string.no_search_content);
        } else if (i4 == 2) {
            string = Resource.getString(R$string.empty_contestant);
        } else if (i4 == 3) {
            string = Resource.getString(R$string.empty_discuss_post);
        } else {
            if (i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            string = "";
        }
        textView.setText(string);
        if (votePostType == VotePostType.SEARCH) {
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_666666));
        } else {
            textView.setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.community.R$color.white));
        }
    }
}
