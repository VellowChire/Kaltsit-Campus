package com.tmall.campus.user.p1501ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.app.ActionBar;
import com.ali.user.mobile.base.helper.SDKExceptionHelper;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.data.LoginComponent;
import com.ali.user.mobile.data.RegisterComponent;
import com.ali.user.mobile.exception.RpcException;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.widget.AUBladeView;
import com.ali.user.mobile.p025ui.widget.AUPinnedHeaderListView;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.mobile.register.model.BaseRegistRequest;
import com.ali.user.mobile.register.model.MtopCountryCodeContextResult;
import com.ali.user.mobile.register.model.MtopRegisterInitcontextResponseData;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.CountryCodeUtil;
import com.ali.user.mobile.utils.MainThreadExecutor;
import com.anythink.core.p215e.C5263b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.user.R$id;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CAliUserRegisterChoiceRegionActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#J\u0006\u0010$\u001a\u00020!J\u0012\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010#H\u0002J\b\u0010'\u001a\u00020\u000eH\u0014J\b\u0010(\u001a\u00020!H\u0002J\b\u0010)\u001a\u00020!H\u0014J\b\u0010*\u001a\u00020!H\u0016J\u0012\u0010+\u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020!H\u0016J0\u0010/\u001a\u00020!2\f\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u00020!H\u0014J\b\u00108\u001a\u00020!H\u0002J\u0006\u00109\u001a\u00020!J\u0006\u0010:\u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\f\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/user/ui/CAliUserRegisterChoiceRegionActivity;", "Lcom/ali/user/mobile/base/ui/BaseActivity;", "Landroid/widget/AdapterView$OnItemClickListener;", "()V", "isFromJSBridge", "", "isFromLogin", "mErrorMessage", "", "mHotCountryTitle", "mLetterList", "", "mLetterMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mLetterView", "Lcom/ali/user/mobile/ui/widget/AUBladeView;", "mList", "Lcom/ali/user/mobile/model/RegionInfo;", "mListView", "Lcom/ali/user/mobile/ui/widget/AUPinnedHeaderListView;", "mLocale", "mRegionInfo", "mTitle", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "kotlin.jvm.PlatformType", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "Lkotlin/Lazy;", "afterCountryCode", "", "codeRes", "Lcom/ali/user/mobile/register/model/MtopRegisterInitcontextResponseData;", "getCountryCode", "getCountryCodeReq", "regMixRes", "getLayoutContent", "init", "initViews", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "onItemClick", "arg0", "Landroid/widget/AdapterView;", "arg1", "Landroid/view/View;", "arg2", "arg3", "", "setStatusBarMode", "setupAdapter", "startAnimation", "stopAnimation", "Companion", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCAliUserRegisterChoiceRegionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CAliUserRegisterChoiceRegionActivity.kt\ncom/tmall/campus/user/ui/CAliUserRegisterChoiceRegionActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
public final class CAliUserRegisterChoiceRegionActivity extends BaseActivity implements AdapterView.OnItemClickListener {
    public boolean isFromJSBridge;
    public boolean isFromLogin;

    @Nullable
    public String mErrorMessage;

    @Nullable
    public String mHotCountryTitle;

    @Nullable
    public List<String> mLetterList;

    @Nullable
    public HashMap<String, Integer> mLetterMap;

    @Nullable
    public AUBladeView mLetterView;

    @Nullable
    public List<RegionInfo> mList;

    @Nullable
    public AUPinnedHeaderListView mListView;

    @Nullable
    public String mLocale;

    @Nullable
    public RegionInfo mRegionInfo;

