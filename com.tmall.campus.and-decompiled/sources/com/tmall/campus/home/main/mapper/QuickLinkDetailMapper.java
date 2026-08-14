package com.tmall.campus.home.main.mapper;

import com.tmall.campus.home.main.bean.QuickLinkDetail;
import com.tmall.campus.utils.BaseMapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QuickLinkDetailMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \n2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/home/main/mapper/QuickLinkDetailMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkDetailInfo;", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail;", "()V", "transform", "data", "index", "", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nQuickLinkDetailMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickLinkDetailMapper.kt\ncom/tmall/campus/home/main/mapper/QuickLinkDetailMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n1864#2,2:26\n1855#2,2:28\n1866#2:30\n*S KotlinDebug\n*F\n+ 1 QuickLinkDetailMapper.kt\ncom/tmall/campus/home/main/mapper/QuickLinkDetailMapper\n*L\n16#1:26,2\n19#1:28,2\n16#1:30\n*E\n"})
public final class QuickLinkDetailMapper extends BaseMapper<List<? extends QuickLinkDetail.QuickLinkDetailInfo>, QuickLinkDetail> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public List<QuickLinkDetail.QuickLinkDetailInfo> transform(@NotNull QuickLinkDetail data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        List<QuickLinkDetail.QuickLinkCategory> quickLinkCategoryList = data.getQuickLinkCategoryList();
        if (quickLinkCategoryList != null) {
            int i = 0;
            for (Object obj : quickLinkCategoryList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                QuickLinkDetail.QuickLinkCategory quickLinkCategory = (QuickLinkDetail.QuickLinkCategory) obj;
                arrayList.add(new QuickLinkDetail.QuickLinkDetailInfo(null, null, quickLinkCategory.getCategoryName(), null, quickLinkCategory.getCategoryName(), 0));
                List<QuickLinkDetail.QuickLinkDetailInfo> quickLinkList = quickLinkCategory.getQuickLinkList();
                if (quickLinkList != null) {
                    for (QuickLinkDetail.QuickLinkDetailInfo quickLinkDetailInfo : quickLinkList) {
                        arrayList.add(new QuickLinkDetail.QuickLinkDetailInfo(quickLinkDetailInfo.getIcon(), null, quickLinkDetailInfo.getTitle(), quickLinkDetailInfo.getJumpUrl(), quickLinkCategory.getCategoryName(), 1));
                    }
                }
                i = i2;
            }
        }
        return arrayList;
    }
}
