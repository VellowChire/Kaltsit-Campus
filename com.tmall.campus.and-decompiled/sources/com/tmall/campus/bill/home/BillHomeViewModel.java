package com.tmall.campus.bill.home;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.bill.R$string;
import com.tmall.campus.bill.api.BillRepository;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.bill.bean.BillRenderResponse;
import com.tmall.campus.bill.bean.HomeSummaryResponse;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.UserKVPreferences;
import com.tmall.campus.utils.ToastUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillHomeViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00017B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0006\u0010%\u001a\u00020\u0017J\u0006\u0010&\u001a\u00020\u0017J\u0006\u0010'\u001a\u00020\u0017J\u000e\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u0017J\u000e\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u000fJ\u000e\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u000fJ\u0006\u00103\u001a\u00020\u0017J\u0006\u00104\u001a\u00020\u0017J\u000e\u00105\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u000fR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u001f\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/bill/home/BillHomeViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "amountVisible", "Landroidx/lifecycle/MutableLiveData;", "", "getAmountVisible", "()Landroidx/lifecycle/MutableLiveData;", "autoBillEnabled", "getAutoBillEnabled", "billDeleted", "getBillDeleted", "billSaved", "getBillSaved", "currentMonth", "", "getCurrentMonth", "dateFormat", "Ljava/text/SimpleDateFormat;", "homeSummary", "Lcom/tmall/campus/bill/bean/HomeSummaryResponse;", "getHomeSummary", "loadComplete", "", "getLoadComplete", "loadJob", "Lkotlinx/coroutines/Job;", DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "getLoading", "parseResult", "", "Lcom/tmall/campus/bill/bean/BillItem;", "getParseResult", "addBillsAndRefresh", "items", "applyHomeSummary", "data", "clearBillDeleted", "clearBillSaved", "clearParseResult", "deleteBill", "id", "", "loadData", "parseBillByText", "text", "setBudget", "amount", "", AtomString.ATOM_EXT_setMonth, "yearMonth", "toggleAmountVisible", "toggleAutoBill", "uploadAndParseBill", "imagePath", "Companion", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BillHomeViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<Boolean> amountVisible;

    @NotNull
    public final MutableLiveData<Boolean> autoBillEnabled;

    @NotNull
    public final MutableLiveData<Boolean> billDeleted;

    @NotNull
    public final MutableLiveData<Boolean> billSaved;

    @NotNull
    public final MutableLiveData<String> currentMonth;

    @NotNull
    public final SimpleDateFormat dateFormat;

    @NotNull
    public final MutableLiveData<HomeSummaryResponse> homeSummary;

    @NotNull
    public final MutableLiveData<Unit> loadComplete;

    @Nullable
    public Job loadJob;

    @NotNull
    public final MutableLiveData<Boolean> loading;

    @NotNull
    public final MutableLiveData<List<BillItem>> parseResult;

    public BillHomeViewModel() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM", Locale.getDefault());
        this.dateFormat = simpleDateFormat;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.currentMonth = mutableLiveData;
        this.homeSummary = new MutableLiveData<>();
        this.autoBillEnabled = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.amountVisible = mutableLiveData2;
        this.parseResult = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.billSaved = new MutableLiveData<>();
        this.billDeleted = new MutableLiveData<>();
        this.loadComplete = new MutableLiveData<>();
        mutableLiveData.setValue(simpleDateFormat.format(Calendar.getInstance().getTime()));
        mutableLiveData2.setValue(Boolean.valueOf(UserKVPreferences.INSTANCE.getBoolean("bill_amount_visible", true)));
    }

    @NotNull
    public final MutableLiveData<String> getCurrentMonth() {
        return this.currentMonth;
    }

    @NotNull
    public final MutableLiveData<HomeSummaryResponse> getHomeSummary() {
        return this.homeSummary;
    }

    @NotNull
    public final MutableLiveData<Boolean> getAutoBillEnabled() {
        return this.autoBillEnabled;
    }

    @NotNull
    public final MutableLiveData<Boolean> getAmountVisible() {
        return this.amountVisible;
    }

    @NotNull
    public final MutableLiveData<List<BillItem>> getParseResult() {
        return this.parseResult;
    }

    @NotNull
    public final MutableLiveData<Boolean> getLoading() {
        return this.loading;
    }

    @NotNull
    public final MutableLiveData<Boolean> getBillSaved() {
        return this.billSaved;
    }

    @NotNull
    public final MutableLiveData<Boolean> getBillDeleted() {
        return this.billDeleted;
    }

    @NotNull
    public final MutableLiveData<Unit> getLoadComplete() {
        return this.loadComplete;
    }

    public final void toggleAmountVisible() {
        Boolean value = this.amountVisible.getValue();
        if (value == null) {
            value = Boolean.TRUE;
        }
        boolean z = !value.booleanValue();
        this.amountVisible.setValue(Boolean.valueOf(z));
        UserKVPreferences.INSTANCE.putBoolean("bill_amount_visible", z);
    }

    public final void loadData() {
        String value = this.currentMonth.getValue();
        if (value == null) {
            return;
        }
        HomeSummaryResponse homeSummaryCache = BillRepository.INSTANCE.getHomeSummaryCache(value);
        if (homeSummaryCache != null) {
            applyHomeSummary(homeSummaryCache);
        }
        Job job = this.loadJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.loadJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214921(value, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$loadData$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$loadData$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {65}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $month;
        int label;
        final /* synthetic */ BillHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214921(String str, BillHomeViewModel billHomeViewModel, Continuation<? super C214921> continuation) {
            super(2, continuation);
            this.$month = str;
            this.this$0 = billHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214921(this.$month, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    BillRepository billRepository = BillRepository.INSTANCE;
                    String str = this.$month;
                    this.label = 1;
                    obj = billRepository.getHomeSummary(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse != null && baseResponse.getIsSuccessful()) {
                    HomeSummaryResponse homeSummaryResponse = (HomeSummaryResponse) baseResponse.getData();
                    if (homeSummaryResponse != null) {
                        this.this$0.applyHomeSummary(homeSummaryResponse);
                    } else {
                        Unit unit = Unit.INSTANCE;
                        this.this$0.getLoadComplete().setValue(unit);
                        return unit;
                    }
                }
                return Unit.INSTANCE;
            } finally {
                this.this$0.getLoadComplete().setValue(Unit.INSTANCE);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void applyHomeSummary(HomeSummaryResponse data) {
        boolean z;
        this.homeSummary.setValue(data);
        MutableLiveData<Boolean> mutableLiveData = this.autoBillEnabled;
        Integer autoBillEnabled = data.getAutoBillEnabled();
        if (autoBillEnabled == null) {
            z = false;
        } else {
            z = true;
            if (autoBillEnabled.intValue() != 1) {
            }
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
    }

    public final void setMonth(@NotNull String yearMonth) {
        Intrinsics.checkNotNullParameter(yearMonth, "yearMonth");
        this.currentMonth.setValue(yearMonth);
        loadData();
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$setBudget$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$setBudget$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {89}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBillHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillHomeViewModel.kt\ncom/tmall/campus/bill/home/BillHomeViewModel$setBudget$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class C214941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ double $amount;
        final /* synthetic */ String $month;
        int label;
        final /* synthetic */ BillHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214941(String str, double d, BillHomeViewModel billHomeViewModel, Continuation<? super C214941> continuation) {
            super(2, continuation);
            this.$month = str;
            this.$amount = d;
            this.this$0 = billHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214941(this.$month, this.$amount, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BillRepository billRepository = BillRepository.INSTANCE;
                String str = this.$month;
                double d = this.$amount;
                this.label = 1;
                obj = billRepository.setBudget(str, d, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                this.this$0.loadData();
            } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void setBudget(double amount) {
        String value = this.currentMonth.getValue();
        if (value == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214941(value, amount, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$parseBillByText$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$parseBillByText$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {101}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBillHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillHomeViewModel.kt\ncom/tmall/campus/bill/home/BillHomeViewModel$parseBillByText$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class C214931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        int label;
        final /* synthetic */ BillHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214931(String str, BillHomeViewModel billHomeViewModel, Continuation<? super C214931> continuation) {
            super(2, continuation);
            this.$text = str;
            this.this$0 = billHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214931(this.$text, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BillRepository billRepository = BillRepository.INSTANCE;
                String str = this.$text;
                this.label = 1;
                obj = billRepository.renderBill("text", str, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            this.this$0.getLoading().setValue(Boxing.boxBoolean(false));
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                BillRenderResponse billRenderResponse = (BillRenderResponse) baseResponse.getData();
                List<BillItem> result = billRenderResponse != null ? billRenderResponse.getResult() : null;
                List<BillItem> list = result;
                if (list == null || list.isEmpty()) {
                    this.this$0.getParseResult().setValue(CollectionsKt__CollectionsKt.emptyList());
                } else {
                    this.this$0.getParseResult().setValue(result);
                }
            } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void parseBillByText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.loading.setValue(Boolean.TRUE);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214931(text, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$uploadAndParseBill$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$uploadAndParseBill$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, 129}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBillHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillHomeViewModel.kt\ncom/tmall/campus/bill/home/BillHomeViewModel$uploadAndParseBill$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class C214961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $imagePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214961(String str, Continuation<? super C214961> continuation) {
            super(2, continuation);
            this.$imagePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BillHomeViewModel.this.new C214961(this.$imagePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            BaseResponse baseResponse;
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                BillHomeViewModel$uploadAndParseBill$1$ossResult$1 billHomeViewModel$uploadAndParseBill$1$ossResult$1 = new BillHomeViewModel$uploadAndParseBill$1$ossResult$1(this.$imagePath, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, billHomeViewModel$uploadAndParseBill$1$ossResult$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    baseResponse = (BaseResponse) obj;
                    BillHomeViewModel.this.getLoading().setValue(Boxing.boxBoolean(false));
                    if (baseResponse == null && baseResponse.getIsSuccessful()) {
                        BillRenderResponse billRenderResponse = (BillRenderResponse) baseResponse.getData();
                        List<BillItem> result = billRenderResponse != null ? billRenderResponse.getResult() : null;
                        List<BillItem> list = result;
                        if (list == null || list.isEmpty()) {
                            BillHomeViewModel.this.getParseResult().setValue(CollectionsKt__CollectionsKt.emptyList());
                        } else {
                            BillHomeViewModel.this.getParseResult().setValue(result);
                        }
                    } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                        ToastUtils.showToast$default(message, 0, 2, null);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            OssResult ossResult = (OssResult) obj;
            String objectKey = ossResult != null ? ossResult.getObjectKey() : null;
            if (objectKey == null) {
                BillHomeViewModel.this.getLoading().setValue(Boxing.boxBoolean(false));
                ToastUtils.showToast$default(Resource.getString(R$string.bill_upload_fail), 0, 2, null);
                return Unit.INSTANCE;
            }
            String objectUrl = FileUploader.INSTANCE.getObjectUrl(objectKey);
            BillRepository billRepository = BillRepository.INSTANCE;
            this.label = 2;
            obj = billRepository.renderBill("image", null, objectUrl, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            baseResponse = (BaseResponse) obj;
            BillHomeViewModel.this.getLoading().setValue(Boxing.boxBoolean(false));
            if (baseResponse == null) {
                if (baseResponse != null) {
                    ToastUtils.showToast$default(message, 0, 2, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void uploadAndParseBill(@NotNull String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.loading.setValue(Boolean.TRUE);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214961(imagePath, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$addBillsAndRefresh$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$addBillsAndRefresh$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBillHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillHomeViewModel.kt\ncom/tmall/campus/bill/home/BillHomeViewModel$addBillsAndRefresh$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class C214901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<BillItem> $items;
        int label;
        final /* synthetic */ BillHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214901(List<BillItem> list, BillHomeViewModel billHomeViewModel, Continuation<? super C214901> continuation) {
            super(2, continuation);
            this.$items = list;
            this.this$0 = billHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214901(this.$items, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BillRepository billRepository = BillRepository.INSTANCE;
                List<BillItem> list = this.$items;
                this.label = 1;
                obj = billRepository.batchConfirmBills(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                this.this$0.getBillSaved().setValue(Boxing.boxBoolean(true));
                this.this$0.loadData();
            } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void addBillsAndRefresh(@NotNull List<BillItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214901(items, this, null), 3, null);
    }

    public final void clearBillSaved() {
        this.billSaved.setValue(null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$deleteBill$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$deleteBill$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {162}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBillHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillHomeViewModel.kt\ncom/tmall/campus/bill/home/BillHomeViewModel$deleteBill$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class C214911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $id;
        int label;
        final /* synthetic */ BillHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214911(long j, BillHomeViewModel billHomeViewModel, Continuation<? super C214911> continuation) {
            super(2, continuation);
            this.$id = j;
            this.this$0 = billHomeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214911(this.$id, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BillRepository billRepository = BillRepository.INSTANCE;
                long j = this.$id;
                this.label = 1;
                obj = billRepository.deleteBill(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                this.this$0.getBillDeleted().setValue(Boxing.boxBoolean(true));
                this.this$0.loadData();
            } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteBill(long id) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214911(id, this, null), 3, null);
    }

    public final void clearBillDeleted() {
        this.billDeleted.setValue(null);
    }

    public final void clearParseResult() {
        this.parseResult.setValue(null);
    }

    public final void toggleAutoBill() {
        Boolean value = this.autoBillEnabled.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean zBooleanValue = value.booleanValue();
        boolean z = !zBooleanValue;
        this.autoBillEnabled.setValue(Boolean.valueOf(z));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C214951(z ? 1 : 0, this, zBooleanValue, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.home.BillHomeViewModel$toggleAutoBill$1 */
    /* JADX INFO: compiled from: BillHomeViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.home.BillHomeViewModel$toggleAutoBill$1", m86453f = "BillHomeViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nBillHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillHomeViewModel.kt\ncom/tmall/campus/bill/home/BillHomeViewModel$toggleAutoBill$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class C214951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $current;
        final /* synthetic */ int $param;
        int label;
        final /* synthetic */ BillHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C214951(int i, BillHomeViewModel billHomeViewModel, boolean z, Continuation<? super C214951> continuation) {
            super(2, continuation);
            this.$param = i;
            this.this$0 = billHomeViewModel;
            this.$current = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C214951(this.$param, this.this$0, this.$current, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String message;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BillRepository billRepository = BillRepository.INSTANCE;
                int i2 = this.$param;
                this.label = 1;
                obj = billRepository.setAutoBillConfig(i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse == null || !baseResponse.getIsSuccessful()) {
                this.this$0.getAutoBillEnabled().setValue(Boxing.boxBoolean(this.$current));
                if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                    ToastUtils.showToast$default(message, 0, 2, null);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
