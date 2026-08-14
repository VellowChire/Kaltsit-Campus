package com.taobao.android.dinamicx.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.baidu.mobads.sdk.internal.C5761cm;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.p1574uc.webview.export.WebResourceError;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.component.DXWebView;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXRecyclerEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx.widget.DXWebViewWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001'\u0018\u00002\u00020\u0001:\u0001XB\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010+\u001a\u00020,H\u0002J\"\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\n2\u0012\b\u0002\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u000100J\u0010\u00101\u001a\u00020\f2\u0006\u00102\u001a\u000203H\u0016JP\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\b2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\fH\u0016J\b\u0010>\u001a\u00020,H\u0002J\n\u0010?\u001a\u0004\u0018\u00010@H\u0002J\u0006\u0010A\u001a\u00020\fJ\u0012\u0010B\u001a\u00020,2\b\u0010C\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020\nH\u0002J\b\u0010F\u001a\u00020,H\u0014J0\u0010G\u001a\u00020,2\u0006\u0010H\u001a\u00020\f2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bH\u0014J\u0018\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020\bH\u0002J\u0018\u0010P\u001a\u00020,2\u0006\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020\bH\u0002J\u0006\u0010Q\u001a\u00020,J\u0006\u0010R\u001a\u00020,J\u0006\u0010S\u001a\u00020,J\u001c\u0010T\u001a\u00020,2\b\u0010U\u001a\u0004\u0018\u00010V2\b\u0010)\u001a\u0004\u0018\u00010*H\u0007J\u000e\u0010W\u001a\u00020,2\u0006\u0010)\u001a\u00020*R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Y"}, m86443d2 = {"Lcom/taobao/android/dinamicx/component/DXWebView;", "Landroid/taobao/windvane/extra/uc/WVUCWebView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "anchorOffsetY", "", "anchorState", "", "enableAnchorCallback", "", "enableInterceptTopScroll", "getEnableInterceptTopScroll", "()Z", "setEnableInterceptTopScroll", "(Z)V", "enableScrollEventCallback", "limitedEdgeChecked", "mLastRawX", "mLastRawY", "offsetX", "offsetY", "onScrollEvent", "Lcom/taobao/android/dinamicx/expression/event/DXRecyclerEvent;", "onTouchDealtX", "onTouchDealtY", "preIsReachTop", "preRequestStatus", "Lcom/taobao/android/dinamicx/component/DXWebView$STATUS;", "requestStatus", "getRequestStatus", "()Lcom/taobao/android/dinamicx/component/DXWebView$STATUS;", "setRequestStatus", "(Lcom/taobao/android/dinamicx/component/DXWebView$STATUS;)V", "translateYLimited", "vectorOffsetY", "webViewCallback", "com/taobao/android/dinamicx/component/DXWebView$webViewCallback$1", "Lcom/taobao/android/dinamicx/component/DXWebView$webViewCallback$1;", "widgetNode", "Lcom/taobao/android/dinamicx/widget/DXWebViewWidgetNode;", "callBackToHome", "", "callJS", "funcString", "callback", "Landroid/webkit/ValueCallback;", "coreDispatchTouchEvent", "event", "Landroid/view/MotionEvent;", "coreOverScrollBy", "deltaX", "deltaY", "scrollX", "scrollY", "scrollRangeX", "scrollRangeY", "maxOverScrollX", "maxOverScrollY", "isTouchEvent", "correctScrollY", "findRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "isWebReachTop", "loadUrl", "url", "loge", "msg", "onDetachedFromWindow", "onLayout", "changed", "left", "top", "right", "bottom", "onScrollWithControl", "dx", "dy", "postScrollEvent", "resetAnchorState", "resetRequestStatus", "scrollToTop", "setScrollConfig", WeexContainerFragment.KEY_CONFIG, "Lcom/alibaba/fastjson/JSONObject;", "updateWidget", "STATUS", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class DXWebView extends WVUCWebView {
    private int anchorOffsetY;
    private String anchorState;
    private boolean enableAnchorCallback;
    private boolean enableInterceptTopScroll;
    private boolean enableScrollEventCallback;
    private boolean limitedEdgeChecked;
    private int mLastRawX;
    private int mLastRawY;
    private int offsetX;
    private int offsetY;
    private final DXRecyclerEvent onScrollEvent;
    private int onTouchDealtX;
    private int onTouchDealtY;
    private boolean preIsReachTop;
    private STATUS preRequestStatus;

    @NotNull
    private STATUS requestStatus;
    private int translateYLimited;
    private int vectorOffsetY;
    private final DXWebView$webViewCallback$1 webViewCallback;
    private DXWebViewWidgetNode widgetNode;

    /* JADX INFO: compiled from: DXWebView.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/android/dinamicx/component/DXWebView$STATUS;", "", "(Ljava/lang/String;I)V", "INIT", "START", "FAILED", "SUCCEED", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public enum STATUS {
        INIT,
        START,
        FAILED,
        SUCCEED
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public DXWebView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    private final void callBackToHome() {
    }

    public /* synthetic */ DXWebView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.taobao.android.dinamicx.component.DXWebView$webViewCallback$1] */
    @JvmOverloads
    public DXWebView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.onScrollEvent = new DXRecyclerEvent(5288751146867425108L);
        this.translateYLimited = Integer.MAX_VALUE;
        this.anchorOffsetY = -1;
        this.anchorState = "none";
        STATUS status = STATUS.INIT;
        this.requestStatus = status;
        this.preRequestStatus = status;
        this.webViewCallback = new WVUCWebViewClient(context) { // from class: com.taobao.android.dinamicx.component.DXWebView$webViewCallback$1
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onPageFinished(@Nullable WebView p0, @Nullable String p1) {
                super.onPageFinished(p0, p1);
                if (DinamicXEngine.isDebug()) {
                    this.this$0.loge("webViewCallback onPageFinished ret:" + String.valueOf(p1));
                }
                if (CollectionsKt__CollectionsKt.listOf((Object[]) new DXWebView.STATUS[]{DXWebView.STATUS.START, DXWebView.STATUS.INIT}).contains(this.this$0.getRequestStatus())) {
                    this.this$0.setRequestStatus(DXWebView.STATUS.SUCCEED);
                }
                DXWebViewWidgetNode dXWebViewWidgetNode = this.this$0.widgetNode;
                if (dXWebViewWidgetNode != null) {
                    DXEvent dXEvent = new DXEvent(DXWebViewWidgetNode.DXWEBVIEW_ONWEBEVENT);
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.m86450to("eventName", DXExprVar.ofString(MUSEvent.ON_LOAD));
                    pairArr[1] = TuplesKt.m86450to("status", DXExprVar.ofString(this.this$0.getRequestStatus() == DXWebView.STATUS.FAILED ? C5761cm.f21435b : BasicPushStatus.SUCCESS_CODE));
                    String url = this.this$0.getUrl();
                    if (url == null) {
                        url = "null";
                    }
                    pairArr[2] = TuplesKt.m86450to("url", DXExprVar.ofString(url));
                    pairArr[3] = TuplesKt.m86450to("androidRequestStatus", DXExprVar.ofString(String.valueOf(this.this$0.getRequestStatus())));
                    dXEvent.setArgs(MapsKt__MapsKt.mapOf(pairArr));
                    Unit unit = Unit.INSTANCE;
                    dXWebViewWidgetNode.postEvent(dXEvent);
                }
            }

            @Override // com.p1574uc.webview.export.WebViewClient
            public void onReceivedError(@Nullable WebView p0, @Nullable WebResourceRequest p1, @Nullable WebResourceError p2) {
                super.onReceivedError(p0, p1, p2);
                if (DinamicXEngine.isDebug()) {
                    this.this$0.loge("webViewCallback onReceivedError ret:" + String.valueOf(p1));
                }
                this.this$0.setRequestStatus(DXWebView.STATUS.FAILED);
            }

            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onPageStarted(@Nullable WebView p0, @Nullable String p1, @Nullable Bitmap p2) {
                super.onPageStarted(p0, p1, p2);
                if (DinamicXEngine.isDebug()) {
                    this.this$0.loge("webViewCallback onPageStarted ret:" + String.valueOf(p1));
                }
                DXWebView dXWebView = this.this$0;
                dXWebView.preRequestStatus = dXWebView.getRequestStatus();
                this.this$0.setRequestStatus(DXWebView.STATUS.START);
            }
        };
    }

    public final boolean getEnableInterceptTopScroll() {
        return this.enableInterceptTopScroll;
    }

    public final void setEnableInterceptTopScroll(boolean z) {
        this.enableInterceptTopScroll = z;
    }

    @NotNull
    public final STATUS getRequestStatus() {
        return this.requestStatus;
    }

    public final void setRequestStatus(@NotNull STATUS status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.requestStatus = status;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        try {
            super.onLayout(changed, left, top2, right, bottom);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("onLayout error");
            e.printStackTrace();
            sb.append(Unit.INSTANCE);
            loge(sb.toString());
            this.requestStatus = STATUS.FAILED;
        }
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, com.p1574uc.webview.export.WebView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                StringBuilder sb = new StringBuilder();
                sb.append("onDetachedFromWindow error");
                e.printStackTrace();
                sb.append(Unit.INSTANCE);
                loge(sb.toString());
            }
            this.requestStatus = STATUS.FAILED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loge(String msg) {
        DXRemoteLog.remoteLoge(msg);
    }

    public final void resetRequestStatus() {
        STATUS status = STATUS.INIT;
        this.requestStatus = status;
        this.preRequestStatus = status;
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public boolean coreOverScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
        if (Math.abs(this.onTouchDealtX) >= 20 && Math.abs(this.onTouchDealtX) >= Math.abs(this.onTouchDealtY)) {
            loge("rv requestDisallowInterceptTouchEvent x");
            RecyclerView recyclerViewFindRecyclerView = findRecyclerView();
            if (recyclerViewFindRecyclerView != null) {
                recyclerViewFindRecyclerView.requestDisallowInterceptTouchEvent(false);
            }
        }
        if (scrollY == 0 && this.onTouchDealtY < 0 && this.enableInterceptTopScroll) {
            RecyclerView recyclerViewFindRecyclerView2 = findRecyclerView();
            if (recyclerViewFindRecyclerView2 != null) {
                recyclerViewFindRecyclerView2.requestDisallowInterceptTouchEvent(false);
            }
            correctScrollY();
            loge("rv requestDisallowInterceptTouchEvent y");
        }
        if (this.preIsReachTop != (scrollY == 0)) {
            callBackToHome();
            this.preIsReachTop = scrollY == 0;
            loge("coreOverScrollBy callBackToHome");
        }
        if (DinamicXEngine.isDebug()) {
            loge("coreOverScrollBy deltaY:" + deltaY + " scrollY:" + scrollY + " deltaX:" + deltaX + " scrollX:" + scrollX + " scrollRangeX:" + scrollRangeX);
        }
        onScrollWithControl(this.onTouchDealtX, this.onTouchDealtY);
        return super.coreOverScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
    }

    private final void correctScrollY() {
        DXWebViewWidgetNode dXWebViewWidgetNode = this.widgetNode;
        if (dXWebViewWidgetNode != null) {
            DXRuntimeContext dXRuntimeContext = dXWebViewWidgetNode.getDXRuntimeContext();
            Intrinsics.checkNotNullExpressionValue(dXRuntimeContext, "it.dxRuntimeContext");
            Object dxUserContext = dXRuntimeContext.getDxUserContext();
            if (!(dxUserContext instanceof WeakReference)) {
                dxUserContext = null;
            }
            WeakReference weakReference = (WeakReference) dxUserContext;
            if (weakReference != null) {
                weakReference.get();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void onScrollWithControl(int dx, int dy) {
        if (this.enableScrollEventCallback) {
            this.onScrollEvent.getArgs().remove("anchorState");
            if (dy > 0) {
                if (this.vectorOffsetY < 0) {
                    this.vectorOffsetY = 0;
                }
                if (this.vectorOffsetY < this.translateYLimited) {
                    this.limitedEdgeChecked = false;
                    postScrollEvent(dx, dy);
                } else {
                    int i = this.offsetY;
                    int i2 = i - dy;
                    int i3 = this.anchorOffsetY;
                    boolean z = (i2 < i3 || !this.limitedEdgeChecked) & this.enableAnchorCallback;
                    this.limitedEdgeChecked = true;
                    if (z && i >= i3) {
                        if (true ^ Intrinsics.areEqual(this.anchorState, "reach")) {
                            this.anchorState = "reach";
                            Map<String, DXExprVar> args = this.onScrollEvent.getArgs();
                            Intrinsics.checkNotNullExpressionValue(args, "onScrollEvent.args");
                            String str = this.anchorState;
                            if (str != null) {
                                String lowerCase = str.toLowerCase();
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                                args.put("anchorState", DXExprVar.ofString(lowerCase));
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                        postScrollEvent(dx, dy);
                    }
                }
            } else {
                if (this.vectorOffsetY > 0) {
                    this.vectorOffsetY = 0;
                }
                if (this.offsetY >= 0) {
                    boolean z2 = Math.abs(this.vectorOffsetY) < RangesKt___RangesKt.coerceAtMost(this.translateYLimited, this.offsetY - dy);
                    if (this.enableAnchorCallback) {
                        int i4 = this.offsetY;
                        int i5 = i4 - dy;
                        int i6 = this.anchorOffsetY;
                        if (i5 > i6 && i4 < i6 && Intrinsics.areEqual(this.anchorState, "reach")) {
                            this.anchorState = "leave";
                            Map<String, DXExprVar> args2 = this.onScrollEvent.getArgs();
                            Intrinsics.checkNotNullExpressionValue(args2, "onScrollEvent.args");
                            String str2 = this.anchorState;
                            if (str2 != null) {
                                String lowerCase2 = str2.toLowerCase();
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
                                args2.put("anchorState", DXExprVar.ofString(lowerCase2));
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                        } else if (z2) {
                        }
                        postScrollEvent(dx, dy);
                    }
                }
            }
            this.vectorOffsetY += dy;
        }
    }

    public final void resetAnchorState() {
        this.offsetY = 0;
        this.offsetX = 0;
        this.vectorOffsetY = 0;
        this.limitedEdgeChecked = false;
        if (this.enableAnchorCallback && Intrinsics.areEqual(this.anchorState, "reach")) {
            Map<String, DXExprVar> args = this.onScrollEvent.getArgs();
            Intrinsics.checkNotNullExpressionValue(args, "onScrollEvent.args");
            String lowerCase = "leave".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            args.put("anchorState", DXExprVar.ofString(lowerCase));
            postScrollEvent(0, 0);
        }
        this.anchorState = "none";
    }

    public final boolean isWebReachTop() {
        View coreView;
        return this.requestStatus != STATUS.SUCCEED || (getScrollY() == 0 && (coreView = getCoreView()) != null && coreView.getScrollY() == 0);
    }

    public final void scrollToTop() {
        evaluateJavascript("window.subscriptionFrontEndCommonUtils.scrollToTop()", null);
        resetAnchorState();
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, com.p1574uc.webview.export.WebView, android.taobao.windvane.webview.IWVWebView
    public void loadUrl(@Nullable String url) {
        loge("loadUrl:" + String.valueOf(url));
        super.loadUrl(url);
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public boolean coreDispatchTouchEvent(@NotNull MotionEvent event) {
        DXWebViewWidgetNode dXWebViewWidgetNode;
        Intrinsics.checkNotNullParameter(event, "event");
        STATUS status = this.requestStatus;
        STATUS status2 = STATUS.SUCCEED;
        if (status != status2 && this.preRequestStatus != status2) {
            loge("coreDispatchTouchEvent requestStatus = " + this.requestStatus + " + preRequestStatus = " + this.preRequestStatus);
            RecyclerView recyclerViewFindRecyclerView = findRecyclerView();
            if (recyclerViewFindRecyclerView != null) {
                recyclerViewFindRecyclerView.requestDisallowInterceptTouchEvent(false);
            }
            STATUS status3 = this.requestStatus;
            STATUS status4 = STATUS.INIT;
            if (status3 == status4 && this.preRequestStatus == status4 && (dXWebViewWidgetNode = this.widgetNode) != null) {
                dXWebViewWidgetNode.reload();
            }
            return super.coreDispatchTouchEvent(event);
        }
        int rawY = (int) event.getRawY();
        int rawX = (int) event.getRawX();
        if (event.getAction() == 0) {
            loge("coreDispatchTouchEvent MotionEvent.ACTION_DOWN");
            RecyclerView recyclerViewFindRecyclerView2 = findRecyclerView();
            if (recyclerViewFindRecyclerView2 != null) {
                recyclerViewFindRecyclerView2.requestDisallowInterceptTouchEvent(true);
            }
            this.mLastRawY = rawY;
            this.mLastRawX = rawX;
        } else if (event.getAction() == 2) {
            int i = this.mLastRawY - rawY;
            int i2 = this.mLastRawX - rawX;
            this.mLastRawY = rawY;
            this.mLastRawX = rawX;
            this.offsetY += i;
            this.offsetX += i2;
            this.onTouchDealtX = i2;
            this.onTouchDealtY = i;
            if (DinamicXEngine.isDebug()) {
                loge("coreDispatchTouchEvent scroll dx:" + i2 + " dy:" + i + " offsetY:" + this.offsetY + " offsetX:" + this.offsetX);
            }
        }
        return super.coreDispatchTouchEvent(event);
    }

    private final RecyclerView findRecyclerView() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof RecyclerView) {
                return (RecyclerView) parent;
            }
        }
        return null;
    }

    @SuppressLint({"Recycle"})
    public final void setScrollConfig(@Nullable JSONObject config, @Nullable DXWebViewWidgetNode widgetNode) {
        int iAp2px;
        int iAp2px2;
        setWebViewClient(this.webViewCallback);
        if (config != null && !config.isEmpty()) {
            this.widgetNode = widgetNode;
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = JSONUtils.getBoolean("enableScrollEventCallback", config, bool);
            Intrinsics.checkNotNullExpressionValue(bool2, "JSONUtils.getBoolean(\"en…Callback\", config, false)");
            this.enableScrollEventCallback = bool2.booleanValue();
            Boolean bool3 = JSONUtils.getBoolean("enableAnchorCallback", config, bool);
            Intrinsics.checkNotNullExpressionValue(bool3, "JSONUtils.getBoolean(\"en…Callback\", config, false)");
            this.enableAnchorCallback = bool3.booleanValue();
            if (config.containsKey("translateYLimited")) {
                if (widgetNode != null) {
                    iAp2px2 = DXScreenTool.ap2px(widgetNode.getEngine(), DinamicXEngine.getApplicationContext(), config.getIntValue("translateYLimited"));
                } else {
                    iAp2px2 = DXScreenTool.ap2px(DinamicXEngine.getApplicationContext(), config.getIntValue("translateYLimited"));
                }
                this.translateYLimited = iAp2px2;
            }
            if (config.containsKey("anchorOffsetY")) {
                if (widgetNode != null) {
                    iAp2px = DXScreenTool.ap2px(widgetNode.getEngine(), DinamicXEngine.getApplicationContext(), config.getIntValue("anchorOffsetY"));
                } else {
                    iAp2px = DXScreenTool.ap2px(DinamicXEngine.getApplicationContext(), config.getIntValue("anchorOffsetY"));
                }
                this.anchorOffsetY = iAp2px;
            }
            this.enableAnchorCallback &= this.anchorOffsetY > 0;
            HashMap map = new HashMap();
            DXExprVar dXExprVarOfInt = DXExprVar.ofInt(this.translateYLimited);
            Intrinsics.checkNotNullExpressionValue(dXExprVarOfInt, "DXExprVar.ofInt(translateYLimited.toLong())");
            map.put("translateYLimited", dXExprVarOfInt);
            DXExprVar dXExprVarOfInt2 = DXExprVar.ofInt(this.anchorOffsetY);
            Intrinsics.checkNotNullExpressionValue(dXExprVarOfInt2, "DXExprVar.ofInt(anchorOffsetY.toLong())");
            map.put("anchorOffsetY", dXExprVarOfInt2);
            this.onScrollEvent.setDataToArgs(map);
            return;
        }
        this.widgetNode = null;
    }

    private final void postScrollEvent(int dx, int dy) {
        this.onScrollEvent.setDeltaX(dx);
        this.onScrollEvent.setDeltaY(dy);
        this.onScrollEvent.setOffsetX(this.offsetX);
        this.onScrollEvent.setOffsetY(this.offsetY);
        DXWebViewWidgetNode dXWebViewWidgetNode = this.widgetNode;
        if (dXWebViewWidgetNode != null) {
            this.onScrollEvent.setUserId(dXWebViewWidgetNode.getUserId());
            this.onScrollEvent.setSelfWidget(dXWebViewWidgetNode);
            this.onScrollEvent.setDataToArgs();
            dXWebViewWidgetNode.postEvent(this.onScrollEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void callJS$default(DXWebView dXWebView, String str, ValueCallback valueCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            valueCallback = null;
        }
        dXWebView.callJS(str, valueCallback);
    }

    public final void callJS(@NotNull String funcString, @Nullable ValueCallback<String> callback) {
        Intrinsics.checkNotNullParameter(funcString, "funcString");
        evaluateJavascript(funcString, callback);
    }

    public final void updateWidget(@NotNull DXWebViewWidgetNode widgetNode) {
        Intrinsics.checkNotNullParameter(widgetNode, "widgetNode");
        this.widgetNode = widgetNode;
    }
}
