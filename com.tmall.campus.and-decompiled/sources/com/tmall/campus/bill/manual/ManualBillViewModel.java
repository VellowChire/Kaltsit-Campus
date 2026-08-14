package com.tmall.campus.bill.manual;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p119f.C4576a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.bill.api.BillRepository;
import com.tmall.campus.bill.bean.AccountCategory;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManualBillViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 p2\u00020\u0001:\u0002pqB\u0007¢\u0006\u0004\bo\u0010\rJ+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\rJ\u0010\u0010\u0019\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\rJ\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0005¢\u0006\u0004\b)\u0010'J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010\rJ\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010\rJ\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\rJ\u0015\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0005¢\u0006\u0004\b.\u0010'J\r\u0010/\u001a\u00020\u0011¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0005¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0005¢\u0006\u0004\b3\u00102J%\u00107\u001a\u00020\u000b2\u0006\u00104\u001a\u00020!2\u0006\u00105\u001a\u00020!2\u0006\u00106\u001a\u00020!¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0005¢\u0006\u0004\b:\u0010'J\r\u0010;\u001a\u00020\u001d¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\u001d\u0010C\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020!¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u000b¢\u0006\u0004\bE\u0010\rR%\u0010H\u001a\u0010\u0012\f\u0012\n G*\u0004\u0018\u00010\u00050\u00050F8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR#\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030L0F8\u0006¢\u0006\f\n\u0004\bM\u0010I\u001a\u0004\bN\u0010KR#\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020F8\u0006¢\u0006\f\n\u0004\bO\u0010I\u001a\u0004\bP\u0010KR#\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020F8\u0006¢\u0006\f\n\u0004\bQ\u0010I\u001a\u0004\bR\u0010KR%\u0010S\u001a\u0010\u0012\f\u0012\n G*\u0004\u0018\u00010!0!0F8\u0006¢\u0006\f\n\u0004\bS\u0010I\u001a\u0004\bT\u0010KR#\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0L0F8\u0006¢\u0006\f\n\u0004\bV\u0010I\u001a\u0004\bW\u0010KR%\u0010X\u001a\u0010\u0012\f\u0012\n G*\u0004\u0018\u00010!0!0F8\u0006¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010KR%\u0010Z\u001a\u0010\u0012\f\u0012\n G*\u0004\u0018\u00010\u00050\u00050F8\u0006¢\u0006\f\n\u0004\bZ\u0010I\u001a\u0004\b[\u0010KR%\u0010]\u001a\u0010\u0012\f\u0012\n G*\u0004\u0018\u00010\\0\\0F8\u0006¢\u0006\f\n\u0004\b]\u0010I\u001a\u0004\b^\u0010KR\"\u0010`\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020_\u0018\u00010\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010IR%\u0010b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020_\u0018\u00010\u00020a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010IR\u001f\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050a8\u0006¢\u0006\f\n\u0004\bg\u0010c\u001a\u0004\bh\u0010eR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00050L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006r"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/ManualBillViewModel;", "Landroidx/lifecycle/ViewModel;", "", "Lcom/tmall/campus/bill/bean/AccountCategory$CategoryItem;", "apiItems", "", "type", "mergeWithSavedOrder", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "items", "applySavedOrder", "", "loadCategories", "()V", "text", "extractLastNumber", "(Ljava/lang/String;)Ljava/lang/String;", "", "calculateExpression", "(Ljava/lang/String;)D", "value", "formatResult", "(D)Ljava/lang/String;", "syncAmountToCurrentEntry", "init", "loadExpenseCategoryCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadIncomeCategoryCache", "getAccountCategory", "", "keepAmount", "switchType", "(Ljava/lang/String;Z)V", "", "index", "selectCategory", "(I)V", "addNewDetail", "setAmountText", "(Ljava/lang/String;)V", "number", "appendNumber", "appendDot", "backspace", "clearAmount", ProtocolConst.KEY_OPERATOR, "appendOperator", "evaluateExpression", "()D", "getFormattedDate", "()Ljava/lang/String;", "getFormattedDateTime", "year", C4576a.a.f11998j, C4576a.a.f11999k, AtomString.ATOM_EXT_setDate, "(III)V", "note", "setCurrentDetailNote", "canComplete", "()Z", "", "id", "complete", "(Ljava/lang/Long;)V", "fromPosition", "toPosition", "onCategoryMoved", "(II)V", "saveCategoryOrder", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "selectedType", "Landroidx/lifecycle/MutableLiveData;", "getSelectedType", "()Landroidx/lifecycle/MutableLiveData;", "", "categories", "getCategories", "expenseCategory", "getExpenseCategory", "incomeCategory", "getIncomeCategory", "selectedCategoryIndex", "getSelectedCategoryIndex", "Lcom/tmall/campus/bill/manual/ManualBillViewModel$DetailEntry;", "detailItems", "getDetailItems", "currentDetailIndex", "getCurrentDetailIndex", "amountText", "getAmountText", "Ljava/util/Calendar;", "selectedDate", "getSelectedDate", "Lcom/tmall/campus/bill/bean/BillItem;", "_completedBills", "Landroidx/lifecycle/LiveData;", "completedBills", "Landroidx/lifecycle/LiveData;", "getCompletedBills", "()Landroidx/lifecycle/LiveData;", "_completeError", "completeError", "getCompleteError", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "dateTimeFormat", "expressionParts", "Ljava/util/List;", "<init>", "Companion", "DetailEntry", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nManualBillViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualBillViewModel.kt\ncom/tmall/campus/bill/manual/ManualBillViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n766#2:499\n857#2,2:500\n766#2:502\n857#2,2:503\n1194#2,2:505\n1222#2,4:507\n1549#2:512\n1620#2,3:513\n350#2,7:516\n1726#2,3:523\n1603#2,9:526\n1855#2:535\n1856#2:537\n1612#2:538\n1#3:511\n1#3:536\n*S KotlinDebug\n*F\n+ 1 ManualBillViewModel.kt\ncom/tmall/campus/bill/manual/ManualBillViewModel\n*L\n99#1:499\n99#1:500,2\n100#1:502\n100#1:503,2\n122#1:505,2\n122#1:507,4\n134#1:512\n134#1:513,3\n224#1:516,7\n428#1:523,3\n489#1:526,9\n489#1:535\n489#1:537\n489#1:538\n489#1:536\n*E\n"})
public final class ManualBillViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<String> _completeError;

    @NotNull
    public final MutableLiveData<List<BillItem>> _completedBills;

    @NotNull
    public final LiveData<String> completeError;

    @NotNull
    public final LiveData<List<BillItem>> completedBills;

    @NotNull
    public final SimpleDateFormat dateFormat;

    @NotNull
    public final SimpleDateFormat dateTimeFormat;

    @NotNull
    public final List<String> expressionParts;

    @NotNull
    public final MutableLiveData<String> selectedType = new MutableLiveData<>(BillItem.TYPE_EXPENSE);

    @NotNull
    public final MutableLiveData<List<AccountCategory.CategoryItem>> categories = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<AccountCategory.CategoryItem>> expenseCategory = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<AccountCategory.CategoryItem>> incomeCategory = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Integer> selectedCategoryIndex = new MutableLiveData<>(-1);

    @NotNull
    public final MutableLiveData<List<DetailEntry>> detailItems = new MutableLiveData<>(new ArrayList());

    @NotNull
    public final MutableLiveData<Integer> currentDetailIndex = new MutableLiveData<>(-1);

    @NotNull
    public final MutableLiveData<String> amountText = new MutableLiveData<>("");

    @NotNull
    public final MutableLiveData<Calendar> selectedDate = new MutableLiveData<>(Calendar.getInstance());

    /* JADX INFO: renamed from: com.tmall.campus.bill.manual.ManualBillViewModel$getAccountCategory$1 */
    /* JADX INFO: compiled from: ManualBillViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.manual.ManualBillViewModel", m86453f = "ManualBillViewModel.kt", m86454i = {0}, m86455l = {94}, m86456m = "getAccountCategory", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C215101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C215101(Continuation<? super C215101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualBillViewModel.this.getAccountCategory(this);
        }
    }

    public ManualBillViewModel() {
        MutableLiveData<List<BillItem>> mutableLiveData = new MutableLiveData<>();
        this._completedBills = mutableLiveData;
        this.completedBills = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._completeError = mutableLiveData2;
        this.completeError = mutableLiveData2;
        this.dateFormat = new SimpleDateFormat("MM.dd", Locale.getDefault());
        this.dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        this.expressionParts = new ArrayList();
    }

    @NotNull
    public final MutableLiveData<String> getSelectedType() {
        return this.selectedType;
    }

    @NotNull
    public final MutableLiveData<List<AccountCategory.CategoryItem>> getCategories() {
        return this.categories;
    }

    @NotNull
    public final MutableLiveData<List<AccountCategory.CategoryItem>> getExpenseCategory() {
        return this.expenseCategory;
    }

    @NotNull
    public final MutableLiveData<List<AccountCategory.CategoryItem>> getIncomeCategory() {
        return this.incomeCategory;
    }

    @NotNull
    public final MutableLiveData<Integer> getSelectedCategoryIndex() {
        return this.selectedCategoryIndex;
    }

    @NotNull
    public final MutableLiveData<List<DetailEntry>> getDetailItems() {
        return this.detailItems;
    }

    @NotNull
    public final MutableLiveData<Integer> getCurrentDetailIndex() {
        return this.currentDetailIndex;
    }

    @NotNull
    public final MutableLiveData<String> getAmountText() {
        return this.amountText;
    }

    @NotNull
    public final MutableLiveData<Calendar> getSelectedDate() {
        return this.selectedDate;
    }

    @NotNull
    public final LiveData<List<BillItem>> getCompletedBills() {
        return this.completedBills;
    }

    @NotNull
    public final LiveData<String> getCompleteError() {
        return this.completeError;
    }

    /* JADX INFO: compiled from: ManualBillViewModel.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004\"\u0004\b\u0019\u0010\u0010R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u0010¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/bill/manual/ManualBillViewModel$DetailEntry;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "categoryCode", "Ljava/lang/String;", "getCategoryCode", "setCategoryCode", "(Ljava/lang/String;)V", "categoryName", "getCategoryName", "setCategoryName", "categoryIcon", "getCategoryIcon", "setCategoryIcon", "amount", "getAmount", "setAmount", "note", "getNote", "setNote", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class DetailEntry {

        @NotNull
        public String amount;

        @NotNull
        public String categoryCode;

        @Nullable
        public String categoryIcon;

        @NotNull
        public String categoryName;

        @NotNull
        public String note;

        public DetailEntry() {
            this(null, null, null, null, null, 31, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailEntry)) {
                return false;
            }
            DetailEntry detailEntry = (DetailEntry) other;
            return Intrinsics.areEqual(this.categoryCode, detailEntry.categoryCode) && Intrinsics.areEqual(this.categoryName, detailEntry.categoryName) && Intrinsics.areEqual(this.categoryIcon, detailEntry.categoryIcon) && Intrinsics.areEqual(this.amount, detailEntry.amount) && Intrinsics.areEqual(this.note, detailEntry.note);
        }

        public int hashCode() {
            int iHashCode = ((this.categoryCode.hashCode() * 31) + this.categoryName.hashCode()) * 31;
            String str = this.categoryIcon;
            return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.amount.hashCode()) * 31) + this.note.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailEntry(categoryCode=" + this.categoryCode + ", categoryName=" + this.categoryName + ", categoryIcon=" + this.categoryIcon + ", amount=" + this.amount + ", note=" + this.note + DinamicTokenizer.TokenRPR;
        }

        public DetailEntry(@NotNull String categoryCode, @NotNull String categoryName, @Nullable String str, @NotNull String amount, @NotNull String note) {
            Intrinsics.checkNotNullParameter(categoryCode, "categoryCode");
            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(note, "note");
            this.categoryCode = categoryCode;
            this.categoryName = categoryName;
            this.categoryIcon = str;
            this.amount = amount;
            this.note = note;
        }

        public /* synthetic */ DetailEntry(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
        }

        @NotNull
        public final String getCategoryCode() {
            return this.categoryCode;
        }

        public final void setCategoryCode(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.categoryCode = str;
        }

        @NotNull
        public final String getCategoryName() {
            return this.categoryName;
        }

        public final void setCategoryName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.categoryName = str;
        }

        @Nullable
        public final String getCategoryIcon() {
            return this.categoryIcon;
        }

        public final void setCategoryIcon(@Nullable String str) {
            this.categoryIcon = str;
        }

        @NotNull
        public final String getAmount() {
            return this.amount;
        }

        public final void setAmount(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.amount = str;
        }

        @NotNull
        public final String getNote() {
            return this.note;
        }

        public final void setNote(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.note = str;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.manual.ManualBillViewModel$init$1 */
    /* JADX INFO: compiled from: ManualBillViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.manual.ManualBillViewModel$init$1", m86453f = "ManualBillViewModel.kt", m86454i = {}, m86455l = {56, 57, 58}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215111(Continuation<? super C215111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ManualBillViewModel.this.new C215111(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0048 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            ManualBillViewModel manualBillViewModel;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ManualBillViewModel manualBillViewModel2 = ManualBillViewModel.this;
                this.label = 1;
                if (manualBillViewModel2.loadExpenseCategoryCache(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ManualBillViewModel.this.loadCategories();
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    manualBillViewModel = ManualBillViewModel.this;
                    this.label = 3;
                    if (manualBillViewModel.getAccountCategory(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ManualBillViewModel.this.loadCategories();
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ManualBillViewModel manualBillViewModel3 = ManualBillViewModel.this;
            this.label = 2;
            if (manualBillViewModel3.loadIncomeCategoryCache(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            manualBillViewModel = ManualBillViewModel.this;
            this.label = 3;
            if (manualBillViewModel.getAccountCategory(this) == coroutine_suspended) {
            }
            ManualBillViewModel.this.loadCategories();
            return Unit.INSTANCE;
        }
    }

    public final void init() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new C215111(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.manual.ManualBillViewModel$loadExpenseCategoryCache$2 */
    /* JADX INFO: compiled from: ManualBillViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.manual.ManualBillViewModel$loadExpenseCategoryCache$2", m86453f = "ManualBillViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215122(Continuation<? super C215122> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ManualBillViewModel.this.new C215122(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215122) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("expense_category_cache", "");
            if (str.length() > 0) {
                try {
                    List array = JSON.parseArray(str, AccountCategory.CategoryItem.class);
                    MutableLiveData<List<AccountCategory.CategoryItem>> expenseCategory = ManualBillViewModel.this.getExpenseCategory();
                    ManualBillViewModel manualBillViewModel = ManualBillViewModel.this;
                    Intrinsics.checkNotNull(array);
                    expenseCategory.postValue(manualBillViewModel.applySavedOrder(array, BillItem.TYPE_EXPENSE));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object loadExpenseCategoryCache(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C215122(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.manual.ManualBillViewModel$loadIncomeCategoryCache$2 */
    /* JADX INFO: compiled from: ManualBillViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.manual.ManualBillViewModel$loadIncomeCategoryCache$2", m86453f = "ManualBillViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215132 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C215132(Continuation<? super C215132> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ManualBillViewModel.this.new C215132(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("income_category_cache", "");
            if (str.length() > 0) {
                try {
                    List array = JSON.parseArray(str, AccountCategory.CategoryItem.class);
                    MutableLiveData<List<AccountCategory.CategoryItem>> incomeCategory = ManualBillViewModel.this.getIncomeCategory();
                    ManualBillViewModel manualBillViewModel = ManualBillViewModel.this;
                    Intrinsics.checkNotNull(array);
                    incomeCategory.postValue(manualBillViewModel.applySavedOrder(array, BillItem.TYPE_INCOME));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object loadIncomeCategoryCache(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C215132(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAccountCategory(@NotNull Continuation<? super Unit> continuation) {
        C215101 c215101;
        ManualBillViewModel manualBillViewModel;
        List<AccountCategory.CategoryItem> result;
        if (continuation instanceof C215101) {
            c215101 = (C215101) continuation;
            int i = c215101.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215101.label = i - Integer.MIN_VALUE;
            } else {
                c215101 = new C215101(continuation);
            }
        }
        Object accountCategory = c215101.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215101.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(accountCategory);
            BillRepository billRepository = BillRepository.INSTANCE;
            c215101.L$0 = this;
            c215101.label = 1;
            accountCategory = billRepository.getAccountCategory(c215101);
            if (accountCategory == coroutine_suspended) {
                return coroutine_suspended;
            }
            manualBillViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            manualBillViewModel = (ManualBillViewModel) c215101.L$0;
            ResultKt.throwOnFailure(accountCategory);
        }
        BaseResponse baseResponse = (BaseResponse) accountCategory;
        if (baseResponse == null || !baseResponse.getIsSuccessful() || baseResponse.getData() == null) {
            return Unit.INSTANCE;
        }
        AccountCategory accountCategory2 = (AccountCategory) baseResponse.getData();
        if (accountCategory2 == null || (result = accountCategory2.getResult()) == null) {
            return Unit.INSTANCE;
        }
        List<AccountCategory.CategoryItem> list = result;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((AccountCategory.CategoryItem) obj).getBillType(), BillItem.TYPE_EXPENSE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((AccountCategory.CategoryItem) obj2).getBillType(), BillItem.TYPE_INCOME)) {
                arrayList2.add(obj2);
            }
        }
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.put("expense_category_cache", JSON.toJSONString(arrayList));
        kVPreferences.put("income_category_cache", JSON.toJSONString(arrayList2));
        manualBillViewModel.expenseCategory.setValue(manualBillViewModel.mergeWithSavedOrder(arrayList, BillItem.TYPE_EXPENSE));
        manualBillViewModel.incomeCategory.setValue(manualBillViewModel.mergeWithSavedOrder(arrayList2, BillItem.TYPE_INCOME));
        manualBillViewModel.loadCategories();
        return Unit.INSTANCE;
    }

    public final List<AccountCategory.CategoryItem> mergeWithSavedOrder(List<AccountCategory.CategoryItem> apiItems, String type) {
        List<AccountCategory.CategoryItem> list = apiItems;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((AccountCategory.CategoryItem) obj).getCategoryCode(), obj);
        }
        List<String> categoryOrder = BillRepository.INSTANCE.getCategoryOrder(type);
        List<String> list2 = categoryOrder;
        if (list2 == null || list2.isEmpty()) {
            return apiItems;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = categoryOrder.iterator();
        while (it.hasNext()) {
            AccountCategory.CategoryItem categoryItem = (AccountCategory.CategoryItem) linkedHashMap.get(it.next());
            if (categoryItem != null) {
                arrayList.add(categoryItem);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AccountCategory.CategoryItem) it2.next()).getCategoryCode());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
        for (AccountCategory.CategoryItem categoryItem2 : apiItems) {
            if (!set.contains(categoryItem2.getCategoryCode())) {
                arrayList.add(categoryItem2);
            }
        }
        return arrayList;
    }

    public final List<AccountCategory.CategoryItem> applySavedOrder(List<AccountCategory.CategoryItem> items, String type) {
        return mergeWithSavedOrder(items, type);
    }

    public final void loadCategories() {
        List<AccountCategory.CategoryItem> arrayList;
        String value = this.selectedType.getValue();
        if (value == null) {
            value = BillItem.TYPE_EXPENSE;
        }
        List<AccountCategory.CategoryItem> value2 = (Intrinsics.areEqual(value, BillItem.TYPE_EXPENSE) ? this.expenseCategory : this.incomeCategory).getValue();
        MutableLiveData<List<AccountCategory.CategoryItem>> mutableLiveData = this.categories;
        if (value2 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2)) == null) {
            arrayList = new ArrayList<>();
        }
        mutableLiveData.setValue(arrayList);
    }

    public static /* synthetic */ void switchType$default(ManualBillViewModel manualBillViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        manualBillViewModel.switchType(str, z);
    }

    public final void switchType(@NotNull String type, boolean keepAmount) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(this.selectedType.getValue(), type)) {
            return;
        }
        this.selectedType.setValue(type);
        this.selectedCategoryIndex.setValue(-1);
        if (keepAmount) {
            List<DetailEntry> value = this.detailItems.getValue();
            Integer value2 = this.currentDetailIndex.getValue();
            if (value2 == null) {
                value2 = -1;
            }
            DetailEntry detailEntry = value != null ? (DetailEntry) CollectionsKt___CollectionsKt.getOrNull(value, value2.intValue()) : null;
            if (detailEntry != null) {
                detailEntry.setCategoryCode("");
            }
            if (detailEntry != null) {
                detailEntry.setCategoryName("");
            }
            if (detailEntry != null) {
                detailEntry.setCategoryIcon(null);
            }
        } else {
            this.detailItems.setValue(new ArrayList());
            this.currentDetailIndex.setValue(-1);
            this.amountText.setValue("");
        }
        loadCategories();
    }

    public final void selectCategory(int index) {
        List<AccountCategory.CategoryItem> value = this.categories.getValue();
        if (value != null && index >= 0 && index < value.size()) {
            this.selectedCategoryIndex.setValue(Integer.valueOf(index));
            AccountCategory.CategoryItem categoryItem = (AccountCategory.CategoryItem) CollectionsKt___CollectionsKt.getOrNull(value, index);
            if (categoryItem == null) {
                return;
            }
            List<DetailEntry> value2 = this.detailItems.getValue();
            if (value2 == null) {
                value2 = new ArrayList<>();
            }
            Integer value3 = this.currentDetailIndex.getValue();
            if (value3 == null) {
                value3 = -1;
            }
            int iIntValue = value3.intValue();
            if (iIntValue >= 0 && iIntValue < value2.size()) {
                DetailEntry detailEntry = (DetailEntry) CollectionsKt___CollectionsKt.getOrNull(value2, iIntValue);
                if (detailEntry == null) {
                    return;
                }
                String categoryCode = categoryItem.getCategoryCode();
                if (categoryCode == null) {
                    categoryCode = "";
                }
                detailEntry.setCategoryCode(categoryCode);
                String categoryName = categoryItem.getCategoryName();
                detailEntry.setCategoryName(categoryName != null ? categoryName : "");
                detailEntry.setCategoryIcon(categoryItem.getIcon());
                this.detailItems.setValue(value2);
                return;
            }
            String categoryCode2 = categoryItem.getCategoryCode();
            String str = categoryCode2 == null ? "" : categoryCode2;
            String categoryName2 = categoryItem.getCategoryName();
            value2.add(new DetailEntry(str, categoryName2 == null ? "" : categoryName2, categoryItem.getIcon(), null, null, 24, null));
            this.detailItems.setValue(value2);
            this.currentDetailIndex.setValue(Integer.valueOf(value2.size() - 1));
        }
    }

    public final void addNewDetail() {
        List<DetailEntry> value = this.detailItems.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        value.add(new DetailEntry(null, null, null, null, null, 31, null));
        this.detailItems.setValue(value);
        this.currentDetailIndex.setValue(Integer.valueOf(value.size() - 1));
        this.selectedCategoryIndex.setValue(-1);
        this.amountText.setValue("");
    }

    public final void setAmountText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.amountText.setValue(text);
        syncAmountToCurrentEntry();
    }

    public final void appendNumber(@NotNull String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        String value = this.amountText.getValue();
        if (value == null) {
            value = "";
        }
        String strExtractLastNumber = extractLastNumber(value);
        if (Intrinsics.areEqual(strExtractLastNumber, "0") && !Intrinsics.areEqual(number, ".")) {
            this.amountText.setValue(StringsKt___StringsKt.dropLast(value, 1) + number);
        } else {
            if ((StringsKt__StringsKt.contains$default((CharSequence) strExtractLastNumber, (CharSequence) ".", false, 2, (Object) null) && StringsKt__StringsKt.substringAfter$default(strExtractLastNumber, ".", (String) null, 2, (Object) null).length() >= 2) || strExtractLastNumber.length() >= 10) {
                return;
            }
            this.amountText.setValue(value + number);
        }
        syncAmountToCurrentEntry();
    }

    public final void appendDot() {
        String str;
        String value = this.amountText.getValue();
        if (value == null) {
            value = "";
        }
        String strExtractLastNumber = extractLastNumber(value);
        if (StringsKt__StringsKt.contains$default((CharSequence) strExtractLastNumber, (CharSequence) ".", false, 2, (Object) null)) {
            return;
        }
        if (strExtractLastNumber.length() == 0) {
            str = "0.";
        } else {
            str = strExtractLastNumber + '.';
        }
        MutableLiveData<String> mutableLiveData = this.amountText;
        if (!Intrinsics.areEqual(strExtractLastNumber, value)) {
            str = StringsKt___StringsKt.dropLast(value, strExtractLastNumber.length()) + str;
        }
        mutableLiveData.setValue(str);
        syncAmountToCurrentEntry();
    }

    public final void backspace() {
        String value = this.amountText.getValue();
        if (value == null) {
            value = "";
        }
        if (value.length() == 0) {
            return;
        }
        this.amountText.setValue(StringsKt___StringsKt.dropLast(value, 1));
        syncAmountToCurrentEntry();
    }

    public final void clearAmount() {
        this.amountText.setValue("");
        this.expressionParts.clear();
        syncAmountToCurrentEntry();
    }

    public final void appendOperator(@NotNull String operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        String value = this.amountText.getValue();
        if (value == null) {
            value = "";
        }
        if (value.length() == 0) {
            return;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(value, "+", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(value, "-", false, 2, null)) {
            this.amountText.setValue(StringsKt___StringsKt.dropLast(value, 1) + operator);
            return;
        }
        double dCalculateExpression = calculateExpression(value);
        this.amountText.setValue(formatResult(dCalculateExpression) + operator);
        syncAmountToCurrentEntry();
    }

    public final double evaluateExpression() {
        String value = this.amountText.getValue();
        if (value == null) {
            value = "";
        }
        if (value.length() == 0) {
            return 0.0d;
        }
        double dCalculateExpression = calculateExpression(value);
        this.amountText.setValue(formatResult(dCalculateExpression));
        syncAmountToCurrentEntry();
        return dCalculateExpression;
    }

    public final String extractLastNumber(String text) {
        if (text.length() == 0) {
            return "";
        }
        int length = text.length();
        if (StringsKt___StringsKt.last(text) == '+' || StringsKt___StringsKt.last(text) == '-') {
            return "";
        }
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(text); -1 < lastIndex; lastIndex--) {
            char cCharAt = text.charAt(lastIndex);
            if (cCharAt == '+' || cCharAt == '-') {
                String strSubstring = text.substring(lastIndex + 1, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        String strSubstring2 = text.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public final double calculateExpression(String text) {
        if (text.length() == 0) {
            return 0.0d;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(text, "+", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(text, "-", false, 2, null)) {
            text = StringsKt___StringsKt.dropLast(text, 1);
        }
        if (text.length() == 0) {
            return 0.0d;
        }
        StringBuilder sb = new StringBuilder();
        int length = text.length();
        double d = 0.0d;
        char c = '+';
        for (int i = 0; i < length; i++) {
            char cCharAt = text.charAt(i);
            if (cCharAt == '+' || cCharAt == '-') {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string);
                double dDoubleValue = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
                d = c == '+' ? d + dDoubleValue : d - dDoubleValue;
                sb = new StringBuilder();
                c = cCharAt;
            } else {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Double doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string2);
        double dDoubleValue2 = doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d;
        return c == '+' ? d + dDoubleValue2 : d - dDoubleValue2;
    }

    public final String formatResult(double value) {
        if (value < 0.0d) {
            return "0";
        }
        long j = (long) value;
        if (value == j) {
            return String.valueOf(j);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(value)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt__StringsKt.trimEnd(StringsKt__StringsKt.trimEnd(str, '0'), '.');
    }

    public final void syncAmountToCurrentEntry() {
        Integer value;
        DetailEntry detailEntry;
        List<DetailEntry> value2 = this.detailItems.getValue();
        if (value2 == null || (value = this.currentDetailIndex.getValue()) == null || (detailEntry = (DetailEntry) CollectionsKt___CollectionsKt.getOrNull(value2, value.intValue())) == null) {
            return;
        }
        String value3 = this.amountText.getValue();
        if (value3 == null) {
            value3 = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) value3, (CharSequence) "+", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) value3, (CharSequence) "-", false, 2, (Object) null)) {
            detailEntry.setAmount(formatResult(calculateExpression(value3)));
        } else {
            detailEntry.setAmount(value3);
        }
        this.detailItems.setValue(value2);
    }

    @NotNull
    public final String getFormattedDate() {
        Calendar value = this.selectedDate.getValue();
        if (value == null) {
            value = Calendar.getInstance();
        }
        String str = this.dateFormat.format(value.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String getFormattedDateTime() {
        Calendar value = this.selectedDate.getValue();
        if (value == null) {
            value = Calendar.getInstance();
        }
        String str = this.dateTimeFormat.format(value.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void setDate(int year, int month, int day) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day);
        this.selectedDate.setValue(calendar);
    }

    public final void setCurrentDetailNote(@NotNull String note) {
        Integer value;
        DetailEntry detailEntry;
        Intrinsics.checkNotNullParameter(note, "note");
        List<DetailEntry> value2 = this.detailItems.getValue();
        if (value2 == null || (value = this.currentDetailIndex.getValue()) == null || (detailEntry = (DetailEntry) CollectionsKt___CollectionsKt.getOrNull(value2, value.intValue())) == null) {
            return;
        }
        detailEntry.setNote(note);
        this.detailItems.setValue(value2);
    }

    public final boolean canComplete() {
        List<DetailEntry> value = this.detailItems.getValue();
        List<DetailEntry> list = value;
        if (list == null || list.isEmpty()) {
            return false;
        }
        List<DetailEntry> list2 = value;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (DetailEntry detailEntry : list2) {
                if (detailEntry.getCategoryCode().length() <= 0 || detailEntry.getAmount().length() <= 0) {
                    return false;
                }
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(detailEntry.getAmount());
                if ((doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d) <= 0.0d) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void complete(@Nullable Long id) {
        List<DetailEntry> value = this.detailItems.getValue();
        if (value == null) {
            return;
        }
        String value2 = this.selectedType.getValue();
        if (value2 == null) {
            value2 = BillItem.TYPE_EXPENSE;
        }
        String str = value2;
        Calendar value3 = this.selectedDate.getValue();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C215091(value, id, str, value3 != null ? value3.getTimeInMillis() : System.currentTimeMillis(), this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.bill.manual.ManualBillViewModel$complete$1 */
    /* JADX INFO: compiled from: ManualBillViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.manual.ManualBillViewModel$complete$1", m86453f = "ManualBillViewModel.kt", m86454i = {0}, m86455l = {445}, m86456m = "invokeSuspend", m86457n = {"results"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nManualBillViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualBillViewModel.kt\ncom/tmall/campus/bill/manual/ManualBillViewModel$complete$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n1#2:499\n*E\n"})
    public static final class C215091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $billTime;
        final /* synthetic */ Long $id;
        final /* synthetic */ List<DetailEntry> $items;
        final /* synthetic */ String $type;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ManualBillViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215091(List<DetailEntry> list, Long l, String str, long j, ManualBillViewModel manualBillViewModel, Continuation<? super C215091> continuation) {
            super(2, continuation);
            this.$items = list;
            this.$id = l;
            this.$type = str;
            this.$billTime = j;
            this.this$0 = manualBillViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215091(this.$items, this.$id, this.$type, this.$billTime, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00e5  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bf -> B:29:0x00c2). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            List arrayList;
            Iterator<DetailEntry> it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                it = this.$items.iterator();
                while (it.hasNext()) {
                }
                this.this$0._completedBills.setValue(arrayList);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterator<DetailEntry> it2 = (Iterator) this.L$1;
            List list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            it = it2;
            arrayList = list;
            Object objEditBill = obj;
            BaseResponse baseResponse = (BaseResponse) objEditBill;
            if (baseResponse != null || !baseResponse.getIsSuccessful()) {
                this.this$0._completeError.setValue(baseResponse == null ? baseResponse.getMessage() : null);
                return Unit.INSTANCE;
            }
            BillItem billItem = (BillItem) baseResponse.getData();
            if (billItem != null) {
                Boxing.boxBoolean(arrayList.add(billItem));
            }
            while (it.hasNext()) {
                DetailEntry next = it.next();
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(next.getAmount());
                if (doubleOrNull != null) {
                    double dDoubleValue = doubleOrNull.doubleValue();
                    if (dDoubleValue > 0.0d && next.getCategoryCode().length() != 0) {
                        BillRepository billRepository = BillRepository.INSTANCE;
                        Long l = this.$id;
                        String note = next.getNote();
                        if (note.length() == 0) {
                            note = next.getCategoryName();
                        }
                        String categoryCode = next.getCategoryCode();
                        String categoryName = next.getCategoryName();
                        String str = this.$type;
                        Double dBoxDouble = Boxing.boxDouble(dDoubleValue);
                        String note2 = next.getNote();
                        String str2 = note2.length() == 0 ? null : note2;
                        Long lBoxLong = Boxing.boxLong(this.$billTime);
                        this.L$0 = arrayList;
                        this.L$1 = it;
                        this.label = 1;
                        List list2 = arrayList;
                        Iterator<DetailEntry> it3 = it;
                        objEditBill = billRepository.editBill(l, note, categoryCode, categoryName, str, dBoxDouble, str2, null, lBoxLong, BillItem.SOURCE_MANUAL, this);
                        if (objEditBill == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        arrayList = list2;
                        it = it3;
                        BaseResponse baseResponse2 = (BaseResponse) objEditBill;
                        if (baseResponse2 != null) {
                        }
                        this.this$0._completeError.setValue(baseResponse2 == null ? baseResponse2.getMessage() : null);
                        return Unit.INSTANCE;
                    }
                }
                arrayList = arrayList;
                it = it;
            }
            this.this$0._completedBills.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    public final void onCategoryMoved(int fromPosition, int toPosition) {
        List<AccountCategory.CategoryItem> value = this.categories.getValue();
        if (value != null && fromPosition >= 0 && fromPosition < value.size() && toPosition >= 0 && toPosition < value.size()) {
            value.add(toPosition, value.remove(fromPosition));
            this.categories.setValue(value);
            Integer value2 = this.selectedCategoryIndex.getValue();
            if (value2 == null) {
                value2 = -1;
            }
            int iIntValue = value2.intValue();
            if (iIntValue == fromPosition) {
                this.selectedCategoryIndex.setValue(Integer.valueOf(toPosition));
                return;
            }
            if (fromPosition + 1 <= iIntValue && iIntValue <= toPosition) {
                this.selectedCategoryIndex.setValue(Integer.valueOf(iIntValue - 1));
            } else {
                if (toPosition > iIntValue || iIntValue >= fromPosition) {
                    return;
                }
                this.selectedCategoryIndex.setValue(Integer.valueOf(iIntValue + 1));
            }
        }
    }

    public final void saveCategoryOrder() {
        String value = this.selectedType.getValue();
        if (value == null) {
            value = BillItem.TYPE_EXPENSE;
        }
        List<AccountCategory.CategoryItem> value2 = this.categories.getValue();
        if (value2 == null) {
            return;
        }
        BillRepository billRepository = BillRepository.INSTANCE;
        List<AccountCategory.CategoryItem> list = value2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String categoryCode = ((AccountCategory.CategoryItem) it.next()).getCategoryCode();
            if (categoryCode != null) {
                arrayList.add(categoryCode);
            }
        }
        billRepository.saveCategoryOrder(value, arrayList);
        if (Intrinsics.areEqual(value, BillItem.TYPE_EXPENSE)) {
            this.expenseCategory.setValue(CollectionsKt___CollectionsKt.toList(list));
        } else {
            this.incomeCategory.setValue(CollectionsKt___CollectionsKt.toList(list));
        }
    }
}
