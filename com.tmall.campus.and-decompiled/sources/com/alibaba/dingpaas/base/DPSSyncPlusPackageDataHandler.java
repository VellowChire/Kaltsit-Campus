package com.alibaba.dingpaas.base;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface DPSSyncPlusPackageDataHandler {
    String onGetTag();

    void onReceived(ArrayList<DPSSyncData> arrayList, DPSSyncDataExtend dPSSyncDataExtend, DPSSyncPlusAck dPSSyncPlusAck);

    ArrayList<Integer> onSupportTypes();
}
