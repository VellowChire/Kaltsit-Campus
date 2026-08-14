package com.tmall.campus.user.webview;

import android.app.Activity;
import android.taobao.windvane.webview.IWVWebView;
import androidx.appcompat.app.AppCompatActivity;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.oauth.OauthService;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.user.UserCallback;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.webview.WebTaoBaoLoginInterceptor;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebTaoBaoLoginInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/user/webview/WebTaoBaoLoginInterceptor;", "Lcom/tmall/campus/configcenter/IConfigListener;", "Landroid/app/Activity;", "activity", "Landroid/taobao/windvane/webview/IWVWebView;", "view", "", "url", "", "autoOpen", "handleTaoBaoLogin", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Z)Z", WeexContainerFragment.KEY_CONFIG, "value", "", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "isNeedLoginTB", "(Ljava/lang/String;)Z", "fullLogin", "(Landroid/app/Activity;Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;Z)V", "safeParse", "(Ljava/lang/String;)V", "", "tbLoginUrlList", "Ljava/util/List;", "<init>", "()V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class WebTaoBaoLoginInterceptor implements IConfigListener {

    @NotNull
    public static final WebTaoBaoLoginInterceptor INSTANCE;

    @NotNull
    public static List<String> tbLoginUrlList;

    static {
        WebTaoBaoLoginInterceptor webTaoBaoLoginInterceptor = new WebTaoBaoLoginInterceptor();
        INSTANCE = webTaoBaoLoginInterceptor;
        tbLoginUrlList = new ArrayList();
        webTaoBaoLoginInterceptor.safeParse(ConfigUtils.readStringConfig("tb_login_url_list", ""));
        Configuration.INSTANCE.observe("tb_login_url_list", webTaoBaoLoginInterceptor);
    }

    public final boolean isNeedLoginTB(String url) {
        if (url != null && url.length() != 0) {
            Iterator<String> it = tbLoginUrlList.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean handleTaoBaoLogin(@Nullable Activity activity, @NotNull IWVWebView view, @Nullable String url, boolean autoOpen) {
        Intrinsics.checkNotNullParameter(view, "view");
        Logger.d$default(Logger.INSTANCE, "WebTaoBaoLoginInterceptor", "handleTaoBaoLogin: " + url, null, 4, null);
        if (isNeedLoginTB(url)) {
            fullLogin(activity, view, url, autoOpen);
            return true;
        }
        try {
            OauthService oauthService = (OauthService) AliMemberSDK.getService(OauthService.class);
            if (oauthService != null && oauthService.isLoginUrl("taobao", url)) {
                fullLogin(activity, view, url, autoOpen);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.webview.WebTaoBaoLoginInterceptor$fullLogin$1 */
    /* JADX INFO: compiled from: WebTaoBaoLoginInterceptor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.webview.WebTaoBaoLoginInterceptor$fullLogin$1", m86453f = "WebTaoBaoLoginInterceptor.kt", m86454i = {}, m86455l = {65}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AppCompatActivity $appCompatActivity;
        final /* synthetic */ boolean $autoOpen;
        final /* synthetic */ String $url;
        final /* synthetic */ IWVWebView $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230301(AppCompatActivity appCompatActivity, boolean z, IWVWebView iWVWebView, String str, Continuation<? super C230301> continuation) {
            super(2, continuation);
            this.$appCompatActivity = appCompatActivity;
            this.$autoOpen = z;
            this.$view = iWVWebView;
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230301(this.$appCompatActivity, this.$autoOpen, this.$view, this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.tmall.campus.user.webview.WebTaoBaoLoginInterceptor$fullLogin$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebTaoBaoLoginInterceptor.kt */
        @Metadata(m86442d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m86443d2 = {"com/tmall/campus/user/webview/WebTaoBaoLoginInterceptor$fullLogin$1$1", "Lcom/tmall/campus/user/UserCallback;", "callback", "", "result", "", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class AnonymousClass1 implements UserCallback {
            public final /* synthetic */ boolean $autoOpen;
            public final /* synthetic */ String $url;
            public final /* synthetic */ IWVWebView $view;

            public AnonymousClass1(boolean z, IWVWebView iWVWebView, String str) {
                this.$autoOpen = z;
                this.$view = iWVWebView;
                this.$url = str;
            }

            @Override // com.tmall.campus.user.UserCallback
            public void callback(boolean result) {
                if (result && this.$autoOpen) {
                    final IWVWebView iWVWebView = this.$view;
                    final String str = this.$url;
                    iWVWebView._post(new Runnable() { // from class: com.tmall.campus.user.webview.WebTaoBaoLoginInterceptor$fullLogin$1$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebTaoBaoLoginInterceptor.C230301.AnonymousClass1.callback$lambda$0(iWVWebView, str);
                        }
                    });
                }
            }

            public static final void callback$lambda$0(IWVWebView view, String str) {
                Intrinsics.checkNotNullParameter(view, "$view");
                view.loadUrl(str);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                AppCompatActivity appCompatActivity = this.$appCompatActivity;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$autoOpen, this.$view, this.$url);
                this.label = 1;
                if (userCenter.fullLogin(appCompatActivity, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void fullLogin(Activity activity, IWVWebView view, String url, boolean autoOpen) {
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null) {
            return;
        }
        CoroutineExtensionsKt.launch$default(appCompatActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C230301(appCompatActivity, autoOpen, view, url, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "tb_login_url_list")) {
            safeParse(value);
        }
    }

    public final void safeParse(String value) {
        try {
            List<String> array = JSON.parseArray(value, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            tbLoginUrlList = array;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
