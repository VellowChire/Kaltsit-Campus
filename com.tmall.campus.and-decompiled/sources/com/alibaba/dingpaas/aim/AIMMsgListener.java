package com.alibaba.dingpaas.aim;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMMsgListener {
    void onAddedMessages(ArrayList<AIMNewMessage> arrayList);

    void onRemovedMessages(ArrayList<AIMMessage> arrayList);

    void onStoredMessages(ArrayList<AIMMessage> arrayList);
}
