package com.tmall.campus.community.community.p1487ui;

import android.os.Bundle;
import android.view.View;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.adapter.CommunityTaskHelper;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.webview.base.RootBrowserFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityWebFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0000H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/CommunityWebFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "()V", "browseTaskId", "", "browseTime", "", "Ljava/lang/Integer;", "isFirstResumed", "", "isTaskStarted", "tabKey", "tabName", "tabUrl", "getFragmentLayoutId", "getPageName", "getPageObject", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "contentView", "Landroid/view/View;", "onResume", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityWebFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;
    public boolean isFirstResumed;
    public boolean isTaskStarted;

    @Nullable
    public String tabKey;

    @Nullable
    public String tabName;

    @Nullable
    public String tabUrl;

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    public CommunityWebFragment getPageObject() {
        return this;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
    }

    /* JADX INFO: compiled from: CommunityWebFragment.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JA\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/CommunityWebFragment$Companion;", "", "()V", "KEY_TAB_KEY", "", "KEY_TAB_NAME", "KEY_TAB_URL", "newInstance", "Lcom/tmall/campus/community/community/ui/CommunityWebFragment;", "url", "tabName", "tabKey", "browseTaskId", "browseTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/community/community/ui/CommunityWebFragment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nCommunityWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityWebFragment.kt\ncom/tmall/campus/community/community/ui/CommunityWebFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CommunityWebFragment newInstance(@Nullable String url, @Nullable String tabName, @Nullable String tabKey, @Nullable String browseTaskId, @Nullable Integer browseTime) {
            CommunityWebFragment communityWebFragment = new CommunityWebFragment();
            Bundle bundle = new Bundle();
            if (url != null) {
                bundle.putString("tab_url", url);
            }
            if (tabName != null) {
                bundle.putString("tabName", tabName);
            }
            if (tabKey != null) {
                bundle.putString("tab_key", tabKey);
            }
            if (browseTaskId != null) {
                bundle.putString("browseTaskId", browseTaskId);
            }
            if (browseTime != null) {
                bundle.putInt("browseTime", browseTime.intValue());
            }
            communityWebFragment.setArguments(bundle);
            return communityWebFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.tabUrl = arguments.getString("tab_url");
            this.tabName = arguments.getString("tabName");
            this.tabKey = arguments.getString("tab_key");
            this.browseTaskId = arguments.getString("browseTaskId");
            this.browseTime = Integer.valueOf(arguments.getInt("browseTime"));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        Integer num;
        super.onResume();
        if (!this.isFirstResumed) {
            Bundle bundle = new Bundle();
            bundle.putString("url", this.tabUrl);
            bundle.putBoolean("notSendPageEvent", true);
            getChildFragmentManager().beginTransaction().replace(R$id.fl_browser_container, RootBrowserFragment.class, bundle).commitAllowingStateLoss();
            this.isFirstResumed = true;
        }
        String str = this.browseTaskId;
        if (str == null || (num = this.browseTime) == null || this.isTaskStarted) {
            return;
        }
        onBrowseTaskStart(str, num);
        this.isTaskStarted = true;
        CommunityTaskHelper.INSTANCE.clearTask();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_community_web;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @NotNull
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        StringBuilder sb = new StringBuilder();
        sb.append("page_community_tab_");
        String str = this.tabKey;
        sb.append((str == null || StringsKt__StringsJVMKt.isBlank(str)) ? "" : this.tabKey);
        return sb.toString();
    }
}
