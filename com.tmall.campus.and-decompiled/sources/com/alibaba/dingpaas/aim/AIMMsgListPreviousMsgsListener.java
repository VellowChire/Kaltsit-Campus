package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMMsgListPreviousMsgsListener {
    void onFailure(ArrayList<ArrayList<AIMMessage>> arrayList, DPSError dPSError);

    void onSuccess(ArrayList<AIMMessage> arrayList, boolean z);
}
