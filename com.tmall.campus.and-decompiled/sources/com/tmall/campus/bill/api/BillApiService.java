package com.tmall.campus.bill.api;

import com.anythink.core.common.p119f.C4576a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.bill.bean.AccountCategory;
import com.tmall.campus.bill.bean.BillItem;
import com.tmall.campus.bill.bean.BillRenderResponse;
import com.tmall.campus.bill.bean.HomeSummaryResponse;
import com.tmall.campus.bill.bean.SimpleResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J;\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\b\u0010\tJ\u0091\u0001\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00062\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00062\b\b\u0001\u0010\u001f\u001a\u00020\u00022\b\b\u0001\u0010 \u001a\u00020\u0010H'¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\u0006H'¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010\u00062\b\b\u0001\u0010&\u001a\u00020\u0002H'¢\u0006\u0004\b(\u0010\u001bJ#\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u00062\b\b\u0001\u0010*\u001a\u00020)H'¢\u0006\u0004\b+\u0010,¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/bill/api/BillApiService;", "", "", RemoteMessageConst.INPUT_TYPE, "content", XQRichTextView.IMAGE_URL, "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/bill/bean/BillRenderResponse;", "billRender", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "", "id", "title", "categoryCode", "categoryName", "type", "", "amount", "remark", "imgList", "billTime", "source", "Lcom/tmall/campus/bill/bean/BillItem;", "billEdit", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "bills", "billBatchConfirm", "(Ljava/lang/String;)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/bill/bean/SimpleResult;", "billDelete", "(J)Lcom/tmall/campus/apicenter/APICall;", "budgetMonth", "budgetAmount", "budgetSet", "(Ljava/lang/String;D)Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/bill/bean/AccountCategory;", "getAccountCategory", "()Lcom/tmall/campus/apicenter/APICall;", C4576a.a.f11998j, "Lcom/tmall/campus/bill/bean/HomeSummaryResponse;", "homeSummary", "", "autoEnabled", "autoBillConfigSet", "(I)Lcom/tmall/campus/apicenter/APICall;", "biz_bill_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface BillApiService {
    @API(value = "mtop.tmall.campus.content.ai.accounting.autobill.config.set", version = "1.0")
    @Nullable
    APICall<SimpleResult> autoBillConfigSet(@Field("autoEnabled") int autoEnabled);

    @API(value = "mtop.tmall.campus.content.ai.accounting.bill.batchconfirm", version = "1.0")
    @Nullable
    APICall<BillRenderResponse> billBatchConfirm(@Field("bills") @NotNull String bills);

    @API(value = "mtop.tmall.campus.content.ai.accounting.bill.delete", version = "1.0")
    @Nullable
    APICall<SimpleResult> billDelete(@Field("id") long id);

    @API(value = "mtop.tmall.campus.content.ai.accounting.bill.edit", version = "1.0")
    @Nullable
    APICall<BillItem> billEdit(@Field("id") @Nullable Long id, @Field("title") @Nullable String title, @Field("categoryCode") @Nullable String categoryCode, @Field("categoryName") @Nullable String categoryName, @Field("type") @Nullable String type, @Field("amount") @Nullable Double amount, @Field("remark") @Nullable String remark, @Field("imgList") @Nullable String imgList, @Field("billTime") @Nullable Long billTime, @Field("source") @Nullable String source);

    @API(value = "mtop.tmall.campus.content.ai.accounting.bill.render", version = "1.0")
    @Nullable
    APICall<BillRenderResponse> billRender(@Field(RemoteMessageConst.INPUT_TYPE) @NotNull String inputType, @Field("content") @Nullable String content, @Field(XQRichTextView.IMAGE_URL) @Nullable String imageUrl);

    @API(value = "mtop.tmall.campus.content.ai.accounting.budget.set", version = "1.0")
    @Nullable
    APICall<SimpleResult> budgetSet(@Field("budgetMonth") @NotNull String budgetMonth, @Field("budgetAmount") double budgetAmount);

    @API(value = "mtop.tmall.campus.content.ai.accounting.bill.category.list", version = "1.0")
    @Nullable
    APICall<AccountCategory> getAccountCategory();

    @API(value = "mtop.tmall.campus.content.ai.accounting.home.summary", version = "1.0")
    @Nullable
    APICall<HomeSummaryResponse> homeSummary(@Field(C4576a.a.f11998j) @NotNull String month);
}
