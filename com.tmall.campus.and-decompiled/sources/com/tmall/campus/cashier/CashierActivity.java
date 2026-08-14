package com.tmall.campus.cashier;

import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.jsbridge.WVResult;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.android.core.CashierConfig;
import com.alibaba.android.core.CashierPresenter;
import com.alibaba.android.halo.monitor.AlarmMonitor;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.halo.monitor.bean.ModuleInfo;
import com.alibaba.android.pay.PayCallback;
import com.alibaba.android.pay.PayInterceptor;
import com.alibaba.android.pay.PayRequest;
import com.alibaba.android.pay.PayResultInfo;
import com.alibaba.fastjson.JSON;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p087u.C3784l;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.didi.drouter.annotation.Router;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.user.intercepter.TBTrustLoginInterceptor;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeepLinkUtils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.unionpay.tsmservice.mini.data.Constant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CashierActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {TBTrustLoginInterceptor.class}, path = "/base/cashier")
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002KJB\u0007¢\u0006\u0004\bI\u0010\tJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\tJ#\u0010\u0011\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0014\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J#\u0010\u0015\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\tJ)\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\tJ+\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0#j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`$H\u0002¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\u00020\u00072\"\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0#j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`$H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\tJ\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\tJ\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\tJ\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/J-\u00103\u001a\u00020\u00072\b\u00100\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\n2\b\b\u0002\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u00104J#\u00107\u001a\u00020\u00072\u0012\u00106\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n05\"\u00020\nH\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020:2\u0006\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006L"}, m86443d2 = {"Lcom/tmall/campus/cashier/CashierActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/alibaba/android/pay/PayCallback;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "()I", "", "initView", "()V", "", "getTrackPageName", "()Ljava/lang/String;", MessageID.onDestroy, "url", "Lcom/alibaba/android/pay/PayResultInfo;", ApiConstants.ApiField.INFO, "onPaySuccess", "(Ljava/lang/String;Lcom/alibaba/android/pay/PayResultInfo;)V", "onPayFailure", "onPayAbort", "onRedirect", "Landroid/view/View;", "v", AtomString.ATOM_EXT_onClick, "(Landroid/view/View;)V", "onBackPressed", "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "setImmersive", "initPresenter", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "buildReqParams", "()Ljava/util/HashMap;", "params", "initCashierConfig", "(Ljava/util/HashMap;)V", "setUpViews", "initMonitor", C3793d.f5685p, "channel", "callbackSuccess", "(Ljava/lang/String;)V", "errorCode", MediationConstant.KEY_ERROR_MSG, "ret", "callbackError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "args", "reportError", "([Ljava/lang/String;)V", "orderInfo", "Lkotlinx/coroutines/Job;", "callAliPay", "(Ljava/lang/String;)Lkotlinx/coroutines/Job;", "Lcom/alibaba/android/core/CashierPresenter;", "cashierPresenter", "Lcom/alibaba/android/core/CashierPresenter;", "Lcom/alibaba/android/core/CashierConfig;", "cashierConfig", "Lcom/alibaba/android/core/CashierConfig;", "Landroid/widget/TextView;", "refreshBtn$delegate", "Lkotlin/Lazy;", "getRefreshBtn", "()Landroid/widget/TextView;", "refreshBtn", "<init>", "Companion", "CampusCashierConfig", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCashierActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CashierActivity.kt\ncom/tmall/campus/cashier/CashierActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
public final class CashierActivity extends BaseActivity implements PayCallback, View.OnClickListener {
    public CashierConfig cashierConfig;
    public CashierPresenter cashierPresenter;

