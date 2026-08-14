package com.tmall.campus.bizwebview.plugin;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.cashier.AliPay;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.members.unionpay.SignResultInfo;
import com.tmall.campus.members.unionpay.UnionPayProcessor;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.push.protocol.PaySuccessDeduplicator;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.InstallAppUtil;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: PayJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(4)
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/PayJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "showPaySuccess", "", "startAliPay", "startUnionPay", "Lkotlinx/coroutines/Job;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPayJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/PayJsBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,143:1\n1#2:144\n29#3:145\n*S KotlinDebug\n*F\n+ 1 PayJsBridge.kt\ncom/tmall/campus/bizwebview/plugin/PayJsBridge\n*L\n115#1:145\n*E\n"})
public final class PayJsBridge extends WVApiPlugin {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r7.equals("startPay") == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r7.equals("activeAliPay") == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        startAliPay(r8, r9);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            switch (action.hashCode()) {
                case 902267088:
                    break;
                case 1316782310:
                    break;
                case 1795733631:
                    if (action.equals("activeUnionPay")) {
                        startUnionPay(callback);
                    }
                    break;
                case 2054125848:
                    if (action.equals("showPaySuccess")) {
                        showPaySuccess(params, callback);
                    }
                    break;
            }
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    public final void startAliPay(String params, final WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        if (params == null) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(params);
            String strOptString = jSONObject.optString("orderInfo");
            Intrinsics.checkNotNull(strOptString);
            String strOptString2 = strOptString.length() > 0 ? strOptString : null;
            if (strOptString2 == null) {
                strOptString2 = jSONObject.optString("orderStr");
            }
            if (strOptString2 != null && strOptString2.length() != 0) {
                if (!InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(R$string.alipay_package_name))) {
                    WindVaneExtensionsKt.safeError$default(callback, "ALIPAY_NOT_INSTALLED", "您还未安装支付宝", null, 4, null);
                    return;
                }
                AliPay aliPay = AliPay.INSTANCE;
                Intrinsics.checkNotNull(strOptString2);
                aliPay.callAliPay(activity, strOptString2, new Function2<Boolean, String, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.PayJsBridge.startAliPay.1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(Boolean bool, String str) {
                        invoke(bool.booleanValue(), str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z, @Nullable String str) {
                        if (z) {
                            WindVaneExtensionsKt.safeSuccess(callback, new WVResult());
                        } else {
                            WindVaneExtensionsKt.safeError(callback, str);
                        }
                    }
                });
                return;
            }
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.PayJsBridge$startUnionPay$1 */
    /* JADX INFO: compiled from: PayJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.PayJsBridge$startUnionPay$1", m86453f = "PayJsBridge.kt", m86454i = {1}, m86455l = {77, 87}, m86456m = "invokeSuspend", m86457n = {"manager"}, m86458s = {"L$0"})
    public static final class C215451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        Object L$0;
        int label;
        final /* synthetic */ PayJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215451(WVCallBackContext wVCallBackContext, PayJsBridge payJsBridge, Continuation<? super C215451> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
            this.this$0 = payJsBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215451(this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            FragmentManager supportFragmentManager;
            FragmentManager fragmentManager;
            SignResultInfo signResultInfo;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.isLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fragmentManager = (FragmentManager) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    signResultInfo = (SignResultInfo) obj;
                    if (signResultInfo != null || !Intrinsics.areEqual(signResultInfo.getSignStatus(), "SIGNED")) {
                        WindVaneExtensionsKt.safeError$default(this.$callback, "SIGN_FAILED: " + JSON.toJSONString(signResultInfo), null, null, 6, null);
                        return Unit.INSTANCE;
                    }
                    UnionPayProcessor.INSTANCE.processUnionPaySignResult(fragmentManager, signResultInfo);
                    WindVaneExtensionsKt.safeSuccess(this.$callback, new WVResult());
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "NOT_LOGIN", null, null, 6, null);
                return Unit.INSTANCE;
            }
            Context context = this.$callback.getWebview().getContext();
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
                return Unit.INSTANCE;
            }
            if (!InstallAppUtil.INSTANCE.isAppInstalled(Resource.getString(R$string.union_pay_package_name))) {
                UnionPayProcessor.INSTANCE.showUnionPayGuideDialog(this.this$0.getContext(), supportFragmentManager);
                WindVaneExtensionsKt.safeError$default(this.$callback, "UNION_PAY_NOT_INSTALLED", null, null, 6, null);
                return Unit.INSTANCE;
            }
            UnionPayProcessor unionPayProcessor = UnionPayProcessor.INSTANCE;
            Context context2 = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.L$0 = supportFragmentManager;
            this.label = 2;
            Object objStartUnionPaySign = unionPayProcessor.startUnionPaySign(context2, this);
            if (objStartUnionPaySign == coroutine_suspended) {
                return coroutine_suspended;
            }
            fragmentManager = supportFragmentManager;
            obj = objStartUnionPaySign;
            signResultInfo = (SignResultInfo) obj;
            if (signResultInfo != null) {
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "SIGN_FAILED: " + JSON.toJSONString(signResultInfo), null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final Job startUnionPay(WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C215451(callback, this, null), 2, null);
        }
        return null;
    }

    public final void showPaySuccess(String params, WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if (context == null) {
            return;
        }
        if (params == null) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(params);
            String strOptString = jSONObject.optString("orderId");
            String strOptString2 = jSONObject.optString("bizType");
            String strOptString3 = jSONObject.optString("amount");
            String strOptString4 = jSONObject.optString("bottomButton");
            PaySuccessDeduplicator paySuccessDeduplicator = PaySuccessDeduplicator.INSTANCE;
            Intrinsics.checkNotNull(strOptString);
            if (paySuccessDeduplicator.checkAndAdd(strOptString)) {
                Uri uri = Uri.parse(LocalUrlConfig.INSTANCE.getPAY_SUCCESS_URL());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (strOptString.length() > 0) {
                    builderBuildUpon.appendQueryParameter("orderId", strOptString);
                }
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    builderBuildUpon.appendQueryParameter("bizType", strOptString2);
                }
                Intrinsics.checkNotNull(strOptString3);
                if (strOptString3.length() > 0) {
                    builderBuildUpon.appendQueryParameter("amount", strOptString3);
                }
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() > 0) {
                    builderBuildUpon.appendQueryParameter("bottomButton", Base64Utils.INSTANCE.encodeToString(strOptString4));
                }
                Uri uriBuild = builderBuildUpon.build();
                Logger.i$default(Logger.INSTANCE, "PayJsBridge", "showPaySuccess uri: " + uriBuild, null, 4, null);
                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                if (iNavigator != null) {
                    Intrinsics.checkNotNull(uriBuild);
                    iNavigator.openPage(context, uriBuild);
                }
                WVResult wVResult = new WVResult();
                wVResult.addData("data", Boolean.TRUE);
                WindVaneExtensionsKt.safeSuccess(callback, wVResult);
                return;
            }
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("data", Boolean.FALSE);
            wVResult2.addData("message", "Order already processed");
            WindVaneExtensionsKt.safeSuccess(callback, wVResult2);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "PayJsBridge", "showPaySuccess error: " + e.getMessage(), null, 4, null);
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }
}
