package com.tmall.campus.bill.api;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.anythink.core.common.p119f.C4576a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.bill.bean.AccountCategory;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.bill.bean.BillRenderResponse;
import com.tmall.campus.bill.bean.HomeSummaryResponse;
import com.tmall.campus.bill.bean.SimpleResult;
import com.tmall.campus.user.UserKVPreferences;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bC\u0010DJ\"\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ6\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ~\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001fH\u0086@¢\u0006\u0004\b!\u0010\"J\"\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b$\u0010%J*\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00042\u0006\u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f2\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b1\u00102J\"\u00105\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u00042\u0006\u00104\u001a\u000203H\u0086@¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010:\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b:\u0010;R\u001c\u0010>\u001a\n =*\u0004\u0018\u00010<0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, m86443d2 = {"Lcom/tmall/campus/bill/api/BillRepository;", "", "", C4576a.a.f11998j, "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/bill/bean/HomeSummaryResponse;", "getHomeSummary", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomeSummaryCache", "(Ljava/lang/String;)Lcom/tmall/campus/bill/bean/HomeSummaryResponse;", RemoteMessageConst.INPUT_TYPE, "content", XQRichTextView.IMAGE_URL, "Lcom/tmall/campus/bill/bean/BillRenderResponse;", "renderBill", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "title", "categoryCode", "categoryName", "type", "", "amount", "remark", "imgList", "billTime", "source", "Lcom/tmall/campus/bill/bean/BillItem;", "editBill", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "items", "batchConfirmBills", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/bill/bean/SimpleResult;", "deleteBill", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "budgetMonth", "budgetAmount", "setBudget", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", DXDataParserVideoControlConfig.ORDER, "", "saveCategoryOrder", "(Ljava/lang/String;Ljava/util/List;)V", "getCategoryOrder", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/tmall/campus/bill/bean/AccountCategory;", "getAccountCategory", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "autoEnabled", "setAutoBillConfig", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data", "saveHomeSummaryCache", "(Ljava/lang/String;Lcom/tmall/campus/bill/bean/HomeSummaryResponse;)V", "parseBillTimeToMillis", "(Ljava/lang/String;)Ljava/lang/Long;", "Lcom/tmall/campus/bill/api/BillApiService;", "kotlin.jvm.PlatformType", "apiService", "Lcom/tmall/campus/bill/api/BillApiService;", "Ljava/text/SimpleDateFormat;", "dateTimeFormat", "Ljava/text/SimpleDateFormat;", "<init>", "()V", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBillRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillRepository.kt\ncom/tmall/campus/bill/api/BillRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n766#2:127\n857#2,2:128\n*S KotlinDebug\n*F\n+ 1 BillRepository.kt\ncom/tmall/campus/bill/api/BillRepository\n*L\n118#1:127\n118#1:128,2\n*E\n"})
public final class BillRepository {

    @NotNull
    public static final BillRepository INSTANCE = new BillRepository();
    public static final BillApiService apiService = (BillApiService) APICenter.get().create(BillApiService.class);

