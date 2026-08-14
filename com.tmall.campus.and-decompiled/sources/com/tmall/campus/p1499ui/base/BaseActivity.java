package com.tmall.campus.p1499ui.base;

import android.R;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTTracker;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.p1580ut.mini.internal.UTTeamWork;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.task.TaskManager;
import com.tmall.campus.p1499ui.widget.StateView;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.SpmManager;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.lifecycle.ActivityWindowFocusChangeObserver;
import java.lang.ref.WeakReference;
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

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\\\u0010\u0007J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0007J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\fJ\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0007Ja\u0010\u0016\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0016\u0010 J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001aH\u0004¢\u0006\u0004\b$\u0010#J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0017H\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0005¢\u0006\u0004\b(\u0010\u0007J5\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u001a2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010*\u001a\u00020\u00172\b\b\u0002\u0010,\u001a\u00020+H\u0004¢\u0006\u0004\b-\u0010.J)\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020/2\b\b\u0002\u0010,\u001a\u00020+H\u0004¢\u0006\u0004\b-\u00100J\u000f\u00101\u001a\u00020\u0005H\u0004¢\u0006\u0004\b1\u0010\u0007J\u000f\u00102\u001a\u00020\u001aH&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0007J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0007J\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0007J\u000f\u00107\u001a\u00020+H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020+H\u0016¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020+H\u0014¢\u0006\u0004\b:\u00108J\u0011\u0010<\u001a\u0004\u0018\u00010;H\u0014¢\u0006\u0004\b<\u0010=J\u0018\u0010?\u001a\u00020\u00052\u0006\u0010>\u001a\u00020+H\u0096@¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00052\u0006\u0010C\u001a\u00020+H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020+H\u0014¢\u0006\u0004\bF\u00108R\u001b\u0010L\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR$\u0010M\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010\fR\u001b\u0010V\u001a\u00020R8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bS\u0010I\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010Z¨\u0006]"}, m86443d2 = {"Lcom/tmall/campus/ui/base/BaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/tmall/campus/ui/base/IThrottleClickProvider;", "Lcom/tmall/campus/ui/widget/StateView$Refresher;", "Lcom/tmall/campus/ui/base/IPageTracker;", "", "injectTaskManager", "()V", "ensureStateViewAttached", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initFlow", "onResume", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onNewIntent", "(Landroid/content/Intent;)V", "outState", "onSaveInstanceState", "onRestoreInstanceState", "showLoading", "", "content", "pagPath", "", "textColor", "bgColor", "pagWidth", "pagHeight", "loadType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "resId", "setLoadingBgColor", "(I)V", "setErrorBackground", "text", "setRetryText", "(Ljava/lang/String;)V", "hideLoading", RemoteMessageConst.Notification.ICON, "tip", "", "needRetry", "showErrorView", "(ILjava/lang/String;Ljava/lang/String;Z)V", "Landroid/text/SpannableStringBuilder;", "(ILandroid/text/SpannableStringBuilder;Z)V", "hideErrorView", "getLayoutId", "()I", WeexContainerFragment.KEY_INIT_DATA, "initView", "startWork", "isUTPageTrackEnabled", "()Z", "shouldSkipTaskRegistration", "isStartExpoTrack", "Landroid/view/ViewGroup;", "getStateViewContainer", "()Landroid/view/ViewGroup;", "force", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTrackPageExtParams", "()Ljava/lang/String;", "hasFocus", "onWindowFocusChanged", "(Z)V", "isDispatchWindowFocusChangeEvent", "Lcom/tmall/campus/ui/widget/StateView;", "stateView$delegate", "Lkotlin/Lazy;", "getStateView", "()Lcom/tmall/campus/ui/widget/StateView;", "stateView", "savedState", "Landroid/os/Bundle;", "getSavedState", "()Landroid/os/Bundle;", "setSavedState", "Lcom/tmall/campus/ui/base/ThrottleClickListener;", "throttleClickListener$delegate", "getThrottleClickListener", "()Lcom/tmall/campus/ui/base/ThrottleClickListener;", "throttleClickListener", "Lcom/tmall/campus/ui/task/TaskManager;", "taskManager$delegate", "getTaskManager", "()Lcom/tmall/campus/ui/task/TaskManager;", "taskManager", "<init>", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/tmall/campus/ui/base/BaseActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
public abstract class BaseActivity extends AppCompatActivity implements IThrottleClickProvider, StateView.Refresher, IPageTracker {

