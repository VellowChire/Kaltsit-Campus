package com.tmall.campus.profile.p1496ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.SettingsItemView;
import com.tmall.campus.p1499ui.widget.dialog.AlipayDialog;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.AliPayInfo;
import com.tmall.campus.user.biz.TaobaoInfo;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.Arrays;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SettingsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/profile/settings")
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 \u008f\u00012\u00020\u0001:\u0002\u008f\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010r\u001a\u00020sH\u0002J\b\u0010t\u001a\u00020sH\u0002J\b\u0010u\u001a\u00020sH\u0002J\b\u0010v\u001a\u00020sH\u0002J\b\u0010w\u001a\u00020sH\u0002J\b\u0010x\u001a\u00020sH\u0002J\b\u0010y\u001a\u00020sH\u0002J\b\u0010z\u001a\u00020sH\u0002J\b\u0010{\u001a\u00020sH\u0002J\b\u0010|\u001a\u00020%H\u0016J\b\u0010}\u001a\u00020\u0013H\u0016J\b\u0010~\u001a\u00020sH\u0016J\b\u0010\u007f\u001a\u00020sH\u0002J\t\u0010\u0080\u0001\u001a\u00020sH\u0002J\t\u0010\u0081\u0001\u001a\u00020sH\u0002J\t\u0010\u0082\u0001\u001a\u00020sH\u0016J\t\u0010\u0083\u0001\u001a\u00020sH\u0002J\u0012\u0010\u0084\u0001\u001a\u00020s2\u0007\u0010\u0085\u0001\u001a\u00020\u0013H\u0002J\t\u0010\u0086\u0001\u001a\u00020sH\u0016J\t\u0010\u0087\u0001\u001a\u00020sH\u0002J\t\u0010\u0088\u0001\u001a\u00020sH\u0002J\t\u0010\u0089\u0001\u001a\u00020sH\u0002J\t\u0010\u008a\u0001\u001a\u00020sH\u0002J\t\u0010\u008b\u0001\u001a\u00020sH\u0002J\t\u0010\u008c\u0001\u001a\u00020sH\u0002J\t\u0010\u008d\u0001\u001a\u00020sH\u0002J\t\u0010\u008e\u0001\u001a\u00020sH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R\u001b\u0010\u000f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0015\u0010\u0006R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b \u0010\u0006R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\b\u001a\u0004\b'\u0010\u0006R\u001b\u0010)\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b*\u0010+R\u0012\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0004\n\u0002\u0010/R\u0012\u00100\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0004\n\u0002\u0010/R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\b\u001a\u0004\b3\u00104R\u001b\u00106\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\b\u001a\u0004\b8\u00109R\u001b\u0010;\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\b\u001a\u0004\b=\u0010>R\u001b\u0010@\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\b\u001a\u0004\bA\u0010\u0006R\u001b\u0010C\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\b\u001a\u0004\bD\u0010\u0006R\u001b\u0010F\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\b\u001a\u0004\bG\u0010\u0006R\u001b\u0010I\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\b\u001a\u0004\bK\u0010LR\u001b\u0010N\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\b\u001a\u0004\bO\u0010\u0006R\u001b\u0010Q\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010\b\u001a\u0004\bR\u0010\u0006R\u001b\u0010T\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010\b\u001a\u0004\bU\u0010\u0006R\u001b\u0010W\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\b\u001a\u0004\bY\u0010ZR\u001b\u0010\\\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010\b\u001a\u0004\b]\u0010\u0006R\u0010\u0010_\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010`\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010\b\u001a\u0004\ba\u0010\u0006R\u001b\u0010c\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010\b\u001a\u0004\be\u0010fR\u001b\u0010h\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010\b\u001a\u0004\bi\u0010>R\u001b\u0010k\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010\b\u001a\u0004\bl\u0010>R\u001b\u0010n\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010\b\u001a\u0004\bo\u0010>R\u0010\u0010q\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0090\u0001"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/SettingsActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "aboutAppView", "Lcom/tmall/campus/ui/widget/SettingsItemView;", "getAboutAppView", "()Lcom/tmall/campus/ui/widget/SettingsItemView;", "aboutAppView$delegate", "Lkotlin/Lazy;", "accountAndSecurity", "getAccountAndSecurity", "accountAndSecurity$delegate", "accountCancelView", "getAccountCancelView", "accountCancelView$delegate", "alipayBindView", "getAlipayBindView", "alipayBindView$delegate", "cacheSize", "", "checkUpdateView", "getCheckUpdateView", "checkUpdateView$delegate", "clAlipayAccount", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClAlipayAccount", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "clAlipayAccount$delegate", "clUserInfo", "getClUserInfo", "clUserInfo$delegate", "cleanCacheView", "getCleanCacheView", "cleanCacheView$delegate", "cleanJob", "Lkotlinx/coroutines/Job;", "clickCount", "", "commonSetting", "getCommonSetting", "commonSetting$delegate", "devPassword", "getDevPassword", "()Ljava/lang/String;", "devPassword$delegate", "isAliPayBind", "", "Ljava/lang/Boolean;", "isTaobaoBind", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "ivAvatar$delegate", "llInfoList", "Landroid/widget/LinearLayout;", "getLlInfoList", "()Landroid/widget/LinearLayout;", "llInfoList$delegate", "logoutView", "Landroid/widget/TextView;", "getLogoutView", "()Landroid/widget/TextView;", "logoutView$delegate", "myCampusView", "getMyCampusView", "myCampusView$delegate", "notificationSettings", "getNotificationSettings", "notificationSettings$delegate", "paySettings", "getPaySettings", "paySettings$delegate", "paySettingsGap", "Landroid/view/View;", "getPaySettingsGap", "()Landroid/view/View;", "paySettingsGap$delegate", "phoneNumberView", "getPhoneNumberView", "phoneNumberView$delegate", "privacySetting", "getPrivacySetting", "privacySetting$delegate", "scoringView", "getScoringView", "scoringView$delegate", "settingViewModel", "Lcom/tmall/campus/profile/ui/SettingsViewModel;", "getSettingViewModel", "()Lcom/tmall/campus/profile/ui/SettingsViewModel;", "settingViewModel$delegate", "studentAuthenticateView", "getStudentAuthenticateView", "studentAuthenticateView$delegate", "taoBaoNickName", "taobaoBindView", "getTaobaoBindView", "taobaoBindView$delegate", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "tvCollect", "getTvCollect", "tvCollect$delegate", "tvShare", "getTvShare", "tvShare$delegate", "tvUserName", "getTvUserName", "tvUserName$delegate", "versionName", "bindTaobaoWithoutMeasure", "", "deactivateAccount", "doAbout", "doBindAlipay", "doBindTaobao", "doCleanCache", "doLogout", "doScore", "doUpdate", "getLayoutId", "getTrackPageName", WeexContainerFragment.KEY_INIT_DATA, "initMyCampus", "initProtocolDisplay", "initUserInfo", "initView", "onTitleClick", "showAlipayDialog", "content", "startWork", "toAccountAndSecurity", "toCommonSetting", "toEditUserInfo", "toNotificationSettings", "toPaySettings", "toPrivacySetting", "toStudentAuthenticate", "updateCampusInfo", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SettingsActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String cacheSize;

    @Nullable
    public Job cleanJob;
    public int clickCount;

    @Nullable
    public Boolean isAliPayBind;

    @Nullable
    public Boolean isTaobaoBind;

    @Nullable
    public String taoBaoNickName;

    @Nullable
    public String versionName;

    /* JADX INFO: renamed from: clUserInfo$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clUserInfo = LazyKt__LazyJVMKt.lazy(new Function0<ConstraintLayout>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$clUserInfo$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConstraintLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_user_info);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ConstraintLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: studentAuthenticateView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy studentAuthenticateView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$studentAuthenticateView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_student_authentication);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: myCampusView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy myCampusView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$myCampusView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_campus);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: phoneNumberView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy phoneNumberView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$phoneNumberView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_phone_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: taobaoBindView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy taobaoBindView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$taobaoBindView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_taobao_account);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: alipayBindView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy alipayBindView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$alipayBindView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_alipay_account);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: cleanCacheView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy cleanCacheView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$cleanCacheView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_clean_cache);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: scoringView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy scoringView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$scoringView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_app_score);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: checkUpdateView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy checkUpdateView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$checkUpdateView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_check_update);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: aboutAppView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy aboutAppView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$aboutAppView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_about);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: accountCancelView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy accountCancelView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$accountCancelView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_account_cancellation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: settingViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingViewModel = LazyKt__LazyJVMKt.lazy(new Function0<SettingsViewModel>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$settingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsViewModel invoke() {
            return (SettingsViewModel) new ViewModelProvider(this.this$0).get(SettingsViewModel.class);
        }
    });

    /* JADX INFO: renamed from: logoutView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy logoutView = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$logoutView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.logout_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivAvatar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$ivAvatar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvUserName$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvUserName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$tvUserName$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_user_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clAlipayAccount$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clAlipayAccount = LazyKt__LazyJVMKt.lazy(new Function0<ConstraintLayout>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$clAlipayAccount$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ConstraintLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_alipay_account);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ConstraintLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: accountAndSecurity$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy accountAndSecurity = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$accountAndSecurity$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_account_and_security);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: paySettings$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy paySettings = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$paySettings$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_pay_settings);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: notificationSettings$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy notificationSettings = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$notificationSettings$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_notification_settings);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: paySettingsGap$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy paySettingsGap = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$paySettingsGap$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.gap20);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: commonSetting$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy commonSetting = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$commonSetting$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_common_setting);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: privacySetting$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy privacySetting = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$privacySetting$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_privacy_setting);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: devPassword$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy devPassword = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$devPassword$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return ConfigUtils.readStringConfig("online_dev_password", "");
        }
    });

    /* JADX INFO: renamed from: tvCollect$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvCollect = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$tvCollect$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_collect);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvShare$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvShare = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$tvShare$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_share);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llInfoList$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llInfoList = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$llInfoList$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LinearLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_info_list);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (LinearLayout) viewFindViewById;
        }
    });

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
    }

    public final ConstraintLayout getClUserInfo() {
        return (ConstraintLayout) this.clUserInfo.getValue();
    }

    public final SettingsItemView getStudentAuthenticateView() {
        return (SettingsItemView) this.studentAuthenticateView.getValue();
    }

    public final SettingsItemView getMyCampusView() {
        return (SettingsItemView) this.myCampusView.getValue();
    }

    public final SettingsItemView getPhoneNumberView() {
        return (SettingsItemView) this.phoneNumberView.getValue();
    }

    public final SettingsItemView getTaobaoBindView() {
        return (SettingsItemView) this.taobaoBindView.getValue();
    }

    public final SettingsItemView getAlipayBindView() {
        return (SettingsItemView) this.alipayBindView.getValue();
    }

    public final SettingsItemView getCleanCacheView() {
        return (SettingsItemView) this.cleanCacheView.getValue();
    }

    public final SettingsItemView getScoringView() {
        return (SettingsItemView) this.scoringView.getValue();
    }

    public final SettingsItemView getCheckUpdateView() {
        return (SettingsItemView) this.checkUpdateView.getValue();
    }

    public final SettingsItemView getAboutAppView() {
        return (SettingsItemView) this.aboutAppView.getValue();
    }

    public final SettingsItemView getAccountCancelView() {
        return (SettingsItemView) this.accountCancelView.getValue();
    }

    private final SettingsViewModel getSettingViewModel() {
        return (SettingsViewModel) this.settingViewModel.getValue();
    }

    public final TextView getLogoutView() {
        return (TextView) this.logoutView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getIvAvatar() {
        return (ImageView) this.ivAvatar.getValue();
    }

    public final TextView getTvUserName() {
        return (TextView) this.tvUserName.getValue();
    }

    public final ConstraintLayout getClAlipayAccount() {
        return (ConstraintLayout) this.clAlipayAccount.getValue();
    }

    public final SettingsItemView getAccountAndSecurity() {
        return (SettingsItemView) this.accountAndSecurity.getValue();
    }

    public final SettingsItemView getPaySettings() {
        return (SettingsItemView) this.paySettings.getValue();
    }

    public final SettingsItemView getNotificationSettings() {
        return (SettingsItemView) this.notificationSettings.getValue();
    }

    public final View getPaySettingsGap() {
        return (View) this.paySettingsGap.getValue();
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    public final SettingsItemView getCommonSetting() {
        return (SettingsItemView) this.commonSetting.getValue();
    }

    public final SettingsItemView getPrivacySetting() {
        return (SettingsItemView) this.privacySetting.getValue();
    }

    public final String getDevPassword() {
        return (String) this.devPassword.getValue();
    }

    public final TextView getTvCollect() {
        return (TextView) this.tvCollect.getValue();
    }

    public final TextView getTvShare() {
        return (TextView) this.tvShare.getValue();
    }

    public final LinearLayout getLlInfoList() {
        return (LinearLayout) this.llInfoList.getValue();
    }

    /* JADX INFO: compiled from: SettingsActivity.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/SettingsActivity$Companion;", "", "()V", "DEFAULT_CLICK_COUNT", "", "TAG", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) SettingsActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_settings;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initUserInfo();
        toStudentAuthenticate();
        initMyCampus();
        toAccountAndSecurity();
        toPaySettings();
        toNotificationSettings();
        toEditUserInfo();
        doBindTaobao();
        doBindAlipay();
        doUpdate();
        doCleanCache();
        doAbout();
        doScore();
        deactivateAccount();
        doLogout();
        onTitleClick();
        toCommonSetting();
        toPrivacySetting();
        getTitleBar().setOnTitleClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.initView$lambda$0(this.f$0, view);
            }
        });
        initProtocolDisplay();
    }

    public static final void initView$lambda$0(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onTitleClick();
    }

    public final void initMyCampus() {
        updateCampusInfo();
        getMyCampusView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.initMyCampus$lambda$1(this.f$0, view);
            }
        });
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(CampusInfo.class), this, null, false, new Observer() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda14
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SettingsActivity.initMyCampus$lambda$2(this.f$0, (CampusInfo) obj);
            }
        }, 6, null);
    }

    public static final void initMyCampus$lambda$1(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DRouter.build("/school/choose").start(this$0);
    }

    public static final void initMyCampus$lambda$2(SettingsActivity this$0, CampusInfo campusInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateCampusInfo();
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.SettingsActivity$updateCampusInfo$1 */
    /* JADX INFO: compiled from: SettingsActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.SettingsActivity$updateCampusInfo$1", m86453f = "SettingsActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C226871(Continuation<? super C226871> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SettingsActivity.this.new C226871(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CampusInfo currentCampus = SchoolUtils.INSTANCE.getCurrentCampus();
            if (currentCampus != null) {
                SettingsItemView myCampusView = SettingsActivity.this.getMyCampusView();
                String campusName = currentCampus.getCampusName();
                if (campusName == null) {
                    campusName = Resource.getString(R$string.there_ara_no_campus);
                }
                myCampusView.setRightContent(campusName);
            } else {
                SettingsActivity.this.getMyCampusView().setRightContent(Resource.getString(R$string.there_ara_no_campus));
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateCampusInfo() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C226871(null), 2, (Object) null);
    }

    public final void toCommonSetting() {
        getCommonSetting().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toCommonSetting$lambda$4$lambda$3(this.f$0, view);
            }
        });
    }

    public static final void toCommonSetting$lambda$4$lambda$3(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommonSettingActivity.INSTANCE.start(this$0);
    }

    public final void toPrivacySetting() {
        getPrivacySetting().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toPrivacySetting$lambda$6$lambda$5(this.f$0, view);
            }
        });
    }

    public static final void toPrivacySetting$lambda$6$lambda$5(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PrivacySettingActivity.INSTANCE.start(this$0);
    }

    public final void toNotificationSettings() {
        getNotificationSettings().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toNotificationSettings$lambda$7(this.f$0, view);
            }
        });
    }

    public static final void toNotificationSettings$lambda$7(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DRouter.build("/notification/settings").start(this$0);
    }

    public static final void initUserInfo$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void initUserInfo() {
        LiveData<UserInfo> userLiveData = UserCenter.INSTANCE.getUserLiveData();
        final Function1<UserInfo, Unit> function1 = new Function1<UserInfo, Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity.initUserInfo.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserInfo userInfo) {
                invoke2(userInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable UserInfo userInfo) {
                String string;
                String string2;
                String string3;
                if (userInfo != null) {
                    SettingsActivity settingsActivity = SettingsActivity.this;
                    String avatarUrl = userInfo.getAvatarUrl();
                    if (avatarUrl != null) {
                        ImageViewExtensionsKt.load(settingsActivity.getIvAvatar(), avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                    TextView tvUserName = settingsActivity.getTvUserName();
                    String campusNickName = userInfo.getCampusNickName();
                    if (campusNickName == null) {
                        campusNickName = userInfo.getMidNickName();
                    }
                    tvUserName.setText(campusNickName);
                    String phone = userInfo.getPhone();
                    if (phone != null) {
                        settingsActivity.getPhoneNumberView().setRightContent(phone);
                    }
                    settingsActivity.isTaobaoBind = Boolean.valueOf(userInfo.getTaobaoInfo() != null);
                    Boolean bool = settingsActivity.isTaobaoBind;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        SettingsItemView taobaoBindView = settingsActivity.getTaobaoBindView();
                        TaobaoInfo taobaoInfo = userInfo.getTaobaoInfo();
                        String taoBaoNickName = taobaoInfo != null ? taobaoInfo.getTaoBaoNickName() : null;
                        if (taoBaoNickName == null || taoBaoNickName.length() == 0) {
                            string3 = settingsActivity.getResources().getString(com.tmall.campus.profile.R$string.already_bind);
                        } else {
                            TaobaoInfo taobaoInfo2 = userInfo.getTaobaoInfo();
                            settingsActivity.taoBaoNickName = taobaoInfo2 != null ? taobaoInfo2.getTaoBaoNickName() : null;
                            TaobaoInfo taobaoInfo3 = userInfo.getTaobaoInfo();
                            if (taobaoInfo3 == null || (string3 = taobaoInfo3.getTaoBaoNickName()) == null) {
                                string3 = settingsActivity.getResources().getString(com.tmall.campus.profile.R$string.already_bind);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            }
                        }
                        Intrinsics.checkNotNull(string3);
                        taobaoBindView.setRightContent(string3);
                    } else {
                        settingsActivity.getTaobaoBindView().setRightContent(Resource.getString(com.tmall.campus.profile.R$string.alipay_not_bind));
                        settingsActivity.getTaobaoBindView().setRightColor(R$color.color_999999);
                        ViewExtensionsKt.gone(settingsActivity.getClAlipayAccount());
                    }
                    settingsActivity.getTaobaoBindView().setRightArrowVisible(userInfo.getTaobaoInfo() == null);
                    settingsActivity.isAliPayBind = Boolean.valueOf(userInfo.getAliPayInfo() != null);
                    if (!Intrinsics.areEqual(settingsActivity.isTaobaoBind, bool2) || !Intrinsics.areEqual(settingsActivity.isAliPayBind, bool2)) {
                        settingsActivity.getAlipayBindView().setRightContent(Resource.getString(com.tmall.campus.profile.R$string.alipay_not_bind));
                        settingsActivity.getAlipayBindView().setRightColor(R$color.color_999999);
                    } else {
                        SettingsItemView alipayBindView = settingsActivity.getAlipayBindView();
                        AliPayInfo aliPayInfo = userInfo.getAliPayInfo();
                        String aliPayAccount = aliPayInfo != null ? aliPayInfo.getAliPayAccount() : null;
                        if (aliPayAccount == null || aliPayAccount.length() == 0) {
                            string2 = settingsActivity.getResources().getString(com.tmall.campus.profile.R$string.already_bind);
                        } else {
                            AliPayInfo aliPayInfo2 = userInfo.getAliPayInfo();
                            if (aliPayInfo2 == null || (string2 = aliPayInfo2.getAliPayAccount()) == null) {
                                string2 = settingsActivity.getResources().getString(com.tmall.campus.profile.R$string.already_bind);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            }
                        }
                        Intrinsics.checkNotNull(string2);
                        alipayBindView.setRightContent(string2);
                    }
                    settingsActivity.getAlipayBindView().setRightArrowVisible(userInfo.getAliPayInfo() == null);
                    if (userInfo.getStudentAuth() == null) {
                        SettingsItemView studentAuthenticateView = settingsActivity.getStudentAuthenticateView();
                        String string4 = settingsActivity.getResources().getString(com.tmall.campus.profile.R$string.authenticate_unknown_status);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        studentAuthenticateView.setRightContent(string4);
                        settingsActivity.getStudentAuthenticateView().setRightArrowVisible(false);
                        return;
                    }
                    UserInfo.StudentAuth studentAuth = userInfo.getStudentAuth();
                    if (studentAuth != null) {
                        SettingsItemView studentAuthenticateView2 = settingsActivity.getStudentAuthenticateView();
                        String authStatus = studentAuth.getAuthStatus();
                        AuthStatus authStatus2 = AuthStatus.UNDER_REVIEW;
                        studentAuthenticateView2.setRightArrowVisible(!Intrinsics.areEqual(authStatus, authStatus2.getValue()));
                        settingsActivity.getStudentAuthenticateView().setClickable(true ^ Intrinsics.areEqual(studentAuth.getAuthStatus(), authStatus2.getValue()));
                        SettingsItemView studentAuthenticateView3 = settingsActivity.getStudentAuthenticateView();
                        String authStatus3 = studentAuth.getAuthStatus();
                        if (Intrinsics.areEqual(authStatus3, AuthStatus.AUTHENTICATED.getValue())) {
                            UserInfo.StudentAuth studentAuth2 = userInfo.getStudentAuth();
                            if (studentAuth2 == null || (string = studentAuth2.getCampusName()) == null) {
                                string = "";
                            }
                        } else if (Intrinsics.areEqual(authStatus3, AuthStatus.NOT_AUTHENTICATE.getValue())) {
                            string = studentAuthenticateView3.getResources().getString(com.tmall.campus.profile.R$string.to_authenticate);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (Intrinsics.areEqual(authStatus3, authStatus2.getValue())) {
                            string = studentAuthenticateView3.getResources().getString(com.tmall.campus.profile.R$string.under_review);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = studentAuthenticateView3.getResources().getString(com.tmall.campus.profile.R$string.modify_authentication_info);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        studentAuthenticateView3.setRightContent(string);
                    }
                }
            }
        };
        userLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda15
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SettingsActivity.initUserInfo$lambda$8(function1, obj);
            }
        });
    }

    public final void toEditUserInfo() {
        ViewExtensionsKt.setOnThrottleClickListener(getClUserInfo(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity.toEditUserInfo.1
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
                RouterExtensionsKt.openWebViewUrl((Activity) SettingsActivity.this, LocalUrlConfig.INSTANCE.getSTUDENT_EDIT_INFO_URL());
            }
        });
    }

    public final void toStudentAuthenticate() {
        getStudentAuthenticateView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toStudentAuthenticate$lambda$9(this.f$0, view);
            }
        });
    }

    public static final void toStudentAuthenticate$lambda$9(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RouterExtensionsKt.openWebViewUrl((Activity) this$0, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
    }

    public final void toAccountAndSecurity() {
        getAccountAndSecurity().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toAccountAndSecurity$lambda$10(this.f$0, view);
            }
        });
    }

    public static final void toAccountAndSecurity$lambda$10(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RouterExtensionsKt.openWebViewUrl((Activity) this$0, LocalUrlConfig.INSTANCE.getACCOUNT_AND_SECURITY_URL());
    }

    public final void toPaySettings() {
        ViewExtensionsKt.visible(getPaySettingsGap());
        ViewExtensionsKt.visible(getPaySettings());
        getPaySettings().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toPaySettings$lambda$11(this.f$0, view);
            }
        });
    }

    public static final void toPaySettings$lambda$11(SettingsActivity this$0, View view) {
        String stringConfig;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (AppInfo.INSTANCE.isDebug()) {
            stringConfig = ConfigUtils.readStringConfig("pay_settings_url_pre", "");
        } else {
            stringConfig = ConfigUtils.readStringConfig("pay_settings_url", "");
        }
        RouterExtensionsKt.openWebViewUrl((Activity) this$0, stringConfig);
    }

    public final void doBindTaobao() {
        getTaobaoBindView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doBindTaobao$lambda$12(this.f$0, view);
            }
        });
    }

    public static final void doBindTaobao$lambda$12(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.isTaobaoBind, Boolean.TRUE)) {
            return;
        }
        this$0.bindTaobaoWithoutMeasure();
    }

    public final void doBindAlipay() {
        getAlipayBindView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doBindAlipay$lambda$13(this.f$0, view);
            }
        });
    }

    public static final void doBindAlipay$lambda$13(SettingsActivity this$0, View view) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(this$0.isAliPayBind, Boolean.TRUE)) {
            return;
        }
        String string = Resource.getString(com.tmall.campus.profile.R$string.alipay_content);
        String str2 = this$0.taoBaoNickName;
        if (str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(string, Arrays.copyOf(new Object[]{this$0.taoBaoNickName}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(string, Arrays.copyOf(new Object[]{this$0.getResources().getString(com.tmall.campus.profile.R$string.already_bind)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        this$0.showAlipayDialog(str);
    }

    public final void showAlipayDialog(String content) {
        AlipayDialog alipayDialogNewInstance = AlipayDialog.INSTANCE.newInstance(null, content, Resource.getString(com.tmall.campus.profile.R$string.alipay_i_see), null);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        alipayDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void bindTaobaoWithoutMeasure() {
        UserCenter.INSTANCE.bindTaoBao(this, new Function2<Integer, String, Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity.bindTaobaoWithoutMeasure.1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, @Nullable String str) {
                Log.d("SettingsActivity", "bindTaobaoWithoutMeasure: " + i);
            }
        });
    }

    public final void doUpdate() {
        final SettingsItemView checkUpdateView = getCheckUpdateView();
        LiveData<String> appVersion = getSettingViewModel().getAppVersion();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$doUpdate$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                this.this$0.versionName = str;
                checkUpdateView.setRightContent(checkUpdateView.getResources().getString(com.tmall.campus.profile.R$string.version_tag) + str);
            }
        };
        appVersion.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SettingsActivity.doUpdate$lambda$16$lambda$14(function1, obj);
            }
        });
        checkUpdateView.setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doUpdate$lambda$16$lambda$15(this.f$0, view);
            }
        });
    }

    public static final void doUpdate$lambda$16$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void doUpdate$lambda$16$lambda$15(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getSettingViewModel().checkUpdate();
    }

    public final void doCleanCache() {
        final SettingsItemView cleanCacheView = getCleanCacheView();
        cleanCacheView.setRightContent(FileUtils.INSTANCE.getCacheDirSizeStr());
        cleanCacheView.setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doCleanCache$lambda$18$lambda$17(this.f$0, cleanCacheView, view);
            }
        });
    }

    public static final void doCleanCache$lambda$18$lambda$17(SettingsActivity this$0, SettingsItemView this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        String cacheDirSizeStr = FileUtils.INSTANCE.getCacheDirSizeStr();
        this$0.cacheSize = cacheDirSizeStr;
        if (Intrinsics.areEqual(cacheDirSizeStr, this_run.getResources().getString(com.tmall.campus.profile.R$string.zero_bytes_cache))) {
            String string = this_run.getResources().getString(com.tmall.campus.profile.R$string.no_cache_to_clean);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
        } else {
            Job job = this$0.cleanJob;
            if (job == null || (job != null && job.isCompleted())) {
                this$0.cleanJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) null, (CoroutineStart) null, (Function2) new SettingsActivity$doCleanCache$1$1$1(this_run, this$0, null), 3, (Object) null);
            }
        }
    }

    public final void doAbout() {
        getAboutAppView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doAbout$lambda$20$lambda$19(this.f$0, view);
            }
        });
    }

    public static final void doAbout$lambda$20$lambda$19(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RouterExtensionsKt.openWebViewUrl((Activity) this$0, LocalUrlConfig.INSTANCE.getABOUT_APP_URL());
    }

    public final void doScore() {
        getScoringView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doScore$lambda$22$lambda$21(view);
            }
        });
    }

    public static final void doScore$lambda$22$lambda$21(View view) {
        DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, null, null, 3, null);
    }

    public final void doLogout() {
        getLogoutView().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.doLogout$lambda$23(this.f$0, view);
            }
        });
    }

    public static final void doLogout$lambda$23(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new SettingsActivity$doLogout$1$1(this$0, null), 2, (Object) null);
    }

    public final void deactivateAccount() {
        getAccountCancelView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.SettingsActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.deactivateAccount$lambda$24(this.f$0, view);
            }
        });
    }

    public static final void deactivateAccount$lambda$24(SettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new SettingsActivity$deactivateAccount$1$1(this$0, null), 2, (Object) null);
    }

    public final void onTitleClick() {
        AppInfo appInfo = AppInfo.INSTANCE;
        if (appInfo.isDebug()) {
            return;
        }
        int i = this.clickCount + 1;
        this.clickCount = i;
        if (i == 4) {
            if (appInfo.getOnlineDevEnable()) {
                appInfo.setOnlineDevEnable(false);
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.profile.R$string.online_dev_disable_tip), 0, 2, null);
            } else {
                InputOnlinePswdDialog inputOnlinePswdDialog = new InputOnlinePswdDialog();
                inputOnlinePswdDialog.setOnDismissListener(new Function1<String, Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$onTitleClick$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (Intrinsics.areEqual(it, this.this$0.getDevPassword())) {
                            AppInfo.INSTANCE.setOnlineDevEnable(true);
                            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.profile.R$string.online_dev_enable_tip), 0, 2, null);
                        }
                    }
                });
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                inputOnlinePswdDialog.show(supportFragmentManager, (String) null);
            }
            this.clickCount = 0;
        }
    }

    public final void initProtocolDisplay() {
        if (ConfigUtils.readBoolConfig("dual_protocol_enable", false)) {
            ViewExtensionsKt.visible(getLlInfoList());
            final String stringConfig = ConfigUtils.readStringConfig("collection_protocol_url", "");
            final String stringConfig2 = ConfigUtils.readStringConfig("share_protocol_url", "");
            ViewExtensionsKt.setOnThrottleClickListener(getTvCollect(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity.initProtocolDisplay.1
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
                    if (!StringsKt__StringsJVMKt.isBlank(stringConfig)) {
                        RouterExtensionsKt.openWebViewUrl((Activity) this, stringConfig);
                    }
                }
            });
            ViewExtensionsKt.setOnThrottleClickListener(getTvShare(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity.initProtocolDisplay.2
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
                    if (!StringsKt__StringsJVMKt.isBlank(stringConfig2)) {
                        RouterExtensionsKt.openWebViewUrl((Activity) this, stringConfig2);
                    }
                }
            });
            return;
        }
        ViewExtensionsKt.gone(getLlInfoList());
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_Setting";
    }
}
