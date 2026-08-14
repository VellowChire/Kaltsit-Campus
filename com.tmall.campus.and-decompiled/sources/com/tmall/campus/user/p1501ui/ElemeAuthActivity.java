package com.tmall.campus.user.p1501ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.BaseLoadingDialogFragment;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.ProtocolConfirmDialog;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.R$id;
import com.tmall.campus.user.R$layout;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.bean.ElemeProtocolInfo;
import com.tmall.campus.user.biz.ElemeAuthorizedResult;
import com.tmall.campus.user.biz.UserApiService;
import com.tmall.campus.utils.ProtocolClickListener;
import com.tmall.campus.utils.ProtocolUtils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ElemeAuthActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/eleme/auth")
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0002HIB\u0005¢\u0006\u0002\u0010\u0003J \u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020)H\u0002J\b\u00100\u001a\u00020+H\u0002J\u0018\u00101\u001a\u0004\u0018\u00010\u00152\u0006\u00102\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u00103J$\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001505j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015`6H\u0002J\b\u00107\u001a\u00020-H\u0016J\b\u00108\u001a\u00020\u0015H\u0016J\b\u00109\u001a\u00020+H\u0002J\b\u0010:\u001a\u00020+H\u0016J\b\u0010;\u001a\u00020+H\u0002J\b\u0010<\u001a\u00020+H\u0002J\b\u0010=\u001a\u00020+H\u0002J\b\u0010>\u001a\u00020+H\u0002J\b\u0010?\u001a\u00020+H\u0002J\b\u0010@\u001a\u00020+H\u0016J\u0018\u0010A\u001a\u00020+2\u0006\u0010B\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\u0015H\u0016J\b\u0010D\u001a\u00020+H\u0002J\b\u0010E\u001a\u00020+H\u0002J\b\u0010F\u001a\u00020GH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150 X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150 X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, m86443d2 = {"Lcom/tmall/campus/user/ui/ElemeAuthActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/utils/ProtocolClickListener;", "()V", "agreeBtn", "Landroid/widget/TextView;", "getAgreeBtn", "()Landroid/widget/TextView;", "agreeBtn$delegate", "Lkotlin/Lazy;", "backBtn", "Landroid/widget/ImageView;", "getBackBtn", "()Landroid/widget/ImageView;", "backBtn$delegate", "contentContainer", "Landroidx/appcompat/widget/LinearLayoutCompat;", "getContentContainer", "()Landroidx/appcompat/widget/LinearLayoutCompat;", "contentContainer$delegate", "elemeUrl", "", "fullScreenLoadingDialog", "Lcom/tmall/campus/ui/widget/dialog/BaseLoadingDialogFragment;", "protocolCb", "Landroid/widget/CheckBox;", "getProtocolCb", "()Landroid/widget/CheckBox;", "protocolCb$delegate", "protocolInfo", "Lcom/tmall/campus/user/bean/ElemeProtocolInfo;", "protocolLinkList", "", "protocolList", "protocolTv", "getProtocolTv", "protocolTv$delegate", "rejectBtn", "getRejectBtn", "rejectBtn$delegate", "result", "", "createItem", "", "index", "", "text", "showLineNo", "dismissFullScreenLoading", "getElemeAuthorizedUrl", "sourceUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getKeywords", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getLayoutId", "getTrackPageName", "initActionBtn", WeexContainerFragment.KEY_INIT_DATA, "initProtocolInfo", "initProtocolList", "initProtocolViews", "initStatusBar", "initTitleBar", "initView", "onKeywordClick", "url", "keyword", "showFullScreenLoading", "showProtocolDialog", "startElemeAuthFlow", "Lkotlinx/coroutines/Job;", "Companion", "ProtocolDialog", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nElemeAuthActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElemeAuthActivity.kt\ncom/tmall/campus/user/ui/ElemeAuthActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1864#2,3:241\n*S KotlinDebug\n*F\n+ 1 ElemeAuthActivity.kt\ncom/tmall/campus/user/ui/ElemeAuthActivity\n*L\n156#1:241,3\n*E\n"})
public final class ElemeAuthActivity extends BaseActivity implements ProtocolClickListener {

    @Nullable
    public String elemeUrl;

    @Nullable
    public BaseLoadingDialogFragment fullScreenLoadingDialog;
    public ElemeProtocolInfo protocolInfo;
    public List<String> protocolLinkList;
    public List<String> protocolList;
    public boolean result;

    /* JADX INFO: renamed from: backBtn$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy backBtn = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$backBtn$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.back_btn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: contentContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy contentContainer = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayoutCompat>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$contentContainer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LinearLayoutCompat invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.content_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (LinearLayoutCompat) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: protocolCb$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy protocolCb = LazyKt__LazyJVMKt.lazy(new Function0<CheckBox>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$protocolCb$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CheckBox invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.protocol_cb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CheckBox) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: protocolTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy protocolTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$protocolTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.protocol_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: agreeBtn$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy agreeBtn = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$agreeBtn$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.agree_btn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: rejectBtn$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rejectBtn = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$rejectBtn$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.reject_btn);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    public final ImageView getBackBtn() {
        return (ImageView) this.backBtn.getValue();
    }

    public final LinearLayoutCompat getContentContainer() {
        return (LinearLayoutCompat) this.contentContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckBox getProtocolCb() {
        return (CheckBox) this.protocolCb.getValue();
    }

    private final TextView getProtocolTv() {
        return (TextView) this.protocolTv.getValue();
    }

    public final TextView getAgreeBtn() {
        return (TextView) this.agreeBtn.getValue();
    }

    public final TextView getRejectBtn() {
        return (TextView) this.rejectBtn.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_eleme_auth;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        initProtocolInfo();
        this.elemeUrl = getIntent().getStringExtra("elemeUrl");
    }

    public final void initProtocolInfo() {
        ElemeProtocolInfo elemeProtocolInfo = null;
        try {
            Object object = JSON.parseObject(ConfigUtils.readStringConfig("eleme_protocols_config", ""), (Class<Object>) ElemeProtocolInfo.class);
            Intrinsics.checkNotNullExpressionValue(object, "parseObject(...)");
            ElemeProtocolInfo elemeProtocolInfo2 = (ElemeProtocolInfo) object;
            this.protocolInfo = elemeProtocolInfo2;
            if (elemeProtocolInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protocolInfo");
                elemeProtocolInfo2 = null;
            }
            this.protocolList = elemeProtocolInfo2.getProtocols();
            ElemeProtocolInfo elemeProtocolInfo3 = this.protocolInfo;
            if (elemeProtocolInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protocolInfo");
                elemeProtocolInfo3 = null;
            }
            this.protocolLinkList = elemeProtocolInfo3.getLink();
        } catch (Exception unused) {
            ElemeProtocolInfo elemeProtocolInfo4 = new ElemeProtocolInfo(CollectionsKt__CollectionsJVMKt.listOf(Resource.getString(R$string.eleme_auth_account_binding)), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Resource.getString(R$string.account_binding_agreement_url), Resource.getString(R$string.eleme_user_service_agreement_url), Resource.getString(R$string.eleme_privacy_policy_url)}));
            this.protocolInfo = elemeProtocolInfo4;
            this.protocolList = elemeProtocolInfo4.getProtocols();
            ElemeProtocolInfo elemeProtocolInfo5 = this.protocolInfo;
            if (elemeProtocolInfo5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protocolInfo");
            } else {
                elemeProtocolInfo = elemeProtocolInfo5;
            }
            this.protocolLinkList = elemeProtocolInfo.getLink();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        initStatusBar();
        initTitleBar();
        initProtocolViews();
        initProtocolList();
        initActionBtn();
    }

    public final void initActionBtn() {
        getRejectBtn().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ElemeAuthActivity.initActionBtn$lambda$0(this.f$0, view);
            }
        });
        getAgreeBtn().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ElemeAuthActivity.initActionBtn$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initActionBtn$lambda$0(ElemeAuthActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    public static final void initActionBtn$lambda$1(ElemeAuthActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.getProtocolCb().isChecked()) {
            this$0.showProtocolDialog();
        } else {
            this$0.startElemeAuthFlow();
        }
    }

    public final void showProtocolDialog() {
        ProtocolConfirmDialog.ProtocolInfo protocolInfo = new ProtocolConfirmDialog.ProtocolInfo(Resource.getString(R$string.eleme_protocol_tooltip), getKeywords(), "#4E67A4");
        ProtocolDialog protocolDialog = new ProtocolDialog();
        Bundle bundle = new Bundle();
        bundle.putString("title", Resource.getString(R$string.eleme_auth_tip));
        bundle.putString("positive_text", Resource.getString(R$string.eleme_auth_agree));
        bundle.putString("negative_text", Resource.getString(R$string.eleme_auth_think_again));
        bundle.putParcelable("protocol", protocolInfo);
        protocolDialog.setArguments(bundle);
        ConfirmDialog onDismissListener = protocolDialog.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity.showProtocolDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    ElemeAuthActivity.this.getProtocolCb().setChecked(true);
                    ElemeAuthActivity.this.startElemeAuthFlow();
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, "ElemeAuthActivity");
    }

    public final void initProtocolViews() {
        try {
            String string = getString(R$string.eleme_protocol_tooltip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            HashMap<String, String> keywords = getKeywords();
            ProtocolUtils protocolUtils = ProtocolUtils.INSTANCE;
            TextView protocolTv = getProtocolTv();
            String string2 = getString(R$string.eleme_protocol_keyword_color);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            protocolUtils.generateProtocol(protocolTv, string, keywords, string2, false, this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final HashMap<String, String> getKeywords() {
        Pair[] pairArr = new Pair[3];
        String string = Resource.getString(R$string.account_binding_agreement);
        List<String> list = this.protocolLinkList;
        List<String> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("protocolLinkList");
            list = null;
        }
        String string2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (string2 == null) {
            string2 = Resource.getString(R$string.account_binding_agreement_url);
        }
        pairArr[0] = TuplesKt.m86450to(string, string2);
        String string3 = Resource.getString(R$string.eleme_user_service_agreement);
        List<String> list3 = this.protocolLinkList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("protocolLinkList");
            list3 = null;
        }
        String string4 = (String) CollectionsKt___CollectionsKt.getOrNull(list3, 1);
        if (string4 == null) {
            string4 = Resource.getString(R$string.eleme_user_service_agreement_url);
        }
        pairArr[1] = TuplesKt.m86450to(string3, string4);
        String string5 = Resource.getString(R$string.eleme_privacy_policy);
        List<String> list4 = this.protocolLinkList;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("protocolLinkList");
        } else {
            list2 = list4;
        }
        String string6 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, 2);
        if (string6 == null) {
            string6 = Resource.getString(R$string.eleme_privacy_policy_url);
        }
        pairArr[2] = TuplesKt.m86450to(string5, string6);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    private final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    private final void initTitleBar() {
        getBackBtn().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.user.ui.ElemeAuthActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ElemeAuthActivity.initTitleBar$lambda$2(this.f$0, view);
            }
        });
    }

    public static final void initTitleBar$lambda$2(ElemeAuthActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    public final void initProtocolList() {
        List<String> list = this.protocolList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("protocolList");
            list = null;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            List<String> list2 = this.protocolList;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("protocolList");
                list2 = null;
            }
            boolean z = true;
            if (list2.size() <= 1) {
                z = false;
            }
            createItem(i, str, z);
            i = i2;
        }
    }

    public final void createItem(int index, String text, boolean showLineNo) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.item_eleme_auth, (ViewGroup) getContentContainer(), false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.content_tv);
        StringBuilder sb = new StringBuilder();
        sb.append('0');
        sb.append(index + 1);
        String string = sb.toString();
        if (showLineNo) {
            text = string + ' ' + text;
        }
        String str = text;
        textView.setText(str);
        Intrinsics.checkNotNull(textView);
        TextViewExtensionsKt.setHighlightClick(textView, (CharSequence) str, string, "#666666", true, (Function1<? super View, Unit>) null);
        getContentContainer().addView(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_eleme_authorize";
    }

    @Override // com.tmall.campus.utils.ProtocolClickListener
    public void onKeywordClick(@NotNull String url, @NotNull String keyword) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        RouterExtensionsKt.openWebViewUrl((Activity) this, url);
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.ui.ElemeAuthActivity$startElemeAuthFlow$1 */
    /* JADX INFO: compiled from: ElemeAuthActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.ui.ElemeAuthActivity$startElemeAuthFlow$1", m86453f = "ElemeAuthActivity.kt", m86454i = {}, m86455l = {188}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nElemeAuthActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElemeAuthActivity.kt\ncom/tmall/campus/user/ui/ElemeAuthActivity$startElemeAuthFlow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
    public static final class C230271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C230271(Continuation<? super C230271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ElemeAuthActivity.this.new C230271(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[DONT_GENERATE] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!ElemeAuthActivity.this.result) {
                    }
                }
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KVPreferences kVPreferences = KVPreferences.INSTANCE;
                    kVPreferences.put("elemeAuth", Boxing.boxBoolean(true));
                    kVPreferences.put("elemeUserid", UserCenter.INSTANCE.getUIDSync());
                    ElemeAuthActivity.this.showFullScreenLoading();
                    String str2 = ElemeAuthActivity.this.elemeUrl;
                    if (str2 == null) {
                        str = null;
                        if (str != null && str.length() != 0) {
                            RouterExtensionsKt.openWebViewUrl((Activity) ElemeAuthActivity.this, str);
                            ElemeAuthActivity.this.result = true;
                            ElemeAuthActivity.this.finish();
                            if (!ElemeAuthActivity.this.result) {
                                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                            }
                            ElemeAuthActivity.this.dismissFullScreenLoading();
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                    ElemeAuthActivity elemeAuthActivity = ElemeAuthActivity.this;
                    this.label = 1;
                    obj = elemeAuthActivity.getElemeAuthorizedUrl(str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
                if (str != null) {
                    RouterExtensionsKt.openWebViewUrl((Activity) ElemeAuthActivity.this, str);
                    ElemeAuthActivity.this.result = true;
                    ElemeAuthActivity.this.finish();
                    if (!ElemeAuthActivity.this.result) {
                    }
                    ElemeAuthActivity.this.dismissFullScreenLoading();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } finally {
                if (!ElemeAuthActivity.this.result) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                }
                ElemeAuthActivity.this.dismissFullScreenLoading();
            }
        }
    }

    public final Job startElemeAuthFlow() {
        return CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C230271(null), 2, (Object) null);
    }

    public final void showFullScreenLoading() {
        BaseLoadingDialogFragment.Companion companion = BaseLoadingDialogFragment.INSTANCE;
        String string = getString(R$string.eleme_auth_loading_tips);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BaseLoadingDialogFragment baseLoadingDialogFragmentNewInstance$default = BaseLoadingDialogFragment.Companion.newInstance$default(companion, string, false, 2, null);
        this.fullScreenLoadingDialog = baseLoadingDialogFragmentNewInstance$default;
        if (baseLoadingDialogFragmentNewInstance$default != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            baseLoadingDialogFragmentNewInstance$default.show(supportFragmentManager, "LoadingDialog");
        }
    }

    public final void dismissFullScreenLoading() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("LoadingDialog");
        DialogFragment dialogFragment = fragmentFindFragmentByTag instanceof DialogFragment ? (DialogFragment) fragmentFindFragmentByTag : null;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.ui.ElemeAuthActivity$getElemeAuthorizedUrl$2 */
    /* JADX INFO: compiled from: ElemeAuthActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.ui.ElemeAuthActivity$getElemeAuthorizedUrl$2", m86453f = "ElemeAuthActivity.kt", m86454i = {}, m86455l = {214}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nElemeAuthActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElemeAuthActivity.kt\ncom/tmall/campus/user/ui/ElemeAuthActivity$getElemeAuthorizedUrl$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
    public static final class C230252 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $sourceUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230252(String str, Continuation<? super C230252> continuation) {
            super(2, continuation);
            this.$sourceUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230252(this.$sourceUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C230252) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                APICall<ElemeAuthorizedResult> elemeUrl = ((UserApiService) APICenter.get().create(UserApiService.class)).getElemeUrl(this.$sourceUrl);
                if (elemeUrl == null) {
                    baseResponse = null;
                    if (baseResponse == null && baseResponse.getIsSuccessful()) {
                        ElemeAuthorizedResult elemeAuthorizedResult = (ElemeAuthorizedResult) baseResponse.getData();
                        if (elemeAuthorizedResult != null) {
                            return elemeAuthorizedResult.getResult();
                        }
                        return null;
                    }
                    if (baseResponse == null && (message = baseResponse.getMessage()) != null) {
                        ToastUtils.showToast$default(message, 0, 2, null);
                        return null;
                    }
                }
                this.label = 1;
                obj = MtopResponseExtensionsKt.executeImplUseFailServMessage(elemeUrl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            baseResponse = (BaseResponse) obj;
            if (baseResponse == null) {
            }
            return baseResponse == null ? null : null;
        }
    }

    public final Object getElemeAuthorizedUrl(String str, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230252(str, null), continuation);
    }

    /* JADX INFO: compiled from: ElemeAuthActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0014¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/user/ui/ElemeAuthActivity$ProtocolDialog;", "Lcom/tmall/campus/ui/widget/dialog/ProtocolConfirmDialog;", "()V", "initView", "", "processProtocol", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ProtocolDialog extends ProtocolConfirmDialog {
        @Override // com.tmall.campus.p1499ui.widget.dialog.ProtocolConfirmDialog, com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog, com.tmall.campus.p1499ui.base.BaseDialogFragment
        public void initView() {
            super.initView();
            ViewExtensionsKt.gone(getCloseBtn());
        }

        @Override // com.tmall.campus.p1499ui.widget.dialog.ProtocolConfirmDialog
        public void processProtocol() {
            ViewExtensionsKt.gone(getProtocolContainer());
            ProtocolConfirmDialog.ProtocolInfo protocolInfo = getProtocolInfo();
            if (protocolInfo != null) {
                ProtocolUtils.INSTANCE.generateProtocol(getTvContent(), protocolInfo.getProtocolText(), protocolInfo.getKeywords(), protocolInfo.getKeywordColorStr(), false, this);
            }
        }
    }
}
