package com.p1274qq.p1275e.comm.p1276pi;

import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface NUADI extends IBiddingLoss {
    String getAdNetWorkName();

    void loadData(int i);

    void loadData(int i, LoadAdParams loadAdParams);

    void setCategories(List<String> list);

    void setMaxVideoDuration(int i);

    void setMinVideoDuration(int i);

    void setVastClassName(String str);
}