    @NotNull
    public static final SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: com.tmall.campus.bill.api.BillRepository$getHomeSummary$1 */
    /* JADX INFO: compiled from: BillRepository.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bill.api.BillRepository", m86453f = "BillRepository.kt", m86454i = {0, 0}, m86455l = {28}, m86456m = "getHomeSummary", m86457n = {"this", C4576a.a.f11998j}, m86458s = {"L$0", "L$1"})
    public static final class C214451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C214451(Continuation<? super C214451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BillRepository.this.getHomeSummary(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getHomeSummary(@NotNull String str, @NotNull Continuation<? super BaseResponse<HomeSummaryResponse>> continuation) {
        C214451 c214451;
        BaseResponse baseResponse;
        BillRepository billRepository;
        if (continuation instanceof C214451) {
            c214451 = (C214451) continuation;
            int i = c214451.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c214451.label = i - Integer.MIN_VALUE;
            } else {
                c214451 = new C214451(continuation);
            }
        }
        Object objExecuteImpl = c214451.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c214451.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecuteImpl);
            APICall<HomeSummaryResponse> aPICallHomeSummary = apiService.homeSummary(str);
            if (aPICallHomeSummary == null) {
                baseResponse = null;
                billRepository = this;
                if (baseResponse != null && baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
                    billRepository.saveHomeSummaryCache(str, (HomeSummaryResponse) baseResponse.getData());
                }
                return baseResponse;
            }
            c214451.L$0 = this;
            c214451.L$1 = str;
            c214451.label = 1;
            objExecuteImpl = MtopResponseExtensionsKt.executeImpl(aPICallHomeSummary, c214451);
            if (objExecuteImpl == coroutine_suspended) {
                return coroutine_suspended;
            }
            billRepository = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c214451.L$1;
            billRepository = (BillRepository) c214451.L$0;
            ResultKt.throwOnFailure(objExecuteImpl);
        }
        baseResponse = (BaseResponse) objExecuteImpl;
        if (baseResponse != null) {
            billRepository.saveHomeSummaryCache(str, (HomeSummaryResponse) baseResponse.getData());
        }
        return baseResponse;
    }

    @Nullable
    public final HomeSummaryResponse getHomeSummaryCache(@NotNull String month) {
        Intrinsics.checkNotNullParameter(month, "month");
        String string = UserKVPreferences.INSTANCE.getString("bill_home_summary_" + month, "");
        if (string == null || string.length() == 0) {
            return null;
        }
        try {
            return (HomeSummaryResponse) JSON.parseObject(string, HomeSummaryResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void saveHomeSummaryCache(String month, HomeSummaryResponse data) {
        if (data == null) {
            return;
        }
        String jSONString = JSON.toJSONString(data);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        UserKVPreferences.INSTANCE.putString("bill_home_summary_" + month, jSONString);
    }

    @Nullable
    public final Object renderBill(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super BaseResponse<BillRenderResponse>> continuation) {
        APICall<BillRenderResponse> aPICallBillRender = apiService.billRender(str, str2, str3);
        if (aPICallBillRender == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallBillRender, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object editBill(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Double d, @Nullable String str5, @Nullable String str6, @Nullable Long l2, @Nullable String str7, @NotNull Continuation<? super BaseResponse<BillItem>> continuation) {
        APICall<BillItem> aPICallBillEdit = apiService.billEdit(l, str, str2, str3, str4, d, str5, str6, l2, str7);
        if (aPICallBillEdit == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallBillEdit, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    public final Long parseBillTimeToMillis(String billTime) {
        if (billTime == null || billTime.length() == 0) {
            return null;
        }
        try {
            Date date = dateTimeFormat.parse(billTime);
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Object batchConfirmBills(@NotNull List<BillItem> list, @NotNull Continuation<? super BaseResponse<BillRenderResponse>> continuation) {
        JSONArray jSONArray = new JSONArray();
        for (BillItem billItem : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", billItem.getId());
            jSONObject.put("categoryCode", billItem.getCategoryCode());
            jSONObject.put("categoryName", billItem.getCategoryName());
            jSONObject.put("type", billItem.getType());
            jSONObject.put("amount", billItem.getAmount());
            jSONObject.put("remark", billItem.getRemark());
            jSONObject.put("imgList", (Object) null);
            jSONObject.put("billTime", parseBillTimeToMillis(billItem.getBillTime()));
            jSONObject.put("source", billItem.getSource());
            jSONArray.add(jSONObject);
        }
        BillApiService billApiService = apiService;
        String jSONString = jSONArray.toJSONString();
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        APICall<BillRenderResponse> aPICallBillBatchConfirm = billApiService.billBatchConfirm(jSONString);
        if (aPICallBillBatchConfirm == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallBillBatchConfirm, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object deleteBill(long j, @NotNull Continuation<? super BaseResponse<SimpleResult>> continuation) {
        APICall<SimpleResult> aPICallBillDelete = apiService.billDelete(j);
        if (aPICallBillDelete == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallBillDelete, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    @Nullable
    public final Object setBudget(@NotNull String str, double d, @NotNull Continuation<? super BaseResponse<SimpleResult>> continuation) {
        APICall<SimpleResult> aPICallBudgetSet = apiService.budgetSet(str, d);
        if (aPICallBudgetSet == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallBudgetSet, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }

    public final void saveCategoryOrder(@NotNull String type, @NotNull List<String> order) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(order, "order");
        UserKVPreferences.INSTANCE.putString("bill_category_order_" + type, CollectionsKt___CollectionsKt.joinToString$default(order, SymbolExpUtil.SYMBOL_COMMA, null, null, 0, null, null, 62, null));
    }

    @Nullable
    public final List<String> getCategoryOrder(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String string = UserKVPreferences.INSTANCE.getString("bill_category_order_" + type, "");
        if (string == null || string.length() == 0) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final Object getAccountCategory(@NotNull Continuation<? super BaseResponse<AccountCategory>> continuation) {
        APICall<AccountCategory> accountCategory = apiService.getAccountCategory();
        if (accountCategory == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(accountCategory, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }

    @Nullable
    public final Object setAutoBillConfig(int i, @NotNull Continuation<? super BaseResponse<SimpleResult>> continuation) {
        APICall<SimpleResult> aPICallAutoBillConfigSet = apiService.autoBillConfigSet(i);
        if (aPICallAutoBillConfigSet == null) {
            return null;
        }
        Object objExecuteImplUseFailServMessage = MtopResponseExtensionsKt.executeImplUseFailServMessage(aPICallAutoBillConfigSet, continuation);
        return objExecuteImplUseFailServMessage == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImplUseFailServMessage : (BaseResponse) objExecuteImplUseFailServMessage;
    }
}