    @Nullable
    public Bundle savedState;

    /* JADX INFO: renamed from: stateView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy stateView = LazyKt__LazyJVMKt.lazy(new Function0<StateView>() { // from class: com.tmall.campus.ui.base.BaseActivity$stateView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final StateView invoke() {
            return new StateView(this.this$0);
        }
    });

    /* JADX INFO: renamed from: throttleClickListener$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy throttleClickListener = LazyKt__LazyJVMKt.lazy(new Function0<ThrottleClickListener>() { // from class: com.tmall.campus.ui.base.BaseActivity$throttleClickListener$2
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

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy taskManager = LazyKt__LazyJVMKt.lazy(new Function0<TaskManager>() { // from class: com.tmall.campus.ui.base.BaseActivity$taskManager$2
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

    public abstract int getLayoutId();

    @Nullable
    public ViewGroup getStateViewContainer() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageExtParams() {
        return null;
    }

    public void initData() {
    }

    public void initView() {
    }

    public boolean isDispatchWindowFocusChangeEvent() {
        return true;
    }

    public boolean isStartExpoTrack() {
        return false;
    }

    public boolean isUTPageTrackEnabled() {
        return true;
    }

    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        return refresh$suspendImpl(this, z, continuation);
    }

    public boolean shouldSkipTaskRegistration() {
        return false;
    }

    public void startWork() {
    }

    private final StateView getStateView() {
        return (StateView) this.stateView.getValue();
    }

    @Nullable
    public final Bundle getSavedState() {
        return this.savedState;
    }

    @Override // com.tmall.campus.p1499ui.base.IThrottleClickProvider
    @NotNull
    public ThrottleClickListener getThrottleClickListener() {
        return (ThrottleClickListener) this.throttleClickListener.getValue();
    }

    private final TaskManager getTaskManager() {
        return (TaskManager) this.taskManager.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
        Configuration configuration = getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        deviceUtils.adjustFontScale(this, configuration);
        if (getLayoutId() > 0) {
            setContentView(getLayoutId());
            StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
            statusBarUtil.setStatusBarColor(this, -1);
            statusBarUtil.setStatusBarDarkTheme(this, true);
        }
        String trackPageName = getTrackPageName();
        if (!isUTPageTrackEnabled() || trackPageName == null || trackPageName.length() == 0) {
            UTAnalytics.getInstance().getDefaultTracker().skipPage(this);
        }
        if (isStartExpoTrack()) {
            UTTeamWork.getInstance().startExpoTrack(this);
        }
        this.savedState = savedInstanceState;
        injectTaskManager();
        initFlow();
    }

    private final void injectTaskManager() {
        if (shouldSkipTaskRegistration()) {
            return;
        }
        getLifecycle().addObserver(getTaskManager());
        View viewFindViewById = findViewById(R.id.content);
        TaskManager taskManager = getTaskManager();
        Intrinsics.checkNotNull(viewFindViewById);
        taskManager.setRootView(viewFindViewById);
        getTaskManager().registerTasksFromIntent(getIntent());
    }

    public final void initFlow() {
        initData();
        initView();
        startWork();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        String trackPageName = getTrackPageName();
        if (!isUTPageTrackEnabled() || trackPageName == null || trackPageName.length() == 0) {
            return;
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = trackPageName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        defaultTracker.updatePageName(this, lowerCase);
        SpmManager spmManager = SpmManager.INSTANCE;
        spmManager.updateSpmCnt(spmManager.generateSpmCnt(trackPageName));
        HashMap map = new HashMap();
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
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(this, map);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        injectTaskManager();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        String[] strArr = new String[2];
        String trackPageName = getTrackPageName();
        if (trackPageName == null) {
            trackPageName = getClass().getSimpleName();
        }
        Intrinsics.checkNotNull(trackPageName);
        strArr[0] = trackPageName;
        strArr[1] = toString();
        Logger.info(UTDataCollectorNodeColumn.PAGE, "saveState", strArr);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(@NotNull Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        String[] strArr = new String[2];
        String trackPageName = getTrackPageName();
        if (trackPageName == null) {
            trackPageName = getClass().getSimpleName();
        }
        Intrinsics.checkNotNull(trackPageName);
        strArr[0] = trackPageName;
        strArr[1] = toString();
        Logger.info(UTDataCollectorNodeColumn.PAGE, "restoreState", strArr);
    }

    public final void showLoading() {
        ensureStateViewAttached();
        getStateView().setState(StateView.State.LOADING);
    }

    public static /* synthetic */ void showLoading$default(BaseActivity baseActivity, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, int i, Object obj) {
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
        baseActivity.showLoading(str, str2, num, num2, num3, num4, str3);
    }

