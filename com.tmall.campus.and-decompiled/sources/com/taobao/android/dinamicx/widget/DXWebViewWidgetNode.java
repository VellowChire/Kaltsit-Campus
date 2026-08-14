package com.taobao.android.dinamicx.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.component.DXWebView;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DXWebViewWidgetNode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0016\u0018\u0000 82\u00020\u00012\u00020\u0002:\u0004789:B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0012\b\u0002\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0011J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\bH\u0002J\u0006\u0010\u001e\u001a\u00020\u0005J\u0012\u0010\u0007\u001a\u00020\u00112\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\bJ \u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\fH\u0014J\u0018\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u0005H\u0016J\u0010\u0010)\u001a\u00020$2\u0006\u0010!\u001a\u00020\"H\u0014J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0014J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0015J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00100\u001a\u00020,H\u0014J\u0018\u00101\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00102\u001a\u00020\bH\u0014J\u0006\u00103\u001a\u00020\u0011J\u0006\u00104\u001a\u00020\u0011J\u0006\u00105\u001a\u00020\u0011J\u001a\u00106\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, m86443d2 = {"Lcom/taobao/android/dinamicx/widget/DXWebViewWidgetNode;", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", "Lcom/taobao/android/dinamicx/widget/IDXNodePropProvider;", "()V", "enableAutoLoad", "", "enableInterceptTopScroll_Android", "loadUrl", "", "scrollControlConfig", "Lcom/alibaba/fastjson/JSONObject;", "startTime", "", "build", AtomString.ATOM_object, "", "callJS", "", "funcString", "callback", "Landroid/webkit/ValueCallback;", "delayRunUI", "func", "Lkotlin/Function0;", "destroy", "getNodePropByKey", "key", "getWebView", "Lcom/taobao/android/dinamicx/component/DXWebView;", "from", "isReachTop", "url", "onBindEvent", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "weakView", "Landroid/view/View;", "eventId", "onClone", "widgetNode", "deepClone", "onCreateView", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "onRenderView", "onSetIntAttribute", "value", "onSetStringAttribute", AtomString.ATOM_EXT_attr, ProtocolConst.KEY_RELOAD, "resetAnchorState", "scrollToTop", "setMapAttribute", "Builder", "Companion", "WebViewAdapter", "WebViewViewHolder", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class DXWebViewWidgetNode extends DXWidgetNode implements IDXNodePropProvider {
    public static final long DXWEBVIEW = 4283113730865682368L;
    public static final long DXWEBVIEW_ENABLEAUTOLOAD = 2009636492692303246L;
    public static final long DXWEBVIEW_ENABLEINTERCEPTTOPSCROLL_ANDROID = -3398419110731210258L;
    public static final long DXWEBVIEW_ONSCROLL = 5288751146867425108L;
    public static final long DXWEBVIEW_ONWEBEVENT = 8869008963330847239L;
    public static final long DXWEBVIEW_URL = 528128262;
    private boolean enableAutoLoad = true;
    private boolean enableInterceptTopScroll_Android;
    private String loadUrl;
    private JSONObject scrollControlConfig;
    private long startTime;

    /* JADX INFO: compiled from: DXWebViewWidgetNode.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/android/dinamicx/widget/DXWebViewWidgetNode$Builder;", "Lcom/taobao/android/dinamicx/widget/IDXBuilderWidgetNode;", "()V", "build", "Lcom/taobao/android/dinamicx/widget/DXWidgetNode;", AtomString.ATOM_object, "", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        @NotNull
        public DXWidgetNode build(@Nullable Object object) {
            return new DXWebViewWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    @NotNull
    public DXWidgetNode build(@Nullable Object object) {
        return new DXWebViewWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(@NotNull DXWidgetNode widgetNode, boolean deepClone) {
        Intrinsics.checkNotNullParameter(widgetNode, "widgetNode");
        if (widgetNode instanceof DXWebViewWidgetNode) {
            super.onClone(widgetNode, deepClone);
            DXWebViewWidgetNode dXWebViewWidgetNode = (DXWebViewWidgetNode) widgetNode;
            this.loadUrl = dXWebViewWidgetNode.loadUrl;
            this.scrollControlConfig = dXWebViewWidgetNode.scrollControlConfig;
            this.enableInterceptTopScroll_Android = dXWebViewWidgetNode.enableInterceptTopScroll_Android;
            DXWebView webView = getWebView("onClone");
            if (webView != null) {
                webView.updateWidget(dXWebViewWidgetNode);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @NotNull
    public View onCreateView(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.startTime = System.currentTimeMillis();
        RecyclerView recyclerView = new RecyclerView(context) { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode$onCreateView$rv$1
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            public void onLayout(boolean changed, int l, int t, int r, int b) {
                try {
                    super.onLayout(changed, l, t, r, b);
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("dxWebRv onCreateView onLayout error : ");
                    e.printStackTrace();
                    sb.append(Unit.INSTANCE);
                    DXRemoteLog.remoteLoge("dinamicx", "dinamicx", sb.toString());
                }
            }
        };
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setItemAnimator(null);
        recyclerView.setDescendantFocusability(393216);
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.width) : null;
        ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
        recyclerView.setAdapter(new WebViewAdapter(numValueOf, layoutParams2 != null ? Integer.valueOf(layoutParams2.height) : null));
        return recyclerView;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    @SuppressLint({"NotifyDataSetChanged"})
    public void onRenderView(@NotNull Context context, @NotNull View weakView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(weakView, "weakView");
        super.onRenderView(context, weakView);
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.onRenderView.1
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
                DXWebView webView = DXWebViewWidgetNode.this.getWebView("onRenderView resetRequestStatus");
                if (webView != null) {
                    webView.resetRequestStatus();
                }
                DXWebView webView2 = DXWebViewWidgetNode.this.getWebView("onRenderView setScrollConfig");
                if (webView2 != null) {
                    webView2.setScrollConfig(DXWebViewWidgetNode.this.scrollControlConfig, DXWebViewWidgetNode.this);
                }
                DXWebView webView3 = DXWebViewWidgetNode.this.getWebView("onRenderView resetAnchorState");
                if (webView3 != null) {
                    webView3.resetAnchorState();
                }
                DXWebView webView4 = DXWebViewWidgetNode.this.getWebView("onRenderView resetAnchorState");
                if (webView4 != null) {
                    webView4.setEnableInterceptTopScroll(DXWebViewWidgetNode.this.enableInterceptTopScroll_Android);
                }
                if (DXWebViewWidgetNode.this.enableAutoLoad) {
                    DXWebViewWidgetNode.loadUrl$default(DXWebViewWidgetNode.this, null, 1, null);
                }
            }
        });
    }

    private final void delayRunUI(final Function0<Unit> func) {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        View nativeView = dXRuntimeContext != null ? dXRuntimeContext.getNativeView() : null;
        RecyclerView recyclerView = (RecyclerView) (nativeView instanceof RecyclerView ? nativeView : null);
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.delayRunUI.1
                @Override // java.lang.Runnable
                public final void run() {
                    DXRuntimeContext dXRuntimeContext2 = DXWebViewWidgetNode.this.getDXRuntimeContext();
                    if (dXRuntimeContext2 != null && dXRuntimeContext2.getNativeView() != null) {
                        func.invoke();
                        return;
                    }
                    DXRuntimeContext dXRuntimeContext3 = DXWebViewWidgetNode.this.getDXRuntimeContext();
                    View nativeView2 = dXRuntimeContext3 != null ? dXRuntimeContext3.getNativeView() : null;
                    RecyclerView recyclerView2 = (RecyclerView) (nativeView2 instanceof RecyclerView ? nativeView2 : null);
                    if (recyclerView2 != null) {
                        final Function0 function0 = func;
                        Object obj = function0;
                        if (function0 != null) {
                            obj = new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode$sam$java_lang_Runnable$0
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    Intrinsics.checkNotNullExpressionValue(function0.invoke(), "invoke(...)");
                                }
                            };
                        }
                        recyclerView2.post((Runnable) obj);
                    }
                }
            }, 50L);
        } else {
            DXRemoteLog.remoteLoge("delayRunUI dxRuntimeContext?.nativeView = null");
        }
    }

    public final void resetAnchorState() {
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.resetAnchorState.1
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
                DXWebView webView = DXWebViewWidgetNode.this.getWebView("resetAnchorState");
                if (webView != null) {
                    webView.resetAnchorState();
                }
            }
        });
    }

    public final boolean isReachTop() {
        DXWebView webView = getWebView("isReachTop");
        if (webView != null) {
            return webView.isWebReachTop();
        }
        return true;
    }

    public final void scrollToTop() {
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.scrollToTop.1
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
                DXWebView webView = DXWebViewWidgetNode.this.getWebView("scrollToTop");
                if (webView != null) {
                    webView.scrollToTop();
                }
            }
        });
    }

    public final void reload() {
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.reload.1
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
                DXWebViewWidgetNode.loadUrl$default(DXWebViewWidgetNode.this, null, 1, null);
            }
        });
    }

    public static /* synthetic */ void loadUrl$default(DXWebViewWidgetNode dXWebViewWidgetNode, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadUrl");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        dXWebViewWidgetNode.loadUrl(str);
    }

    public final void loadUrl(@Nullable final String url) {
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.loadUrl.1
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
                if (TextUtils.isEmpty(url)) {
                    DXWebView webView = DXWebViewWidgetNode.this.getWebView("loadUrl 1");
                    if (webView != null) {
                        webView.loadUrl(DXWebViewWidgetNode.this.loadUrl);
                        return;
                    }
                    return;
                }
                DXWebView webView2 = DXWebViewWidgetNode.this.getWebView("loadUrl 2");
                if (webView2 != null) {
                    webView2.loadUrl(url);
                }
                DXWebViewWidgetNode.this.loadUrl = url;
            }
        });
    }

    public final void destroy() {
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.destroy.1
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
                DXWebView webView = DXWebViewWidgetNode.this.getWebView("destroy");
                if (webView != null) {
                    webView.destroy();
                }
                DXWebView webView2 = DXWebViewWidgetNode.this.getWebView("destroy resetRequestStatus");
                if (webView2 != null) {
                    webView2.resetRequestStatus();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void callJS$default(DXWebViewWidgetNode dXWebViewWidgetNode, String str, ValueCallback valueCallback, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callJS");
        }
        if ((i & 2) != 0) {
            valueCallback = null;
        }
        dXWebViewWidgetNode.callJS(str, valueCallback);
    }

    public final void callJS(@NotNull final String funcString, @Nullable final ValueCallback<String> callback) {
        Intrinsics.checkNotNullParameter(funcString, "funcString");
        delayRunUI(new Function0<Unit>() { // from class: com.taobao.android.dinamicx.widget.DXWebViewWidgetNode.callJS.1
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
                DXWebView webView = DXWebViewWidgetNode.this.getWebView("callJS");
                if (webView != null) {
                    webView.callJS(funcString, callback);
                }
            }
        });
    }

    public static /* synthetic */ DXWebView getWebView$default(DXWebViewWidgetNode dXWebViewWidgetNode, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWebView");
        }
        if ((i & 1) != 0) {
            str = "default";
        }
        return dXWebViewWidgetNode.getWebView(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DXWebView getWebView(String from) {
        RecyclerView.LayoutManager layoutManager;
        try {
            DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
            View nativeView = dXRuntimeContext != null ? dXRuntimeContext.getNativeView() : null;
            if (!(nativeView instanceof RecyclerView)) {
                nativeView = null;
            }
            RecyclerView recyclerView = (RecyclerView) nativeView;
            View viewFindViewByPosition = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(0);
            if (!(viewFindViewByPosition instanceof DXWebView)) {
                viewFindViewByPosition = null;
            }
            DXWebView dXWebView = (DXWebView) viewFindViewByPosition;
            if (dXWebView == null) {
                DXRemoteLog.remoteLoge("getWebView == null from " + from);
            }
            return dXWebView;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("getWebView == null error:");
            e.printStackTrace();
            sb.append(Unit.INSTANCE);
            sb.append(" from ");
            sb.append(from);
            DXRemoteLog.remoteLoge(sb.toString());
            return null;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(@NotNull Context context, @NotNull View weakView, long eventId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(weakView, "weakView");
        super.onBindEvent(context, weakView, eventId);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long key, @NotNull String attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (key == 528128262) {
            this.loadUrl = attr;
        } else {
            super.onSetStringAttribute(key, attr);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setMapAttribute(long key, @Nullable JSONObject value) {
        if (key == DXRecyclerLayout.DXRECYCLERLAYOUT_SCROLLCONTROLCONFIG) {
            this.scrollControlConfig = value;
        } else {
            super.setMapAttribute(key, value);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long key, int value) {
        if (key == DXWEBVIEW_ENABLEAUTOLOAD) {
            this.enableAutoLoad = value == 1;
        } else if (DXWEBVIEW_ENABLEINTERCEPTTOPSCROLL_ANDROID == key) {
            this.enableInterceptTopScroll_Android = value == 1;
        } else {
            super.onSetIntAttribute(key, value);
        }
    }

    /* JADX INFO: compiled from: DXWebViewWidgetNode.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\b\u001a\u00020\u0004H\u0016J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u0004H\u0016J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0004H\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0010"}, m86443d2 = {"Lcom/taobao/android/dinamicx/widget/DXWebViewWidgetNode$WebViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/taobao/android/dinamicx/widget/DXWebViewWidgetNode$WebViewViewHolder;", "width", "", "height", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getItemCount", "onBindViewHolder", "", "viewHolder", "p1", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static class WebViewAdapter extends RecyclerView.Adapter<WebViewViewHolder> {
        private final Integer height;
        private final Integer width;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return 1;
        }

        public WebViewAdapter(@Nullable Integer num, @Nullable Integer num2) {
            this.width = num;
            this.height = num2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public WebViewViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int p1) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "viewGroup.context");
            WebViewViewHolder webViewViewHolder = new WebViewViewHolder(new DXWebView(context, null, 2, 0 == true ? 1 : 0));
            webViewViewHolder.setIsRecyclable(false);
            return webViewViewHolder;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@Nullable WebViewViewHolder viewHolder, int p1) {
            View view = viewHolder != null ? viewHolder.itemView : null;
            DXWebView dXWebView = (DXWebView) (view instanceof DXWebView ? view : null);
            if (dXWebView != null) {
                Integer num = this.width;
                int iIntValue = num != null ? num.intValue() : -1;
                Integer num2 = this.height;
                dXWebView.setLayoutParams(new ViewGroup.LayoutParams(iIntValue, num2 != null ? num2.intValue() : -1));
            }
        }
    }

    /* JADX INFO: compiled from: DXWebViewWidgetNode.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/taobao/android/dinamicx/widget/DXWebViewWidgetNode$WebViewViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/taobao/android/dinamicx/component/DXWebView;", "(Lcom/taobao/android/dinamicx/component/DXWebView;)V", "TBDinamicX_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class WebViewViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewViewHolder(@NotNull DXWebView view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    @Override // com.taobao.android.dinamicx.widget.IDXNodePropProvider
    @Nullable
    public Object getNodePropByKey(@Nullable String key) {
        if (!StringsKt__StringsJVMKt.equals$default(key, "isLoadSucceed", false, 2, null)) {
            return null;
        }
        DXWebView webView = getWebView("getNodePropByKey");
        return String.valueOf((webView != null ? webView.getRequestStatus() : null) == DXWebView.STATUS.SUCCEED);
    }
}
