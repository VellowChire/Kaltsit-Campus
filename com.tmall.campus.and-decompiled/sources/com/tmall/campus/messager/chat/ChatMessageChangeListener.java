package com.tmall.campus.messager.chat;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgChangeListener;
import com.alibaba.dingpaas.aim.AIMMsgSendMediaProgress;
import com.tmall.campus.messager.chat.bean.DisplayInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatMessageChangeListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0018\u0010\r\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatMessageChangeListener;", "Lcom/alibaba/dingpaas/aim/AIMMsgChangeListener;", "viewModel", "Lcom/tmall/campus/messager/chat/BaseChatViewModel;", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "(Lcom/tmall/campus/messager/chat/BaseChatViewModel;)V", "onMsgExtensionChanged", "", "list", "Ljava/util/ArrayList;", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "onMsgLocalExtensionChanged", "onMsgReadStatusChanged", "onMsgRecalled", "onMsgSendMediaProgressChanged", "Lcom/alibaba/dingpaas/aim/AIMMsgSendMediaProgress;", "onMsgStatusChanged", "onMsgUnreadCountChanged", "onMsgUserExtensionChanged", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ChatMessageChangeListener implements AIMMsgChangeListener {

    @NotNull
    public final BaseChatViewModel<? extends DisplayInfo> viewModel;

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgSendMediaProgressChanged(@Nullable AIMMsgSendMediaProgress list) {
    }

    public ChatMessageChangeListener(@NotNull BaseChatViewModel<? extends DisplayInfo> viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgUnreadCountChanged(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgReadStatusChanged(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgExtensionChanged(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgLocalExtensionChanged(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgUserExtensionChanged(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgRecalled(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }

    @Override // com.alibaba.dingpaas.aim.AIMMsgChangeListener
    public void onMsgStatusChanged(@Nullable ArrayList<AIMMessage> list) {
        this.viewModel.updateTargetMessage(list);
    }
}
