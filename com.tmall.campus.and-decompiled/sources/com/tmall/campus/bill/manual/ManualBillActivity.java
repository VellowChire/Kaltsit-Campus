package com.tmall.campus.bill.manual;

import android.content.Intent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter4.dragswipe.QuickDragAndSwipe;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.bill.R$id;
import com.tmall.campus.bill.R$layout;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.bean.AccountCategory;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.bill.bean.BillParams;
import com.tmall.campus.bill.bean.BillSourceType;
import com.tmall.campus.bill.dialog.BillDatePickerDialog;
import com.tmall.campus.bill.dialog.InputEditContentDialog;
import com.tmall.campus.bill.manual.ManualBillViewModel;
import com.tmall.campus.bill.manual.NumericKeyboardView;
import com.tmall.campus.bill.manual.adapter.CategoryAdapter;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.dragswipe.listener.OnItemDragListener;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.route.WVCallbackManager;
import com.tmall.campus.utils.StatusBarUtil;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManualBillActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "aiBookkeeping/input")
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0011H\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u001fH\u0002J\b\u0010)\u001a\u00020\u001fH\u0016J\b\u0010*\u001a\u00020\u001fH\u0016J\b\u0010+\u001a\u00020\u001fH\u0002J\b\u0010,\u001a\u00020\u001fH\u0016J\b\u0010-\u001a\u00020\u001fH\u0002J\b\u0010.\u001a\u00020\u001fH\u0002J\b\u0010/\u001a\u00020\u001fH\u0002J\b\u00100\u001a\u00020\u001fH\u0002J\b\u00101\u001a\u00020\u001fH\u0002J\b\u00102\u001a\u00020\u001fH\u0002J\b\u00103\u001a\u00020\u001fH\u0002J\b\u00104\u001a\u00020\u001fH\u0016J\b\u00105\u001a\u00020\u001fH\u0002J\u0010\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000¨\u00069"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/ManualBillActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "categoryAdapter", "Lcom/tmall/campus/bill/manual/adapter/CategoryAdapter;", "hasAppliedBillParams", "", "indicatorExpense", "Landroid/view/View;", "indicatorIncome", "isDragging", "ivEditAmount", "Landroid/widget/ImageView;", MUSEvent.ON_KEYBOARD, "Lcom/tmall/campus/bill/manual/NumericKeyboardView;", "layoutBottomArea", "pendingBillParams", "Lcom/tmall/campus/bill/bean/BillParams;", "rvCategories", "Landroidx/recyclerview/widget/RecyclerView;", "tvAmount", "Landroid/widget/TextView;", "tvCurrency", "tvDate", "tvDescription", "tvDetailTitle", "tvTabExpense", "tvTabIncome", "viewModel", "Lcom/tmall/campus/bill/manual/ManualBillViewModel;", "applyBillParams", "", "billParams", "completeInput", "ensureDetailEntryExists", "errorResult", "getLayoutId", "", "getTrackPageName", "", "hideBottomArea", WeexContainerFragment.KEY_INIT_DATA, "initView", "observeViewModel", "onBackPressed", "setupBottomPanel", "setupCategoryList", "setupKeyboard", "setupTabClicks", "showBottomArea", "showDatePicker", "showNoteEditDialog", "startWork", "successResult", "updateTabState", "type", "Companion", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nManualBillActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualBillActivity.kt\ncom/tmall/campus/bill/manual/ManualBillActivity\n+ 2 DragSwipeExt.kt\ncom/chad/library/adapter4/dragswipe/DragSwipeExtKt\n*L\n1#1,437:1\n21#2,2:438\n41#2,2:440\n*S KotlinDebug\n*F\n+ 1 ManualBillActivity.kt\ncom/tmall/campus/bill/manual/ManualBillActivity\n*L\n178#1:438,2\n178#1:440,2\n*E\n"})
public final class ManualBillActivity extends BaseActivity {
    public CategoryAdapter categoryAdapter;
    public boolean hasAppliedBillParams;
    public View indicatorExpense;
    public View indicatorIncome;
    public boolean isDragging;
    public ImageView ivEditAmount;
    public NumericKeyboardView keyboard;
    public View layoutBottomArea;

