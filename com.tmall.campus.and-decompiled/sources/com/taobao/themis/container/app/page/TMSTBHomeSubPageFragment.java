package com.taobao.themis.container.app.page;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSTBHomeSubPageFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0002J(\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSTBHomeSubPageFragment;", "Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "()V", "mPageContainer", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "getPageContainer", "getTitleBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "loadTMSPage", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSTBHomeSubPageFragment extends TMSBaseFragment {

    @Nullable
    public IPageContainer mPageContainer;

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@Nullable LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        IPageContainer iPageContainerCreatePageContainer;
        IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
        if (iContainerViewFactory == null) {
            iPageContainerCreatePageContainer = null;
        } else {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            ITMSPage mPage = getMPage();
            Intrinsics.checkNotNull(mPage);
            iPageContainerCreatePageContainer = iContainerViewFactory.createPageContainer(activity, mPage);
        }
        this.mPageContainer = iPageContainerCreatePageContainer;
        View view = iPageContainerCreatePageContainer == null ? null : iPageContainerCreatePageContainer.getView();
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.endViewTransition(view);
                viewGroup.removeAllViews();
            }
        }
        View mRootView = getMRootView();
        if (mRootView != null) {
            mRootView.setBackgroundColor(-1);
        }
        View mRootView2 = getMRootView();
        if (mRootView2 != null) {
            mRootView2.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.themis.container.app.page.TMSTBHomeSubPageFragment.onCreateView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                }
            });
        }
        return view;
    }

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@Nullable View view, @Nullable Bundle savedInstanceState) {
        if (isAdded() && getActivity() != null) {
            loadTMSPage();
        } else {
            CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.page.TMSTBHomeSubPageFragment.onViewCreated.1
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
                    TMSTBHomeSubPageFragment.this.loadTMSPage();
                }
            }, 32L);
        }
    }

    public final void loadTMSPage() {
        updateDefaultPageUTParam();
        ITMSPage mPage = getMPage();
        if (mPage != null) {
            mPage.bindContext(this);
        }
        ITMSPage mPage2 = getMPage();
        if (mPage2 == null) {
            return;
        }
        mPage2.render();
    }

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, com.taobao.themis.kernel.container.context.PageContext
    @Nullable
    /* JADX INFO: renamed from: getPageContainer, reason: from getter */
    public IPageContainer getMPageContainer() {
        return this.mPageContainer;
    }

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, com.taobao.themis.kernel.container.context.PageContext
    @Nullable
    public ITitleBar getTitleBar() {
        IPageContainer iPageContainer = this.mPageContainer;
        if (iPageContainer == null) {
            return null;
        }
        iPageContainer.getTitleBar();
        return null;
    }
}
