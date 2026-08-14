package com.tmall.campus.school;

import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.api.CampusDBRepository;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: compiled from: SchoolInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = "school", priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/school/SchoolInitJob;", "Ljava/lang/Runnable;", "()V", "injectMtopCampusHeader", "", "run", "Companion", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SchoolInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        injectMtopCampusHeader();
        CampusDBRepository.INSTANCE.refreshCampusDatabase();
    }

    public final void injectMtopCampusHeader() {
        CampusInfo campusInfo = SchoolUtils.INSTANCE.parseCampusInfo((String) KVPreferences.INSTANCE.get("campus", ""));
        if (campusInfo != null) {
            Map<String, String> mtopGlobalHeaders = Mtop.instance(Mtop.InterfaceC25476Id.INNER, AppInfo.getAppContext(), AppInfo.getTTID()).getMtopConfig().mtopGlobalHeaders;
            Intrinsics.checkNotNullExpressionValue(mtopGlobalHeaders, "mtopGlobalHeaders");
            mtopGlobalHeaders.put("x-campus-id", campusInfo.getId());
        }
    }
}
