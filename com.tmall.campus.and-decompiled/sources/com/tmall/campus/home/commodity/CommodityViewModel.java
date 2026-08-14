package com.tmall.campus.home.commodity;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingSource;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.launcher.review.VersionManager;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J*\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/CommodityViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_totalItemsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isFirstPageEmpty", "Landroidx/lifecycle/MutableLiveData;", "", "()Landroidx/lifecycle/MutableLiveData;", "totalItemsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getTotalItemsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "getLoadPageId", "", "loadCommodityFlow", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "channelType", "searchKeyword", "setTotalItems", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommodityViewModel extends ViewModel {

    @NotNull
    public final MutableStateFlow<Integer> _totalItemsFlow;

    @NotNull
    public final MutableLiveData<Boolean> isFirstPageEmpty = new MutableLiveData<>();

    @NotNull
    public final StateFlow<Integer> totalItemsFlow;

    public CommodityViewModel() {
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._totalItemsFlow = MutableStateFlow;
        this.totalItemsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    @NotNull
    public final MutableLiveData<Boolean> isFirstPageEmpty() {
        return this.isFirstPageEmpty;
    }

    @NotNull
    public final StateFlow<Integer> getTotalItemsFlow() {
        return this.totalItemsFlow;
    }

    public final void setTotalItems(int count) {
        this._totalItemsFlow.setValue(Integer.valueOf(count));
    }

    public final String getLoadPageId() {
        String value = VersionManager.INSTANCE.getLatestVersionInfo().getValue();
        AppInfo appInfo = AppInfo.INSTANCE;
        if (Intrinsics.areEqual(value, appInfo.getAppVersionName())) {
            return "904002";
        }
        return appInfo.getEnv() == 0 ? "898001" : "893009";
    }

    public static /* synthetic */ Flow loadCommodityFlow$default(CommodityViewModel commodityViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return commodityViewModel.loadCommodityFlow(str, str2);
    }

    @NotNull
    public final Flow<PagingData<CommodityInfo>> loadCommodityFlow(@Nullable final String channelType, @Nullable final String searchKeyword) {
        final String loadPageId = getLoadPageId();
        return CachedPagingDataKt.cachedIn(new Pager(new PagingConfig(24, 0, false, 24, 0, 0, 54, null), null, new Function0<PagingSource<Integer, CommodityInfo>>() { // from class: com.tmall.campus.home.commodity.CommodityViewModel.loadCommodityFlow.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final PagingSource<Integer, CommodityInfo> invoke() {
                CommodityPagingSource commodityPagingSource = new CommodityPagingSource(loadPageId, channelType, searchKeyword, this.getTotalItemsFlow(), ViewModelKt.getViewModelScope(this));
                final CommodityViewModel commodityViewModel = this;
                commodityPagingSource.setPageSizeListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.commodity.CommodityViewModel$loadCommodityFlow$1$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        commodityViewModel.isFirstPageEmpty().setValue(Boolean.valueOf(z));
                    }
                });
                return commodityPagingSource;
            }
        }, 2, null).getFlow(), ViewModelKt.getViewModelScope(this));
    }
}
