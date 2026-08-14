package com.tmall.campus.p1499ui.base;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1574uc.webview.export.media.MessageID;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTPageHitHelper;
import com.p1580ut.mini.UTTracker;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.task.TaskManager;
import com.tmall.campus.p1499ui.widget.StateView;
import com.tmall.campus.utils.SpmManager;
import com.tmall.campus.utils.lifecycle.FragmentLifecycleObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\b&\u0018\u0000 l2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001lB\u0007¢\u0006\u0004\bk\u0010\fJ#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\fJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0014H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\bH\u0004¢\u0006\u0004\b!\u0010\fJ!\u0010\"\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\fJ\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\fJa\u0010-\u001a\u00020\b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0006H\u0004¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u0006H\u0004¢\u0006\u0004\b2\u00101J\r\u00103\u001a\u00020\b¢\u0006\u0004\b3\u0010\fJ\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\fJ1\u00109\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u000207H\u0004¢\u0006\u0004\b9\u0010:J\u0018\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u000207H\u0096@¢\u0006\u0004\b<\u0010=J\u0011\u0010>\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b>\u0010?J\u0011\u0010@\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b@\u0010AJ\u0011\u0010B\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\bB\u0010AJ\u0019\u0010E\u001a\u0002072\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u000207H\u0016¢\u0006\u0004\bJ\u0010KJ\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010OR\u001b\u0010U\u001a\u00020P8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0016\u0010V\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010a\u001a\u00020]8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b^\u0010R\u001a\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010g\u001a\u0002078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010W\u001a\u0004\bh\u0010K\"\u0004\bi\u0010j¨\u0006m"}, m86443d2 = {"Lcom/tmall/campus/ui/base/BaseFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/tmall/campus/ui/base/IThrottleClickProvider;", "Lcom/tmall/campus/ui/widget/StateView$Refresher;", "", "taskId", "", "time", "", "startBrowseTask", "(Ljava/lang/String;Ljava/lang/Integer;)V", "ensureStateViewAttached", "()V", "fixNestingPageDisAppear", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "getFragmentLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "contentView", "initView", "(Landroid/view/View;)V", "startWork", "injectTaskManager", "onBrowseTaskStart", "onResume", MessageID.onPause, "onDestroyView", "content", "pagPath", "textColor", "bgColor", "pagWidth", "pagHeight", "loadType", "showLoading", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "resId", "setLoadingBgColor", "(I)V", "setErrorBackground", "hideLoading", "hideBackToSchool", RemoteMessageConst.Notification.ICON, "tip", "", "needRetry", "showErrorView", "(ILjava/lang/String;Ljava/lang/String;Z)V", "force", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStateViewContainer", "()Landroid/view/ViewGroup;", "getPageExtensions", "()Ljava/lang/String;", "getPageName", "Landroid/view/MotionEvent;", "ev", "isConsumeEvent", "(Landroid/view/MotionEvent;)Z", "", "getPageObject", "()Ljava/lang/Object;", "isSupportMultiPageEvent", "()Z", "Lcom/tmall/campus/ui/widget/StateView;", "getStateView", "()Lcom/tmall/campus/ui/widget/StateView;", "Landroid/view/ViewGroup;", "Lcom/tmall/campus/ui/task/TaskManager;", "taskManager$delegate", "Lkotlin/Lazy;", "getTaskManager", "()Lcom/tmall/campus/ui/task/TaskManager;", "taskManager", "isTaskManagerInjected", "Z", "shouldStartTask", "browseTaskId", "Ljava/lang/String;", "browseTime", "Ljava/lang/Integer;", "Lcom/tmall/campus/ui/base/ThrottleClickListener;", "throttleClickListener$delegate", "getThrottleClickListener", "()Lcom/tmall/campus/ui/base/ThrottleClickListener;", "throttleClickListener", "", "startTime", "J", "stateView", "Lcom/tmall/campus/ui/widget/StateView;", "notSendPageEvent", "getNotSendPageEvent", "setNotSendPageEvent", "(Z)V", "<init>", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFragment.kt\ncom/tmall/campus/ui/base/BaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
public abstract class BaseFragment extends Fragment implements IThrottleClickProvider, StateView.Refresher {

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;

