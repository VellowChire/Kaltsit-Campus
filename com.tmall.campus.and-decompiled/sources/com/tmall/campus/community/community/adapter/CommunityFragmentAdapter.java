package com.tmall.campus.community.community.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.community.community.p1487ui.CommunityWebFragment;
import com.tmall.campus.community.community.p1487ui.PartnerSquareFragment;
import com.tmall.campus.community.topic.detail.TopicDetailTabFragment;
import com.tmall.campus.community.topic.hot.HotTopicFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityFragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0012R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/CommunityFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "data", "", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "setData", "", "categoryList", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityFragmentAdapter extends FragmentStateAdapter {

    @NotNull
    public final List<CommunityTabResourceCode.CommunityTabInfo> data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.data = new ArrayList();
    }

    public final void setData(@Nullable List<CommunityTabResourceCode.CommunityTabInfo> categoryList) {
        List<CommunityTabResourceCode.CommunityTabInfo> list = categoryList;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.data.clear();
        this.data.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        CommunityTabResourceCode.CommunityTabInfo communityTabInfo = this.data.get(position);
        String tabType = communityTabInfo.getTabType();
        switch (tabType.hashCode()) {
            case -1003963779:
                if (tabType.equals("HOT_TOPIC")) {
                    CommunityTaskHelper communityTaskHelper = CommunityTaskHelper.INSTANCE;
                    return position == communityTaskHelper.getTargetIndex() ? HotTopicFragment.INSTANCE.newInstance(communityTabInfo.getTabName(), communityTabInfo.getTabKey(), communityTaskHelper.getBrowseTaskId(), communityTaskHelper.getBrowseTaskTime()) : HotTopicFragment.Companion.newInstance$default(HotTopicFragment.INSTANCE, communityTabInfo.getTabName(), communityTabInfo.getTabKey(), null, null, 12, null);
                }
                break;
            case 85812:
                if (tabType.equals("WEB")) {
                    CommunityTaskHelper communityTaskHelper2 = CommunityTaskHelper.INSTANCE;
                    if (position == communityTaskHelper2.getTargetIndex()) {
                        CommunityWebFragment.Companion companion = CommunityWebFragment.INSTANCE;
                        CommunityTabResourceCode.CommunityTabInfo.TabExtraInfo extra = communityTabInfo.getExtra();
                        return companion.newInstance(extra != null ? extra.getLinkUrl() : null, communityTabInfo.getTabName(), communityTabInfo.getTabKey(), communityTaskHelper2.getBrowseTaskId(), communityTaskHelper2.getBrowseTaskTime());
                    }
                    CommunityWebFragment.Companion companion2 = CommunityWebFragment.INSTANCE;
                    CommunityTabResourceCode.CommunityTabInfo.TabExtraInfo extra2 = communityTabInfo.getExtra();
                    return companion2.newInstance(extra2 != null ? extra2.getLinkUrl() : null, communityTabInfo.getTabName(), communityTabInfo.getTabKey(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
                }
                break;
            case 1428640916:
                if (tabType.equals("PARTNER_SQUARE")) {
                    CommunityTaskHelper communityTaskHelper3 = CommunityTaskHelper.INSTANCE;
                    return position == communityTaskHelper3.getTargetIndex() ? PartnerSquareFragment.INSTANCE.newInstance(communityTabInfo.getTabName(), communityTabInfo.getTabKey(), communityTaskHelper3.getBrowseTaskId(), communityTaskHelper3.getBrowseTaskTime()) : PartnerSquareFragment.Companion.newInstance$default(PartnerSquareFragment.INSTANCE, communityTabInfo.getTabName(), communityTabInfo.getTabKey(), null, null, 12, null);
                }
                break;
            case 1622160769:
                if (tabType.equals("TOPIC_DETAIL")) {
                    CommunityTaskHelper communityTaskHelper4 = CommunityTaskHelper.INSTANCE;
                    if (position == communityTaskHelper4.getTargetIndex()) {
                        TopicDetailTabFragment.Companion companion3 = TopicDetailTabFragment.INSTANCE;
                        CommunityTabResourceCode.CommunityTabInfo.TabExtraInfo extra3 = communityTabInfo.getExtra();
                        return companion3.newInstance(extra3 != null ? extra3.getTopicId() : null, communityTabInfo.getTabName(), communityTabInfo.getTabKey(), communityTaskHelper4.getBrowseTaskId(), communityTaskHelper4.getBrowseTaskTime());
                    }
                    TopicDetailTabFragment.Companion companion4 = TopicDetailTabFragment.INSTANCE;
                    CommunityTabResourceCode.CommunityTabInfo.TabExtraInfo extra4 = communityTabInfo.getExtra();
                    return companion4.newInstance(extra4 != null ? extra4.getTopicId() : null, communityTabInfo.getTabName(), communityTabInfo.getTabKey(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
                }
                break;
        }
        return new Fragment();
    }
}
