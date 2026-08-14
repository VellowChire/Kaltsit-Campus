package com.tmall.campus.community.recommend.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.PostDetailUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.manager.AttentionManager;
import com.tmall.campus.community.recommend.adapter.InterestUserAdapter;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.bean.RecommendUserInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.utils.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InterestUserView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 !2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u00042\u00020\u0005:\u0001!B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J*\u0010\u0014\u001a\u00020\u00132\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0016J*\u0010\u0019\u001a\u00020\u00132\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rH\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/community/recommend/widget/InterestUserView;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/ui/bean/PostUserInfo;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemChildClickListener;", "Lcom/tmall/campus/ui/widget/community/AttentionCallback;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/community/recommend/adapter/InterestUserAdapter;", "followPos", "initView", "", AtomString.ATOM_EXT_onClick, "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "onItemClick", "setData", "data", "Lcom/tmall/campus/ui/bean/RecommendUserInfo;", "updateFollowView", "havanaId", "", "followStatus", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInterestUserView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestUserView.kt\ncom/tmall/campus/community/recommend/widget/InterestUserView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1855#2,2:118\n1#3:120\n*S KotlinDebug\n*F\n+ 1 InterestUserView.kt\ncom/tmall/campus/community/recommend/widget/InterestUserView\n*L\n74#1:118,2\n*E\n"})
public final class InterestUserView extends FrameLayout implements BaseQuickAdapter.OnItemClickListener<PostUserInfo>, BaseQuickAdapter.OnItemChildClickListener<PostUserInfo>, AttentionCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int POSITION;

    @NotNull
    public InterestUserAdapter adapter;
    public int followPos;

    /* JADX INFO: compiled from: InterestUserView.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/recommend/widget/InterestUserView$Companion;", "", "()V", "POSITION", "", "getPOSITION", "()I", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getPOSITION() {
            return InterestUserView.POSITION;
        }
    }

    static {
        int intConfig = ConfigUtils.readIntConfig("recommend_user_index", 6);
        POSITION = intConfig < 1 ? 0 : intConfig - 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InterestUserView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InterestUserView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestUserView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adapter = new InterestUserAdapter();
        initView(context);
    }

    public final void initView(Context context) {
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R$layout.view_interest_user, (ViewGroup) this, true).findViewById(R$id.f71460rv);
        recyclerView.setAdapter(this.adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.recommend.widget.InterestUserView$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0 || childAdapterPosition == this.this$0.adapter.getItemCount() - 1) {
                    outRect.left = (int) Resource.getDimens(R$dimen.dp_10);
                }
            }
        });
        this.adapter.setOnItemClickListener(this);
        this.adapter.addOnItemChildClickListener(R$id.ll_follow, this);
    }

    public final void setData(@Nullable RecommendUserInfo data) {
        List<PostUserInfo> list;
        ArrayList arrayList = new ArrayList();
        if (data != null && (list = data.getList()) != null) {
            for (PostUserInfo postUserInfo : list) {
                if (postUserInfo != null) {
                    arrayList.add(postUserInfo);
                }
            }
        }
        this.adapter.submitList(arrayList);
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
    public void onClick(@NotNull BaseQuickAdapter<PostUserInfo, ?> adapter, @NotNull View view, int position) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        PostUserInfo item = adapter.getItem(position);
        if (item == null) {
            return;
        }
        Logger.INSTANCE.viewClick("Page_zdz_homepage", BlockEnum.RECOMMEND_CARD.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, item));
        String id = item.getId();
        if (id != null) {
            PostDetailUtils.goProfilePostPage$default(PostDetailUtils.INSTANCE, getContext(), false, id, null, 8, null);
        }
    }

    @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
    public void onItemClick(@NotNull BaseQuickAdapter<PostUserInfo, ?> adapter, @NotNull View view, int position) {
        PostUserInfo item;
        String id;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() != R$id.ll_follow || (item = adapter.getItem(position)) == null || (id = item.getId()) == null) {
            return;
        }
        PostUserInfo item2 = adapter.getItem(position);
        String followedStatus = item2 != null ? item2.getFollowedStatus() : null;
        if (Intrinsics.areEqual(followedStatus, FollowStatus.UNFOLLOW.getStatus()) || Intrinsics.areEqual(followedStatus, FollowStatus.FANS_FOLLOWED.getStatus())) {
            Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.RECOMMEND_FOLLOW_BUTTON_FOLLOW.getBlock(), null, 4, null);
        } else if (Intrinsics.areEqual(followedStatus, FollowStatus.ALL_FOLLOWED.getStatus()) || Intrinsics.areEqual(followedStatus, FollowStatus.FOLLOWED.getStatus())) {
            Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.RECOMMEND_FOLLOW_BUTTON_UNFOLLOW.getBlock(), null, 4, null);
        }
        Context context = getContext();
        BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
        if (baseActivity != null) {
            new AttentionManager(baseActivity, this).postAttention(id, followedStatus, FollowChannal.POST_RECOMMEND_FOLLOW);
        }
        this.followPos = position;
    }

    @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
    public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
        Intrinsics.checkNotNullParameter(havanaId, "havanaId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        PostUserInfo item = this.adapter.getItem(this.followPos);
        if (!Intrinsics.areEqual(item != null ? item.getId() : null, havanaId) || Intrinsics.areEqual(item.getFollowedStatus(), followStatus)) {
            return;
        }
        item.setFollowedStatus(followStatus);
        this.adapter.notifyItemChanged(this.followPos);
        if (Intrinsics.areEqual(followStatus, FollowStatus.FOLLOWED.getStatus()) || Intrinsics.areEqual(followStatus, FollowStatus.ALL_FOLLOWED.getStatus())) {
            ToastUtils.showToast$default(Resource.getString(R$string.attention_success), 0, 2, null);
        }
    }
}
