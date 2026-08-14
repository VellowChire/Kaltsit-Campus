package com.tmall.campus.bill.home;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.google.android.material.badge.BadgeDrawable;
import com.luck.picture.lib.entity.LocalMedia;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.tao.log.TLogConstant;
import com.tmall.campus.asr.nui.CampusASRResult;
import com.tmall.campus.bill.R$drawable;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.bean.AssetOverview;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.bill.bean.BillParams;
import com.tmall.campus.bill.bean.BillSourceType;
import com.tmall.campus.bill.bean.BudgetSummary;
import com.tmall.campus.bill.bean.DailyBillGroup;
import com.tmall.campus.bill.bean.HomeSummaryResponse;
import com.tmall.campus.bill.dialog.BillDetailDialog;
import com.tmall.campus.bill.dialog.BillResultDialog;
import com.tmall.campus.bill.dialog.MonthPickerDialog;
import com.tmall.campus.bill.home.adapter.RecentBillAdapter;
import com.tmall.campus.bill.manual.ManualBillActivity;
import com.tmall.campus.bill.widget.BudgetProgressView;
import com.tmall.campus.bill.widget.VoiceInputView;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import com.tmall.campus.p1499ui.widget.FixedSmartRefreshLayout;
import com.tmall.campus.p1499ui.widget.LoadingPopup;
import com.tmall.campus.p1499ui.widget.PostRefreshHeader;
import com.tmall.campus.p1499ui.widget.dialog.InputConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.route.LocalUrls;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.intercepter.LocalLoginInterceptor;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillHomeActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {LocalLoginInterceptor.class}, path = "/ai/bookkeeping")
@Metadata(m86442d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ~2\u00020\u0001:\u0001~B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u001c2\u0006\u0010P\u001a\u00020\u0018H\u0002J\u0010\u0010Q\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020NH\u0002J\b\u0010U\u001a\u00020\nH\u0002J\b\u0010V\u001a\u00020\u0018H\u0016J\b\u0010W\u001a\u00020\nH\u0016J \u0010X\u001a\u00020N2\u0006\u0010O\u001a\u00020\u001c2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020ZH\u0002J\b\u0010\\\u001a\u00020NH\u0016J\b\u0010]\u001a\u00020NH\u0002J\b\u0010^\u001a\u00020NH\u0016J\b\u0010_\u001a\u00020NH\u0002J\b\u0010`\u001a\u00020NH\u0002J\b\u0010a\u001a\u00020NH\u0002J\"\u0010b\u001a\u00020N2\u0006\u0010c\u001a\u00020\u00182\u0006\u0010d\u001a\u00020\u00182\b\u0010e\u001a\u0004\u0018\u00010fH\u0014J\b\u0010g\u001a\u00020NH\u0002J\b\u0010h\u001a\u00020NH\u0002J\b\u0010i\u001a\u00020NH\u0002J\b\u0010j\u001a\u00020NH\u0002J\b\u0010k\u001a\u00020NH\u0002J\b\u0010l\u001a\u00020NH\u0002J\b\u0010m\u001a\u00020NH\u0003J\b\u0010n\u001a\u00020NH\u0002J\u0010\u0010o\u001a\u00020N2\u0006\u0010p\u001a\u00020qH\u0002J \u0010r\u001a\u00020N2\u0016\u0010s\u001a\u0012\u0012\u0004\u0012\u00020q0tj\b\u0012\u0004\u0012\u00020q`uH\u0002J\b\u0010v\u001a\u00020NH\u0003J\b\u0010w\u001a\u00020NH\u0002J\b\u0010x\u001a\u00020NH\u0016J\b\u0010y\u001a\u00020NH\u0002J\b\u0010z\u001a\u00020NH\u0002J\u0010\u0010{\u001a\u00020N2\u0006\u0010|\u001a\u00020\nH\u0002J\b\u0010}\u001a\u00020NH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b-\u0010.R\u000e\u00100\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u007f"}, m86443d2 = {"Lcom/tmall/campus/bill/home/BillHomeActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "amountFormat", "Ljava/text/DecimalFormat;", "billDetailDialog", "Lcom/tmall/campus/bill/dialog/BillDetailDialog;", "billResultDialog", "Lcom/tmall/campus/bill/dialog/BillResultDialog;", "currentInputSource", "", "etBillInput", "Landroid/widget/EditText;", "flVoiceButton", "Landroid/widget/FrameLayout;", "guideBottomMargins", "", "guideButtonPositions", "", "", "[[F", "guideImages", "guideOverlay", "guideStep", "", "hasModifiedInDialog", "", "ivEyeToggle", "Landroid/widget/ImageView;", "ivMonthNext", "ivMonthPrev", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "getKeyboardHelper", "()Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "keyboardHelper$delegate", "Lkotlin/Lazy;", "layoutBudgetSet", "Landroid/view/View;", "layoutBudgetUnset", "layoutRecentBills", "llPhotoEntry", "Landroid/widget/LinearLayout;", "loadingPopup", "Lcom/tmall/campus/ui/widget/LoadingPopup;", "getLoadingPopup", "()Lcom/tmall/campus/ui/widget/LoadingPopup;", "loadingPopup$delegate", "pendingEditPosition", "progressBudget", "Lcom/tmall/campus/bill/widget/BudgetProgressView;", "recentAdapter", "Lcom/tmall/campus/bill/home/adapter/RecentBillAdapter;", "refreshLayout", "Lcom/tmall/campus/ui/widget/FixedSmartRefreshLayout;", "rvRecentBills", "Landroidx/recyclerview/widget/RecyclerView;", "scrollView", "Landroidx/core/widget/NestedScrollView;", "switchAutoBill", "Landroid/widget/Switch;", "tvBalanceAmount", "Landroid/widget/TextView;", "tvBudgetPercentage", "tvBudgetValue", "tvConsumedAmount", "tvDailyAvg", "tvExpenseAmount", "tvExpenseSymbol", "tvIncomeAmount", "tvMonth", "tvRemainingAmount", "tvRemainingDaily", "viewModel", "Lcom/tmall/campus/bill/home/BillHomeViewModel;", "voiceInputView", "Lcom/tmall/campus/bill/widget/VoiceInputView;", "applyGuideLayout", "", "ivGuide", "step", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "finishGuide", "getDateParam", "getLayoutId", "getTrackPageName", "handleGuideTouch", "xRatio", "", "yRatio", WeexContainerFragment.KEY_INIT_DATA, "initRefreshLayout", "initView", "navigateNextMonth", "navigatePrevMonth", "observeData", "onActivityResult", "requestCode", Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "onBillDetailClick", "onManualEntryClick", "onPhotoClick", "onRecordClick", "onSetBudgetClick", "onStatisticsClick", "setupVoiceInput", "showAutoBillHelpDialog", "showBillDetailDialog", "item", "Lcom/tmall/campus/bill/bean/BillItem;", "showBillResultDialog", "items", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "showGuideIfNeeded", "showMonthPicker", "startWork", "stopRefresh", "trackRecordComplete", "updateMonthArrows", "monthStr", "updateSummaryUI", "Companion", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BillHomeActivity extends BaseActivity {

    @Nullable
    public BillDetailDialog billDetailDialog;

    @Nullable
    public BillResultDialog billResultDialog;

    @Nullable
    public String currentInputSource;
    public EditText etBillInput;
    public FrameLayout flVoiceButton;

    @Nullable
    public FrameLayout guideOverlay;
    public int guideStep;
    public boolean hasModifiedInDialog;
    public ImageView ivEyeToggle;
    public ImageView ivMonthNext;
    public ImageView ivMonthPrev;
    public View layoutBudgetSet;
    public FrameLayout layoutBudgetUnset;
    public FrameLayout layoutRecentBills;
    public LinearLayout llPhotoEntry;
    public BudgetProgressView progressBudget;
    public RecentBillAdapter recentAdapter;
    public FixedSmartRefreshLayout refreshLayout;
    public RecyclerView rvRecentBills;
    public NestedScrollView scrollView;
    public Switch switchAutoBill;
    public TextView tvBalanceAmount;
    public TextView tvBudgetPercentage;
    public TextView tvBudgetValue;
    public TextView tvConsumedAmount;
    public TextView tvDailyAvg;
    public TextView tvExpenseAmount;
    public TextView tvExpenseSymbol;
    public TextView tvIncomeAmount;
    public TextView tvMonth;
    public TextView tvRemainingAmount;
    public TextView tvRemainingDaily;
    public BillHomeViewModel viewModel;
    public VoiceInputView voiceInputView;

    @NotNull
    public final DecimalFormat amountFormat = new DecimalFormat("#,##0.00");

    /* JADX INFO: renamed from: keyboardHelper$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy keyboardHelper = LazyKt__LazyJVMKt.lazy(new Function0<SoftKeyBoardHelper>() { // from class: com.tmall.campus.bill.home.BillHomeActivity$keyboardHelper$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SoftKeyBoardHelper invoke() {
            return new SoftKeyBoardHelper(this.this$0);
        }
    });

    /* JADX INFO: renamed from: loadingPopup$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy loadingPopup = LazyKt__LazyJVMKt.lazy(new Function0<LoadingPopup>() { // from class: com.tmall.campus.bill.home.BillHomeActivity$loadingPopup$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LoadingPopup invoke() {
            return new LoadingPopup();
        }
    });

    @NotNull
    public final int[] guideImages = {R$drawable.bg_guide_1, R$drawable.bg_guide_2, R$drawable.bg_guide_3};

    @NotNull
    public final int[] guideBottomMargins = {32, 21, 0};

    @NotNull
    public final float[][] guideButtonPositions = {new float[]{0.317f, 0.425f, 0.638f, 0.425f}, new float[]{0.338f, 0.133f, 0.623f, 0.133f}, new float[]{-1.0f, -1.0f, 0.637f, 0.085f}};
    public int pendingEditPosition = -1;

    public final SoftKeyBoardHelper getKeyboardHelper() {
        return (SoftKeyBoardHelper) this.keyboardHelper.getValue();
    }

    public final LoadingPopup getLoadingPopup() {
        return (LoadingPopup) this.loadingPopup.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_bill_home;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.viewModel = (BillHomeViewModel) new ViewModelProvider(this).get(BillHomeViewModel.class);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.tv_month);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvMonth = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_expense_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvExpenseAmount = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_income_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvIncomeAmount = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.tv_balance_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvBalanceAmount = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.layout_budget_set);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.layoutBudgetSet = viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.layout_budget_unset);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.layoutBudgetUnset = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_budget_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvBudgetValue = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.tv_budget_percentage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvBudgetPercentage = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.progress_budget);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.progressBudget = (BudgetProgressView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.tv_consumed_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvConsumedAmount = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.tv_remaining_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvRemainingAmount = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.tv_daily_avg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.tvDailyAvg = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.tv_remaining_daily);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.tvRemainingDaily = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.rv_recent_bills);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.rvRecentBills = (RecyclerView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.layout_recent_bills);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.layoutRecentBills = (FrameLayout) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.et_bill_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.etBillInput = (EditText) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.ll_photo_entry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.llPhotoEntry = (LinearLayout) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.scroll_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.scrollView = (NestedScrollView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R$id.voice_input_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.voiceInputView = (VoiceInputView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R$id.fl_voice_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.flVoiceButton = (FrameLayout) viewFindViewById20;
        View viewFindViewById21 = findViewById(R$id.switch_auto_bill);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.switchAutoBill = (Switch) viewFindViewById21;
        View viewFindViewById22 = findViewById(R$id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "findViewById(...)");
        this.refreshLayout = (FixedSmartRefreshLayout) viewFindViewById22;
        View viewFindViewById23 = findViewById(R$id.iv_eye_toggle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById23, "findViewById(...)");
        this.ivEyeToggle = (ImageView) viewFindViewById23;
        View viewFindViewById24 = findViewById(R$id.tv_expense_symbol);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById24, "findViewById(...)");
        this.tvExpenseSymbol = (TextView) viewFindViewById24;
        View viewFindViewById25 = findViewById(R$id.iv_month_prev);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById25, "findViewById(...)");
        this.ivMonthPrev = (ImageView) viewFindViewById25;
        View viewFindViewById26 = findViewById(R$id.iv_month_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById26, "findViewById(...)");
        this.ivMonthNext = (ImageView) viewFindViewById26;
        RecentBillAdapter recentBillAdapter = new RecentBillAdapter();
        this.recentAdapter = recentBillAdapter;
        recentBillAdapter.setOnItemClickListener(new Function1<BillItem, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillItem billItem) {
                invoke2(billItem);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BillItem billItem) {
                Intrinsics.checkNotNullParameter(billItem, "billItem");
                BillHomeActivity.this.showBillDetailDialog(billItem);
            }
        });
        RecyclerView recyclerView = this.rvRecentBills;
        ImageView imageView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBills");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.rvRecentBills;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvRecentBills");
            recyclerView2 = null;
        }
        RecentBillAdapter recentBillAdapter2 = this.recentAdapter;
        if (recentBillAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentAdapter");
            recentBillAdapter2 = null;
        }
        recyclerView2.setAdapter(recentBillAdapter2);
        View viewFindViewById27 = findViewById(R$id.ll_month_selector);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById27, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById27, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.2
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
                BillHomeActivity.this.showMonthPicker();
            }
        });
        View viewFindViewById28 = findViewById(R$id.iv_month_prev);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById28, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById28, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.3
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
                BillHomeActivity.this.navigatePrevMonth();
            }
        });
        View viewFindViewById29 = findViewById(R$id.iv_month_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById29, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById29, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.4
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
                BillHomeActivity.this.navigateNextMonth();
            }
        });
        View viewFindViewById30 = findViewById(R$id.ll_statistics);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById30, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById30, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.5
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
                BillHomeActivity.this.onStatisticsClick();
            }
        });
        View viewFindViewById31 = findViewById(R$id.iv_expense_decoration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById31, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById31, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.6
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
                BillHomeActivity.this.onBillDetailClick();
            }
        });
        View viewFindViewById32 = findViewById(R$id.tv_go_set_budget);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById32, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById32, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.7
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
                BillHomeActivity.this.onSetBudgetClick();
            }
        });
        View viewFindViewById33 = findViewById(R$id.ll_budget_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById33, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById33, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.8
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
                BillHomeActivity.this.onSetBudgetClick();
            }
        });
        View viewFindViewById34 = findViewById(R$id.ll_manual_entry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById34, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById34, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.9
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
                BillHomeActivity.this.onManualEntryClick();
            }
        });
        final TextView textView = (TextView) findViewById(R$id.btn_record);
        Intrinsics.checkNotNull(textView);
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.10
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
                BillHomeActivity.this.onRecordClick();
            }
        });
        LinearLayout linearLayout = this.llPhotoEntry;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llPhotoEntry");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.11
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
                BillHomeActivity.this.onPhotoClick();
            }
        });
        View viewFindViewById35 = findViewById(R$id.tv_auto_bill);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById35, "findViewById(...)");
        ViewExtensionsKt.setOnThrottleClickListener(viewFindViewById35, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.12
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
                BillHomeActivity.this.showAutoBillHelpDialog();
            }
        });
        Switch r1 = this.switchAutoBill;
        if (r1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchAutoBill");
            r1 = null;
        }
        r1.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillHomeActivity.initView$lambda$0(this.f$0, view);
            }
        });
        ImageView imageView2 = this.ivEyeToggle;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEyeToggle");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.14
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
                BillHomeViewModel billHomeViewModel = BillHomeActivity.this.viewModel;
                if (billHomeViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    billHomeViewModel = null;
                }
                billHomeViewModel.toggleAmountVisible();
            }
        });
        initRefreshLayout();
        getKeyboardHelper().setListener(new SoftKeyBoardHelper.OnSoftKeyBoardChangeListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity.initView.15
            @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int height) {
            }

            @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int height) {
                int height2 = BillHomeActivity.this.getWindow().getDecorView().getHeight();
                int[] iArr = new int[2];
                textView.getLocationOnScreen(iArr);
                int height3 = iArr[1] + textView.getHeight();
                int i = height2 - height;
                if (height3 > i) {
                    NestedScrollView nestedScrollView = BillHomeActivity.this.scrollView;
                    if (nestedScrollView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                        nestedScrollView = null;
                    }
                    nestedScrollView.scrollBy(0, height3 - i);
                }
            }
        });
        setupVoiceInput();
        FixedPAGView fixedPAGView = (FixedPAGView) findViewById(R$id.pag_voice_logo);
        fixedPAGView.setPath("assets://pag/ai_logo_small.pag");
        fixedPAGView.setRepeatCount(-1);
        Intrinsics.checkNotNull(fixedPAGView);
        PAGViewExtensionsKt.safePlay(fixedPAGView);
        observeData();
    }

    public static final void initView$lambda$0(BillHomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Switch r5 = this$0.switchAutoBill;
        BillHomeViewModel billHomeViewModel = null;
        if (r5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchAutoBill");
            r5 = null;
        }
        Logger.INSTANCE.viewClick("page_ai_bookkeeping", BlockEnum.AUTO_BOOKKEEPING_SWITCH.getBlock(), TuplesKt.m86450to("switch_status", r5.isChecked() ? DAttrConstant.VIEW_EVENT_FLAG : TLogConstant.TLOG_MODULE_OFF));
        BillHomeViewModel billHomeViewModel2 = this$0.viewModel;
        if (billHomeViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            billHomeViewModel = billHomeViewModel2;
        }
        billHomeViewModel.toggleAutoBill();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        BillHomeViewModel billHomeViewModel = this.viewModel;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        billHomeViewModel.loadData();
        showGuideIfNeeded();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void showGuideIfNeeded() {
        if (((Boolean) KVPreferences.INSTANCE.get("bill_guide_shown", Boolean.FALSE)).booleanValue()) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.guide_overlay);
        this.guideOverlay = frameLayout;
        final ImageView imageView = (ImageView) findViewById(R$id.iv_guide);
        frameLayout.setVisibility(0);
        frameLayout.setClickable(true);
        Intrinsics.checkNotNull(imageView);
        applyGuideLayout(imageView, 0);
        imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BillHomeActivity.showGuideIfNeeded$lambda$2(this.f$0, imageView, view, motionEvent);
            }
        });
    }

    public static final boolean showGuideIfNeeded$lambda$2(BillHomeActivity this$0, ImageView imageView, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            float x = motionEvent.getX() / view.getWidth();
            float y = motionEvent.getY() / view.getHeight();
            Intrinsics.checkNotNull(imageView);
            this$0.handleGuideTouch(imageView, x, y);
        }
        return true;
    }

    public final void applyGuideLayout(ImageView ivGuide, int step) {
        Integer orNull = ArraysKt___ArraysKt.getOrNull(this.guideBottomMargins, step);
        if (orNull != null) {
            int iIntValue = orNull.intValue();
            Integer orNull2 = ArraysKt___ArraysKt.getOrNull(this.guideImages, step);
            if (orNull2 != null) {
                int iIntValue2 = orNull2.intValue();
                float f = getResources().getDisplayMetrics().density;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                if (step == 0) {
                    layoutParams.gravity = BadgeDrawable.BOTTOM_START;
                    layoutParams.setMarginStart((int) (24 * f));
                } else {
                    layoutParams.gravity = 81;
                }
                layoutParams.bottomMargin = (int) (iIntValue * f);
                ivGuide.setLayoutParams(layoutParams);
                ivGuide.setImageResource(iIntValue2);
            }
        }
    }

    public final void handleGuideTouch(ImageView ivGuide, float xRatio, float yRatio) {
        float[] fArr = (float[]) ArraysKt___ArraysKt.getOrNull(this.guideButtonPositions, this.guideStep);
        if (fArr == null) {
            return;
        }
        float f = fArr[2];
        float f2 = fArr[3];
        if (Math.abs(xRatio - f) <= 0.16f && Math.abs(yRatio - f2) <= 0.05f) {
            int i = this.guideStep + 1;
            this.guideStep = i;
            if (i >= this.guideImages.length) {
                finishGuide();
                return;
            } else {
                applyGuideLayout(ivGuide, i);
                return;
            }
        }
        float f3 = fArr[0];
        float f4 = fArr[1];
        if (f3 < 0.0f || Math.abs(xRatio - f3) > 0.16f || Math.abs(yRatio - f4) > 0.05f) {
            return;
        }
        finishGuide();
    }

    public final void finishGuide() {
        FrameLayout frameLayout = this.guideOverlay;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        this.guideOverlay = null;
        KVPreferences.INSTANCE.put("bill_guide_shown", Boolean.TRUE);
    }

    public static final void observeData$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeData() {
        BillHomeViewModel billHomeViewModel = this.viewModel;
        BillHomeViewModel billHomeViewModel2 = null;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        MutableLiveData<String> currentMonth = billHomeViewModel.getCurrentMonth();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.1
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
                TextView textView = BillHomeActivity.this.tvMonth;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvMonth");
                    textView = null;
                }
                textView.setText(str);
                BillHomeActivity billHomeActivity = BillHomeActivity.this;
                Intrinsics.checkNotNull(str);
                billHomeActivity.updateMonthArrows(str);
            }
        };
        currentMonth.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$3(function1, obj);
            }
        });
        BillHomeViewModel billHomeViewModel3 = this.viewModel;
        if (billHomeViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel3 = null;
        }
        MutableLiveData<Unit> loadComplete = billHomeViewModel3.getLoadComplete();
        final Function1<Unit, Unit> function12 = new Function1<Unit, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit unit) {
                BillHomeActivity.this.stopRefresh();
            }
        };
        loadComplete.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$4(function12, obj);
            }
        });
        BillHomeViewModel billHomeViewModel4 = this.viewModel;
        if (billHomeViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel4 = null;
        }
        MutableLiveData<HomeSummaryResponse> homeSummary = billHomeViewModel4.getHomeSummary();
        final Function1<HomeSummaryResponse, Unit> function13 = new Function1<HomeSummaryResponse, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HomeSummaryResponse homeSummaryResponse) {
                invoke2(homeSummaryResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HomeSummaryResponse homeSummaryResponse) {
                BillHomeActivity.this.updateSummaryUI();
            }
        };
        homeSummary.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$5(function13, obj);
            }
        });
        BillHomeViewModel billHomeViewModel5 = this.viewModel;
        if (billHomeViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel5 = null;
        }
        MutableLiveData<Boolean> amountVisible = billHomeViewModel5.getAmountVisible();
        final Function1<Boolean, Unit> function14 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                ImageView imageView = BillHomeActivity.this.ivEyeToggle;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEyeToggle");
                    imageView = null;
                }
                Intrinsics.checkNotNull(bool);
                imageView.setImageResource(bool.booleanValue() ? R$drawable.ic_bill_eye_open : R$drawable.ic_bill_eye_close);
                BillHomeActivity.this.updateSummaryUI();
            }
        };
        amountVisible.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$6(function14, obj);
            }
        });
        BillHomeViewModel billHomeViewModel6 = this.viewModel;
        if (billHomeViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel6 = null;
        }
        MutableLiveData<List<BillItem>> parseResult = billHomeViewModel6.getParseResult();
        final Function1<List<? extends BillItem>, Unit> function15 = new Function1<List<? extends BillItem>, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends BillItem> list) {
                invoke2((List<BillItem>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable List<BillItem> list) {
                if (list == null) {
                    return;
                }
                BillHomeViewModel billHomeViewModel7 = BillHomeActivity.this.viewModel;
                if (billHomeViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    billHomeViewModel7 = null;
                }
                billHomeViewModel7.clearParseResult();
                if (!list.isEmpty()) {
                    BillHomeActivity.this.showBillResultDialog(new ArrayList(list));
                    return;
                }
                String string = BillHomeActivity.this.getString(R$string.bill_parse_empty);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
            }
        };
        parseResult.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$7(function15, obj);
            }
        });
        BillHomeViewModel billHomeViewModel7 = this.viewModel;
        if (billHomeViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel7 = null;
        }
        MutableLiveData<Boolean> loading = billHomeViewModel7.getLoading();
        final Function1<Boolean, Unit> function16 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    BillHomeActivity.this.getLoadingPopup().showLoading(BillHomeActivity.this, true);
                } else {
                    BillHomeActivity.this.getLoadingPopup().hideLoading();
                }
            }
        };
        loading.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$8(function16, obj);
            }
        });
        BillHomeViewModel billHomeViewModel8 = this.viewModel;
        if (billHomeViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel8 = null;
        }
        MutableLiveData<Boolean> billSaved = billHomeViewModel8.getBillSaved();
        final Function1<Boolean, Unit> function17 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Boolean bool) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    BillHomeViewModel billHomeViewModel9 = BillHomeActivity.this.viewModel;
                    if (billHomeViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        billHomeViewModel9 = null;
                    }
                    billHomeViewModel9.clearBillSaved();
                    EditText editText = BillHomeActivity.this.etBillInput;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etBillInput");
                        editText = null;
                    }
                    editText.setText("");
                    BillResultDialog billResultDialog = BillHomeActivity.this.billResultDialog;
                    if (billResultDialog != null) {
                        billResultDialog.dismiss();
                    }
                    String string = BillHomeActivity.this.getString(R$string.bill_save_success);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ToastUtils.showToast$default(string, 0, 2, null);
                }
            }
        };
        billSaved.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$9(function17, obj);
            }
        });
        BillHomeViewModel billHomeViewModel9 = this.viewModel;
        if (billHomeViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel9 = null;
        }
        MutableLiveData<Boolean> billDeleted = billHomeViewModel9.getBillDeleted();
        final Function1<Boolean, Unit> function18 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Boolean bool) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    BillHomeViewModel billHomeViewModel10 = BillHomeActivity.this.viewModel;
                    if (billHomeViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        billHomeViewModel10 = null;
                    }
                    billHomeViewModel10.clearBillDeleted();
                    BillDetailDialog billDetailDialog = BillHomeActivity.this.billDetailDialog;
                    if (billDetailDialog != null) {
                        billDetailDialog.dismiss();
                    }
                }
            }
        };
        billDeleted.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$10(function18, obj);
            }
        });
        BillHomeViewModel billHomeViewModel10 = this.viewModel;
        if (billHomeViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            billHomeViewModel2 = billHomeViewModel10;
        }
        MutableLiveData<Boolean> autoBillEnabled = billHomeViewModel2.getAutoBillEnabled();
        final Function1<Boolean, Unit> function19 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.observeData.9
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Switch r0 = BillHomeActivity.this.switchAutoBill;
                if (r0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchAutoBill");
                    r0 = null;
                }
                Intrinsics.checkNotNull(bool);
                r0.setChecked(bool.booleanValue());
            }
        };
        autoBillEnabled.observe(this, new Observer() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillHomeActivity.observeData$lambda$11(function19, obj);
            }
        });
    }

    public static final void observeData$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeData$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSummaryUI() {
        String str;
        String string;
        String string2;
        String str2;
        String string3;
        String string4;
        String string5;
        Double balance;
        Double totalIncome;
        Double totalExpense;
        BillHomeViewModel billHomeViewModel = this.viewModel;
        RecentBillAdapter recentBillAdapter = null;
        FrameLayout frameLayout = null;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        HomeSummaryResponse value = billHomeViewModel.getHomeSummary().getValue();
        if (value == null) {
            return;
        }
        BillHomeViewModel billHomeViewModel2 = this.viewModel;
        if (billHomeViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel2 = null;
        }
        Boolean value2 = billHomeViewModel2.getAmountVisible().getValue();
        if (value2 == null) {
            value2 = Boolean.TRUE;
        }
        boolean zBooleanValue = value2.booleanValue();
        AssetOverview assetOverview = value.getAssetOverview();
        TextView textView = this.tvExpenseSymbol;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpenseSymbol");
            textView = null;
        }
        textView.setVisibility(zBooleanValue ? 0 : 8);
        TextView textView2 = this.tvExpenseAmount;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvExpenseAmount");
            textView2 = null;
        }
        String string6 = "****";
        if (zBooleanValue) {
            str = this.amountFormat.format((assetOverview == null || (totalExpense = assetOverview.getTotalExpense()) == null) ? 0.0d : totalExpense.doubleValue());
        } else {
            str = "****";
        }
        textView2.setText(str);
        TextView textView3 = this.tvIncomeAmount;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvIncomeAmount");
            textView3 = null;
        }
        if (zBooleanValue) {
            StringBuilder sb = new StringBuilder();
            sb.append((char) 165);
            sb.append(this.amountFormat.format((assetOverview == null || (totalIncome = assetOverview.getTotalIncome()) == null) ? 0.0d : totalIncome.doubleValue()));
            string = sb.toString();
        } else {
            string = "****";
        }
        textView3.setText(string);
        TextView textView4 = this.tvBalanceAmount;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBalanceAmount");
            textView4 = null;
        }
        if (zBooleanValue) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append((char) 165);
            sb2.append(this.amountFormat.format((assetOverview == null || (balance = assetOverview.getBalance()) == null) ? 0.0d : balance.doubleValue()));
            string2 = sb2.toString();
        } else {
            string2 = "****";
        }
        textView4.setText(string2);
        BudgetSummary budgetSummary = value.getBudgetSummary();
        if (budgetSummary == null) {
            View view = this.layoutBudgetSet;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBudgetSet");
                view = null;
            }
            view.setVisibility(8);
            FrameLayout frameLayout2 = this.layoutBudgetUnset;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutBudgetUnset");
                frameLayout2 = null;
            }
            frameLayout2.setVisibility(0);
        } else {
            Double amount = budgetSummary.getAmount();
            if ((amount != null ? amount.doubleValue() : 0.0d) > 0.0d) {
                View view2 = this.layoutBudgetSet;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutBudgetSet");
                    view2 = null;
                }
                view2.setVisibility(0);
                FrameLayout frameLayout3 = this.layoutBudgetUnset;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutBudgetUnset");
                    frameLayout3 = null;
                }
                frameLayout3.setVisibility(8);
                TextView textView5 = this.tvBudgetValue;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBudgetValue");
                    textView5 = null;
                }
                if (zBooleanValue) {
                    DecimalFormat decimalFormat = this.amountFormat;
                    Double amount2 = budgetSummary.getAmount();
                    str2 = decimalFormat.format(amount2 != null ? amount2.doubleValue() : 0.0d);
                } else {
                    str2 = "****";
                }
                textView5.setText(str2);
                TextView textView6 = this.tvBudgetPercentage;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBudgetPercentage");
                    textView6 = null;
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(budgetSummary.getPercentage());
                sb3.append('%');
                textView6.setText(sb3.toString());
                TextView textView7 = this.tvBudgetPercentage;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBudgetPercentage");
                    textView7 = null;
                }
                textView7.setTextColor(Color.parseColor(budgetSummary.getPercentage() >= 100 ? "#FF0000" : "#191919"));
                BudgetProgressView budgetProgressView = this.progressBudget;
                if (budgetProgressView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBudget");
                    budgetProgressView = null;
                }
                budgetProgressView.setProgress(budgetSummary.getPercentage());
                TextView textView8 = this.tvConsumedAmount;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvConsumedAmount");
                    textView8 = null;
                }
                if (zBooleanValue) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append((char) 165);
                    DecimalFormat decimalFormat2 = this.amountFormat;
                    Double spent = budgetSummary.getSpent();
                    sb4.append(decimalFormat2.format(spent != null ? spent.doubleValue() : 0.0d));
                    string3 = sb4.toString();
                } else {
                    string3 = "****";
                }
                textView8.setText(string3);
                TextView textView9 = this.tvRemainingAmount;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRemainingAmount");
                    textView9 = null;
                }
                if (zBooleanValue) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append((char) 165);
                    DecimalFormat decimalFormat3 = this.amountFormat;
                    Double remaining = budgetSummary.getRemaining();
                    sb5.append(decimalFormat3.format(remaining != null ? remaining.doubleValue() : 0.0d));
                    string4 = sb5.toString();
                } else {
                    string4 = "****";
                }
                textView9.setText(string4);
                TextView textView10 = this.tvDailyAvg;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDailyAvg");
                    textView10 = null;
                }
                if (zBooleanValue) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append((char) 165);
                    DecimalFormat decimalFormat4 = this.amountFormat;
                    Double dailyAvg = budgetSummary.getDailyAvg();
                    sb6.append(decimalFormat4.format(dailyAvg != null ? dailyAvg.doubleValue() : 0.0d));
                    string5 = sb6.toString();
                } else {
                    string5 = "****";
                }
                textView10.setText(string5);
                TextView textView11 = this.tvRemainingDaily;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRemainingDaily");
                    textView11 = null;
                }
                if (zBooleanValue) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append((char) 165);
                    DecimalFormat decimalFormat5 = this.amountFormat;
                    Double dailyRemaining = budgetSummary.getDailyRemaining();
                    sb7.append(decimalFormat5.format(dailyRemaining != null ? dailyRemaining.doubleValue() : 0.0d));
                    string6 = sb7.toString();
                }
                textView11.setText(string6);
            }
        }
        List<DailyBillGroup> recentBills = value.getRecentBills();
        if (recentBills == null) {
            recentBills = CollectionsKt__CollectionsKt.emptyList();
        }
        if (recentBills.isEmpty()) {
            FrameLayout frameLayout4 = this.layoutRecentBills;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutRecentBills");
            } else {
                frameLayout = frameLayout4;
            }
            frameLayout.setVisibility(8);
            return;
        }
        FrameLayout frameLayout5 = this.layoutRecentBills;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutRecentBills");
            frameLayout5 = null;
        }
        frameLayout5.setVisibility(0);
        RecentBillAdapter recentBillAdapter2 = this.recentAdapter;
        if (recentBillAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentAdapter");
        } else {
            recentBillAdapter = recentBillAdapter2;
        }
        recentBillAdapter.submitList(recentBills);
    }

    public final void showMonthPicker() {
        Integer intOrNull;
        Integer intOrNull2;
        BillHomeViewModel billHomeViewModel = this.viewModel;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        String value = billHomeViewModel.getCurrentMonth().getValue();
        if (value == null) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{"-"}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return;
        }
        int iIntValue = intOrNull.intValue();
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) == null) {
            return;
        }
        int iIntValue2 = intOrNull2.intValue();
        MonthPickerDialog monthPickerDialogNewInstance = MonthPickerDialog.INSTANCE.newInstance();
        monthPickerDialogNewInstance.setSelectedDate(iIntValue, iIntValue2);
        monthPickerDialogNewInstance.setOnMonthSelectedListener(new MonthPickerDialog.OnMonthSelectedListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity.showMonthPicker.1
            @Override // com.tmall.campus.bill.dialog.MonthPickerDialog.OnMonthSelectedListener
            public void onMonthSelected(int year, int month) {
                BillHomeViewModel billHomeViewModel2 = BillHomeActivity.this.viewModel;
                if (billHomeViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    billHomeViewModel2 = null;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format("%d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(year), Integer.valueOf(month)}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                billHomeViewModel2.setMonth(str3);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        monthPickerDialogNewInstance.show(supportFragmentManager, "month_picker");
    }

    public final void navigatePrevMonth() {
        Integer intOrNull;
        Integer intOrNull2;
        BillHomeViewModel billHomeViewModel = this.viewModel;
        BillHomeViewModel billHomeViewModel2 = null;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        String value = billHomeViewModel.getCurrentMonth().getValue();
        if (value == null) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{"-"}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return;
        }
        int iIntValue = intOrNull.intValue();
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) == null) {
            return;
        }
        int iIntValue2 = intOrNull2.intValue();
        Calendar calendar = Calendar.getInstance();
        calendar.set(iIntValue, iIntValue2 - 1, 1);
        calendar.add(2, -1);
        if (calendar.get(1) >= 2025) {
            if (calendar.get(1) != 2025 || calendar.get(2) + 1 >= 1) {
                BillHomeViewModel billHomeViewModel3 = this.viewModel;
                if (billHomeViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    billHomeViewModel2 = billHomeViewModel3;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format("%d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1)}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                billHomeViewModel2.setMonth(str3);
            }
        }
    }

    public final void navigateNextMonth() {
        Integer intOrNull;
        Integer intOrNull2;
        BillHomeViewModel billHomeViewModel = this.viewModel;
        BillHomeViewModel billHomeViewModel2 = null;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        String value = billHomeViewModel.getCurrentMonth().getValue();
        if (value == null) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{"-"}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return;
        }
        int iIntValue = intOrNull.intValue();
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) == null) {
            return;
        }
        int iIntValue2 = intOrNull2.intValue();
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(iIntValue, iIntValue2 - 1, 1);
        calendar2.add(2, 1);
        if (calendar2.get(1) <= calendar.get(1)) {
            if (calendar2.get(1) != calendar.get(1) || calendar2.get(2) <= calendar.get(2)) {
                BillHomeViewModel billHomeViewModel3 = this.viewModel;
                if (billHomeViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    billHomeViewModel2 = billHomeViewModel3;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format("%d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar2.get(1)), Integer.valueOf(calendar2.get(2) + 1)}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                billHomeViewModel2.setMonth(str3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopRefresh() {
        FixedSmartRefreshLayout fixedSmartRefreshLayout = this.refreshLayout;
        FixedSmartRefreshLayout fixedSmartRefreshLayout2 = null;
        if (fixedSmartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            fixedSmartRefreshLayout = null;
        }
        if (fixedSmartRefreshLayout.isRefreshing()) {
            FixedSmartRefreshLayout fixedSmartRefreshLayout3 = this.refreshLayout;
            if (fixedSmartRefreshLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            } else {
                fixedSmartRefreshLayout2 = fixedSmartRefreshLayout3;
            }
            fixedSmartRefreshLayout2.finishRefresh();
        }
    }

    public final void initRefreshLayout() {
        PostRefreshHeader postRefreshHeader = new PostRefreshHeader(this);
        FixedSmartRefreshLayout fixedSmartRefreshLayout = this.refreshLayout;
        FixedSmartRefreshLayout fixedSmartRefreshLayout2 = null;
        if (fixedSmartRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            fixedSmartRefreshLayout = null;
        }
        fixedSmartRefreshLayout.setRefreshHeader(postRefreshHeader);
        FixedSmartRefreshLayout fixedSmartRefreshLayout3 = this.refreshLayout;
        if (fixedSmartRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            fixedSmartRefreshLayout3 = null;
        }
        fixedSmartRefreshLayout3.setEnableLoadMore(false);
        FixedSmartRefreshLayout fixedSmartRefreshLayout4 = this.refreshLayout;
        if (fixedSmartRefreshLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        } else {
            fixedSmartRefreshLayout2 = fixedSmartRefreshLayout4;
        }
        fixedSmartRefreshLayout2.setOnRefreshListener(new OnRefreshListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda2
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                BillHomeActivity.initRefreshLayout$lambda$12(this.f$0, refreshLayout);
            }
        });
    }

    public static final void initRefreshLayout$lambda$12(BillHomeActivity this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        BillHomeViewModel billHomeViewModel = this$0.viewModel;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        billHomeViewModel.loadData();
    }

    public final void updateMonthArrows(String monthStr) {
        Integer intOrNull;
        Integer intOrNull2;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) monthStr, new String[]{"-"}, false, 0, 6, (Object) null);
        boolean z = false;
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
            return;
        }
        int iIntValue = intOrNull.intValue();
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) == null) {
            return;
        }
        int iIntValue2 = intOrNull2.intValue();
        Calendar calendar = Calendar.getInstance();
        boolean z2 = iIntValue == 2025 && iIntValue2 == 1;
        ImageView imageView = this.ivMonthPrev;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMonthPrev");
            imageView = null;
        }
        imageView.setImageResource(z2 ? R$drawable.ic_bill_month_prev_dis : R$drawable.ic_bill_month_prev);
        if (iIntValue == calendar.get(1) && iIntValue2 == calendar.get(2) + 1) {
            z = true;
        }
        ImageView imageView3 = this.ivMonthNext;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMonthNext");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setImageResource(z ? R$drawable.ic_bill_month_next_dis : R$drawable.ic_bill_month_next);
    }

    public final String getDateParam() {
        BillHomeViewModel billHomeViewModel = this.viewModel;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        String value = billHomeViewModel.getCurrentMonth().getValue();
        return value == null ? "" : StringsKt__StringsJVMKt.replace$default(value, "-", "", false, 4, (Object) null);
    }

    public final void onBillDetailClick() {
        RouterExtensionsKt.openWebViewUrl((Activity) this, LocalUrls.INSTANCE.getBillDetailUrl(getDateParam()));
    }

    public final void onStatisticsClick() {
        Logger.viewClick$default(Logger.INSTANCE, "page_ai_bookkeeping", BlockEnum.BOOKKEEPING_STATS.getBlock(), null, 4, null);
        RouterExtensionsKt.openWebViewUrl((Activity) this, LocalUrls.INSTANCE.getBillStatsUrl(getDateParam()));
    }

    public final void onSetBudgetClick() {
        BudgetSummary budgetSummary;
        Logger.viewClick$default(Logger.INSTANCE, "page_ai_bookkeeping", BlockEnum.BUDGET_ENTRANCE.getBlock(), null, 4, null);
        BillHomeViewModel billHomeViewModel = this.viewModel;
        String str = null;
        if (billHomeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            billHomeViewModel = null;
        }
        HomeSummaryResponse value = billHomeViewModel.getHomeSummary().getValue();
        Double amount = (value == null || (budgetSummary = value.getBudgetSummary()) == null) ? null : budgetSummary.getAmount();
        if (amount != null && amount.doubleValue() > 0.0d) {
            str = new DecimalFormat("#.##").format(amount.doubleValue());
        }
        InputConfirmDialog onInputConfirmListener = InputConfirmDialog.Companion.newInstance$default(InputConfirmDialog.INSTANCE, getString(R$string.bill_budget_title), getString(R$string.bill_budget_hint), str, 8194, null, null, 48, null).setOnInputConfirmListener(new Function1<String, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.onSetBudgetClick.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(text);
                BillHomeViewModel billHomeViewModel2 = null;
                if (doubleOrNull != null && doubleOrNull.doubleValue() > 0.0d) {
                    BillHomeViewModel billHomeViewModel3 = BillHomeActivity.this.viewModel;
                    if (billHomeViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        billHomeViewModel2 = billHomeViewModel3;
                    }
                    billHomeViewModel2.setBudget(doubleOrNull.doubleValue());
                    return;
                }
                String string = BillHomeActivity.this.getString(R$string.bill_budget_hint);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onInputConfirmListener.show(supportFragmentManager, "budget_edit");
    }

    public final void onManualEntryClick() {
        Intent intent = new Intent(this, (Class<?>) ManualBillActivity.class);
        intent.putExtra("bill_params", new BillParams(BillSourceType.CREATE.getValue(), null, 2, null));
        startActivityForResult(intent, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        int i;
        BillResultDialog billResultDialog;
        super.onActivityResult(requestCode, resultCode, data);
        BillHomeViewModel billHomeViewModel = null;
        BillHomeViewModel billHomeViewModel2 = null;
        if (requestCode == 1) {
            if (resultCode != -1) {
                return;
            }
            Serializable serializableExtra = data != null ? data.getSerializableExtra("bill_params") : null;
            BillParams billParams = serializableExtra instanceof BillParams ? (BillParams) serializableExtra : null;
            BillItem item = billParams != null ? billParams.getItem() : null;
            if (item != null && (i = this.pendingEditPosition) >= 0 && (billResultDialog = this.billResultDialog) != null) {
                billResultDialog.updateItem(i, item);
            }
            this.pendingEditPosition = -1;
            return;
        }
        if (requestCode == 2) {
            if (resultCode != -1) {
                return;
            }
            Logger.INSTANCE.viewClick("page_ai_bookkeeping", BlockEnum.MANUAL_RECORD.getBlock(), TuplesKt.m86450to("record_type", BillItem.SOURCE_MANUAL));
            BillHomeViewModel billHomeViewModel3 = this.viewModel;
            if (billHomeViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                billHomeViewModel2 = billHomeViewModel3;
            }
            billHomeViewModel2.loadData();
            return;
        }
        if (requestCode != 3) {
            return;
        }
        BillDetailDialog billDetailDialog = this.billDetailDialog;
        if (billDetailDialog != null) {
            billDetailDialog.dismiss();
        }
        BillHomeViewModel billHomeViewModel4 = this.viewModel;
        if (billHomeViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            billHomeViewModel = billHomeViewModel4;
        }
        billHomeViewModel.loadData();
    }

    public final void onRecordClick() {
        String string;
        EditText editText = this.etBillInput;
        BillHomeViewModel billHomeViewModel = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etBillInput");
            editText = null;
        }
        Editable text = editText.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt__StringsKt.trim((CharSequence) string).toString();
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() == 0) {
            String string3 = getString(R$string.bill_input_empty);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ToastUtils.showToast$default(string3, 0, 2, null);
        } else {
            this.currentInputSource = "ai";
            BillHomeViewModel billHomeViewModel2 = this.viewModel;
            if (billHomeViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                billHomeViewModel = billHomeViewModel2;
            }
            billHomeViewModel.parseBillByText(string2);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setupVoiceInput() {
        VoiceInputView voiceInputView = this.voiceInputView;
        FrameLayout frameLayout = null;
        if (voiceInputView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceInputView");
            voiceInputView = null;
        }
        voiceInputView.setOnRecordResult(new Function1<CampusASRResult, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.setupVoiceInput.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CampusASRResult campusASRResult) {
                invoke2(campusASRResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CampusASRResult result) {
                String text;
                Intrinsics.checkNotNullParameter(result, "result");
                BillHomeViewModel billHomeViewModel = null;
                if (result.isSuccess() && (text = result.getText()) != null && !StringsKt__StringsJVMKt.isBlank(text)) {
                    BillHomeActivity.this.currentInputSource = "voice";
                    BillHomeViewModel billHomeViewModel2 = BillHomeActivity.this.viewModel;
                    if (billHomeViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        billHomeViewModel = billHomeViewModel2;
                    }
                    String text2 = result.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    billHomeViewModel.parseBillByText(text2);
                    return;
                }
                String string = BillHomeActivity.this.getString(R$string.bill_voice_fail);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
            }
        });
        FrameLayout frameLayout2 = this.flVoiceButton;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flVoiceButton");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BillHomeActivity.setupVoiceInput$lambda$13(this.f$0, view, motionEvent);
            }
        });
    }

    public static final boolean setupVoiceInput$lambda$13(BillHomeActivity this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int action = motionEvent.getAction();
        VoiceInputView voiceInputView = null;
        if (action != 0) {
            if (action != 1 && action != 2 && action != 3) {
                return false;
            }
            VoiceInputView voiceInputView2 = this$0.voiceInputView;
            if (voiceInputView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceInputView");
            } else {
                voiceInputView = voiceInputView2;
            }
            Intrinsics.checkNotNull(motionEvent);
            voiceInputView.handleTouchEvent(motionEvent);
            return true;
        }
        VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
        VoiceInputView voiceInputView3 = this$0.voiceInputView;
        if (voiceInputView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceInputView");
            voiceInputView3 = null;
        }
        voiceInputView3.show();
        VoiceInputView voiceInputView4 = this$0.voiceInputView;
        if (voiceInputView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceInputView");
        } else {
            voiceInputView = voiceInputView4;
        }
        Intrinsics.checkNotNull(motionEvent);
        voiceInputView.handleTouchEvent(motionEvent);
        return true;
    }

    public final void onPhotoClick() {
        this.currentInputSource = "photo";
        PhotoSelector.INSTANCE.openCameraAndGallery(this, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 2) != 0 ? 3 : 1, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 4) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 8) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 16) != 0 ? 30 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 32) != 0 ? 314572800L : 0L, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 64) != 0, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 128) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 256) != 0 ? null : null, (MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500 & 512) == 0 ? new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.bill.home.BillHomeActivity.onPhotoClick.1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(PhotoSelector.INSTANCE.getRealAbsolutePath(BillHomeActivity.this, result), 0);
                if (str == null) {
                    return;
                }
                BillHomeViewModel billHomeViewModel = BillHomeActivity.this.viewModel;
                if (billHomeViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    billHomeViewModel = null;
                }
                billHomeViewModel.uploadAndParseBill(str);
            }
        } : null);
    }

    public final void showAutoBillHelpDialog() {
        NormalConfirmDialog.Companion companion = NormalConfirmDialog.INSTANCE;
        String string = getString(R$string.bill_auto_bill);
        String string2 = getString(R$string.bill_auto_bill_tip);
        String string3 = getString(com.tmall.campus.p1499ui.R$string.real_education_known);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        NormalConfirmDialog normalConfirmDialogNewInstance = companion.newInstance(string, string2, string3, "");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, "auto_bill_help");
    }

    public final void showBillDetailDialog(BillItem item) {
        BillDetailDialog billDetailDialogNewInstance = BillDetailDialog.INSTANCE.newInstance(item);
        billDetailDialogNewInstance.setOnEditListener(new Function1<BillItem, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.showBillDetailDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillItem billItem) {
                invoke2(billItem);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BillItem billItem) {
                Intrinsics.checkNotNullParameter(billItem, "billItem");
                Intent intent = new Intent(BillHomeActivity.this, (Class<?>) ManualBillActivity.class);
                intent.putExtra("bill_params", new BillParams(BillSourceType.EDIT.getValue(), billItem));
                BillHomeActivity.this.startActivityForResult(intent, 3);
            }
        });
        billDetailDialogNewInstance.setOnDeleteListener(new Function1<BillItem, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.showBillDetailDialog.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillItem billItem) {
                invoke2(billItem);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BillItem billItem) {
                Intrinsics.checkNotNullParameter(billItem, "billItem");
                Long id = billItem.getId();
                if (id != null) {
                    BillHomeActivity billHomeActivity = BillHomeActivity.this;
                    long jLongValue = id.longValue();
                    BillHomeViewModel billHomeViewModel = billHomeActivity.viewModel;
                    if (billHomeViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        billHomeViewModel = null;
                    }
                    billHomeViewModel.deleteBill(jLongValue);
                }
            }
        });
        this.billDetailDialog = billDetailDialogNewInstance;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        billDetailDialogNewInstance.show(supportFragmentManager, "bill_detail");
    }

    public final void showBillResultDialog(ArrayList<BillItem> items) {
        this.hasModifiedInDialog = false;
        String str = this.currentInputSource;
        if (Intrinsics.areEqual(str, "voice")) {
            Logger.customEvent$default(Logger.INSTANCE, BlockEnum.VOICE_INPUT_START.getBlock(), "page_ai_bookkeeping", null, 4, null);
        } else if (Intrinsics.areEqual(str, "photo")) {
            Logger.customEvent$default(Logger.INSTANCE, BlockEnum.PHOTO_INPUT_START.getBlock(), "page_ai_bookkeeping", null, 4, null);
        }
        BillResultDialog billResultDialogNewInstance = BillResultDialog.INSTANCE.newInstance(items);
        billResultDialogNewInstance.setOnConfirmListener(new Function1<List<? extends BillItem>, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.showBillResultDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends BillItem> list) {
                invoke2((List<BillItem>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<BillItem> confirmedItems) {
                Intrinsics.checkNotNullParameter(confirmedItems, "confirmedItems");
                BillHomeActivity.this.trackRecordComplete();
                BillHomeViewModel billHomeViewModel = BillHomeActivity.this.viewModel;
                if (billHomeViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    billHomeViewModel = null;
                }
                billHomeViewModel.addBillsAndRefresh(confirmedItems);
            }
        });
        billResultDialogNewInstance.setOnDeleteListener(new Function0<Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.showBillResultDialog.2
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
                BillHomeActivity.this.hasModifiedInDialog = true;
            }
        });
        billResultDialogNewInstance.setOnEditListener(new Function2<BillItem, Integer, Unit>() { // from class: com.tmall.campus.bill.home.BillHomeActivity.showBillResultDialog.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(BillItem billItem, Integer num) {
                invoke(billItem, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull BillItem billItem, int i) {
                Intrinsics.checkNotNullParameter(billItem, "billItem");
                BillHomeActivity.this.hasModifiedInDialog = true;
                BillHomeActivity.this.pendingEditPosition = i;
                Intent intent = new Intent(BillHomeActivity.this, (Class<?>) ManualBillActivity.class);
                intent.putExtra("bill_params", new BillParams(BillSourceType.SELECT.getValue(), billItem));
                BillHomeActivity.this.startActivityForResult(intent, 1);
            }
        });
        this.billResultDialog = billResultDialogNewInstance;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        billResultDialogNewInstance.show(supportFragmentManager, "bill_result");
    }

    public final void trackRecordComplete() {
        String str = this.currentInputSource;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3112) {
                if (iHashCode != 106642994) {
                    if (iHashCode == 112386354 && str.equals("voice")) {
                        Logger logger = Logger.INSTANCE;
                        logger.viewClick("page_ai_bookkeeping", BlockEnum.VOICE_RECORD.getBlock(), TuplesKt.m86450to("record_type", "voice"));
                        if (!this.hasModifiedInDialog) {
                            Logger.customEvent$default(logger, BlockEnum.VOICE_INPUT_SUCCESS.getBlock(), "page_ai_bookkeeping", null, 4, null);
                        }
                    }
                } else if (str.equals("photo")) {
                    Logger logger2 = Logger.INSTANCE;
                    logger2.viewClick("page_ai_bookkeeping", BlockEnum.PHOTO_RECORD.getBlock(), TuplesKt.m86450to("record_type", "photo"));
                    if (!this.hasModifiedInDialog) {
                        Logger.customEvent$default(logger2, BlockEnum.PHOTO_INPUT_SUCCESS.getBlock(), "page_ai_bookkeeping", null, 4, null);
                    }
                }
            } else if (str.equals("ai")) {
                Logger.INSTANCE.viewClick("page_ai_bookkeeping", BlockEnum.AI_RECORD.getBlock(), TuplesKt.m86450to("record_type", "ai"));
            }
        }
        this.currentInputSource = null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (getKeyboardHelper().isShouldHideKeyboard(currentFocus, ev)) {
                getKeyboardHelper().hideKeyboard(currentFocus != null ? currentFocus.getWindowToken() : null);
                if (currentFocus != null) {
                    currentFocus.clearFocus();
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_ai_bookkeeping";
    }
}
