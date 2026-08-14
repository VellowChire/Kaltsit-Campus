package com.tmall.campus.messager.service.order;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.messager.service.api.CustomerServiceApiRepository;
import com.tmall.campus.messager.service.api.Data;
import com.tmall.campus.messager.service.api.OrderListInfo;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderListViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\tR\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\"¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/messager/service/order/OrderListViewModel;", "Landroidx/lifecycle/ViewModel;", "", "loadFirstPage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextPage", "", "pageNum", "getOrderList", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "curPage", "I", "getCurPage", "()I", "setCurPage", "(I)V", "", "bizId", "Ljava/lang/String;", "getBizId", "()Ljava/lang/String;", "setBizId", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/messager/service/api/OrderListInfo;", "orderListResponse", "Landroidx/lifecycle/MutableLiveData;", "getOrderListResponse", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "(Landroidx/lifecycle/MutableLiveData;)V", "<init>", "()V", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class OrderListViewModel extends ViewModel {

    @Nullable
    public String bizId;
    public int curPage;

    @NotNull
    public final MutableLiveData<BaseResponse<OrderListInfo>> orderListResponse = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.order.OrderListViewModel$getOrderList$1 */
    /* JADX INFO: compiled from: OrderListViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.order.OrderListViewModel", m86453f = "OrderListViewModel.kt", m86454i = {0, 0}, m86455l = {29}, m86456m = "getOrderList", m86457n = {"this", "pageNum"}, m86458s = {"L$0", "I$0"})
    public static final class C225811 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C225811(Continuation<? super C225811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrderListViewModel.this.getOrderList(0, this);
        }
    }

    public final int getCurPage() {
        return this.curPage;
    }

    public final void setBizId(@Nullable String str) {
        this.bizId = str;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<OrderListInfo>> getOrderListResponse() {
        return this.orderListResponse;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getOrderList(int i, Continuation<? super Unit> continuation) {
        C225811 c225811;
        OrderListViewModel orderListViewModel;
        List listEmptyList;
        Data data;
        List<OrderResponses> orderListResponses;
        if (continuation instanceof C225811) {
            c225811 = (C225811) continuation;
            int i2 = c225811.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c225811.label = i2 - Integer.MIN_VALUE;
            } else {
                c225811 = new C225811(continuation);
            }
        }
        Object orderList = c225811.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c225811.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(orderList);
            CustomerServiceApiRepository customerServiceApiRepository = CustomerServiceApiRepository.INSTANCE;
            String str = this.bizId;
            c225811.L$0 = this;
            c225811.I$0 = i;
            c225811.label = 1;
            orderList = customerServiceApiRepository.getOrderList(i, str, c225811);
            if (orderList == coroutine_suspended) {
                return coroutine_suspended;
            }
            orderListViewModel = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c225811.I$0;
            orderListViewModel = (OrderListViewModel) c225811.L$0;
            ResultKt.throwOnFailure(orderList);
        }
        BaseResponse<OrderListInfo> baseResponse = (BaseResponse) orderList;
        if (baseResponse == null || !baseResponse.getIsSuccessful()) {
            orderListViewModel.orderListResponse.postValue(baseResponse);
            if (i > 1) {
                orderListViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
            }
            return Unit.INSTANCE;
        }
        orderListViewModel.curPage = i;
        orderListViewModel.orderListResponse.postValue(baseResponse);
        OrderListInfo data2 = baseResponse.getData();
        if (data2 == null || (data = data2.getData()) == null || (orderListResponses = data.getOrderListResponses()) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(orderListResponses)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.size() >= 10) {
            orderListViewModel.loadState.postValue(new LoadState.NotLoading(false));
        } else if (i <= 1) {
            orderListViewModel.loadState.postValue(LoadState.None.INSTANCE);
        } else {
            orderListViewModel.loadState.postValue(new LoadState.NotLoading(true));
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object loadFirstPage(@NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        Object orderList = getOrderList(1, continuation);
        return orderList == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orderList : Unit.INSTANCE;
    }

    @Nullable
    public final Object loadNextPage(@NotNull Continuation<? super Unit> continuation) {
        Object orderList = getOrderList(this.curPage + 1, continuation);
        return orderList == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orderList : Unit.INSTANCE;
    }
}
