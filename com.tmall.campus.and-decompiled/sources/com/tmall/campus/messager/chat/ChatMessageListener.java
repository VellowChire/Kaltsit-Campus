package com.tmall.campus.messager.chat;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgListener;
import com.alibaba.dingpaas.aim.AIMNewMessage;
import com.tmall.campus.messager.chat.bean.DisplayInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatMessageListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatMessageListener;", "Lcom/alibaba/dingpaas/aim/AIMMsgListener;", "viewModel", "Lcom/tmall/campus/messager/chat/BaseChatViewModel;", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "(Lcom/tmall/campus/messager/chat/BaseChatViewModel;)V", "onAddedMessages", "", "list", "Ljava/util/ArrayList;", "Lcom/alibaba/dingpaas/aim/AIMNewMessage;", "onRemovedMessages", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "onStoredMessages", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChatMessageListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatMessageListener.kt\ncom/tmall/campus/messager/chat/ChatMessageListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class ChatMessageListener implements AIMMsgListener {

    @NotNull
    public final BaseChatViewModel<? extends DisplayInfo> viewModel;

    @Override // com.alibaba.dingpaas.aim.AIMMsgListener
    public void onRemovedMessages(@Nullable ArrayList<AIMMessage> list) {
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgListener
    public void onStoredMessages(@Nullable ArrayList<AIMMessage> list) {
    }

    public ChatMessageListener(@NotNull BaseChatViewModel<? extends DisplayInfo> viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgListener
    public void onAddedMessages(@Nullable ArrayList<AIMNewMessage> list) {
        if (list != null) {
            this.viewModel.addMessages(list);
        }
    }
}
