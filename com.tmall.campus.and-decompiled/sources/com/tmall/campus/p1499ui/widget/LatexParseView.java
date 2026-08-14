package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.AppInfo;
import java.io.File;
import java.net.URLEncoder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LatexParseView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0016\u0010\u001aB#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u0016\u0010\u001dJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR3\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/LatexParseView;", "Landroid/webkit/WebView;", "", "content", "", AtomString.ATOM_EXT_parse, "(Ljava/lang/String;)V", "init", "()V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", AtomString.ATOM_EXT_map, "Ljava/util/HashMap;", "getMap", "()Ljava/util/HashMap;", "", "pageFinish", "Z", "notShowContent", "Ljava/lang/String;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLatexParseView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LatexParseView.kt\ncom/tmall/campus/ui/widget/LatexParseView\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,91:1\n215#2,2:92\n*S KotlinDebug\n*F\n+ 1 LatexParseView.kt\ncom/tmall/campus/ui/widget/LatexParseView\n*L\n86#1:92,2\n*E\n"})
public final class LatexParseView extends WebView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String aiAnswerPath = AppInfo.INSTANCE.getApplication().getFilesDir().getPath() + "/aiAnswer";

    @NotNull
    public final HashMap<String, String> map;

    @NotNull
    public String notShowContent;
    public boolean pageFinish;

    /* JADX INFO: compiled from: LatexParseView.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/LatexParseView$Companion;", "", "()V", "aiAnswerPath", "", "getAiAnswerPath", "()Ljava/lang/String;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String getAiAnswerPath() {
            return LatexParseView.aiAnswerPath;
        }
    }

    @NotNull
    public final HashMap<String, String> getMap() {
        return this.map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LatexParseView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LatexParseView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatexParseView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.map = new HashMap<>();
        this.notShowContent = "";
        init();
    }

    public final void init() {
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAllowFileAccess(true);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setMixedContentMode(0);
        getSettings().setLoadWithOverviewMode(true);
        setWebViewClient(new WebViewClient() { // from class: com.tmall.campus.ui.widget.LatexParseView.init.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(@Nullable WebView view, @Nullable String url) {
                super.onPageFinished(view, url);
                LatexParseView.this.pageFinish = true;
                if (LatexParseView.this.notShowContent.length() > 0) {
                    LatexParseView latexParseView = LatexParseView.this;
                    latexParseView.parse(latexParseView.notShowContent);
                }
            }
        });
        String str = aiAnswerPath + "/index.html";
        if (new File(str).exists()) {
            loadUrl("file://" + str);
        }
    }

    public final void parse(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (this.pageFinish) {
            this.notShowContent = "";
            try {
                String strEncode = URLEncoder.encode(content, "UTF-8");
                Intrinsics.checkNotNull(strEncode);
                content = StringsKt__StringsJVMKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
            } catch (Exception unused) {
            }
            evaluateJavascript("javascript: var validContent = `" + content + "`; parseMarkdownContent(validContent)", new ValueCallback() { // from class: com.tmall.campus.ui.widget.LatexParseView$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    LatexParseView.parse$lambda$0(this.f$0, (String) obj);
                }
            });
            return;
        }
        this.notShowContent = content;
    }

    public static final void parse$lambda$0(LatexParseView this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            int iIntValue = (int) (JSON.parseObject(str).getInteger("height").intValue() * this$0.getResources().getDisplayMetrics().density);
            ViewGroup.LayoutParams layoutParams = this$0.getLayoutParams();
            layoutParams.height = iIntValue;
            this$0.setLayoutParams(layoutParams);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
