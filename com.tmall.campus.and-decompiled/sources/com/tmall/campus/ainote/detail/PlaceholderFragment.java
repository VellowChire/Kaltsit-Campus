package com.tmall.campus.ainote.detail;

import android.view.View;
import com.tmall.campus.ainote.R$layout;
import com.tmall.campus.p1499ui.base.BaseFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PlaceholderFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/PlaceholderFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "getFragmentLayoutId", "", "getPageName", "", "initView", "", "contentView", "Landroid/view/View;", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PlaceholderFragment extends BaseFragment {
    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_placeholder;
    }
}
