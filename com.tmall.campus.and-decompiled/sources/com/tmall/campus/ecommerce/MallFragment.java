package com.tmall.campus.ecommerce;

import android.os.Bundle;
import android.view.View;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.webview.base.RootBrowserFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MallFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ecommerce/MallFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "getFragmentLayoutId", "", "getPageName", "", "initView", "", "contentView", "Landroid/view/View;", "biz_ecommerce_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MallFragment extends BaseFragment {
    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_mall;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Bundle bundle = new Bundle();
        bundle.putString("url", ConfigUtils.readStringConfig("mall_home_url", ""));
        getChildFragmentManager().beginTransaction().replace(R$id.browser_container, RootBrowserFragment.class, bundle).commitAllowingStateLoss();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "page_ecommerce";
    }
}