    @Nullable
    public BillParams pendingBillParams;
    public RecyclerView rvCategories;
    public TextView tvAmount;
    public TextView tvCurrency;
    public TextView tvDate;
    public TextView tvDescription;
    public TextView tvDetailTitle;
    public TextView tvTabExpense;
    public TextView tvTabIncome;
    public ManualBillViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "bill_manual";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_manual_bill;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.viewModel = (ManualBillViewModel) new ViewModelProvider(this).get(ManualBillViewModel.class);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.tv_tab_expense);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTabExpense = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_tab_income);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTabIncome = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.indicator_expense);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.indicatorExpense = viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.indicator_income);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.indicatorIncome = viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_detail_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvDetailTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_currency);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvCurrency = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvAmount = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.tvDate = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.tvDescription = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.rv_categories);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.rvCategories = (RecyclerView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.iv_edit_amount);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.ivEditAmount = (ImageView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.keyboard);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.keyboard = (NumericKeyboardView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.layout_bottom_area);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.layoutBottomArea = viewFindViewById13;
        setupCategoryList();
        setupTabClicks();
        setupBottomPanel();
        setupKeyboard();
        observeViewModel();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        ManualBillViewModel manualBillViewModel = this.viewModel;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        manualBillViewModel.init();
        Serializable serializableExtra = getIntent().getSerializableExtra("bill_params");
        BillParams billParams = serializableExtra instanceof BillParams ? (BillParams) serializableExtra : null;
        if (billParams != null) {
            applyBillParams(billParams);
        }
    }

    public final void applyBillParams(BillParams billParams) {
        if (this.hasAppliedBillParams) {
            return;
        }
        this.pendingBillParams = billParams;
        final BillItem item = billParams.getItem();
        ManualBillViewModel manualBillViewModel = null;
        if (item != null) {
            if (Intrinsics.areEqual(item.getType(), BillItem.TYPE_EXPENSE)) {
                ManualBillViewModel manualBillViewModel2 = this.viewModel;
                if (manualBillViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel2 = null;
                }
                ManualBillViewModel.switchType$default(manualBillViewModel2, BillItem.TYPE_EXPENSE, false, 2, null);
            } else if (Intrinsics.areEqual(item.getType(), BillItem.TYPE_INCOME)) {
                ManualBillViewModel manualBillViewModel3 = this.viewModel;
                if (manualBillViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel3 = null;
                }
                ManualBillViewModel.switchType$default(manualBillViewModel3, BillItem.TYPE_INCOME, false, 2, null);
            }
            if (item.getCategoryCode() != null) {
                Observer<List<? extends AccountCategory.CategoryItem>> observer = new Observer<List<? extends AccountCategory.CategoryItem>>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$applyBillParams$categoryObserver$1
                    @Override // androidx.lifecycle.Observer
                    public /* bridge */ /* synthetic */ void onChanged(List<? extends AccountCategory.CategoryItem> list) {
                        onChanged2((List<AccountCategory.CategoryItem>) list);
                    }

                    /* JADX INFO: renamed from: onChanged, reason: avoid collision after fix types in other method */
                    public void onChanged2(@NotNull List<AccountCategory.CategoryItem> list) {
                        Intrinsics.checkNotNullParameter(list, "list");
                        BillItem billItem = item;
                        Iterator<AccountCategory.CategoryItem> it = list.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                                break;
                            } else if (Intrinsics.areEqual(it.next().getCategoryCode(), billItem.getCategoryCode())) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (i >= 0) {
                            ManualBillViewModel manualBillViewModel4 = this.this$0.viewModel;
                            ManualBillViewModel manualBillViewModel5 = null;
                            if (manualBillViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                manualBillViewModel4 = null;
                            }
                            manualBillViewModel4.selectCategory(i);
                            ManualBillViewModel manualBillViewModel6 = this.this$0.viewModel;
                            if (manualBillViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            } else {
                                manualBillViewModel5 = manualBillViewModel6;
                            }
                            manualBillViewModel5.getCategories().removeObserver(this);
                        }
                    }
                };
                ManualBillViewModel manualBillViewModel4 = this.viewModel;
                if (manualBillViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel4 = null;
                }
                manualBillViewModel4.getCategories().observe(this, observer);
            }
            if (item.getRemark() != null) {
                ensureDetailEntryExists();
                ManualBillViewModel manualBillViewModel5 = this.viewModel;
                if (manualBillViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel5 = null;
                }
                manualBillViewModel5.setCurrentDetailNote(item.getRemark());
                TextView textView = this.tvDescription;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
                    textView = null;
                }
                textView.setText(item.getRemark());
            }
            if (item.getAmount() != null && item.getAmount().doubleValue() > 0.0d) {
                ensureDetailEntryExists();
                ManualBillViewModel manualBillViewModel6 = this.viewModel;
                if (manualBillViewModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel6 = null;
                }
                manualBillViewModel6.setAmountText(item.getAmount().toString());
            }
            if (item.getBillTime() != null) {
                try {
                    Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).parse(item.getBillTime());
                    if (date != null) {
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date);
                        ManualBillViewModel manualBillViewModel7 = this.viewModel;
                        if (manualBillViewModel7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            manualBillViewModel = manualBillViewModel7;
                        }
                        manualBillViewModel.setDate(calendar.get(1), calendar.get(2), calendar.get(5));
                    }
                } catch (Exception unused) {
                }
            }
        } else if (Intrinsics.areEqual(billParams.getMode(), BillSourceType.CREATE.getValue())) {
            ManualBillViewModel manualBillViewModel8 = this.viewModel;
            if (manualBillViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                manualBillViewModel8 = null;
            }
            ManualBillViewModel.switchType$default(manualBillViewModel8, BillItem.TYPE_EXPENSE, false, 2, null);
        }
        this.hasAppliedBillParams = true;
    }

    public final void setupCategoryList() {
        this.categoryAdapter = new CategoryAdapter();
        RecyclerView recyclerView = this.rvCategories;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCategories");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        RecyclerView recyclerView3 = this.rvCategories;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCategories");
            recyclerView3 = null;
        }
        CategoryAdapter categoryAdapter = this.categoryAdapter;
        if (categoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
            categoryAdapter = null;
        }
        recyclerView3.setAdapter(categoryAdapter);
        CategoryAdapter categoryAdapter2 = this.categoryAdapter;
        if (categoryAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
            categoryAdapter2 = null;
        }
        categoryAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda9
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ManualBillActivity.setupCategoryList$lambda$0(this.f$0, baseQuickAdapter, view, i);
            }
        });
        QuickDragAndSwipe quickDragAndSwipe = new QuickDragAndSwipe();
        CategoryAdapter categoryAdapter3 = this.categoryAdapter;
        if (categoryAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
            categoryAdapter3 = null;
        }
        quickDragAndSwipe.setDataCallback(categoryAdapter3);
        quickDragAndSwipe.setDragMoveFlags(15);
        quickDragAndSwipe.setItemDragListener(new OnItemDragListener(this, this) { // from class: com.tmall.campus.bill.manual.ManualBillActivity$setupCategoryList$$inlined$setItemDragListener$1
            @Override // com.tmall.campus.p1499ui.adapter.dragswipe.listener.OnItemDragListener
            public void onItemDragStart(@Nullable RecyclerView.ViewHolder viewHolder, int pos) {
                this.this$0.isDragging = true;
                VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
            }

            @Override // com.tmall.campus.p1499ui.adapter.dragswipe.listener.OnItemDragListener
            public void onItemDragMoving(@NotNull RecyclerView.ViewHolder source, int from, @NotNull RecyclerView.ViewHolder target, int to) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                ManualBillViewModel manualBillViewModel = this.this$0.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.onCategoryMoved(from, to);
            }

            @Override // com.tmall.campus.p1499ui.adapter.dragswipe.listener.OnItemDragListener
            public void onItemDragEnd(@NotNull RecyclerView.ViewHolder viewHolder, int pos) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                ManualBillViewModel manualBillViewModel = this.this$0.viewModel;
                ManualBillViewModel manualBillViewModel2 = null;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.saveCategoryOrder();
                this.this$0.isDragging = false;
                CategoryAdapter categoryAdapter4 = this.this$0.categoryAdapter;
                if (categoryAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
                    categoryAdapter4 = null;
                }
                ManualBillViewModel manualBillViewModel3 = this.this$0.viewModel;
                if (manualBillViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    manualBillViewModel2 = manualBillViewModel3;
                }
                categoryAdapter4.submitList(manualBillViewModel2.getCategories().getValue());
            }
        });
        RecyclerView recyclerView4 = this.rvCategories;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCategories");
        } else {
            recyclerView2 = recyclerView4;
        }
        quickDragAndSwipe.attachToRecyclerView(recyclerView2);
    }

    public static final void setupCategoryList$lambda$0(ManualBillActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        ManualBillViewModel manualBillViewModel = this$0.viewModel;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        manualBillViewModel.selectCategory(i);
    }

    public final void setupTabClicks() {
        ((LinearLayout) findViewById(R$id.tab_expense)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualBillActivity.setupTabClicks$lambda$4(this.f$0, view);
            }
        });
        ((LinearLayout) findViewById(R$id.tab_income)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualBillActivity.setupTabClicks$lambda$5(this.f$0, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualBillActivity.setupTabClicks$lambda$6(this.f$0, view);
            }
        });
    }

    public static final void setupTabClicks$lambda$4(ManualBillActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ManualBillViewModel manualBillViewModel = this$0.viewModel;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        manualBillViewModel.switchType(BillItem.TYPE_EXPENSE, true);
    }

    public static final void setupTabClicks$lambda$5(ManualBillActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ManualBillViewModel manualBillViewModel = this$0.viewModel;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        manualBillViewModel.switchType(BillItem.TYPE_INCOME, true);
    }

    public static final void setupTabClicks$lambda$6(ManualBillActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.errorResult();
        this$0.finish();
    }

    public final void setupBottomPanel() {
        ((LinearLayout) findViewById(R$id.layout_date_picker)).setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualBillActivity.setupBottomPanel$lambda$7(this.f$0, view);
            }
        });
        ImageView imageView = this.ivEditAmount;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEditAmount");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ManualBillActivity.setupBottomPanel$lambda$8(this.f$0, view);
            }
        });
    }

    public static final void setupBottomPanel$lambda$7(ManualBillActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDatePicker();
    }

    public static final void setupBottomPanel$lambda$8(ManualBillActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showNoteEditDialog();
    }

    public final void showNoteEditDialog() {
        String string;
        String string2;
        InputEditContentDialog inputEditContentDialog = new InputEditContentDialog();
        TextView textView = this.tvDescription;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
            textView = null;
        }
        CharSequence text = textView.getText();
        if (text == null || (string2 = text.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
            string = "";
        }
        inputEditContentDialog.setInitialContent(string);
        inputEditContentDialog.setOnDismissListener(new Function1<String, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.showNoteEditDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                String string3 = StringsKt__StringsKt.trim((CharSequence) content).toString();
                ManualBillActivity.this.ensureDetailEntryExists();
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                TextView textView2 = null;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.setCurrentDetailNote(string3);
                TextView textView3 = ManualBillActivity.this.tvDescription;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
                } else {
                    textView2 = textView3;
                }
                textView2.setText(string3);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        inputEditContentDialog.show(supportFragmentManager, "InputEditContentDialog");
    }

    public final void setupKeyboard() {
        NumericKeyboardView numericKeyboardView = this.keyboard;
        if (numericKeyboardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MUSEvent.ON_KEYBOARD);
            numericKeyboardView = null;
        }
        numericKeyboardView.setOnKeyListener(new NumericKeyboardView.OnKeyListener() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.setupKeyboard.1
            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onNumberClick(@NotNull String number) {
                Intrinsics.checkNotNullParameter(number, "number");
                ManualBillActivity.this.ensureDetailEntryExists();
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.appendNumber(number);
            }

            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onDotClick() {
                ManualBillActivity.this.ensureDetailEntryExists();
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.appendDot();
            }

            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onDeleteClick() {
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.backspace();
            }

            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onPlusClick() {
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.appendOperator("+");
            }

            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onMinusClick() {
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.appendOperator("-");
            }

            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onConfirmClick() {
                ManualBillActivity.this.completeInput();
            }

            @Override // com.tmall.campus.bill.manual.NumericKeyboardView.OnKeyListener
            public void onClearClick() {
                ManualBillViewModel manualBillViewModel = ManualBillActivity.this.viewModel;
                if (manualBillViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel = null;
                }
                manualBillViewModel.clearAmount();
            }
        });
    }

    public final void ensureDetailEntryExists() {
        ManualBillViewModel manualBillViewModel = this.viewModel;
        ManualBillViewModel manualBillViewModel2 = null;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        List<ManualBillViewModel.DetailEntry> value = manualBillViewModel.getDetailItems().getValue();
        ManualBillViewModel manualBillViewModel3 = this.viewModel;
        if (manualBillViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel3 = null;
        }
        Integer value2 = manualBillViewModel3.getCurrentDetailIndex().getValue();
        if (value2 == null) {
            value2 = -1;
        }
        int iIntValue = value2.intValue();
        List<ManualBillViewModel.DetailEntry> list = value;
        if (list == null || list.isEmpty() || iIntValue < 0) {
            ManualBillViewModel manualBillViewModel4 = this.viewModel;
            if (manualBillViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                manualBillViewModel2 = manualBillViewModel4;
            }
            manualBillViewModel2.addNewDetail();
        }
    }

    private final void observeViewModel() {
        ManualBillViewModel manualBillViewModel = this.viewModel;
        ManualBillViewModel manualBillViewModel2 = null;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        MutableLiveData<String> selectedType = manualBillViewModel.getSelectedType();
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.1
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
                ManualBillActivity manualBillActivity = ManualBillActivity.this;
                Intrinsics.checkNotNull(str);
                manualBillActivity.updateTabState(str);
                ManualBillActivity.this.hideBottomArea();
            }
        };
        selectedType.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$9(function1, obj);
            }
        });
        ManualBillViewModel manualBillViewModel3 = this.viewModel;
        if (manualBillViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel3 = null;
        }
        MutableLiveData<List<AccountCategory.CategoryItem>> categories = manualBillViewModel3.getCategories();
        final Function1<List<AccountCategory.CategoryItem>, Unit> function12 = new Function1<List<AccountCategory.CategoryItem>, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AccountCategory.CategoryItem> list) {
                invoke2(list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AccountCategory.CategoryItem> list) {
                if (ManualBillActivity.this.isDragging) {
                    return;
                }
                CategoryAdapter categoryAdapter = ManualBillActivity.this.categoryAdapter;
                CategoryAdapter categoryAdapter2 = null;
                if (categoryAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
                    categoryAdapter = null;
                }
                ManualBillViewModel manualBillViewModel4 = ManualBillActivity.this.viewModel;
                if (manualBillViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel4 = null;
                }
                String value = manualBillViewModel4.getSelectedType().getValue();
                if (value == null) {
                    value = BillItem.TYPE_EXPENSE;
                }
                categoryAdapter.setCategoryType(value);
                CategoryAdapter categoryAdapter3 = ManualBillActivity.this.categoryAdapter;
                if (categoryAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
                } else {
                    categoryAdapter2 = categoryAdapter3;
                }
                categoryAdapter2.submitList(list);
            }
        };
        categories.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$10(function12, obj);
            }
        });
        ManualBillViewModel manualBillViewModel4 = this.viewModel;
        if (manualBillViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel4 = null;
        }
        MutableLiveData<Integer> selectedCategoryIndex = manualBillViewModel4.getSelectedCategoryIndex();
        final Function1<Integer, Unit> function13 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                CategoryAdapter categoryAdapter = ManualBillActivity.this.categoryAdapter;
                View view = null;
                if (categoryAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
                    categoryAdapter = null;
                }
                Intrinsics.checkNotNull(num);
                categoryAdapter.setSelectedPosition(num.intValue());
                if (num.intValue() >= 0) {
                    View view2 = ManualBillActivity.this.layoutBottomArea;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
                    } else {
                        view = view2;
                    }
                    if (view.getVisibility() != 0) {
                        ManualBillActivity.this.showBottomArea();
                    }
                }
            }
        };
        selectedCategoryIndex.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$11(function13, obj);
            }
        });
        ManualBillViewModel manualBillViewModel5 = this.viewModel;
        if (manualBillViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel5 = null;
        }
        MutableLiveData<String> amountText = manualBillViewModel5.getAmountText();
        final Function1<String, Unit> function14 = new Function1<String, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.4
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
                TextView textView = ManualBillActivity.this.tvAmount;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvAmount");
                    textView = null;
                }
                textView.setText(str);
            }
        };
        amountText.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$12(function14, obj);
            }
        });
        ManualBillViewModel manualBillViewModel6 = this.viewModel;
        if (manualBillViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel6 = null;
        }
        MutableLiveData<Calendar> selectedDate = manualBillViewModel6.getSelectedDate();
        final Function1<Calendar, Unit> function15 = new Function1<Calendar, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Calendar calendar) {
                invoke2(calendar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Calendar calendar) {
                BillItem billItemCopy;
                BillItem item;
                TextView textView = ManualBillActivity.this.tvDate;
                BillParams billParamsCopy$default = null;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDate");
                    textView = null;
                }
                ManualBillViewModel manualBillViewModel7 = ManualBillActivity.this.viewModel;
                if (manualBillViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel7 = null;
                }
                textView.setText(manualBillViewModel7.getFormattedDate());
                ManualBillActivity manualBillActivity = ManualBillActivity.this;
                BillParams billParams = manualBillActivity.pendingBillParams;
                if (billParams != null) {
                    BillParams billParams2 = ManualBillActivity.this.pendingBillParams;
                    if (billParams2 == null || (item = billParams2.getItem()) == null) {
                        billItemCopy = null;
                    } else {
                        ManualBillViewModel manualBillViewModel8 = ManualBillActivity.this.viewModel;
                        if (manualBillViewModel8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            manualBillViewModel8 = null;
                        }
                        billItemCopy = item.copy((767 & 1) != 0 ? item.id : null, (767 & 2) != 0 ? item.type : null, (767 & 4) != 0 ? item.categoryCode : null, (767 & 8) != 0 ? item.categoryName : null, (767 & 16) != 0 ? item.categoryIcon : null, (767 & 32) != 0 ? item.amount : null, (767 & 64) != 0 ? item.title : null, (767 & 128) != 0 ? item.remark : null, (767 & 256) != 0 ? item.billTime : manualBillViewModel8.getFormattedDateTime(), (767 & 512) != 0 ? item.source : null);
                    }
                    billParamsCopy$default = BillParams.copy$default(billParams, null, billItemCopy, 1, null);
                }
                manualBillActivity.pendingBillParams = billParamsCopy$default;
            }
        };
        selectedDate.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$13(function15, obj);
            }
        });
        ManualBillViewModel manualBillViewModel7 = this.viewModel;
        if (manualBillViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel7 = null;
        }
        LiveData<List<BillItem>> completedBills = manualBillViewModel7.getCompletedBills();
        final Function1<List<? extends BillItem>, Unit> function16 = new Function1<List<? extends BillItem>, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.6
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
                ManualBillViewModel.DetailEntry detailEntry;
                BillItem item;
                String amount;
                BillItem item2;
                if (ManualBillActivity.this.pendingBillParams == null || list == null) {
                    return;
                }
                ManualBillViewModel manualBillViewModel8 = ManualBillActivity.this.viewModel;
                if (manualBillViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel8 = null;
                }
                List<ManualBillViewModel.DetailEntry> value = manualBillViewModel8.getDetailItems().getValue();
                if (value != null) {
                    ManualBillViewModel manualBillViewModel9 = ManualBillActivity.this.viewModel;
                    if (manualBillViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        manualBillViewModel9 = null;
                    }
                    Integer value2 = manualBillViewModel9.getCurrentDetailIndex().getValue();
                    if (value2 == null) {
                        value2 = 0;
                    }
                    detailEntry = (ManualBillViewModel.DetailEntry) CollectionsKt___CollectionsKt.getOrNull(value, value2.intValue());
                } else {
                    detailEntry = null;
                }
                BillParams billParams = ManualBillActivity.this.pendingBillParams;
                String mode = billParams != null ? billParams.getMode() : null;
                BillParams billParams2 = ManualBillActivity.this.pendingBillParams;
                Long id = (billParams2 == null || (item2 = billParams2.getItem()) == null) ? null : item2.getId();
                ManualBillViewModel manualBillViewModel10 = ManualBillActivity.this.viewModel;
                if (manualBillViewModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel10 = null;
                }
                String value3 = manualBillViewModel10.getSelectedType().getValue();
                String categoryCode = detailEntry != null ? detailEntry.getCategoryCode() : null;
                String categoryName = detailEntry != null ? detailEntry.getCategoryName() : null;
                String categoryIcon = detailEntry != null ? detailEntry.getCategoryIcon() : null;
                Double doubleOrNull = (detailEntry == null || (amount = detailEntry.getAmount()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(amount);
                String note = detailEntry != null ? detailEntry.getNote() : null;
                BillParams billParams3 = ManualBillActivity.this.pendingBillParams;
                BillParams billParams4 = new BillParams(mode, new BillItem(id, value3, categoryCode, categoryName, categoryIcon, doubleOrNull, null, note, (billParams3 == null || (item = billParams3.getItem()) == null) ? null : item.getBillTime(), null, 576, null));
                Intent intent = ManualBillActivity.this.getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                WVCallbackManager.setCallbackResult(intent, billParams4);
                BillParams billParams5 = ManualBillActivity.this.pendingBillParams;
                if (Intrinsics.areEqual(billParams5 != null ? billParams5.getMode() : null, BillSourceType.CREATE.getValue())) {
                    ManualBillActivity.this.successResult();
                }
                ManualBillActivity.this.finish();
            }
        };
        completedBills.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$14(function16, obj);
            }
        });
        ManualBillViewModel manualBillViewModel8 = this.viewModel;
        if (manualBillViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            manualBillViewModel2 = manualBillViewModel8;
        }
        LiveData<String> completeError = manualBillViewModel2.getCompleteError();
        final Function1<String, Unit> function17 = new Function1<String, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.observeViewModel.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                Intent intent = ManualBillActivity.this.getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                WVCallbackManager.setCallbackResult(intent, (String) null);
                if (str != null) {
                    Toast.makeText(ManualBillActivity.this, str, 0).show();
                }
                BillParams billParams = ManualBillActivity.this.pendingBillParams;
                if (Intrinsics.areEqual(billParams != null ? billParams.getMode() : null, BillSourceType.CREATE.getValue())) {
                    ManualBillActivity.this.errorResult();
                }
            }
        };
        completeError.observe(this, new Observer() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ManualBillActivity.observeViewModel$lambda$15(function17, obj);
            }
        });
    }

    public static final void observeViewModel$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateTabState(String type) {
        boolean zAreEqual = Intrinsics.areEqual(type, BillItem.TYPE_EXPENSE);
        TextView textView = this.tvTabExpense;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTabExpense");
            textView = null;
        }
        textView.setTextSize(zAreEqual ? 16.0f : 15.0f);
        TextView textView3 = this.tvTabExpense;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTabExpense");
            textView3 = null;
        }
        textView3.getPaint().setFakeBoldText(zAreEqual);
        View view = this.indicatorExpense;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorExpense");
            view = null;
        }
        view.setVisibility(zAreEqual ? 0 : 4);
        TextView textView4 = this.tvTabIncome;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTabIncome");
            textView4 = null;
        }
        textView4.setTextSize(zAreEqual ? 15.0f : 16.0f);
        TextView textView5 = this.tvTabIncome;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTabIncome");
            textView5 = null;
        }
        textView5.getPaint().setFakeBoldText(!zAreEqual);
        View view2 = this.indicatorIncome;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indicatorIncome");
            view2 = null;
        }
        view2.setVisibility(zAreEqual ? 4 : 0);
        TextView textView6 = this.tvDetailTitle;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDetailTitle");
            textView6 = null;
        }
        textView6.setText(getString(zAreEqual ? R$string.bill_expense_detail : R$string.bill_income_detail));
        int i = zAreEqual ? -55230 : -11353062;
        TextView textView7 = this.tvCurrency;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrency");
            textView7 = null;
        }
        textView7.setTextColor(i);
        TextView textView8 = this.tvAmount;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAmount");
            textView8 = null;
        }
        textView8.setTextColor(i);
        TextView textView9 = this.tvAmount;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAmount");
        } else {
            textView2 = textView9;
        }
        textView2.setHintTextColor(i);
    }

    public final void showDatePicker() {
        ManualBillViewModel manualBillViewModel = this.viewModel;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        Calendar value = manualBillViewModel.getSelectedDate().getValue();
        if (value == null) {
            value = Calendar.getInstance();
        }
        BillDatePickerDialog billDatePickerDialogNewInstance = BillDatePickerDialog.INSTANCE.newInstance(value.get(1), value.get(2) + 1, value.get(5));
        billDatePickerDialogNewInstance.setOnDateSelected(new Function3<Integer, Integer, Integer, Unit>() { // from class: com.tmall.campus.bill.manual.ManualBillActivity.showDatePicker.1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
                invoke(num.intValue(), num2.intValue(), num3.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, int i2, int i3) {
                ManualBillViewModel manualBillViewModel2 = ManualBillActivity.this.viewModel;
                if (manualBillViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    manualBillViewModel2 = null;
                }
                manualBillViewModel2.setDate(i, i2 - 1, i3);
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        billDatePickerDialogNewInstance.show(supportFragmentManager, "BillDatePickerDialog");
    }

    public final void showBottomArea() {
        View view = this.layoutBottomArea;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view = null;
        }
        view.setVisibility(0);
        View view3 = this.layoutBottomArea;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view3 = null;
        }
        view3.setAlpha(0.0f);
        View view4 = this.layoutBottomArea;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
        } else {
            view2 = view4;
        }
        view2.post(new Runnable() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                ManualBillActivity.showBottomArea$lambda$16(this.f$0);
            }
        });
    }

    public static final void showBottomArea$lambda$16(ManualBillActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.layoutBottomArea;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view = null;
        }
        View view3 = this$0.layoutBottomArea;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view3 = null;
        }
        view.setTranslationY(view3.getHeight());
        View view4 = this$0.layoutBottomArea;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view4 = null;
        }
        view4.setAlpha(1.0f);
        View view5 = this$0.layoutBottomArea;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
        } else {
            view2 = view5;
        }
        view2.animate().translationY(0.0f).setDuration(250L).start();
    }

    public final void hideBottomArea() {
        View view = this.layoutBottomArea;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view = null;
        }
        if (view.getVisibility() != 0) {
            return;
        }
        View view3 = this.layoutBottomArea;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view3 = null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
        View view4 = this.layoutBottomArea;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
        } else {
            view2 = view4;
        }
        viewPropertyAnimatorAnimate.translationY(view2.getHeight()).setDuration(200L).withEndAction(new Runnable() { // from class: com.tmall.campus.bill.manual.ManualBillActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                ManualBillActivity.hideBottomArea$lambda$17(this.f$0);
            }
        }).start();
    }

    public static final void hideBottomArea$lambda$17(ManualBillActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.layoutBottomArea;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutBottomArea");
            view = null;
        }
        view.setVisibility(8);
    }

    public final void completeInput() {
        BillItem item;
        BillParams billParams = this.pendingBillParams;
        Long id = null;
        if (Intrinsics.areEqual(billParams != null ? billParams.getMode() : null, BillSourceType.SELECT.getValue())) {
            successResult();
            return;
        }
        ManualBillViewModel manualBillViewModel = this.viewModel;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        manualBillViewModel.evaluateExpression();
        ManualBillViewModel manualBillViewModel2 = this.viewModel;
        if (manualBillViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel2 = null;
        }
        if (!manualBillViewModel2.canComplete()) {
            Toast.makeText(this, "请选择分类并输入金额", 0).show();
            return;
        }
        ManualBillViewModel manualBillViewModel3 = this.viewModel;
        if (manualBillViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel3 = null;
        }
        BillParams billParams2 = this.pendingBillParams;
        if (billParams2 != null && (item = billParams2.getItem()) != null) {
            id = item.getId();
        }
        manualBillViewModel3.complete(id);
    }

    public final void successResult() {
        ManualBillViewModel.DetailEntry detailEntry;
        BillItem item;
        String amount;
        BillItem item2;
        ManualBillViewModel manualBillViewModel = this.viewModel;
        String billTime = null;
        if (manualBillViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel = null;
        }
        List<ManualBillViewModel.DetailEntry> value = manualBillViewModel.getDetailItems().getValue();
        if (value != null) {
            ManualBillViewModel manualBillViewModel2 = this.viewModel;
            if (manualBillViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                manualBillViewModel2 = null;
            }
            Integer value2 = manualBillViewModel2.getCurrentDetailIndex().getValue();
            if (value2 == null) {
                value2 = 0;
            }
            detailEntry = (ManualBillViewModel.DetailEntry) CollectionsKt___CollectionsKt.getOrNull(value, value2.intValue());
        } else {
            detailEntry = null;
        }
        BillParams billParams = this.pendingBillParams;
        String mode = billParams != null ? billParams.getMode() : null;
        BillParams billParams2 = this.pendingBillParams;
        Long id = (billParams2 == null || (item2 = billParams2.getItem()) == null) ? null : item2.getId();
        ManualBillViewModel manualBillViewModel3 = this.viewModel;
        if (manualBillViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            manualBillViewModel3 = null;
        }
        String value3 = manualBillViewModel3.getSelectedType().getValue();
        String categoryCode = detailEntry != null ? detailEntry.getCategoryCode() : null;
        String categoryName = detailEntry != null ? detailEntry.getCategoryName() : null;
        String categoryIcon = detailEntry != null ? detailEntry.getCategoryIcon() : null;
        Double doubleOrNull = (detailEntry == null || (amount = detailEntry.getAmount()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(amount);
        String note = detailEntry != null ? detailEntry.getNote() : null;
        BillParams billParams3 = this.pendingBillParams;
        if (billParams3 != null && (item = billParams3.getItem()) != null) {
            billTime = item.getBillTime();
        }
        Intent intentPutExtra = new Intent().putExtra("bill_params", new BillParams(mode, new BillItem(id, value3, categoryCode, categoryName, categoryIcon, doubleOrNull, null, note, billTime, null, 576, null)));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        finish();
    }

    public final void errorResult() {
        setResult(0, new Intent());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        errorResult();
        super.onBackPressed();
    }
}
