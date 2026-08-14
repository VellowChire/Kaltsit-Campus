package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.bean.PostGiftRankInfoMapper;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.FlowerRankInfo;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.bean.RankInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.common.community.FindPartnerView;
import com.tmall.common.community.VideoViewHolder;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostModuleAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 N2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002NOB\u0005¢\u0006\u0002\u0010\u0004J\u001e\u0010<\u001a\u00020\b2\n\u0010=\u001a\u00060\u0003R\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u0002H\u0014J,\u0010<\u001a\u00020\b2\n\u0010=\u001a\u00060\u0003R\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u00022\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@H\u0016J$\u0010B\u001a\u00060\u0003R\u00020\u00002\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0014J\u000e\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020;J\u0014\u0010K\u001a\u00020\b2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\b0\u0010J \u0010M\u001a\u00020\b2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR.\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR.\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000eR(\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR:\u0010(\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R\u001a\u00104\u001a\u000205X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostModuleAdapter;", "Lcom/tmall/campus/ui/adapter/BaseSingleItemAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo;", "Lcom/tmall/campus/community/post/adapter/PostModuleAdapter$ViewHolder;", "()V", "onAttentionListener", "Lkotlin/Function2;", "", "", "onAvatarClickListener", "", "getOnAvatarClickListener", "()Lkotlin/jvm/functions/Function2;", "setOnAvatarClickListener", "(Lkotlin/jvm/functions/Function2;)V", "onDoubleClickListener", "Lkotlin/Function0;", "onGuideUpgradeListener", "getOnGuideUpgradeListener", "()Lkotlin/jvm/functions/Function0;", "setOnGuideUpgradeListener", "(Lkotlin/jvm/functions/Function0;)V", "onJumpToProfileListener", "Lkotlin/Function1;", "getOnJumpToProfileListener", "()Lkotlin/jvm/functions/Function1;", "setOnJumpToProfileListener", "(Lkotlin/jvm/functions/Function1;)V", "onLinkTagClickListener", "getOnLinkTagClickListener", "setOnLinkTagClickListener", "onSendFlowerListener", "getOnSendFlowerListener", "setOnSendFlowerListener", "onShowFlowerBoardListener", "getOnShowFlowerBoardListener", "setOnShowFlowerBoardListener", "onSpecialLinkClickListener", "getOnSpecialLinkClickListener", "setOnSpecialLinkClickListener", "onVoteOptionClickListener", "Lkotlin/Function3;", "getOnVoteOptionClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnVoteOptionClickListener", "(Lkotlin/jvm/functions/Function3;)V", "postGiftRankAdapter", "Lcom/tmall/campus/community/post/adapter/PostGiftRankAdapter;", "getPostGiftRankAdapter", "()Lcom/tmall/campus/community/post/adapter/PostGiftRankAdapter;", "postGiftRankAdapter$delegate", "Lkotlin/Lazy;", "source", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "getSource", "()Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "setSource", "(Lcom/tmall/campus/ui/widget/community/FindPartnerSource;)V", "supportFragmentManager", "Landroidx/fragment/app/FragmentManager;", "onBindViewHolder", "holder", "item", "payloads", "", "", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "setFragmentManager", "fragmentManager", "setOnDoubleClick", "listener", "setOnFollowListener", "Companion", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPostModuleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostModuleAdapter.kt\ncom/tmall/campus/community/post/adapter/PostModuleAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
public final class PostModuleAdapter extends BaseSingleItemAdapter<PostInfo, ViewHolder> {

    @Nullable
    public Function2<? super String, ? super String, Unit> onAttentionListener;

    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onAvatarClickListener;

    @Nullable
    public Function0<Unit> onDoubleClickListener;

    @Nullable
    public Function0<Unit> onGuideUpgradeListener;

    @Nullable
    public Function1<? super String, Unit> onJumpToProfileListener;

    @Nullable
    public Function1<? super String, Unit> onLinkTagClickListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onSendFlowerListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onShowFlowerBoardListener;

    @Nullable
    public Function1<? super String, Unit> onSpecialLinkClickListener;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onVoteOptionClickListener;

    /* JADX INFO: renamed from: postGiftRankAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy postGiftRankAdapter;

    @NotNull
    public FindPartnerSource source;

    @Nullable
    public FragmentManager supportFragmentManager;

    public PostModuleAdapter() {
        super(null, 1, null);
        this.source = FindPartnerSource.POST_DETAIL;
        this.postGiftRankAdapter = LazyKt__LazyJVMKt.lazy(new Function0<PostGiftRankAdapter>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$postGiftRankAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PostGiftRankAdapter invoke() {
                return new PostGiftRankAdapter();
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, PostInfo postInfo, List list) {
        onBindViewHolder((ViewHolder) viewHolder, postInfo, (List<? extends Object>) list);
    }

    @Nullable
    public final Function2<Boolean, String, Unit> getOnAvatarClickListener() {
        return this.onAvatarClickListener;
    }

    public final void setOnAvatarClickListener(@Nullable Function2<? super Boolean, ? super String, Unit> function2) {
        this.onAvatarClickListener = function2;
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
    public final Function2<String, String, Unit> getOnSendFlowerListener() {
        return this.onSendFlowerListener;
    }

    public final void setOnSendFlowerListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onSendFlowerListener = function2;
    }

    @Nullable
    public final Function2<String, String, Unit> getOnShowFlowerBoardListener() {
        return this.onShowFlowerBoardListener;
    }

    public final void setOnShowFlowerBoardListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onShowFlowerBoardListener = function2;
    }

    @Nullable
    public final Function1<String, Unit> getOnJumpToProfileListener() {
        return this.onJumpToProfileListener;
    }

    public final void setOnJumpToProfileListener(@Nullable Function1<? super String, Unit> function1) {
        this.onJumpToProfileListener = function1;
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

    @NotNull
    public final FindPartnerSource getSource() {
        return this.source;
    }

    public final void setSource(@NotNull FindPartnerSource findPartnerSource) {
        Intrinsics.checkNotNullParameter(findPartnerSource, "<set-?>");
        this.source = findPartnerSource;
    }

    public final PostGiftRankAdapter getPostGiftRankAdapter() {
        return (PostGiftRankAdapter) this.postGiftRankAdapter.getValue();
    }

    public final void setFragmentManager(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.supportFragmentManager = fragmentManager;
    }

    public final void setOnDoubleClick(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDoubleClickListener = listener;
    }

    public final void setOnFollowListener(@NotNull Function2<? super String, ? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAttentionListener = listener;
    }

    /* JADX INFO: compiled from: PostModuleAdapter.kt */
    @Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014J\n\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\"\u001a\u00020 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostModuleAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/common/community/VideoViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/PostModuleAdapter;Landroid/view/View;)V", "clContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clGift", "clGiftTitle", "clSend", "clSendFlower", "divider", "fpvPost", "Lcom/tmall/common/community/FindPartnerView;", "getFpvPost", "()Lcom/tmall/common/community/FindPartnerView;", "group", "Landroidx/constraintlayout/widget/Group;", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "rvGiftRank", "Landroidx/recyclerview/widget/RecyclerView;", "tvFlowerCount", "Landroid/widget/TextView;", "tvTime", "bindData", "", "item", "getVideoView", "handleTimeLocation", "top", "", "updateView", "flowerCount", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPostModuleAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostModuleAdapter.kt\ncom/tmall/campus/community/post/adapter/PostModuleAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder implements VideoViewHolder {

        @NotNull
        public final ConstraintLayout clContent;

        @NotNull
        public final ConstraintLayout clGift;

        @NotNull
        public final ConstraintLayout clGiftTitle;

        @NotNull
        public final ConstraintLayout clSend;

        @NotNull
        public final ConstraintLayout clSendFlower;

        @NotNull
        public final View divider;

        @NotNull
        public final FindPartnerView fpvPost;

        @NotNull
        public final Group group;

        @Nullable
        public PostInfo postInfo;

        @NotNull
        public final RecyclerView rvGiftRank;
        public final /* synthetic */ PostModuleAdapter this$0;

        @NotNull
        public final TextView tvFlowerCount;

        @NotNull
        public final TextView tvTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull final PostModuleAdapter postModuleAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = postModuleAdapter;
            View viewFindViewById = itemView.findViewById(R$id.fpv_post);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.fpvPost = (FindPartnerView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvTime = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.cl_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.clContent = (ConstraintLayout) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.cl_send_flower);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.clSendFlower = (ConstraintLayout) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.cl_send);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.clSend = (ConstraintLayout) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.cl_gift_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.clGiftTitle = (ConstraintLayout) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.cl_gift);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.clGift = (ConstraintLayout) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R$id.tv_flower_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.tvFlowerCount = (TextView) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(R$id.rv_gift_rank);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById9;
            this.rvGiftRank = recyclerView;
            View viewFindViewById10 = itemView.findViewById(R$id.view_divider);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.divider = viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(R$id.group);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.group = (Group) viewFindViewById11;
            postModuleAdapter.getPostGiftRankAdapter().setOnJumpToProfilePageListener(postModuleAdapter.getOnJumpToProfileListener());
            final Context context = recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$2$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            recyclerView.setAdapter(postModuleAdapter.getPostGiftRankAdapter());
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$2$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getChildAdapterPosition(view) != 0) {
                        outRect.left = DimensionExtensionsKt.getMargin12();
                    }
                }
            });
            ViewExtensionsKt.setOnThrottleDoubleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter.ViewHolder.3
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
                    Function0 function0 = postModuleAdapter.onDoubleClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }

        @NotNull
        public final FindPartnerView getFpvPost() {
            return this.fpvPost;
        }

        @Override // com.tmall.common.community.VideoViewHolder
        @Nullable
        public FindPartnerView getVideoView() {
            if (this.fpvPost.getVisibility() == 0) {
                return this.fpvPost;
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bindData(@NotNull final PostInfo item) {
            List<RankInfo> rankList;
            String totalGivePoint;
            Integer intOrNull;
            String totalGiverCount;
            Integer intOrNull2;
            Integer intOrNull3;
            List<RankInfo> rankList2;
            String auditTime;
            Intrinsics.checkNotNullParameter(item, "item");
            final PostModuleAdapter postModuleAdapter = this.this$0;
            this.postInfo = item;
            FragmentManager fragmentManager = postModuleAdapter.supportFragmentManager;
            if (fragmentManager != null) {
                this.fpvPost.setFragmentManager(fragmentManager);
            }
            this.fpvPost.setOnAvatarClickListener(new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$bindData$1$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                    invoke(bool.booleanValue(), str);
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z, @NotNull String userId) {
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    Function2<Boolean, String, Unit> onAvatarClickListener = postModuleAdapter.getOnAvatarClickListener();
                    if (onAvatarClickListener != null) {
                        onAvatarClickListener.mo86887invoke(Boolean.valueOf(z), userId);
                    }
                }
            });
            this.fpvPost.setOnAttentionListener(postModuleAdapter.onAttentionListener);
            this.fpvPost.setOnGuideUpgradeListener(postModuleAdapter.getOnGuideUpgradeListener());
            this.fpvPost.setOnVoteOptionClickListener(postModuleAdapter.getOnVoteOptionClickListener());
            this.fpvPost.setOnLinkTagClickListener(postModuleAdapter.getOnLinkTagClickListener());
            this.fpvPost.setOnSpecialLinkClickListener(postModuleAdapter.getOnSpecialLinkClickListener());
            int iIntValue = 0;
            this.fpvPost.setShowFlowerList(false);
            this.fpvPost.setPostInfo(item, postModuleAdapter.getSource());
            if (postModuleAdapter.getSource() == FindPartnerSource.MEDIA_PREVIEW_DETAIL) {
                this.clContent.setBackgroundColor(Resource.INSTANCE.getColor(R$color.white));
                ViewExtensionsKt.visible(this.divider);
            } else {
                this.clContent.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_white_bottom_16));
                ViewExtensionsKt.gone(this.divider);
            }
            List<RankInfo> listTransform = null;
            if (Intrinsics.areEqual(item.getStatus(), "1") || (auditTime = item.getAuditTime()) == null || StringsKt__StringsJVMKt.isBlank(auditTime)) {
                ViewExtensionsKt.gone(this.tvTime);
            } else {
                CommunityUIUtils communityUIUtils = CommunityUIUtils.INSTANCE;
                String auditTime2 = item.getAuditTime();
                if (communityUIUtils.resolveTime(auditTime2 != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(auditTime2) : null) != null) {
                    ViewExtensionsKt.visible(this.tvTime);
                    String auditTime3 = item.getAuditTime();
                    if (auditTime3 != null) {
                        this.tvTime.setText(communityUIUtils.resolveTime(StringsKt__StringNumberConversionsKt.toLongOrNull(auditTime3)));
                    }
                }
            }
            ViewExtensionsKt.setOnThrottleClickListener(this.clSendFlower, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$bindData$1$4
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
                    String id;
                    Function2<String, String, Unit> onSendFlowerListener;
                    String id2 = item.getId();
                    if (id2 != null) {
                        PostInfo postInfo = item;
                        PostModuleAdapter postModuleAdapter2 = postModuleAdapter;
                        PostUserInfo user = postInfo.getUser();
                        if (user == null || (id = user.getId()) == null || (onSendFlowerListener = postModuleAdapter2.getOnSendFlowerListener()) == null) {
                            return;
                        }
                        onSendFlowerListener.mo86887invoke(id2, id);
                    }
                }
            });
            FlowerRankInfo pointLeaderboard = item.getPointLeaderboard();
            boolean z = (pointLeaderboard == null || (rankList2 = pointLeaderboard.getRankList()) == null || rankList2.size() <= 0) ? false : true;
            boolean z2 = item.getPaidContent() != null;
            String status = item.getStatus();
            boolean z3 = (status == null || (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(status)) == null || intOrNull3.intValue() != 1) ? false : true;
            if (z) {
                ViewExtensionsKt.gone(this.clSendFlower);
                ViewExtensionsKt.visible(this.clGiftTitle);
                handleTimeLocation(DimensionExtensionsKt.getMarginM11());
            } else if (z2) {
                ViewExtensionsKt.gone(this.clSendFlower);
                ViewExtensionsKt.gone(this.clGiftTitle);
                Group group = this.group;
                if (z3) {
                    ViewExtensionsKt.gone(group);
                } else {
                    ViewExtensionsKt.visible(group);
                }
                handleTimeLocation(DimensionExtensionsKt.getMarginM7());
            } else {
                ViewExtensionsKt.gone(this.clGiftTitle);
                if (z3) {
                    ViewExtensionsKt.gone(this.group);
                    ViewExtensionsKt.gone(this.clSendFlower);
                } else {
                    ViewExtensionsKt.visible(this.group);
                    ViewExtensionsKt.visible(this.clSendFlower);
                }
                handleTimeLocation(DimensionExtensionsKt.getMarginM7());
            }
            FlowerRankInfo pointLeaderboard2 = item.getPointLeaderboard();
            int iIntValue2 = (pointLeaderboard2 == null || (totalGiverCount = pointLeaderboard2.getTotalGiverCount()) == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGiverCount)) == null) ? 0 : intOrNull2.intValue();
            FlowerRankInfo pointLeaderboard3 = item.getPointLeaderboard();
            if (pointLeaderboard3 != null && (totalGivePoint = pointLeaderboard3.getTotalGivePoint()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGivePoint)) != null) {
                iIntValue = intOrNull.intValue();
            }
            TextView textView = this.tvFlowerCount;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.post_detail_send_flower_count), Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            ViewExtensionsKt.setOnThrottleClickListener(this.clSend, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$bindData$1$5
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
                    String id;
                    Function2<String, String, Unit> onSendFlowerListener;
                    String id2 = item.getId();
                    if (id2 != null) {
                        PostInfo postInfo = item;
                        PostModuleAdapter postModuleAdapter2 = postModuleAdapter;
                        PostUserInfo user = postInfo.getUser();
                        if (user == null || (id = user.getId()) == null || (onSendFlowerListener = postModuleAdapter2.getOnSendFlowerListener()) == null) {
                            return;
                        }
                        onSendFlowerListener.mo86887invoke(id2, id);
                    }
                }
            });
            postModuleAdapter.getPostGiftRankAdapter().setOnWakeSendFlowerDialogListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$bindData$1$6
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
                    String id;
                    Function2<String, String, Unit> onSendFlowerListener;
                    String id2 = item.getId();
                    if (id2 != null) {
                        PostInfo postInfo = item;
                        PostModuleAdapter postModuleAdapter2 = postModuleAdapter;
                        PostUserInfo user = postInfo.getUser();
                        if (user == null || (id = user.getId()) == null || (onSendFlowerListener = postModuleAdapter2.getOnSendFlowerListener()) == null) {
                            return;
                        }
                        onSendFlowerListener.mo86887invoke(id2, id);
                    }
                }
            });
            ViewExtensionsKt.setOnThrottleClickListener(this.clGift, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostModuleAdapter$ViewHolder$bindData$1$7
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
                    String id;
                    Function2<String, String, Unit> onShowFlowerBoardListener;
                    String id2 = item.getId();
                    if (id2 != null) {
                        PostInfo postInfo = item;
                        PostModuleAdapter postModuleAdapter2 = postModuleAdapter;
                        PostUserInfo user = postInfo.getUser();
                        if (user == null || (id = user.getId()) == null || (onShowFlowerBoardListener = postModuleAdapter2.getOnShowFlowerBoardListener()) == null) {
                            return;
                        }
                        onShowFlowerBoardListener.mo86887invoke(id2, id);
                    }
                }
            });
            FlowerRankInfo pointLeaderboard4 = item.getPointLeaderboard();
            if (pointLeaderboard4 != null && (rankList = pointLeaderboard4.getRankList()) != null) {
                listTransform = PostGiftRankInfoMapper.INSTANCE.transform(rankList);
            }
            if (listTransform != null) {
                postModuleAdapter.getPostGiftRankAdapter().setData(listTransform);
            }
        }

        public final void updateView(@Nullable PostInfo postInfo, int flowerCount) {
            RankInfo rankInfo;
            FlowerRankInfo pointLeaderboard;
            String totalGiverCount;
            Integer intOrNull;
            List<RankInfo> rankList;
            Object next;
            Unit unit = null;
            FlowerRankInfo pointLeaderboard2 = postInfo != null ? postInfo.getPointLeaderboard() : null;
            if (pointLeaderboard2 == null || (rankList = pointLeaderboard2.getRankList()) == null) {
                rankInfo = null;
            } else {
                Iterator<T> it = rankList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    RankInfo rankInfo2 = (RankInfo) next;
                    if (Intrinsics.areEqual(rankInfo2 != null ? rankInfo2.getUserId() : null, DecryptUtil.INSTANCE.encryptUserId(UserCenter.INSTANCE.getUIDSync()))) {
                        break;
                    }
                }
                rankInfo = (RankInfo) next;
            }
            if (flowerCount != 0 && this.clSendFlower.getVisibility() == 0) {
                ViewExtensionsKt.gone(this.clSendFlower);
                ViewExtensionsKt.visible(this.clGiftTitle);
                handleTimeLocation(DimensionExtensionsKt.getMarginM11());
            }
            int iIntValue = ((pointLeaderboard2 == null || (totalGiverCount = pointLeaderboard2.getTotalGiverCount()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(totalGiverCount)) == null) ? 0 : intOrNull.intValue()) + (rankInfo == null ? 1 : 0);
            TextView textView = this.tvFlowerCount;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Resource.getString(R$string.post_detail_send_flower_count), Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(flowerCount)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            List<RankInfo> listUpdateLocalData = PostGiftRankInfoMapper.INSTANCE.updateLocalData(pointLeaderboard2 != null ? pointLeaderboard2.getRankList() : null, flowerCount);
            if (postInfo != null && (pointLeaderboard = postInfo.getPointLeaderboard()) != null) {
                pointLeaderboard.setRankList(listUpdateLocalData);
                pointLeaderboard.setTotalGivePoint(String.valueOf(flowerCount));
                pointLeaderboard.setTotalGiverCount(String.valueOf(iIntValue));
                unit = Unit.INSTANCE;
            }
            if (unit == null && postInfo != null) {
                postInfo.setPointLeaderboard(new FlowerRankInfo(null, listUpdateLocalData, listUpdateLocalData, String.valueOf(flowerCount), String.valueOf(iIntValue)));
            }
            this.this$0.getPostGiftRankAdapter().setData(listUpdateLocalData);
        }

        public final void handleTimeLocation(int top2) {
            ViewGroup.LayoutParams layoutParams = this.tvTime.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = top2;
            this.tvTime.setLayoutParams(layoutParams2);
        }
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @Nullable PostInfo item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, item, payloads);
            return;
        }
        try {
            Object obj = payloads.get(0);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 24074483) {
                        if (iHashCode != 501190858) {
                            if (iHashCode == 617088274 && str.equals("key_send_flower")) {
                                int i = bundle.getInt("key_send_flower", 0);
                                if (item != null) {
                                    holder.updateView(item, i);
                                }
                            }
                        } else if (str.equals("key_vote")) {
                            String string = bundle.getString("key_vote", "");
                            if (item != null) {
                                holder.getFpvPost().updateVoteView(item, string);
                            }
                        }
                    } else if (str.equals("key_download_file")) {
                        DownloadInfo downloadInfo = (DownloadInfo) bundle.getParcelable("key_download_file");
                        if (item != null && downloadInfo != null) {
                            holder.getFpvPost().updateDownloadStatus(item, downloadInfo);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.header_module_post, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @Nullable PostInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item);
        }
    }
}
