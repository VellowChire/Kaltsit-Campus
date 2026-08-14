package com.tmall.campus.webview.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.standardmodal.WVStandardEventCenter;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.webview.R$color;
import com.tmall.campus.webview.R$id;
import com.tmall.campus.webview.R$layout;
import com.tmall.campus.webview.WebContainer;
import com.tmall.campus.webview.WebViewFactory;
import com.tmall.campus.webview.holder.WebViewHolder;
import com.unionpay.tsmservice.mini.data.Constant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseWebViewFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001LB\u0007¢\u0006\u0004\bK\u0010\u0005J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J)\u0010#\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H\u0014¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b-\u0010\u001dJ\u0017\u0010/\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\fJ\u0017\u00100\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\fR$\u0010&\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u00101\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010(R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010?\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010H\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00101\u001a\u0004\bI\u0010\u001d\"\u0004\bJ\u0010(¨\u0006M"}, m86443d2 = {"Lcom/tmall/campus/webview/base/BaseWebViewFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "", "registerKeyboardListener", "()V", "ensureWVInited", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startLoadUrl", "", "progress", "updateLoadingProgress", "(I)V", "webShowLoading", "webHideLoading", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getFragmentLayoutId", "()I", "Landroid/view/View;", "contentView", "initView", "(Landroid/view/View;)V", "onResume", MessageID.onPause, "", "getPageName", "()Ljava/lang/String;", MessageID.onDestroy, "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onWebViewReady", "url", "loadUrl", "(Ljava/lang/String;)V", "refresh", "", "goBack", "()Z", "getPageExtensions", "height", "keyBoardShow", "keyBoardHide", "Ljava/lang/String;", "getUrl", "setUrl", "Landroid/view/ViewGroup;", "containerView", "Landroid/view/ViewGroup;", "Lcom/tmall/campus/webview/holder/WebViewHolder;", "webView", "Lcom/tmall/campus/webview/holder/WebViewHolder;", "getWebView", "()Lcom/tmall/campus/webview/holder/WebViewHolder;", "setWebView", "(Lcom/tmall/campus/webview/holder/WebViewHolder;)V", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "loadType", "getLoadType", "setLoadType", "<init>", "Companion", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseWebViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWebViewFragment.kt\ncom/tmall/campus/webview/base/BaseWebViewFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1#2:201\n*E\n"})
public abstract class BaseWebViewFragment extends BaseFragment implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    public ViewGroup containerView;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;

    @Nullable
    public String loadType;

    @Nullable
    public ProgressBar progressBar;

    @Nullable
    public String url;
    public WebViewHolder webView;

    /* JADX INFO: renamed from: com.tmall.campus.webview.base.BaseWebViewFragment$ensureWVInited$1 */
    /* JADX INFO: compiled from: BaseWebViewFragment.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.webview.base.BaseWebViewFragment", m86453f = "BaseWebViewFragment.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m86456m = "ensureWVInited", m86457n = {}, m86458s = {})
    public static final class C230461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C230461(Continuation<? super C230461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseWebViewFragment.this.ensureWVInited(this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public final WebViewHolder getWebView() {
        WebViewHolder webViewHolder = this.webView;
        if (webViewHolder != null) {
            return webViewHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webView");
        return null;
    }

    public final void setWebView(@NotNull WebViewHolder webViewHolder) {
        Intrinsics.checkNotNullParameter(webViewHolder, "<set-?>");
        this.webView = webViewHolder;
    }

    @Nullable
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    @Nullable
    public final String getLoadType() {
        return this.loadType;
    }

    public final void setLoadType(@Nullable String str) {
        this.loadType = str;
    }

    public final void updateLoadingProgress(int progress) {
        ProgressBar progressBar;
        ProgressBar progressBar2 = this.progressBar;
        if (progressBar2 != null) {
            progressBar2.setProgress(progress);
        }
        if (progress != 100 || (progressBar = this.progressBar) == null) {
            return;
        }
        ViewExtensionsKt.invisible(progressBar);
    }

    public final void webShowLoading() {
        ProgressBar progressBar;
        View view;
        String str = this.loadType;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1271629221) {
                if (iHashCode != -1039745817) {
                    if (iHashCode == 1722212310 && str.equals("backToSchool")) {
                        Object mWebView = getWebView().getMWebView();
                        view = mWebView instanceof View ? (View) mWebView : null;
                        if (view != null) {
                            view.setTag(R$id.container, this);
                        }
                        ProgressBar progressBar2 = this.progressBar;
                        if (progressBar2 != null) {
                            ViewExtensionsKt.invisible(progressBar2);
                        }
                        BaseFragment.showLoading$default(this, "", null, null, Integer.valueOf(R$color.white), -1, -1, "backToSchool", 6, null);
                        getStateView().getLoadView().setHideSelfAction(new Function0<Unit>() { // from class: com.tmall.campus.webview.base.BaseWebViewFragment.webShowLoading.1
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
                                BaseWebViewFragment.this.hideLoading();
                            }
                        });
                        return;
                    }
                } else if (str.equals("normal")) {
                    Object mWebView2 = getWebView().getMWebView();
                    view = mWebView2 instanceof View ? (View) mWebView2 : null;
                    if (view != null) {
                        view.setTag(R$id.container, this);
                    }
                    ProgressBar progressBar3 = this.progressBar;
                    if (progressBar3 != null) {
                        ViewExtensionsKt.invisible(progressBar3);
                    }
                    BaseFragment.showLoading$default(this, "", null, null, Integer.valueOf(R$color.white), null, null, "normal", 54, null);
                    return;
                }
            } else if (str.equals("flower")) {
                Object mWebView3 = getWebView().getMWebView();
                view = mWebView3 instanceof View ? (View) mWebView3 : null;
                if (view != null) {
                    view.setTag(R$id.container, this);
                }
                ProgressBar progressBar4 = this.progressBar;
                if (progressBar4 != null) {
                    ViewExtensionsKt.invisible(progressBar4);
                }
                BaseFragment.showLoading$default(this, "", null, null, Integer.valueOf(R$color.white), null, null, "flower", 54, null);
                return;
            }
        }
        ProgressBar progressBar5 = this.progressBar;
        if ((progressBar5 == null || progressBar5.getProgress() != 100) && (progressBar = this.progressBar) != null) {
            ViewExtensionsKt.visible(progressBar);
        }
    }

    public final void webHideLoading() {
        hideLoading();
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            ViewExtensionsKt.invisible(progressBar);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.url = arguments != null ? arguments.getString("url") : null;
    }

    private final void registerKeyboardListener() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(activity);
        this.keyboardHelper = softKeyBoardHelper;
        softKeyBoardHelper.setListener(this);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_base_webview;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        registerKeyboardListener();
        WebViewFactory webViewFactory = WebViewFactory.INSTANCE;
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setWebView(webViewFactory.genWebView(context));
        View viewFindViewById = contentView.findViewById(R$id.container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.containerView = (ViewGroup) viewFindViewById;
        this.progressBar = (ProgressBar) contentView.findViewById(R$id.progress_bar);
        CoroutineExtensionsKt.launch$default(this, Dispatchers.getMain(), (CoroutineStart) null, new C230471(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.webview.base.BaseWebViewFragment$initView$1 */
    /* JADX INFO: compiled from: BaseWebViewFragment.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.webview.base.BaseWebViewFragment$initView$1", m86453f = "BaseWebViewFragment.kt", m86454i = {}, m86455l = {109}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C230471(Continuation<? super C230471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BaseWebViewFragment.this.new C230471(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseWebViewFragment baseWebViewFragment = BaseWebViewFragment.this;
                this.label = 1;
                if (baseWebViewFragment.ensureWVInited(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseWebViewFragment.this.onWebViewReady();
            BaseWebViewFragment.this.startLoadUrl();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureWVInited(Continuation<? super Unit> continuation) {
        C230461 c230461;
        if (continuation instanceof C230461) {
            c230461 = (C230461) continuation;
            int i = c230461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c230461.label = i - Integer.MIN_VALUE;
            } else {
                c230461 = new C230461(continuation);
            }
        }
        Object obj = c230461.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c230461.label;
        if (i2 != 0 && i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (!WebContainer.INSTANCE.isInited$campus_webview_release()) {
            c230461.label = 1;
            if (DelayKt.delay(10L, c230461) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        getWebView().onResume();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getWebView().onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ViewExtensionsKt.gone(getWebView());
        getWebView().removeAllViews();
        ViewParent parent = getWebView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(getWebView());
        }
        getWebView().destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        getWebView().onActivityResult(requestCode, resultCode, data);
    }

    public void onWebViewReady() {
        getWebView().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            viewGroup = null;
        }
        viewGroup.addView(getWebView(), 0);
    }

    public final void startLoadUrl() {
        String str = this.url;
        if (str != null) {
            loadUrl(str);
        }
    }

    public void loadUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        getWebView().loadUrl(url);
        Logger.d$default(Logger.INSTANCE, "BaseWebViewFragment", "start load url:" + url, null, 4, null);
    }

    public void refresh() {
        getWebView().refresh();
    }

    public boolean goBack() {
        if (!getWebView().canGoBack()) {
            return false;
        }
        getWebView().back();
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageExtensions, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("height", (Object) Integer.valueOf(height));
        WVStandardEventCenter.postNotificationToJS("KeyboardWillShowNotification", jSONObject.toJSONString());
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("height", (Object) Integer.valueOf(height));
        WVStandardEventCenter.postNotificationToJS("KeyboardWillHideNotification", jSONObject.toJSONString());
    }
}
