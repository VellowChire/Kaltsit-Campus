package com.tmall.campus.p1499ui.base;

import android.R;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.annotation.MainThread;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.ScreenshotDetectHelper;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseScreenshotActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b9\u0010\nJ\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\nJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0014\u0010(\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006;"}, m86443d2 = {"Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/util/ScreenshotDetectHelper$ScreenshotDetectionListener;", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "()V", MessageID.onPause, "onScreenCaptureSuccess", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "needDetectScreenshot", "()Z", MessageID.onDestroy, "registerScreenDetect", "unRegisterScreenDetect", "registerWindowChange", "unRegisterWindowChange", "showFeedbackWindow", "doShowWindow", "goToFeedbackPage", "Lcom/tmall/campus/ui/util/ScreenshotDetectHelper;", "screenDetectHelper$delegate", "Lkotlin/Lazy;", "getScreenDetectHelper", "()Lcom/tmall/campus/ui/util/ScreenshotDetectHelper;", "screenDetectHelper", "Landroid/widget/PopupWindow;", "fbPopupWindow", "Landroid/widget/PopupWindow;", "", "xOffset", "I", "windowWidth", "windowHeight", "Lkotlinx/coroutines/Job;", "showJob", "Lkotlinx/coroutines/Job;", "hasFeedbackClicked", "Z", "hasShown", "", "popupWindowShowTime", "J", "Landroid/view/ViewGroup;", "rootView", "Landroid/view/ViewGroup;", "getRootView", "()Landroid/view/ViewGroup;", "setRootView", "(Landroid/view/ViewGroup;)V", "<init>", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class BaseScreenshotActivity extends BaseActivity implements ScreenshotDetectHelper.ScreenshotDetectionListener, ViewTreeObserver.OnWindowFocusChangeListener {

    @Nullable
    public PopupWindow fbPopupWindow;
    public boolean hasFeedbackClicked;
    public boolean hasShown;
    public long popupWindowShowTime;

    @Nullable
    public ViewGroup rootView;

    @Nullable
    public Job showJob;

    /* JADX INFO: renamed from: screenDetectHelper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy screenDetectHelper = LazyKt__LazyJVMKt.lazy(new Function0<ScreenshotDetectHelper>() { // from class: com.tmall.campus.ui.base.BaseScreenshotActivity$screenDetectHelper$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ScreenshotDetectHelper invoke() {
            return new ScreenshotDetectHelper(this.this$0);
        }
    });
    public final int xOffset = (int) Resource.getDimens(R$dimen.dp_12);
    public final int windowWidth = (int) Resource.getDimens(R$dimen.dp_108);
    public final int windowHeight = (int) Resource.getDimens(R$dimen.dp_36);

    public final ScreenshotDetectHelper getScreenDetectHelper() {
        return (ScreenshotDetectHelper) this.screenDetectHelper.getValue();
    }

    @Nullable
    public final ViewGroup getRootView() {
        return this.rootView;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.rootView = (ViewGroup) findViewById(R.id.content);
    }

    public final void registerScreenDetect() {
        getScreenDetectHelper().registerScreenshotDetection();
        getScreenDetectHelper().setOnScreenshotListener(this);
    }

    public final void unRegisterScreenDetect() {
        getScreenDetectHelper().unRegisterScreenshotDetection();
    }

    public final void registerWindowChange() {
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup = this.rootView;
        FrameLayout frameLayout = viewGroup instanceof FrameLayout ? (FrameLayout) viewGroup : null;
        View childAt = frameLayout != null ? frameLayout.getChildAt(0) : null;
        if (childAt == null || (viewTreeObserver = childAt.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnWindowFocusChangeListener(this);
    }

    public final void unRegisterWindowChange() {
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup = this.rootView;
        FrameLayout frameLayout = viewGroup instanceof FrameLayout ? (FrameLayout) viewGroup : null;
        View childAt = frameLayout != null ? frameLayout.getChildAt(0) : null;
        if (childAt == null || (viewTreeObserver = childAt.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnWindowFocusChangeListener(this);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        if (needDetectScreenshot()) {
            registerScreenDetect();
            registerWindowChange();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        unRegisterScreenDetect();
        unRegisterWindowChange();
    }

    @Override // com.tmall.campus.ui.util.ScreenshotDetectHelper.ScreenshotDetectionListener
    public void onScreenCaptureSuccess() {
        this.hasFeedbackClicked = false;
        this.hasShown = false;
        showFeedbackWindow();
    }

    @MainThread
    public final void showFeedbackWindow() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            if (this.fbPopupWindow == null) {
                this.fbPopupWindow = new PopupWindow(viewGroup, this.windowWidth, this.windowHeight);
                View viewInflate = getLayoutInflater().inflate(R$layout.view_feedback_popupwindow, this.rootView, false);
                PopupWindow popupWindow = this.fbPopupWindow;
                if (popupWindow != null) {
                    popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                }
                PopupWindow popupWindow2 = this.fbPopupWindow;
                if (popupWindow2 != null) {
                    popupWindow2.setContentView(viewInflate);
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate.findViewById(R$id.cl_feedback);
                Intrinsics.checkNotNull(constraintLayout);
                ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.base.BaseScreenshotActivity$showFeedbackWindow$1$1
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
                        PopupWindow popupWindow3 = this.this$0.fbPopupWindow;
                        if (popupWindow3 != null) {
                            popupWindow3.dismiss();
                        }
                        this.this$0.hasFeedbackClicked = true;
                        this.this$0.goToFeedbackPage();
                    }
                });
                doShowWindow();
                return;
            }
            doShowWindow();
        }
    }

    public final void doShowWindow() {
        PopupWindow popupWindow;
        try {
            Job job = this.showJob;
            if (job == null || !job.isCompleted()) {
                PopupWindow popupWindow2 = this.fbPopupWindow;
                if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = this.fbPopupWindow) != null) {
                    popupWindow.dismiss();
                }
                Job job2 = this.showJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, null, 1, null);
                }
            }
            this.showJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C228561(null), 2, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.base.BaseScreenshotActivity$doShowWindow$1 */
    /* JADX INFO: compiled from: BaseScreenshotActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.base.BaseScreenshotActivity$doShowWindow$1", m86453f = "BaseScreenshotActivity.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C228561(Continuation<? super C228561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BaseScreenshotActivity.this.new C228561(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            View contentView;
            PopupWindow popupWindow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PopupWindow popupWindow2 = BaseScreenshotActivity.this.fbPopupWindow;
                if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = BaseScreenshotActivity.this.fbPopupWindow) != null) {
                    popupWindow.dismiss();
                }
                PopupWindow popupWindow3 = BaseScreenshotActivity.this.fbPopupWindow;
                ViewParent parent = (popupWindow3 == null || (contentView = popupWindow3.getContentView()) == null) ? null : contentView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    PopupWindow popupWindow4 = BaseScreenshotActivity.this.fbPopupWindow;
                    viewGroup.removeView(popupWindow4 != null ? popupWindow4.getContentView() : null);
                }
                PopupWindow popupWindow5 = BaseScreenshotActivity.this.fbPopupWindow;
                if (popupWindow5 != null) {
                    popupWindow5.showAtLocation(BaseScreenshotActivity.this.getRootView(), 8388629, BaseScreenshotActivity.this.xOffset, 0);
                }
                BaseScreenshotActivity.this.popupWindowShowTime = System.currentTimeMillis();
                this.label = 1;
                if (DelayKt.delay(C3774b.f5560a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PopupWindow popupWindow6 = BaseScreenshotActivity.this.fbPopupWindow;
            if (popupWindow6 != null) {
                popupWindow6.dismiss();
            }
            return Unit.INSTANCE;
        }
    }

    public final void goToFeedbackPage() {
        RouterExtensionsKt.openWebViewUrl((Activity) this, LocalUrlConfig.INSTANCE.getFeedbackUrl("screenshot"));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, android.app.Activity, android.view.Window.Callback, android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.popupWindowShowTime;
        if (!this.hasShown && hasFocus && !this.hasFeedbackClicked && jCurrentTimeMillis < 10000) {
            this.hasShown = true;
            doShowWindow();
        }
    }

    public boolean needDetectScreenshot() {
        return ConfigUtils.readBoolConfig("enable_screenshot_feedback", false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PopupWindow popupWindow = this.fbPopupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.fbPopupWindow = null;
    }
}