    public final void showLoading(@Nullable String content, @Nullable String pagPath, @Nullable Integer textColor, @Nullable Integer bgColor, @Nullable Integer pagWidth, @Nullable Integer pagHeight, @Nullable String loadType) {
        ensureStateViewAttached();
        getStateView().bindLoadingView(pagPath, content, textColor, bgColor, pagWidth, pagHeight, loadType);
        getStateView().setState(StateView.State.LOADING);
    }

    public final void setLoadingBgColor(int resId) {
        getStateView().setLoadingBackground(resId);
    }

    public final void setErrorBackground(int resId) {
        getStateView().setErrorBackground(resId);
    }

    public final void setRetryText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getStateView().setRetryText(text);
    }

    public final void hideLoading() {
        ensureStateViewAttached();
        getStateView().setState(StateView.State.SUCCESS);
    }

    public static /* synthetic */ void showErrorView$default(BaseActivity baseActivity, int i, String str, String str2, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorView");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        baseActivity.showErrorView(i, str, str2, z);
    }

    public final void showErrorView(int icon, @Nullable String content, @NotNull String tip, boolean needRetry) {
        Intrinsics.checkNotNullParameter(tip, "tip");
        ensureStateViewAttached();
        getStateView().bindLifeScope(LifecycleOwnerKt.getLifecycleScope(this));
        getStateView().bindErrorView(icon, content, tip, needRetry ? this : null);
        getStateView().setState(StateView.State.ERROR);
    }

    public final void showErrorView(int icon, @NotNull SpannableStringBuilder content, boolean needRetry) {
        Intrinsics.checkNotNullParameter(content, "content");
        ensureStateViewAttached();
        getStateView().bindLifeScope(LifecycleOwnerKt.getLifecycleScope(this));
        getStateView().bindErrorView(icon, content, needRetry ? this : null);
        getStateView().setState(StateView.State.ERROR);
    }

    public final void hideErrorView() {
        ensureStateViewAttached();
        getStateView().setState(StateView.State.SUCCESS);
    }

    public final void ensureStateViewAttached() {
        if (getStateView().getParent() == null) {
            ViewGroup stateViewContainer = getStateViewContainer();
            if (stateViewContainer == null) {
                stateViewContainer = new FrameLayout(this);
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
                if (viewGroup != null) {
                    viewGroup.addView(stateViewContainer, -1, -1);
                }
            }
            stateViewContainer.addView(getStateView());
        }
    }

    public static /* synthetic */ Object refresh$suspendImpl(BaseActivity baseActivity, boolean z, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity, android.view.Window.Callback, android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (isDispatchWindowFocusChangeEvent()) {
            ActivityWindowFocusChangeObserver.INSTANCE.notifyCallbacks(this, hasFocus);
        }
    }
}
