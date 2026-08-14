package com.tmall.campus.flower;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.route.LocalUrlConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "vm", "Lcom/tmall/campus/flower/FlowerViewModel;", "getFragmentLayoutId", "", "getPageName", "", "initView", "", "contentView", "Landroid/view/View;", "onResume", "startWork", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFlowerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowerFragment.kt\ncom/tmall/campus/flower/FlowerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class FlowerFragment extends BaseFragment {

    @Nullable
    public FlowerViewModel vm;

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_flower;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Bundle bundle = new Bundle();
        bundle.putString("url", LocalUrlConfig.INSTANCE.getFLOWER_URL());
        bundle.putBoolean("notSendPageEvent", true);
        getChildFragmentManager().beginTransaction().replace(R$id.browser_container, RootFlowerFragment.class, bundle).commitAllowingStateLoss();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        super.startWork();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
        this.vm = appCompatActivity != null ? FlowerViewModel.INSTANCE.get(appCompatActivity) : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        FlowerViewModel flowerViewModel = this.vm;
        if (flowerViewModel != null) {
            flowerViewModel.setFlowersRead();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return "Page_RedFlower";
    }
}
