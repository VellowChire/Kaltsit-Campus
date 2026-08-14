package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.TextUtil;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostVoteView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J(\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0011H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010'\u001a\u00020(2\u0010\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010*H\u0002J \u0010+\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011J\u0018\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020(H\u0002J\u0018\u0010/\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0011H\u0002J\u0010\u00100\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u00101\u001a\u00020\u00122\u0006\u0010!\u001a\u000202J\u0010\u0010.\u001a\u00020(2\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R:\u0010\u000f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/PostVoteView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "division", "Landroid/view/View;", "llVoteOption", "Landroid/widget/LinearLayout;", "onOptionClickListener", "Lkotlin/Function3;", "", "", "getOnOptionClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnOptionClickListener", "(Lkotlin/jvm/functions/Function3;)V", "pageName", "tvJoinVote", "Landroid/widget/TextView;", "tvVoteLeaveTime", "tvVoteTitle", "handleTime", "endTime", "", "handleVoteViewClick", "view", "data", "Lcom/tmall/campus/ui/bean/PostInfo$Vote;", "voteOption", "Lcom/tmall/campus/ui/bean/PostInfo$VoteOptions;", "postId", "initView", "isAllowVote", "", "list", "", "setData", "setRichTitle", "title", "voteEnd", "updateOptionsView", "updateView", "updateVoteOption", "Lcom/tmall/campus/ui/bean/PostInfo;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostVoteView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostVoteView.kt\ncom/tmall/campus/ui/widget/PostVoteView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1#2:186\n1855#3,2:187\n1855#3,2:189\n1855#3,2:191\n*S KotlinDebug\n*F\n+ 1 PostVoteView.kt\ncom/tmall/campus/ui/widget/PostVoteView\n*L\n64#1:187,2\n103#1:189,2\n133#1:191,2\n*E\n"})
public final class PostVoteView extends ConstraintLayout {
    public View division;
    public LinearLayout llVoteOption;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onOptionClickListener;

    @Nullable
    public String pageName;
    public TextView tvJoinVote;
    public TextView tvVoteLeaveTime;
    public TextView tvVoteTitle;

    @Nullable
    public final Function3<String, String, String, Unit> getOnOptionClickListener() {
        return this.onOptionClickListener;
    }

    public final void setOnOptionClickListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onOptionClickListener = function3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostVoteView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostVoteView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostVoteView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_post_view, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_vote_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvVoteTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_vote_option);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llVoteOption = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_join_vote);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvJoinVote = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_vote_leave_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvVoteLeaveTime = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.division);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.division = viewFindViewById5;
    }

    public final void setData(@NotNull PostInfo.Vote data, @NotNull String postId, @Nullable String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(postId, "postId");
        this.pageName = pageName;
        updateView(data);
        updateOptionsView(data, postId);
    }

    public final void updateVoteOption(@NotNull PostInfo data) {
        List<PostInfo.VoteOptions> voteOptions;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(data, "data");
        PostInfo.Vote vote = data.getVote();
        Boolean boolValueOf = vote != null ? Boolean.valueOf(voteEnd(vote)) : null;
        PostInfo.Vote vote2 = data.getVote();
        if (vote2 == null || (voteOptions = vote2.getVoteOptions()) == null) {
            return;
        }
        for (PostInfo.VoteOptions voteOptions2 : voteOptions) {
            if (voteOptions2 != null) {
                LinearLayout linearLayout = this.llVoteOption;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llVoteOption");
                    linearLayout = null;
                }
                View viewFindViewWithTag = linearLayout.findViewWithTag(voteOptions2.getVoteOptionId());
                Intrinsics.checkNotNullExpressionValue(viewFindViewWithTag, "findViewWithTag(...)");
                VoteOptionView voteOptionView = (VoteOptionView) viewFindViewWithTag;
                if (voteOptionView != null) {
                    updateView(data.getVote());
                    String votedCount = data.getVote().getVotedCount();
                    int iIntValue = (votedCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount)) == null) ? 0 : intOrNull.intValue();
                    String displayResult = data.getVote().getDisplayResult();
                    voteOptionView.setData(voteOptions2, iIntValue, boolValueOf, displayResult != null ? StringsKt__StringsKt.toBooleanStrictOrNull(displayResult) : null, true);
                    String id = data.getId();
                    if (id != null) {
                        handleVoteViewClick(voteOptionView, data.getVote(), voteOptions2, id);
                    }
                }
            }
        }
    }

    public final void updateView(PostInfo.Vote data) {
        Unit unit;
        Long longOrNull;
        if (voteEnd(data)) {
            String voteTitle = data.getVoteTitle();
            if (voteTitle != null) {
                setRichTitle(voteTitle, true);
            }
        } else {
            String voteTitle2 = data.getVoteTitle();
            if (voteTitle2 != null) {
                setRichTitle(voteTitle2, false);
            }
        }
        String votedUserCount = data.getVotedUserCount();
        TextView textView = null;
        if (votedUserCount != null) {
            TextView textView2 = this.tvJoinVote;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvJoinVote");
                textView2 = null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = Resource.getString(R$string.post_join_vote);
            Object[] objArr = new Object[1];
            TextUtil textUtil = TextUtil.INSTANCE;
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(votedUserCount);
            objArr[0] = textUtil.formatVoteCount(intOrNull != null ? intOrNull.intValue() : 0);
            String str = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
        }
        String endTime = data.getEndTime();
        if (endTime == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(endTime)) == null) {
            unit = null;
        } else {
            long jLongValue = longOrNull.longValue();
            View view = this.division;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("division");
                view = null;
            }
            ViewExtensionsKt.visible(view);
            TextView textView3 = this.tvVoteLeaveTime;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoteLeaveTime");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
            TextView textView4 = this.tvVoteLeaveTime;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoteLeaveTime");
                textView4 = null;
            }
            textView4.setText(handleTime(jLongValue));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            View view2 = this.division;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("division");
                view2 = null;
            }
            ViewExtensionsKt.gone(view2);
            TextView textView5 = this.tvVoteLeaveTime;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoteLeaveTime");
            } else {
                textView = textView5;
            }
            ViewExtensionsKt.gone(textView);
        }
    }

    public final void updateOptionsView(PostInfo.Vote data, String postId) {
        Integer intOrNull;
        LinearLayout linearLayout = this.llVoteOption;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVoteOption");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        boolean zVoteEnd = voteEnd(data);
        List<PostInfo.VoteOptions> voteOptions = data.getVoteOptions();
        if (voteOptions != null) {
            for (PostInfo.VoteOptions voteOptions2 : voteOptions) {
                if (voteOptions2 != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VoteOptionView voteOptionView = new VoteOptionView(context);
                    String votedCount = data.getVotedCount();
                    int iIntValue = (votedCount == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(votedCount)) == null) ? 0 : intOrNull.intValue();
                    Boolean boolValueOf = Boolean.valueOf(zVoteEnd);
                    String displayResult = data.getDisplayResult();
                    voteOptionView.setData(voteOptions2, iIntValue, boolValueOf, displayResult != null ? StringsKt__StringsKt.toBooleanStrictOrNull(displayResult) : null, false);
                    String voteOptionId = voteOptions2.getVoteOptionId();
                    if (voteOptionId != null) {
                        voteOptionView.setTag(voteOptionId);
                    }
                    handleVoteViewClick(voteOptionView, data, voteOptions2, postId);
                    LinearLayout linearLayout2 = this.llVoteOption;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("llVoteOption");
                        linearLayout2 = null;
                    }
                    linearLayout2.addView(voteOptionView);
                }
            }
        }
    }

    public final void handleVoteViewClick(View view, final PostInfo.Vote data, final PostInfo.VoteOptions voteOption, final String postId) {
        ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.PostVoteView.handleVoteViewClick.1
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
                if (PostVoteView.this.isAllowVote(data.getVoteOptions())) {
                    Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(UTDataUtil.INSTANCE.getArgsData(null, voteOption));
                    mutableMap.put("postId", postId);
                    String str = PostVoteView.this.pageName;
                    if (str != null) {
                        Logger.INSTANCE.viewClick(str, BlockEnum.COMMUNITY_POST_VOTE.getBlock(), mutableMap);
                    }
                    Function3<String, String, String, Unit> onOptionClickListener = PostVoteView.this.getOnOptionClickListener();
                    if (onOptionClickListener != null) {
                        onOptionClickListener.invoke(postId, voteOption.getVoteId(), voteOption.getVoteOptionId());
                    }
                }
            }
        });
    }

    public final boolean voteEnd(PostInfo.Vote data) {
        Long longOrNull;
        String ended = data.getEnded();
        if (ended == null || !Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(ended), Boolean.TRUE)) {
            String endTime = data.getEndTime();
            if (((endTime == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(endTime)) == null) ? 0L : longOrNull.longValue()) >= System.currentTimeMillis()) {
                return false;
            }
        }
        return true;
    }

    public final boolean isAllowVote(List<PostInfo.VoteOptions> list) {
        Unit unit;
        String userVoted;
        if (list != null) {
            for (PostInfo.VoteOptions voteOptions : list) {
                if (voteOptions != null && (userVoted = voteOptions.getUserVoted()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(userVoted), Boolean.TRUE)) {
                    return false;
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit != null;
    }

    public final String handleTime(long endTime) {
        long jCurrentTimeMillis = endTime - System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long days = timeUnit.toDays(jCurrentTimeMillis);
        long hours = timeUnit.toHours(jCurrentTimeMillis % TimeUnit.DAYS.toMillis(1L));
        long minutes = timeUnit.toMinutes(jCurrentTimeMillis % TimeUnit.HOURS.toMillis(1L));
        long seconds = timeUnit.toSeconds(jCurrentTimeMillis % TimeUnit.MINUTES.toMillis(1L));
        if (days < 0) {
            return Resource.getString(R$string.post_vote_end);
        }
        if (days > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.post_vote_leave_day), Arrays.copyOf(new Object[]{Long.valueOf(days)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (hours > 0) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Resource.getString(R$string.post_vote_leave_hour), Arrays.copyOf(new Object[]{Long.valueOf(hours)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        if (minutes > 0) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str3 = String.format(Resource.getString(R$string.post_vote_leave_minute), Arrays.copyOf(new Object[]{Long.valueOf(minutes)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        if (seconds > 0) {
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String str4 = String.format(Resource.getString(R$string.post_vote_leave_minute), Arrays.copyOf(new Object[]{1}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }
        return Resource.getString(R$string.post_vote_end);
    }

    public final void setRichTitle(String title, boolean voteEnd) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("  " + title);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        spannableStringBuilder.setSpan(new CenterImageSpan(context, voteEnd ? R$drawable.ic_post_vote_light : R$drawable.ic_post_vote_dark, 1), 0, 1, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(voteEnd ? R$color.color_666666 : R$color.color_191919)), 0, spannableStringBuilder.length(), 17);
        TextView textView = this.tvVoteTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoteTitle");
            textView = null;
        }
        textView.setText(spannableStringBuilder);
    }
}