    /* JADX INFO: renamed from: refreshBtn$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy refreshBtn = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.cashier.CashierActivity$refreshBtn$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.bt_refresh);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    public final TextView getRefreshBtn() {
        return (TextView) this.refreshBtn.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_cashier;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setImmersive();
        try {
            initCashierConfig(buildReqParams());
            initPresenter();
            initMonitor();
            setUpViews();
        } catch (Exception e) {
            e.printStackTrace();
            callbackError$default(this, "INIT_ERROR", e.getMessage(), null, 4, null);
            reportError("INIT_ERROR", String.valueOf(e.getMessage()));
            finish();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_Cashier";
    }

    public final void setImmersive() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    public final void initPresenter() {
        CashierPresenter cashierPresenter = new CashierPresenter(this);
        this.cashierPresenter = cashierPresenter;
        CashierConfig cashierConfig = this.cashierConfig;
        if (cashierConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierConfig");
            cashierConfig = null;
        }
        cashierPresenter.setUp(cashierConfig);
    }

    public final HashMap<String, String> buildReqParams() {
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("bizOrderIds");
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            throw new IllegalArgumentException("invalid params!");
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("payEntrance", "TMXY_APP");
        map.put("cashierMode", "POST_STANDARD_MULTI_PAY_SYSTEM");
        String jSONString = JSON.toJSONString(stringArrayListExtra);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        map.put("bizOrderIds", jSONString);
        String stringExtra = getIntent().getStringExtra("returnUrl");
        if (stringExtra == null) {
            stringExtra = "https://www.taobao.com";
        }
        map.put("returnUrl", stringExtra);
        return map;
    }

    public final void initCashierConfig(HashMap<String, String> params) {
        CampusCashierConfig campusCashierConfig = new CampusCashierConfig();
        this.cashierConfig = campusCashierConfig;
        campusCashierConfig.setPayInterceptor(new PayInterceptor());
        CashierConfig cashierConfig = this.cashierConfig;
        if (cashierConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierConfig");
            cashierConfig = null;
        }
        cashierConfig.setReqParams(params).setPayCallback(this);
    }

    public final void setUpViews() {
        View viewFindViewById = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Toolbar toolbar = (Toolbar) viewFindViewById;
        toolbar.setNavigationIcon(com.tmall.campus.p1499ui.R$drawable.ic_back);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.cashier.CashierActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CashierActivity.setUpViews$lambda$0(this.f$0, view);
            }
        });
        getRefreshBtn().setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.top_layout);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.bottom_layout);
        View viewFindViewById2 = findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        CashierPresenter cashierPresenter = this.cashierPresenter;
        CashierPresenter cashierPresenter2 = null;
        if (cashierPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierPresenter");
            cashierPresenter = null;
        }
        cashierPresenter.initView(linearLayout, recyclerView, linearLayout2);
        CashierPresenter cashierPresenter3 = this.cashierPresenter;
        if (cashierPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierPresenter");
            cashierPresenter3 = null;
        }
        cashierPresenter3.setCashierErrorView((RelativeLayout) findViewById(R$id.ly_cashier_error));
        CashierPresenter cashierPresenter4 = this.cashierPresenter;
        if (cashierPresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierPresenter");
        } else {
            cashierPresenter2 = cashierPresenter4;
        }
        cashierPresenter2.build();
        ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitPageAppear();
    }

    public static final void setUpViews$lambda$0(CashierActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onBackPressed();
    }

    public final void initMonitor() {
        MonitorFactory.setUp(this);
        CashierMonitor cashierMonitor = new CashierMonitor();
        cashierMonitor.setDebug(AppInfo.INSTANCE.isDebug()).setCommitToRemote(false).setUp(new ModuleInfo("halo-trade-sdk", "rear_cashier", "1.0", "ali.china.tmall.xiaoyuan.gongxiang", "cashier", "CashierActivity"));
        MonitorFactory.register("rear_cashier", cashierMonitor);
    }

    public final void onRefresh() {
        CashierPresenter cashierPresenter = this.cashierPresenter;
        if (cashierPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierPresenter");
            cashierPresenter = null;
        }
        cashierPresenter.build();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitPageDisAppear();
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // com.alibaba.android.pay.PayCallback
    public void onPaySuccess(@Nullable String url, @Nullable PayResultInfo info) {
        PayRequest payRequest;
        if (getIntent().getBooleanExtra("showSuccessPage", true)) {
            com.tmall.campus.route.Router.INSTANCE.navigation(this, "/cashier/success", new Pair[0]);
        }
        if (info != null && (payRequest = info.payRequest) != null && payRequest.isCallCUPPay()) {
            callbackSuccess("unionpay");
            finish();
        } else {
            callbackSuccess("alipay");
        }
        CashierTracker.INSTANCE.info("paySuccess", new String[0]);
    }

    @Override // com.alibaba.android.pay.PayCallback
    public void onPayFailure(@Nullable String url, @Nullable PayResultInfo info) {
        PayRequest payRequest;
        callbackError$default(this, info != null ? info.resultStatus : null, info != null ? info.tipInfo : null, null, 4, null);
        String strValueOf = String.valueOf(url);
        String jSONString = JSON.toJSONString(info);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        reportError(strValueOf, jSONString);
        if (info == null || (payRequest = info.payRequest) == null || !payRequest.isCallCUPPay()) {
            return;
        }
        finish();
    }

    @Override // com.alibaba.android.pay.PayCallback
    public void onPayAbort(@Nullable String url, @Nullable PayResultInfo info) {
        onPayFailure(url, info);
    }

    @Override // com.alibaba.android.pay.PayCallback
    public void onRedirect(@Nullable String url, @Nullable PayResultInfo info) {
        if (url == null || url.length() == 0) {
            callbackError$default(this, "REDIRECT_URL_INVALID", info != null ? info.tipInfo : null, null, 4, null);
            String strValueOf = String.valueOf(url);
            String jSONString = JSON.toJSONString(info);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            reportError(strValueOf, jSONString);
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(url, "weixin", false, 2, null)) {
            String strOpenDeepLink = DeepLinkUtils.INSTANCE.openDeepLink(url, this);
            if (strOpenDeepLink == null || strOpenDeepLink.length() == 0) {
                callbackSuccess("wechat");
                return;
            }
            callbackError$default(this, "WECHAT_APP_NOT_INSTALLED", info != null ? info.tipInfo : null, null, 4, null);
            String jSONString2 = JSON.toJSONString(info);
            Intrinsics.checkNotNullExpressionValue(jSONString2, "toJSONString(...)");
            reportError(url, jSONString2);
            return;
        }
        String str = info != null ? info.resultStatus : null;
        if (!Intrinsics.areEqual(str, "B_PP_EXECUTE_SUCCESS")) {
            callbackError$default(this, str, info != null ? info.tipInfo : null, null, 4, null);
            String jSONString3 = JSON.toJSONString(info);
            Intrinsics.checkNotNullExpressionValue(jSONString3, "toJSONString(...)");
            reportError(url, jSONString3);
            return;
        }
        callAliPay(url);
    }

    public final void callbackSuccess(String channel) {
        WVResult wVResult = new WVResult();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", channel);
        wVResult.addData("data", jSONObject);
        WVCallbackManager wVCallbackManager = WVCallbackManager.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        wVCallbackManager.callbackSuccess(intent, wVResult);
    }

    public static /* synthetic */ void callbackError$default(CashierActivity cashierActivity, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "HY_FAILED";
        }
        cashierActivity.callbackError(str, str2, str3);
    }

    public final void callbackError(String errorCode, String errorMsg, String ret) {
        WVCallbackManager wVCallbackManager = WVCallbackManager.INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        wVCallbackManager.callbackError(intent, ret, errorCode, errorMsg == null ? errorCode : errorMsg);
        String msg = CashierErrorMsg.INSTANCE.getMsg(errorCode, errorMsg);
        if (msg == null || msg.length() == 0) {
            return;
        }
        ToastUtils.showToast$default(msg, 0, 2, null);
    }

    public final void reportError(String... args) {
        CashierTracker.INSTANCE.warn("payError", (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        if (Intrinsics.areEqual(v, getRefreshBtn())) {
            onRefresh();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        callbackError("USER_CANCELED", "user canceled!", "HY_USER_CANCELLED");
        reportError("USER_CANCELED");
    }

    /* JADX INFO: renamed from: com.tmall.campus.cashier.CashierActivity$callAliPay$1 */
    /* JADX INFO: compiled from: CashierActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.cashier.CashierActivity$callAliPay$1", m86453f = "CashierActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $orderInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215701(String str, Continuation<? super C215701> continuation) {
            super(2, continuation);
            this.$orderInfo = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CashierActivity.this.new C215701(this.$orderInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, String> mapPayV2 = new PayTask(CashierActivity.this).payV2(this.$orderInfo, true);
            String str = mapPayV2.get(C3784l.f5616a);
            if (Intrinsics.areEqual(str, "9000")) {
                CashierActivity.this.onPaySuccess(this.$orderInfo, null);
                return Unit.INSTANCE;
            }
            CashierActivity.callbackError$default(CashierActivity.this, str, null, null, 4, null);
            CashierActivity cashierActivity = CashierActivity.this;
            String str2 = this.$orderInfo;
            String jSONString = JSON.toJSONString(mapPayV2);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            cashierActivity.reportError(str2, jSONString);
            return Unit.INSTANCE;
        }
    }

    public final Job callAliPay(String orderInfo) {
        return CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getIO(), (CoroutineStart) null, (Function2) new C215701(orderInfo, null), 2, (Object) null);
    }

    /* JADX INFO: compiled from: CashierActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/cashier/CashierActivity$CampusCashierConfig;", "Lcom/alibaba/android/core/CashierConfig;", "(Lcom/tmall/campus/cashier/CashierActivity;)V", "getAlipaySDKInfo", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "initReqParams", "", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class CampusCashierConfig extends CashierConfig {
        public CampusCashierConfig() {
        }

        @Override // com.alibaba.android.core.CashierConfig
        public void initReqParams(@Nullable Context context) {
            com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
            jSONObject.put("alipaySDKInfo", getAlipaySDKInfo(context));
            jSONObject.put("sptCashier", "3.1.5");
            HashMap<String, String> reqParams = this.reqParams;
            Intrinsics.checkNotNullExpressionValue(reqParams, "reqParams");
            reqParams.put("deviceExtParams", jSONObject.toJSONString());
        }

        public final String getAlipaySDKInfo(Context context) {
            com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
            StringBuilder sb = new StringBuilder();
            sb.append(DinamicTokenizer.TokenLPR);
            sb.append(context != null ? context.getPackageName() : null);
            sb.append(DinamicTokenizer.TokenSEM);
            AppInfo appInfo = AppInfo.INSTANCE;
            sb.append(appInfo.getAppVersionName());
            sb.append(DinamicTokenizer.TokenRPR);
            jSONObject.put(C3722b.f5215k, sb.toString());
            jSONObject.put("utdid", appInfo.getUtdid());
            String jSONString = jSONObject.toJSONString();
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            return jSONString;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        CashierPresenter cashierPresenter = this.cashierPresenter;
        if (cashierPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cashierPresenter");
            cashierPresenter = null;
        }
        cashierPresenter.onActivityResult(requestCode, resultCode, data);
    }
}
