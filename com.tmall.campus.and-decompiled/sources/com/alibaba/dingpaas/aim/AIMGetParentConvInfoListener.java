package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMGetParentConvInfoListener {
    void onFailure(DPSError dPSError);

    void onSuccess(ArrayList<AIMParentConversationInfo> arrayList);
}
