package com.alibaba.dingpaas.aim;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMConvListListener {
    void onAddedConversations(ArrayList<AIMConversation> arrayList);

    void onRefreshedConversations(ArrayList<AIMConversation> arrayList);

    void onRemovedConversations(ArrayList<String> arrayList);
}
