package com.tmall.campus.community.topic.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tmall.campus.community.topic.bean.VotePostArgument;
import com.tmall.campus.community.topic.detail.ContestantPostFragment;
import com.tmall.campus.community.topic.detail.VotePostFragment;
import com.tmall.campus.community.topic.detail.VoteTopicRankFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteTopicDetailFragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/VoteTopicDetailFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "topicId", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/lang/String;)V", "votePostList", "", "Lcom/tmall/campus/community/topic/bean/VotePostArgument;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "setData", "", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VoteTopicDetailFragmentAdapter extends FragmentStateAdapter {

    @Nullable
    public final String topicId;

    @NotNull
    public final List<VotePostArgument> votePostList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteTopicDetailFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle, @Nullable String str) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.topicId = str;
        this.votePostList = new ArrayList();
    }

    public final void setData(@Nullable List<VotePostArgument> votePostList) {
        List<VotePostArgument> list = votePostList;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.votePostList.clear();
        this.votePostList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.votePostList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        VotePostArgument votePostArgument = this.votePostList.get(position);
        VotePostArgument.ActParam actParas = votePostArgument.getActParas();
        String tab = actParas != null ? actParas.getTab() : null;
        if (Intrinsics.areEqual(tab, "RANK")) {
            return VoteTopicRankFragment.INSTANCE.newInstance(this.topicId);
        }
        if (Intrinsics.areEqual(tab, "VOTE")) {
            return ContestantPostFragment.INSTANCE.newInstance(votePostArgument);
        }
        return VotePostFragment.INSTANCE.newInstance(votePostArgument);
    }
}
