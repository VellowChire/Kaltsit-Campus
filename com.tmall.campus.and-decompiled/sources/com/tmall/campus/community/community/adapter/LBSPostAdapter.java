package com.tmall.campus.community.community.adapter;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.recommend.widget.InterestUserView;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.PartnerSquareBannerResourceCode;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.p1499ui.widget.community.TopExposureManager;
import com.tmall.campus.p1499ui.widget.community.TopPostRetractManager;
import com.tmall.common.community.FindPartnerView;
import com.tmall.common.community.VideoViewHolder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LBSPostAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 l2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004mlnoB\u0017\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bj\u0010kJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u000e2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u00020\u000e2\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b&\u0010'J7\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\fH\u0014¢\u0006\u0004\b&\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R2\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0014R2\u00106\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u00104\"\u0004\b8\u0010\u0014R:\u00109\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0019R6\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<\"\u0004\b@\u0010\u0019R8\u0010A\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010:\u001a\u0004\bB\u0010<\"\u0004\bC\u0010\u0019R0\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00102\u001a\u0004\bE\u00104\"\u0004\bF\u0010\u0014R0\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00102\u001a\u0004\bH\u00104\"\u0004\bI\u0010\u0014R6\u0010J\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010:\u001a\u0004\bK\u0010<\"\u0004\bL\u0010\u0019R*\u0010N\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00102R6\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010:\u001a\u0004\bV\u0010<\"\u0004\bW\u0010\u0019R*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010O\u001a\u0004\bY\u0010Q\"\u0004\bZ\u0010SRB\u0010\\\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR0\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u00102\u001a\u0004\bc\u00104\"\u0004\bd\u0010\u0014R0\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u00102\u001a\u0004\bf\u00104\"\u0004\bg\u0010\u0014R\u0018\u0010h\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006p"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "id", "", "getIndexById", "(Ljava/lang/String;)I", "", "haveRecommendUser", "()Z", "", "list", "", "submitList", "(Ljava/util/List;)V", "Lkotlin/Function1;", "listener", "setOnStartChatListener", "(Lkotlin/jvm/functions/Function1;)V", "getPostInfoById", "(Ljava/lang/String;)Lcom/tmall/campus/ui/bean/PostInfo;", "Lkotlin/Function2;", "setOnHeaderClickListener", "(Lkotlin/jvm/functions/Function2;)V", "position", "getItemViewType", "(ILjava/util/List;)I", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "item", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILcom/tmall/campus/ui/bean/PostInfo;)V", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILcom/tmall/campus/ui/bean/PostInfo;Ljava/util/List;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "source", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "onPublicPostListener", "Lkotlin/jvm/functions/Function1;", "getOnPublicPostListener", "()Lkotlin/jvm/functions/Function1;", "setOnPublicPostListener", "onDeletePostListener", "getOnDeletePostListener", "setOnDeletePostListener", "onReportListener", "Lkotlin/jvm/functions/Function2;", "getOnReportListener", "()Lkotlin/jvm/functions/Function2;", "setOnReportListener", "onSendFlowerListener", "getOnSendFlowerListener", "setOnSendFlowerListener", "onLikePostListener", "getOnLikePostListener", "setOnLikePostListener", "onTopRetractListener", "getOnTopRetractListener", "setOnTopRetractListener", "onCommentOnListener", "getOnCommentOnListener", "setOnCommentOnListener", "onAvatarClickListener", "getOnAvatarClickListener", "setOnAvatarClickListener", "Lkotlin/Function0;", "onLoginVerifyRefreshListener", "Lkotlin/jvm/functions/Function0;", "getOnLoginVerifyRefreshListener", "()Lkotlin/jvm/functions/Function0;", "setOnLoginVerifyRefreshListener", "(Lkotlin/jvm/functions/Function0;)V", "onChatListener", "onAttentionListener", "getOnAttentionListener", "setOnAttentionListener", "onGuideUpgradeListener", "getOnGuideUpgradeListener", "setOnGuideUpgradeListener", "Lkotlin/Function3;", "onVoteOptionClickListener", "Lkotlin/jvm/functions/Function3;", "getOnVoteOptionClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnVoteOptionClickListener", "(Lkotlin/jvm/functions/Function3;)V", "onLinkTagClickListener", "getOnLinkTagClickListener", "setOnLinkTagClickListener", "onSpecialLinkClickListener", "getOnSpecialLinkClickListener", "setOnSpecialLinkClickListener", "_haveRecommendUser", "Ljava/lang/Boolean;", "<init>", "(Landroidx/fragment/app/FragmentManager;Lcom/tmall/campus/ui/widget/community/FindPartnerSource;)V", "Companion", "BannerViewHolder", "RecommendUserViewHolder", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLBSPostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LBSPostAdapter.kt\ncom/tmall/campus/community/community/adapter/LBSPostAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1#2:291\n350#3,7:292\n*S KotlinDebug\n*F\n+ 1 LBSPostAdapter.kt\ncom/tmall/campus/community/community/adapter/LBSPostAdapter\n*L\n90#1:292,7\n*E\n"})
public final class LBSPostAdapter extends BaseQuickAdapter<PostInfo, RecyclerView.ViewHolder> {

