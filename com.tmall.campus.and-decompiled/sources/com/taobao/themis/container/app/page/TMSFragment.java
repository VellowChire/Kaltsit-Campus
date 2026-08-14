package com.taobao.themis.container.app.page;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.MessageID;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.monitor.TMSMonitorUtils;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.utils.TMSCommonUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u0012\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0016J\u001c\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSFragment;", "Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "()V", "mHasPageLoaded", "", "mHasReport", "mNeedReport", "mPageContainer", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "reportMap", "", "", "", "createViewSafely", "", "getTitleBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "loadTMSPage", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, MessageID.onPause, "onSaveInstanceState", "outState", "onViewCreated", "view", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSFragment extends TMSBaseFragment {
    public boolean mHasPageLoaded;
    public boolean mHasReport;
    public boolean mNeedReport;

    @Nullable
    public volatile IPageContainer mPageContainer;

    @NotNull
    public Map<String, Object> reportMap = new LinkedHashMap();

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@Nullable LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        IPageContainer iPageContainerCreatePageContainer;
        ITMSPage mPage = getMPage();
        if (this.mPageContainer == null && mPage != null) {
            IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
            if (iContainerViewFactory == null) {
                iPageContainerCreatePageContainer = null;
            } else {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                iPageContainerCreatePageContainer = iContainerViewFactory.createPageContainer(activity, mPage);
            }
            this.mPageContainer = iPageContainerCreatePageContainer;
        }
        IPageContainer iPageContainer = this.mPageContainer;
        View view = iPageContainer == null ? null : iPageContainer.getView();
        if (view == null) {
            view = new LinearLayout(getContext());
        }
        setMRootView(view);
        View mRootView = getMRootView();
        ViewParent parent = mRootView == null ? null : mRootView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.endViewTransition(getMRootView());
            viewGroup.removeAllViews();
        }
        return getMRootView();
    }

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@Nullable View view, @Nullable Bundle savedInstanceState) {
        createViewSafely();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@Nullable Bundle outState) {
        super.onSaveInstanceState(outState);
        this.reportMap.put("onSaveInstanceState", Boolean.TRUE);
    }

    public final void createViewSafely() {
        final ITMSPage mPage = getMPage();
        if (isAdded() && getActivity() != null && mPage != null) {
            if (enableForceWindowRatio(mPage) && TMSCommonUtils.isFold(getContext())) {
                CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.page.TMSFragment.createViewSafely.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        TMSFragment.this.loadTMSPage(mPage);
                    }
                }, 100L);
                return;
            } else {
                loadTMSPage(mPage);
                return;
            }
        }
        if (!this.mNeedReport) {
            this.mNeedReport = true;
            this.reportMap.put("isAdded", Boolean.valueOf(isAdded()));
            this.reportMap.put("activity", Boolean.valueOf(getActivity() == null));
            this.reportMap.put(UTDataCollectorNodeColumn.PAGE, Boolean.valueOf(mPage == null));
            this.reportMap.put("isDetached", Boolean.valueOf(isDetached()));
            this.reportMap.put("isRemoving", Boolean.valueOf(isRemoving()));
        }
        CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.page.TMSFragment.createViewSafely.2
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
                TMSFragment.this.createViewSafely();
            }
        }, 32L);
    }

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ITMSPage mPage = getMPage();
        if (mPage == null) {
            return;
        }
        mPage.destroy();
    }

    public final void loadTMSPage(ITMSPage page) {
        updateDefaultPageUTParam();
        if (this.mHasPageLoaded) {
            return;
        }
        this.mHasPageLoaded = true;
        if (this.mPageContainer == null) {
            IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
            IPageContainer iPageContainer = null;
            iPageContainer = null;
            if (iContainerViewFactory != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                IPageContainer iPageContainerCreatePageContainer = iContainerViewFactory.createPageContainer(activity, page);
                if (iPageContainerCreatePageContainer != null) {
                    View mRootView = getMRootView();
                    ViewGroup viewGroup = mRootView instanceof ViewGroup ? (ViewGroup) mRootView : null;
                    if (viewGroup != null) {
                        viewGroup.addView(iPageContainerCreatePageContainer.getView());
                    }
                    iPageContainer = iPageContainerCreatePageContainer;
                }
            }
            this.mPageContainer = iPageContainer;
        }
        page.bindContext(new PageContext() { // from class: com.taobao.themis.container.app.page.TMSFragment.loadTMSPage.2
            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            public ITitleBar getTitleBar() {
                PageContext.DefaultImpls.getTitleBar(this);
                return null;
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            /* JADX INFO: renamed from: getCurrentActivity */
            public Activity get$activity() {
                return TMSFragment.this.getActivity();
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            public Fragment getCurrentFragment() {
                return TMSFragment.this;
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            /* JADX INFO: renamed from: getPageContainer */
            public IPageContainer getMPageContainer() {
                return TMSFragment.this.mPageContainer;
            }
        });
        page.render();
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

    @Override // com.taobao.themis.container.app.page.TMSBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (!this.mNeedReport || this.mHasReport) {
            return;
        }
        this.mHasReport = true;
        JSONObject jSONObject = new JSONObject(this.reportMap);
        if (jSONObject.get("onSaveInstanceState") == null) {
            jSONObject.put("onSaveInstanceState", Boolean.FALSE);
        }
        TMSMonitorUtils.commitSubPageCreateViewException(jSONObject);
    }
}