    @Nullable
    public ViewGroup container;
    public boolean isTaskManagerInjected;
    public boolean notSendPageEvent;
    public boolean shouldStartTask;
    public long startTime;
    public StateView stateView;

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy taskManager = LazyKt__LazyJVMKt.lazy(new Function0<TaskManager>() { // from class: com.tmall.campus.ui.base.BaseFragment$taskManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TaskManager invoke() {
            return new TaskManager(new WeakReference(this.this$0));
        }
    });

    /* JADX INFO: renamed from: throttleClickListener$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy throttleClickListener = LazyKt__LazyJVMKt.lazy(new Function0<ThrottleClickListener>() { // from class: com.tmall.campus.ui.base.BaseFragment$throttleClickListener$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ThrottleClickListener invoke() {
            return new ThrottleClickListener(LifecycleOwnerKt.getLifecycleScope(this.this$0), 0L, 0L, 6, null);
        }
    });

    public abstract int getFragmentLayoutId();

    @Nullable
    /* JADX INFO: renamed from: getPageExtensions */
    public String getUrl() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public abstract String getWebTitle();

    @Nullable
    public ViewGroup getStateViewContainer() {
        return null;
    }

    public void initData() {
    }

    public abstract void initView(@NotNull View contentView);

    public boolean isConsumeEvent(@Nullable MotionEvent ev) {
        return true;
    }

    public boolean isSupportMultiPageEvent() {
        return false;
    }

    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return refresh$suspendImpl(this, z, continuation);
    }

    public void startWork() {
    }

    @NotNull
    public final TaskManager getTaskManager() {
        return (TaskManager) this.taskManager.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.IThrottleClickProvider
    @NotNull
    public ThrottleClickListener getThrottleClickListener() {
        return (ThrottleClickListener) this.throttleClickListener.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.container = container;
        return inflater.inflate(getFragmentLayoutId(), container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.notSendPageEvent = arguments != null ? arguments.getBoolean("notSendPageEvent") : false;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.stateView = new StateView(context);
        initData();
        initView(view);
        startWork();
        if (this.isTaskManagerInjected || !this.shouldStartTask) {
            return;
        }
        injectTaskManager();
        startBrowseTask(this.browseTaskId, this.browseTime);
    }

    public final void injectTaskManager() {
        View view;
        if (this.isTaskManagerInjected || (view = getView()) == null) {
            return;
        }
        getLifecycle().addObserver(getTaskManager());
        getTaskManager().setRootView(view);
        this.isTaskManagerInjected = true;
    }

    public final void onBrowseTaskStart(@Nullable String taskId, @Nullable Integer time) {
        this.shouldStartTask = true;
        this.browseTaskId = taskId;
        this.browseTime = time;
        injectTaskManager();
        startBrowseTask(taskId, time);
    }

    private final void startBrowseTask(String taskId, Integer time) {
        getTaskManager().addPageViewTask(taskId, time);
        if (taskId != null) {
            getTaskManager().startTask(taskId);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        this.startTime = SystemClock.uptimeMillis();
        String webTitle = getWebTitle();
        if (webTitle != null && webTitle.length() != 0 && !this.notSendPageEvent) {
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            Object pageObject = getPageObject();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = webTitle.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            defaultTracker.pageAppearDonotSkip(pageObject, lowerCase);
            HashMap map = new HashMap();
            SpmManager spmManager = SpmManager.INSTANCE;
            spmManager.updateSpmCnt(spmManager.generateSpmCnt(webTitle));
            String spmCnt = spmManager.getSpmCnt();
            if (spmCnt != null) {
                map.put("spm-cnt", spmCnt);
            }
            String spmUrl = spmManager.getSpmUrl();
            if (spmUrl != null) {
                map.put("spm-url", spmUrl);
            }
            String spmPre = spmManager.getSpmPre();
            if (spmPre != null) {
                map.put("spm-pre", spmPre);
            }
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(getPageObject(), map);
            Logger.info(UTDataCollectorNodeColumn.PAGE, "enter", webTitle, String.valueOf(getUrl()));
        }
        FragmentLifecycleObserver.INSTANCE.dispatchFragmentResumed(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.startTime;
        String webTitle = getWebTitle();
        if (webTitle == null || webTitle.length() == 0 || this.notSendPageEvent) {
            return;
        }
        if (isSupportMultiPageEvent()) {
            fixNestingPageDisAppear();
        }
        UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(getPageObject());
        String url = getUrl();
        if (url == null || url.length() == 0) {
            Logger.info(UTDataCollectorNodeColumn.PAGE, "leave", webTitle, String.valueOf(jUptimeMillis));
        } else {
            Logger.info(UTDataCollectorNodeColumn.PAGE, "leave", webTitle, String.valueOf(jUptimeMillis), url);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewExtensionsKt.removeOnThrottleClickListener(this);
        super.onDestroyView();
    }

    public static /* synthetic */ void showLoading$default(BaseFragment baseFragment, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        if ((i & 16) != 0) {
            num3 = null;
        }
        if ((i & 32) != 0) {
            num4 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        baseFragment.showLoading(str, str2, num, num2, num3, num4, str3);
    }

    public final void showLoading(@Nullable String content, @Nullable String pagPath, @Nullable Integer textColor, @Nullable Integer bgColor, @Nullable Integer pagWidth, @Nullable Integer pagHeight, @Nullable String loadType) {
        StateView stateView;
        ensureStateViewAttached();
        StateView stateView2 = this.stateView;
        StateView stateView3 = null;
        if (stateView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        } else {
            stateView = stateView2;
        }
        stateView.bindLoadingView(pagPath, content, textColor, bgColor, pagWidth, pagHeight, loadType);
        StateView stateView4 = this.stateView;
        if (stateView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
        } else {
            stateView3 = stateView4;
        }
        stateView3.setState(StateView.State.LOADING);
    }

    public final void setLoadingBgColor(int resId) {
        StateView stateView = this.stateView;
        if (stateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        }
        stateView.setLoadingBackground(resId);
    }

    public final void setErrorBackground(int resId) {
        StateView stateView = this.stateView;
        if (stateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        }
        stateView.setErrorBackground(resId);
    }

    public final void hideLoading() {
        ensureStateViewAttached();
        StateView stateView = this.stateView;
        if (stateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        }
        stateView.setState(StateView.State.SUCCESS);
    }

    public final void hideBackToSchool() {
        StateView stateView = this.stateView;
        if (stateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        }
        stateView.getLoadView().hideBackToSchool();
    }

    public final void showErrorView(int icon, @NotNull String content, @NotNull String tip, boolean needRetry) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(tip, "tip");
        ensureStateViewAttached();
        StateView stateView = this.stateView;
        StateView stateView2 = null;
        if (stateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        }
        stateView.bindLifeScope(LifecycleOwnerKt.getLifecycleScope(this));
        StateView stateView3 = this.stateView;
        if (stateView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView3 = null;
        }
        stateView3.bindErrorView(icon, content, tip, needRetry ? this : null);
        StateView stateView4 = this.stateView;
        if (stateView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
        } else {
            stateView2 = stateView4;
        }
        stateView2.setState(StateView.State.ERROR);
    }

    private final void ensureStateViewAttached() {
        StateView stateView = this.stateView;
        StateView stateView2 = null;
        if (stateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            stateView = null;
        }
        if (stateView.getParent() == null) {
            ViewGroup stateViewContainer = getStateViewContainer();
            if (stateViewContainer == null) {
                StateView stateView3 = this.stateView;
                if (stateView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateView");
                    stateView3 = null;
                }
                stateViewContainer = new FrameLayout(stateView3.getContext());
                View view = getView();
                ViewParent parent = view != null ? view.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.addView(stateViewContainer, -1, -1);
                }
            }
            StateView stateView4 = this.stateView;
            if (stateView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateView");
            } else {
                stateView2 = stateView4;
            }
            stateViewContainer.addView(stateView2);
        }
    }

    public static /* synthetic */ Object refresh$suspendImpl(BaseFragment baseFragment, boolean z, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getPageObject() {
        return getActivity();
    }

    public final void fixNestingPageDisAppear() {
        try {
            UTPageHitHelper uTPageHitHelper = UTPageHitHelper.getInstance();
            Method declaredMethod = UTPageHitHelper.getInstance().getClass().getDeclaredMethod("_getPageEventObjectCacheKey", Object.class);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(uTPageHitHelper, this);
            Field declaredField = UTPageHitHelper.getInstance().getClass().getDeclaredField("mCurrentPageCacheKey");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(uTPageHitHelper, objInvoke);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final StateView getStateView() {
        StateView stateView = this.stateView;
        if (stateView != null) {
            return stateView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stateView");
        return null;
    }
}