    @Nullable
    public Boolean _haveRecommendUser;

    @NotNull
    public final FragmentManager fragmentManager;

    @Nullable
    public Function2<? super String, ? super String, Unit> onAttentionListener;

    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onAvatarClickListener;

    @Nullable
    public Function1<? super PostInfo, Unit> onChatListener;

    @Nullable
    public Function1<? super PostInfo, Unit> onCommentOnListener;

    @Nullable
    public Function1<? super String, Unit> onDeletePostListener;

    @Nullable
    public Function0<Unit> onGuideUpgradeListener;

    @Nullable
    public Function2<? super String, ? super Boolean, Unit> onLikePostListener;

    @Nullable
    public Function1<? super String, Unit> onLinkTagClickListener;

    @Nullable
    public Function0<Unit> onLoginVerifyRefreshListener;

    @Nullable
    public Function1<? super String, Unit> onPublicPostListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onReportListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onSendFlowerListener;

    @Nullable
    public Function1<? super String, Unit> onSpecialLinkClickListener;

    @Nullable
    public Function1<? super String, Unit> onTopRetractListener;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onVoteOptionClickListener;

    @NotNull
    public final FindPartnerSource source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LBSPostAdapter(@NotNull FragmentManager fragmentManager, @NotNull FindPartnerSource source) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(source, "source");
        this.fragmentManager = fragmentManager;
        this.source = source;
        this._haveRecommendUser = Boolean.FALSE;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, PostInfo postInfo, List list) {
        onBindViewHolder2(viewHolder, i, postInfo, (List<? extends Object>) list);
    }

    @Nullable
    public final Function1<String, Unit> getOnPublicPostListener() {
        return this.onPublicPostListener;
    }

    public final void setOnPublicPostListener(@Nullable Function1<? super String, Unit> function1) {
        this.onPublicPostListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnDeletePostListener() {
        return this.onDeletePostListener;
    }

    public final void setOnDeletePostListener(@Nullable Function1<? super String, Unit> function1) {
        this.onDeletePostListener = function1;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnReportListener() {
        return this.onReportListener;
    }

    public final void setOnReportListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onReportListener = function2;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnSendFlowerListener() {
        return this.onSendFlowerListener;
    }

    public final void setOnSendFlowerListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onSendFlowerListener = function2;
    }

    @Nullable
    public final Function2<String, Boolean, Unit> getOnLikePostListener() {
        return this.onLikePostListener;
    }

    public final void setOnLikePostListener(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onLikePostListener = function2;
    }

    @Nullable
    public final Function1<String, Unit> getOnTopRetractListener() {
        return this.onTopRetractListener;
    }

    public final void setOnTopRetractListener(@Nullable Function1<? super String, Unit> function1) {
        this.onTopRetractListener = function1;
    }

    @Nullable
    public final Function1<PostInfo, Unit> getOnCommentOnListener() {
        return this.onCommentOnListener;
    }

    public final void setOnCommentOnListener(@Nullable Function1<? super PostInfo, Unit> function1) {
        this.onCommentOnListener = function1;
    }

    @Nullable
    public final Function2<Boolean, String, Unit> getOnAvatarClickListener() {
        return this.onAvatarClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnLoginVerifyRefreshListener() {
        return this.onLoginVerifyRefreshListener;
    }

    public final void setOnLoginVerifyRefreshListener(@Nullable Function0<Unit> function0) {
        this.onLoginVerifyRefreshListener = function0;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnAttentionListener() {
        return this.onAttentionListener;
    }

    public final void setOnAttentionListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onAttentionListener = function2;
    }

    @Nullable
    public final Function0<Unit> getOnGuideUpgradeListener() {
        return this.onGuideUpgradeListener;
    }

    public final void setOnGuideUpgradeListener(@Nullable Function0<Unit> function0) {
        this.onGuideUpgradeListener = function0;
    }

    @Nullable
    public final Function3<String, String, String, Unit> getOnVoteOptionClickListener() {
        return this.onVoteOptionClickListener;
    }

    public final void setOnVoteOptionClickListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onVoteOptionClickListener = function3;
    }

    @Nullable
    public final Function1<String, Unit> getOnLinkTagClickListener() {
        return this.onLinkTagClickListener;
    }

    public final void setOnLinkTagClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onLinkTagClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnSpecialLinkClickListener() {
        return this.onSpecialLinkClickListener;
    }

    public final void setOnSpecialLinkClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onSpecialLinkClickListener = function1;
    }

    public final boolean haveRecommendUser() {
        Object next;
        if (Intrinsics.areEqual(this._haveRecommendUser, Boolean.TRUE)) {
            return true;
        }
        Iterator<T> it = getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((PostInfo) next).getRecommendUserInfo() != null) {
                break;
            }
        }
        boolean z = next != null;
        this._haveRecommendUser = Boolean.valueOf(z);
        return z;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void submitList(@Nullable List<? extends PostInfo> list) {
        super.submitList(list);
        this._haveRecommendUser = null;
    }

    public final void setOnStartChatListener(@Nullable Function1<? super PostInfo, Unit> listener) {
        this.onChatListener = listener;
    }

    private final int getIndexById(String id) {
        Iterator<PostInfo> it = getItems().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), id)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Nullable
    public final PostInfo getPostInfoById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int indexById = getIndexById(id);
        if (indexById == -1) {
            return null;
        }
        return getItems().get(indexById);
    }

    public final void setOnHeaderClickListener(@Nullable Function2<? super Boolean, ? super String, Unit> listener) {
        this.onAvatarClickListener = listener;
    }

    /* JADX INFO: compiled from: LBSPostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/LBSPostAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/common/community/VideoViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;Landroid/view/View;)V", "fvPost", "Lcom/tmall/common/community/FindPartnerView;", "getFvPost", "()Lcom/tmall/common/community/FindPartnerView;", "groupTop", "Landroidx/constraintlayout/widget/Group;", "kotlin.jvm.PlatformType", "llTopping", "Landroid/widget/LinearLayout;", "tvContent", "Landroid/widget/TextView;", "viewUnfold", "bindView", "", "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "position", "", "getVideoView", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder implements VideoViewHolder {

        @NotNull
        public final FindPartnerView fvPost;
        public final Group groupTop;
        public final LinearLayout llTopping;
        public final /* synthetic */ LBSPostAdapter this$0;
        public final TextView tvContent;
        public final View viewUnfold;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull LBSPostAdapter lBSPostAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = lBSPostAdapter;
            View viewFindViewById = itemView.findViewById(R$id.fv_post);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            FindPartnerView findPartnerView = (FindPartnerView) viewFindViewById;
            this.fvPost = findPartnerView;
            this.llTopping = (LinearLayout) itemView.findViewById(R$id.ll_topping_post);
            this.tvContent = (TextView) itemView.findViewById(R$id.tv_content);
            this.groupTop = (Group) itemView.findViewById(R$id.group_top);
            this.viewUnfold = itemView.findViewById(R$id.view_unfold);
            findPartnerView.setAppPage(lBSPostAdapter.source == FindPartnerSource.HOME_PAGE_TAB ? "Page_zdz_homepage" : "page_topic_detail");
            findPartnerView.setFragmentManager(lBSPostAdapter.fragmentManager);
        }

        @NotNull
        public final FindPartnerView getFvPost() {
            return this.fvPost;
        }

        @Override // com.tmall.common.community.VideoViewHolder
        @Nullable
        public FindPartnerView getVideoView() {
            if (this.fvPost.getVisibility() == 0) {
                return this.fvPost;
            }
            return null;
        }

        public final void bindView(@NotNull final PostInfo data, final int position) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.fvPost.setPostInfo(data, this.this$0.source);
            if (data.isRetract()) {
                final LBSPostAdapter lBSPostAdapter = this.this$0;
                Group groupTop = this.groupTop;
                Intrinsics.checkNotNullExpressionValue(groupTop, "groupTop");
                ViewExtensionsKt.visible(groupTop);
                ViewExtensionsKt.gone(this.fvPost);
                ViewGroup.LayoutParams layoutParams = this.llTopping.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                if (position == CommunityUtils.INSTANCE.getBannerCount()) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = DimensionExtensionsKt.getMargin12();
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = DimensionExtensionsKt.getMargin6();
                }
                if (position == (r2.getTopPostCount() + r2.getBannerCount()) - 1) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = DimensionExtensionsKt.getMargin12();
                }
                this.llTopping.setLayoutParams(layoutParams2);
                String content = data.getContent();
                if (content != null && !StringsKt__StringsJVMKt.isBlank(content)) {
                    this.tvContent.setText(data.getContent());
                } else {
                    this.tvContent.setText("");
                }
                LinearLayout llTopping = this.llTopping;
                Intrinsics.checkNotNullExpressionValue(llTopping, "llTopping");
                ViewExtensionsKt.setOnThrottleClickListener(llTopping, new Function0<Unit>() { // from class: com.tmall.campus.community.community.adapter.LBSPostAdapter$ViewHolder$bindView$1$1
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
                        PostDetailUtils.INSTANCE.goPostDetail(lBSPostAdapter.getContext(), data.getId(), data.getPreload(), data);
                    }
                });
                View viewUnfold = this.viewUnfold;
                Intrinsics.checkNotNullExpressionValue(viewUnfold, "viewUnfold");
                ViewExtensionsKt.setOnThrottleClickListener(viewUnfold, new Function0<Unit>() { // from class: com.tmall.campus.community.community.adapter.LBSPostAdapter$ViewHolder$bindView$1$2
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
                        data.setRetract(false);
                        String id = data.getId();
                        if (id != null) {
                            TopPostRetractManager.INSTANCE.removeRetractPost(id);
                        }
                        String id2 = data.getId();
                        if (id2 != null) {
                            TopExposureManager.INSTANCE.addUnFoldPost(id2);
                        }
                        lBSPostAdapter.notifyItemChanged(position);
                    }
                });
                return;
            }
            Group groupTop2 = this.groupTop;
            Intrinsics.checkNotNullExpressionValue(groupTop2, "groupTop");
            ViewExtensionsKt.gone(groupTop2);
            ViewExtensionsKt.visible(this.fvPost);
            FindPartnerView findPartnerView = this.fvPost;
            LBSPostAdapter lBSPostAdapter2 = this.this$0;
            findPartnerView.setOnChatListener(lBSPostAdapter2.onChatListener);
            findPartnerView.setOnPublicPostListener(lBSPostAdapter2.getOnPublicPostListener());
            findPartnerView.setOnDeletePostListener(lBSPostAdapter2.getOnDeletePostListener());
            findPartnerView.setOnReportListener(lBSPostAdapter2.getOnReportListener());
            findPartnerView.setOnSendFlowerListener(lBSPostAdapter2.getOnSendFlowerListener());
            findPartnerView.setOnAvatarClickListener(lBSPostAdapter2.getOnAvatarClickListener());
            findPartnerView.setOnMoreLoginVerifyListener(lBSPostAdapter2.getOnLoginVerifyRefreshListener());
            findPartnerView.setOnLikePostListener(lBSPostAdapter2.getOnLikePostListener());
            findPartnerView.setOnTopRetractListener(lBSPostAdapter2.getOnTopRetractListener());
            findPartnerView.setOnCommentOnListener(lBSPostAdapter2.getOnCommentOnListener());
            findPartnerView.setOnAttentionListener(lBSPostAdapter2.getOnAttentionListener());
            findPartnerView.setOnGuideUpgradeListener(lBSPostAdapter2.getOnGuideUpgradeListener());
            findPartnerView.setOnVoteOptionClickListener(lBSPostAdapter2.getOnVoteOptionClickListener());
            findPartnerView.setOnLinkTagClickListener(lBSPostAdapter2.getOnLinkTagClickListener());
            findPartnerView.setOnSpecialLinkClickListener(lBSPostAdapter2.getOnSpecialLinkClickListener());
        }
    }

    /* JADX INFO: compiled from: LBSPostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/LBSPostAdapter$RecommendUserViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;Landroid/view/View;)V", "bindView", "", "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class RecommendUserViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ LBSPostAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendUserViewHolder(@NotNull LBSPostAdapter lBSPostAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = lBSPostAdapter;
        }

        public final void bindView(@NotNull PostInfo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            View view = this.itemView;
            InterestUserView interestUserView = view instanceof InterestUserView ? (InterestUserView) view : null;
            if (interestUserView != null) {
                interestUserView.setData(data.getRecommendUserInfo());
            }
        }
    }

    /* JADX INFO: compiled from: LBSPostAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007 \b*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/LBSPostAdapter$BannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/community/adapter/LBSPostAdapter;Landroid/view/View;)V", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$BannerInfo;", "kotlin.jvm.PlatformType", "bannerAdapter", "Lcom/tmall/campus/community/community/adapter/FindTabBannerAdapter;", "bindView", "", "data", "Lcom/tmall/campus/ui/bean/PostInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nLBSPostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LBSPostAdapter.kt\ncom/tmall/campus/community/community/adapter/LBSPostAdapter$BannerViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
    public final class BannerViewHolder extends RecyclerView.ViewHolder {
        public final Banner<PartnerSquareBannerResourceCode.BannerInfo> banner;

        @NotNull
        public final FindTabBannerAdapter bannerAdapter;
        public final /* synthetic */ LBSPostAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BannerViewHolder(@NotNull LBSPostAdapter lBSPostAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = lBSPostAdapter;
            this.banner = (Banner) itemView.findViewById(R$id.banner);
            this.bannerAdapter = new FindTabBannerAdapter(lBSPostAdapter.getContext());
        }

        public final void bindView(@NotNull PostInfo data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Log.d("LBSPostAdapter", "bindView: " + data.getBannerList());
            this.banner.setAdapter(this.bannerAdapter);
            List<PartnerSquareBannerResourceCode.BannerInfo> bannerList = data.getBannerList();
            if (bannerList != null) {
                this.banner.setData(bannerList);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends PostInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.get(position).getRecommendUserInfo() != null) {
            return 1;
        }
        List<PartnerSquareBannerResourceCode.BannerInfo> bannerList = list.get(position).getBannerList();
        return (bannerList == null || bannerList.isEmpty()) ? 0 : 2;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_recommend_user, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new RecommendUserViewHolder(this, viewInflate);
        }
        if (viewType == 2) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R$layout.item_community_banner, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new BannerViewHolder(this, viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(context).inflate(R$layout.item_community_post, parent, false);
        Intrinsics.checkNotNull(viewInflate3);
        return new ViewHolder(this, viewInflate3);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable PostInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewHolder) {
            if (item != null) {
                ((ViewHolder) holder).bindView(item, position);
            }
        } else if (holder instanceof RecommendUserViewHolder) {
            if (item != null) {
                ((RecommendUserViewHolder) holder).bindView(item);
            }
        } else {
            if (!(holder instanceof BannerViewHolder) || item == null) {
                return;
            }
            ((BannerViewHolder) holder).bindView(item);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: onBindViewHolder, reason: avoid collision after fix types in other method */
    public void onBindViewHolder2(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable PostInfo item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, item, payloads);
            return;
        }
        try {
            if (holder instanceof ViewHolder) {
                Object obj = payloads.get(0);
                Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
                if (bundle == null) {
                    return;
                }
                for (String str : bundle.keySet()) {
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -1407545538:
                                if (str.equals("key_attention")) {
                                    String string = bundle.getString("key_attention", "");
                                    FindPartnerView fvPost = ((ViewHolder) holder).getFvPost();
                                    Intrinsics.checkNotNull(string);
                                    fvPost.updateAttentionView(string);
                                }
                                break;
                            case 24074483:
                                if (str.equals("key_download_file")) {
                                    DownloadInfo downloadInfo = (DownloadInfo) bundle.getParcelable("key_download_file");
                                    if (item != null && downloadInfo != null) {
                                        ((ViewHolder) holder).getFvPost().updateDownloadStatus(item, downloadInfo);
                                    }
                                }
                                break;
                            case 500779194:
                                if (str.equals("key_huhu") && item != null && Intrinsics.areEqual(item.isGreet(), "true")) {
                                    item.setShowFlowerGuideByHuhu(true);
                                    ((ViewHolder) holder).getFvPost().processFlowerGuide();
                                }
                                break;
                            case 501190858:
                                if (str.equals("key_vote")) {
                                    String string2 = bundle.getString("key_vote", "");
                                    if (item != null) {
                                        ((ViewHolder) holder).getFvPost().updateVoteView(item, string2);
                                    }
                                }
                                break;
                            case 1981703295:
                                if (str.equals("key_comment") && item != null) {
                                    ((ViewHolder) holder).getFvPost().updateCommentStatus(item);
                                }
                                break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
