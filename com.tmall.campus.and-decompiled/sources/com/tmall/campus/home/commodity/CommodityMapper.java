package com.tmall.campus.home.commodity;

import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.home.commodity.bean.RecommendCommodityResourceCode;
import com.tmall.campus.home.main.bean.MainPageInfo;
import com.tmall.campus.utils.BaseMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004J \u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/CommodityMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "Lcom/tmall/campus/home/main/bean/MainPageInfo;", "()V", "hasNextPage", "", "data", "transform", "index", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommodityMapper extends BaseMapper<List<? extends CommodityInfo>, MainPageInfo> {
    @Override // com.tmall.campus.utils.BaseMapper
    @Nullable
    public List<CommodityInfo> transform(@NotNull MainPageInfo data, int index) {
        RecommendCommodityResourceCode.AppItemRecommendRecallResDTO appItemRecommendRecallResDTO;
        MainPageInfo.MainPageContent data2;
        RecommendCommodityResourceCode recommendCommodityResourceCode;
        RecommendCommodityResourceCode.RecommendCommodityCode recommendCommodityCode;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            MainPageInfo.MainPageData resultValue = data.getResultValue();
            List<RecommendCommodityResourceCode.CommodityList> data3 = (resultValue == null || (data2 = resultValue.getData()) == null || (recommendCommodityResourceCode = data2.getRecommendCommodityResourceCode()) == null || (recommendCommodityCode = recommendCommodityResourceCode.getRecommendCommodityCode()) == null) ? null : recommendCommodityCode.getData();
            List<RecommendCommodityResourceCode.CommodityList> list = data3;
            if (list == null || list.isEmpty() || (appItemRecommendRecallResDTO = data3.get(0).getAppItemRecommendRecallResDTO()) == null) {
                return null;
            }
            return appItemRecommendRecallResDTO.getItemRecommendRecallDTOList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final boolean hasNextPage(@NotNull MainPageInfo data) {
        RecommendCommodityResourceCode.AppItemRecommendRecallResDTO appItemRecommendRecallResDTO;
        Boolean hasNextPage;
        MainPageInfo.MainPageContent data2;
        RecommendCommodityResourceCode recommendCommodityResourceCode;
        RecommendCommodityResourceCode.RecommendCommodityCode recommendCommodityCode;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            MainPageInfo.MainPageData resultValue = data.getResultValue();
            List<RecommendCommodityResourceCode.CommodityList> data3 = (resultValue == null || (data2 = resultValue.getData()) == null || (recommendCommodityResourceCode = data2.getRecommendCommodityResourceCode()) == null || (recommendCommodityCode = recommendCommodityResourceCode.getRecommendCommodityCode()) == null) ? null : recommendCommodityCode.getData();
            List<RecommendCommodityResourceCode.CommodityList> list = data3;
            if (list == null || list.isEmpty() || (appItemRecommendRecallResDTO = data3.get(0).getAppItemRecommendRecallResDTO()) == null || (hasNextPage = appItemRecommendRecallResDTO.getHasNextPage()) == null) {
                return false;
            }
            return hasNextPage.booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