    @Nullable
    public String mTitle;

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.user.ui.CAliUserRegisterChoiceRegionActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CampusTitleBar invoke() {
            return (CampusTitleBar) this.this$0.findViewById(R$id.title_bar);
        }
    });

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void setStatusBarMode() {
        StatusBarUtil statusBarUtil = StatusBarUtil.INSTANCE;
        statusBarUtil.setStatusBarDarkTheme(this, true);
        statusBarUtil.setStatusBarColor(this, Resource.INSTANCE.getColor(R$color.white));
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (getIntent() != null) {
            try {
                this.isFromLogin = getIntent().getBooleanExtra("from_login", false);
                this.isFromJSBridge = getIntent().getBooleanExtra("from_jsbridge", false);
                this.mTitle = getIntent().getStringExtra("title");
                this.mHotCountryTitle = getIntent().getStringExtra("hotCountryTitle");
                this.mLocale = getIntent().getStringExtra("locale");
                this.mErrorMessage = getIntent().getStringExtra(MediationConstant.KEY_ERROR_MSG);
                this.mRegionInfo = (RegionInfo) getIntent().getParcelableExtra("current_Region");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        super.onCreate(savedInstanceState);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public int getLayoutContent() {
        return R$layout.aliuser_register_region;
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity
    public void initViews() {
        View viewFindViewById = findViewById(R$id.contacts_letters_list);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.ali.user.mobile.ui.widget.AUBladeView");
        this.mLetterView = (AUBladeView) viewFindViewById;
        this.mListView = (AUPinnedHeaderListView) findViewById(R$id.register_list);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        CampusTitleBar titleBar = getTitleBar();
        String string = titleBar.getResources().getString(C2956R.string.aliuser_choose_region);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        titleBar.setTitle(string);
        titleBar.setOnLeftClickListener(new View.OnClickListener() { // from class: com.tmall.campus.user.ui.CAliUserRegisterChoiceRegionActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CAliUserRegisterChoiceRegionActivity.initViews$lambda$1$lambda$0(this.f$0, view);
            }
        });
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        init();
    }

    public static final void initViews$lambda$1$lambda$0(CAliUserRegisterChoiceRegionActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final void init() {
        List<String> list;
        try {
            this.mList = getIntent().getParcelableArrayListExtra(RegistConstants.REGION_INFO);
            Serializable serializableExtra = getIntent().getSerializableExtra(RegistConstants.LETTER);
            this.mLetterMap = serializableExtra instanceof HashMap ? (HashMap) serializableExtra : null;
            this.mLetterList = getIntent().getStringArrayListExtra(RegistConstants.LETTER_STR);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.mLetterMap == null) {
            this.mLetterMap = new HashMap<>();
        }
        if (this.mLetterList == null) {
            this.mLetterList = new ArrayList();
        }
        if (this.mList != null && (list = this.mLetterList) != null && list.size() > 0) {
            setupAdapter();
        } else {
            getCountryCode();
        }
    }

    public final void setupAdapter() {
        CRegionAdapter cRegionAdapter = new CRegionAdapter(this.mList);
        RegionInfo regionInfo = this.mRegionInfo;
        if (regionInfo != null) {
            cRegionAdapter.setSelectedItem(regionInfo);
        }
        AUPinnedHeaderListView aUPinnedHeaderListView = this.mListView;
        if (aUPinnedHeaderListView != null) {
            aUPinnedHeaderListView.setAdapter((ListAdapter) cRegionAdapter);
        }
        AUPinnedHeaderListView aUPinnedHeaderListView2 = this.mListView;
        if (aUPinnedHeaderListView2 != null) {
            aUPinnedHeaderListView2.setPinnedHeaderView(LayoutInflater.from(this).inflate(C2956R.layout.aliuser_contact_list_head, (ViewGroup) this.mListView, false));
        }
        AUPinnedHeaderListView aUPinnedHeaderListView3 = this.mListView;
        if (aUPinnedHeaderListView3 != null) {
            aUPinnedHeaderListView3.setOnItemClickListener(this);
        }
        AUBladeView aUBladeView = this.mLetterView;
        if (aUBladeView != null) {
            aUBladeView.setOnItemClickListener(new AUBladeView.OnItemClickListener() { // from class: com.tmall.campus.user.ui.CAliUserRegisterChoiceRegionActivity.setupAdapter.1
                @Override // com.ali.user.mobile.ui.widget.AUBladeView.OnItemClickListener
                public void onItemClick(@Nullable String s) {
                    HashMap map;
                    AUPinnedHeaderListView aUPinnedHeaderListView4;
                    if (s == null || (map = CAliUserRegisterChoiceRegionActivity.this.mLetterMap) == null || !map.containsKey(s)) {
                        return;
                    }
                    HashMap map2 = CAliUserRegisterChoiceRegionActivity.this.mLetterMap;
                    Integer num = map2 != null ? (Integer) map2.get(s) : null;
                    Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = num.intValue();
                    if (iIntValue == -1 || (aUPinnedHeaderListView4 = CAliUserRegisterChoiceRegionActivity.this.mListView) == null) {
                        return;
                    }
                    aUPinnedHeaderListView4.setSelection(iIntValue);
                }
            });
        }
    }

    public final void getCountryCode() {
        BackgroundExecutor.execute(new Runnable() { // from class: com.tmall.campus.user.ui.CAliUserRegisterChoiceRegionActivity.getCountryCode.1
            @Override // java.lang.Runnable
            public void run() {
                MtopRegisterInitcontextResponseData mtopRegisterInitcontextResponseDataCountryCodeRes;
                try {
                    CAliUserRegisterChoiceRegionActivity.this.startAnimation();
                    HashMap map = new HashMap();
                    BaseRegistRequest baseRegistRequest = new BaseRegistRequest();
                    baseRegistRequest.ext = map;
                    if (CAliUserRegisterChoiceRegionActivity.this.isFromLogin) {
                        RpcResponse countryList = LoginComponent.getInstance().getCountryList();
                        mtopRegisterInitcontextResponseDataCountryCodeRes = countryList instanceof MtopRegisterInitcontextResponseData ? (MtopRegisterInitcontextResponseData) countryList : null;
                    } else {
                        mtopRegisterInitcontextResponseDataCountryCodeRes = RegisterComponent.getInstance().countryCodeRes(baseRegistRequest);
                    }
                    CAliUserRegisterChoiceRegionActivity.this.getCountryCodeReq(mtopRegisterInitcontextResponseDataCountryCodeRes);
                } catch (RpcException e) {
                    CAliUserRegisterChoiceRegionActivity.this.stopAnimation();
                    SDKExceptionHelper.getInstance().rpcExceptionHandler(e);
                }
            }
        });
    }

    public final void getCountryCodeReq(final MtopRegisterInitcontextResponseData regMixRes) {
        MainThreadExecutor.execute(new Runnable() { // from class: com.tmall.campus.user.ui.CAliUserRegisterChoiceRegionActivity.getCountryCodeReq.1
            @Override // java.lang.Runnable
            public void run() {
                if (CAliUserRegisterChoiceRegionActivity.this.isFinishing()) {
                    return;
                }
                CAliUserRegisterChoiceRegionActivity.this.afterCountryCode(regMixRes);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void afterCountryCode(@Nullable MtopRegisterInitcontextResponseData codeRes) {
        T t;
        List<String> list;
        dismissProgressDialog();
        if (codeRes == null || (t = codeRes.returnValue) == 0) {
            return;
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.ali.user.mobile.register.model.MtopCountryCodeContextResult");
        if (((MtopCountryCodeContextResult) t).countrycodes != null) {
            if (TextUtils.isEmpty(this.mHotCountryTitle)) {
                this.mHotCountryTitle = getResources().getString(C2956R.string.aliuser_common_region);
            }
            String str = this.mHotCountryTitle;
            T t2 = codeRes.returnValue;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ali.user.mobile.register.model.MtopCountryCodeContextResult");
            ArrayList<RegionInfo> arrayListFillData = CountryCodeUtil.fillData(str, ((MtopCountryCodeContextResult) t2).countrycodes, this.mLetterMap, this.mLetterList);
            this.mList = arrayListFillData;
            if (arrayListFillData != null && this.mLetterMap != null && (list = this.mLetterList) != null) {
                Intrinsics.checkNotNull(list);
                if (!list.isEmpty()) {
                    setupAdapter();
                    return;
                }
            }
            if (TextUtils.isEmpty(this.mErrorMessage)) {
                this.mErrorMessage = getResources().getString(C2956R.string.aliuser_network_error);
            }
            toast(this.mErrorMessage, 3000);
            return;
        }
        toast(codeRes.message, 3000);
    }

    public final void startAnimation() {
        showProgress("");
    }

    public final void stopAnimation() {
        MainThreadExecutor.execute(new Runnable() { // from class: com.tmall.campus.user.ui.CAliUserRegisterChoiceRegionActivity.stopAnimation.1
            @Override // java.lang.Runnable
            public void run() {
                CAliUserRegisterChoiceRegionActivity.this.dismissProgressDialog();
            }
        });
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(@Nullable AdapterView<?> arg0, @Nullable View arg1, int arg2, long arg3) {
        RegionInfo regionInfo;
        List<RegionInfo> list = this.mList;
        if (list == null || (regionInfo = (RegionInfo) CollectionsKt___CollectionsKt.getOrNull(list, arg2)) == null) {
            return;
        }
        Intent intent = new Intent();
        if (!this.isFromJSBridge) {
            intent.putExtra(RegistConstants.REGION_INFO, regionInfo);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("checkPattern", regionInfo.checkPattern);
            jSONObject.put("code", regionInfo.code);
            jSONObject.put("pinyin", regionInfo.pinyin);
            jSONObject.put(C5263b.a.f18272H, regionInfo.domain);
            jSONObject.put("name", regionInfo.name);
        } catch (Exception e) {
            e.printStackTrace();
        }
        intent.putExtra("regionString", jSONObject.toString());
        Properties properties = new Properties();
        properties.put("position", String.valueOf(arg2));
        properties.put("countryCode", regionInfo.domain);
        UserTrackAdapter.sendUT("List_Reg_selectCountry", properties);
        setResult(-1, intent);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        finish();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AUPinnedHeaderListView aUPinnedHeaderListView = this.mListView;
        if (aUPinnedHeaderListView != null) {
            aUPinnedHeaderListView.setOnItemClickListener(null);
        }
        super.onDestroy();
    }
}
