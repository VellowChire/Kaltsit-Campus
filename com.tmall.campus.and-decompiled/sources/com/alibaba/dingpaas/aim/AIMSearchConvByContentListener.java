package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMSearchConvByContentListener {
    void onFailure(DPSError dPSError);

    void onSuccess(ArrayList<AIMSearchConversationResult> arrayList, int i);
}
