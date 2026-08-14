package com.taobao.themis.container.app.page;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.p1574uc.webview.export.media.MessageID;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IUserTrackerAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.extension.page.IWillBePoppedExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSUserTrackerUtils;
import com.taobao.themis.utils.TMSCommonUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBaseFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\b&\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0007¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\u0005J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0001H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b'\u0010\u0012R$\u0010(\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0012R\u0018\u0010-\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u0010/\u001a\u0004\u0018\u00010\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00105\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006="}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/taobao/themis/kernel/container/context/PageContext;", "", "createViewSafely", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "setPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "enableForceWindowRatio", "(Lcom/taobao/themis/kernel/page/ITMSPage;)Z", "updateDefaultPageUTParam", MessageID.onPause, "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "getPageContainer", "()Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "onResume", "onStart", MessageID.onStop, MessageID.onDestroy, "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "loadPage", "mPage", "Lcom/taobao/themis/kernel/page/ITMSPage;", "getMPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "setMPage", "mPageContainer", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "mRootView", "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "(Landroid/view/View;)V", "alreadyScheduleAdded", "Z", "getAlreadyScheduleAdded", "()Z", "setAlreadyScheduleAdded", "(Z)V", "<init>", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public abstract class TMSBaseFragment extends Fragment implements PageContext {
    public boolean alreadyScheduleAdded;

    @Nullable
    public ITMSPage mPage;

    @Nullable
    public IPageContainer mPageContainer;

    @Nullable
    public View mRootView;

    @Override // com.taobao.themis.kernel.container.context.PageContext
    @NotNull
    public Fragment getCurrentFragment() {
        return this;
    }

    @Override // com.taobao.themis.kernel.container.context.PageContext
    @Nullable
    public ITitleBar getTitleBar() {
        PageContext.DefaultImpls.getTitleBar(this);
        return null;
    }

    @Nullable
    public final ITMSPage getMPage() {
        return this.mPage;
    }

    @Nullable
    public final View getMRootView() {
        return this.mRootView;
    }

    public final void setMRootView(@Nullable View view) {
        this.mRootView = view;
    }

    public final boolean getAlreadyScheduleAdded() {
        return this.alreadyScheduleAdded;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@Nullable LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = this.mRootView;
        if (view != null) {
            ViewParent parent = view == null ? null : view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.endViewTransition(getMRootView());
                viewGroup.removeAllViews();
            }
            return this.mRootView;
        }
        LinearLayout linearLayout = new LinearLayout(getActivity());
        this.mRootView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view2 = this.mRootView;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
        return this.mRootView;
    }

    public final void setPage(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.mPage = page;
        updateDefaultPageUTParam();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@Nullable View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TMSLogger.m78602d("TMSBaseFragment", "onViewCreated");
        createViewSafely();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createViewSafely() {
        ITMSPage iTMSPage;
        TMSLogger.m78602d("TMSBaseFragment", "createViewSafely");
        if (isAdded() && this.mRootView != null && getActivity() != null && (iTMSPage = this.mPage) != null) {
            Intrinsics.checkNotNull(iTMSPage);
            if (enableForceWindowRatio(iTMSPage) && TMSCommonUtils.isFold(getContext())) {
                CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.page.TMSBaseFragment.createViewSafely.1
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
                        TMSBaseFragment tMSBaseFragment = TMSBaseFragment.this;
                        ITMSPage mPage = tMSBaseFragment.getMPage();
                        Intrinsics.checkNotNull(mPage);
                        tMSBaseFragment.loadPage(mPage);
                    }
                }, 100L);
                return;
            }
            ITMSPage iTMSPage2 = this.mPage;
            Intrinsics.checkNotNull(iTMSPage2);
            loadPage(iTMSPage2);
            return;
        }
        CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.page.TMSBaseFragment.createViewSafely.2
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
                TMSBaseFragment.this.createViewSafely();
            }
        }, 32L);
    }

    public final void loadPage(ITMSPage page) {
        IPageContainer iPageContainerCreatePageContainer;
        TMSLogger.m78602d("TMSBaseFragment", "loadPage");
        this.mPage = page;
        updateDefaultPageUTParam();
        Context context = getContext();
        if (context == null) {
            TMSLogger.m78603e("TMSBaseFragment", "Activity context is null, loadPage fail");
            return;
        }
        IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
        IPageContainer iPageContainer = null;
        iPageContainer = null;
        if (iContainerViewFactory != null && (iPageContainerCreatePageContainer = iContainerViewFactory.createPageContainer(context, page)) != null) {
            View mRootView = getMRootView();
            ViewGroup viewGroup = mRootView instanceof ViewGroup ? (ViewGroup) mRootView : null;
            if (viewGroup != null) {
                viewGroup.addView(iPageContainerCreatePageContainer.getView());
            }
            iPageContainer = iPageContainerCreatePageContainer;
        }
        this.mPageContainer = iPageContainer;
        page.bindContext(this);
        page.render();
    }

    public final boolean enableForceWindowRatio(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return PageExtKt.isForceWindowRatio(page) && TMSConfigUtils.enableAspectFixRatio();
    }

    public final void updateDefaultPageUTParam() {
        if (TMSConfigUtils.enableReportUtOnCreate()) {
            ITMSPage iTMSPage = this.mPage;
            TMSInstance iTMSPage2 = iTMSPage == null ? null : iTMSPage.getInstance();
            IUserTrackerAdapter iUserTrackerAdapter = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
            if (iUserTrackerAdapter != null) {
                iUserTrackerAdapter.updatePageProperties(getActivity(), TMSUserTrackerUtils.getUTPageProperties(iTMSPage2));
            }
            IUserTrackerAdapter iUserTrackerAdapter2 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
            if (iUserTrackerAdapter2 != null) {
                iUserTrackerAdapter2.updatePageUtParam(getActivity(), TMSUserTrackerUtils.getUTParams(iTMSPage2));
            }
            IUserTrackerAdapter iUserTrackerAdapter3 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
            if (iUserTrackerAdapter3 != null) {
                iUserTrackerAdapter3.updatePageName(getActivity(), TMSUserTrackerUtils.getPageName(iTMSPage2));
            }
            if (TMSConfigUtils.enableUTSubPageUrlFix()) {
                ITMSPage iTMSPage3 = this.mPage;
                if (iTMSPage3 != null && PageExtKt.isHomePage(iTMSPage3)) {
                    IUserTrackerAdapter iUserTrackerAdapter4 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
                    if (iUserTrackerAdapter4 == null) {
                        return;
                    }
                    iUserTrackerAdapter4.updatePageUrl(getActivity(), iTMSPage2 != null ? iTMSPage2.getUrl() : null);
                    return;
                }
                IUserTrackerAdapter iUserTrackerAdapter5 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
                if (iUserTrackerAdapter5 == null) {
                    return;
                }
                FragmentActivity activity = getActivity();
                ITMSPage iTMSPage4 = this.mPage;
                iUserTrackerAdapter5.updatePageUrl(activity, iTMSPage4 != null ? iTMSPage4.getPageUrl() : null);
                return;
            }
            IUserTrackerAdapter iUserTrackerAdapter6 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
            if (iUserTrackerAdapter6 == null) {
                return;
            }
            iUserTrackerAdapter6.updatePageUrl(getActivity(), iTMSPage2 != null ? iTMSPage2.getUrl() : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        IWillBePoppedExtension iWillBePoppedExtension;
        ITMSPage topPage;
        super.onPause();
        ITMSPage iTMSPage = this.mPage;
        if (iTMSPage != null) {
            iTMSPage.onPause();
        }
        ITMSPage iTMSPage2 = this.mPage;
        if (iTMSPage2 == null || (iWillBePoppedExtension = (IWillBePoppedExtension) iTMSPage2.getExtension(IWillBePoppedExtension.class)) == null || !iWillBePoppedExtension.willBePopped() || (topPage = iTMSPage2.getInstance().getPageManager().getMPageInstance()) == null || !PageExtKt.isHomePage(topPage)) {
            return;
        }
        topPage.onStart();
        topPage.onResume();
    }

    @Override // com.taobao.themis.kernel.container.context.PageContext
    @Nullable
    /* JADX INFO: renamed from: getPageContainer, reason: from getter */
    public IPageContainer get$pageContainer() {
        return this.mPageContainer;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ITMSPage iTMSPage = this.mPage;
        if (iTMSPage == null) {
            return;
        }
        iTMSPage.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ITMSPage iTMSPage = this.mPage;
        if (iTMSPage == null) {
            return;
        }
        iTMSPage.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ITMSPage iTMSPage = this.mPage;
        if (iTMSPage == null) {
            return;
        }
        iTMSPage.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ITMSPage iTMSPage = this.mPage;
        if (iTMSPage != null) {
            iTMSPage.destroy();
        }
        super.onDestroy();
    }

    @Override // com.taobao.themis.kernel.container.context.PageContext
    @Nullable
    /* JADX INFO: renamed from: getCurrentActivity */
    public Activity get$activity() {
        return getActivity();
    }
}
