package com.tmall.campus.messager.session;

import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.p1499ui.base.BaseActivity;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/chat/list")
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/messager/session/SessionActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "from", "", "getLayoutId", "", "getTrackPageName", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SessionActivity extends BaseActivity {

    @Nullable
    public String from;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_session;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        this.from = getIntent().getStringExtra("from");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R$id.container;
        NormalSessionFragment normalSessionFragment = new NormalSessionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("from", this.from);
        normalSessionFragment.setArguments(bundle);
        Unit unit = Unit.INSTANCE;
        fragmentTransactionBeginTransaction.replace(i, normalSessionFragment).commitAllowingStateLoss();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_zdzmessage_home";
    }
}
