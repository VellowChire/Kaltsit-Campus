package com.tmall.campus.baseschool;

import com.tmall.campus.baseschool.bean.CampusInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CampusChangeEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/baseschool/CampusChangeEvent;", "", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "campusInfo", "Lcom/tmall/campus/baseschool/bean/CampusInfo;", "getCampusInfo", "()Lcom/tmall/campus/baseschool/bean/CampusInfo;", "<init>", "(Lcom/tmall/campus/baseschool/bean/CampusInfo;)V", "campus_school_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CampusChangeEvent {

    @NotNull
    public final CampusInfo campusInfo;

    public CampusChangeEvent(@NotNull CampusInfo campusInfo) {
        Intrinsics.checkNotNullParameter(campusInfo, "campusInfo");
        this.campusInfo = campusInfo;
    }
}
