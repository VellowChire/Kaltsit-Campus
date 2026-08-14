package com.tmall.campus.community.portrait.p1488ui;

import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AIListTrailingLoadStateAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIListTrailingLoadStateAdapter;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/CustomTrailingLoadStateAdapter;", "()V", "noMoreDataText", "", "getNoMoreDataText", "()Ljava/lang/String;", "setNoMoreDataText", "(Ljava/lang/String;)V", "getLayoutId", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIListTrailingLoadStateAdapter extends CustomTrailingLoadStateAdapter {

    @NotNull
    public String noMoreDataText;

    public AIListTrailingLoadStateAdapter() {
        super(false, 1, null);
        this.noMoreDataText = Resource.getString(R$string.reserve_90_days_ai_photo);
    }

    @Override // com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter
    @NotNull
    public String getNoMoreDataText() {
        return this.noMoreDataText;
    }

    @Override // com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter
    public void setNoMoreDataText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noMoreDataText = str;
    }

    @Override // com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter
    public int getLayoutId() {
        return R$layout.ai_list_trailing_load_more;
    }
}
