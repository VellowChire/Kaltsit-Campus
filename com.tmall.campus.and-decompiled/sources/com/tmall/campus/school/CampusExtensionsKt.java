package com.tmall.campus.school;

import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CampusExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\b\u0012\u0004\u0012\u00020\u00040\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"campusInfoMapper", "Lcom/tmall/campus/school/CampusInfoMapper;", "toCampusInfo", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "toCampusInfoList", "", "biz_school_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusExtensionsKt {

    @NotNull
    public static final CampusInfoMapper campusInfoMapper = new CampusInfoMapper();

    @NotNull
    public static final CampusInfo toCampusInfo(@NotNull CampusEntity campusEntity) {
        Intrinsics.checkNotNullParameter(campusEntity, "<this>");
        return campusInfoMapper.transform(campusEntity, -1);
    }

    @NotNull
    public static final List<CampusInfo> toCampusInfoList(@NotNull List<CampusEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return campusInfoMapper.transform(list);
    }
}
