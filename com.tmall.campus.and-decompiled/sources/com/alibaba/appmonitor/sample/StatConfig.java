package com.alibaba.appmonitor.sample;

import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@TableName("ap_stat")
public class StatConfig extends AMConifg {

    @Column("detail")
    public int detail;

    public boolean isDetail() {
        return this.detail == 1;
    }

    public boolean isDetail(String str, String str2) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return detail(arrayList);
    }

    public final boolean detail(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return isDetail();
        }
        String strRemove = arrayList.remove(0);
        if (isContains(strRemove)) {
            return ((StatConfig) getNext(strRemove)).detail(arrayList);
        }
        return isDetail();
    }
}
