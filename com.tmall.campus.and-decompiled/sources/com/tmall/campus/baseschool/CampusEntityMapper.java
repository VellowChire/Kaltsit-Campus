package com.tmall.campus.baseschool;

import com.tmall.campus.baseschool.bean.CampusListInfo;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.utils.BaseMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusEntityMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/baseschool/CampusEntityMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/baseschool/db/entity/CampusEntity;", "Lcom/tmall/campus/baseschool/bean/CampusListInfo$RemoteCampusInfo;", "()V", "transform", "data", "index", "", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusEntityMapper extends BaseMapper<CampusEntity, CampusListInfo.RemoteCampusInfo> {
    @Override // com.tmall.campus.utils.BaseMapper
    @Nullable
    public CampusEntity transform(@NotNull CampusListInfo.RemoteCampusInfo data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getId() == null) {
            return null;
        }
        return new CampusEntity(data.getId(), data.getSchoolId(), data.getProvinceName(), data.getCityName(), data.getDistrictName(), data.getProvinceCode(), data.getCityCode(), data.getDistrictCode(), data.getDetailedAddress(), data.getCampusName(), data.getCampusType(), data.getLongitude(), data.getLatitude(), data.getAppEnv(), data.getStatus(), null);
    }
}
