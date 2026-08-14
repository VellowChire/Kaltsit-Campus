package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSError;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMGroupGetMembersListener {
    void onFailure(DPSError dPSError);

    void onLocal(ArrayList<AIMGroupMember> arrayList);

    void onRefresh(ArrayList<AIMGroupMember> arrayList);
}
