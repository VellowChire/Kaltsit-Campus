package com.tmall.campus.messager.session;

import com.alibaba.dingpaas.aim.AIMConversation;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionChangeListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u000b\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\f\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\r\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u000e\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u000f\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u0010\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u0011\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u0012\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u0013\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u0014\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016J$\u0010\u0015\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/messager/session/SessionChangeListener;", "Lcom/tmall/campus/messager/session/SimpleConvChangeListener;", "viewModel", "Lcom/tmall/campus/messager/session/BaseSessionViewModel;", "(Lcom/tmall/campus/messager/session/BaseSessionViewModel;)V", "onConvBizTypeChanged", "", "list", "Ljava/util/ArrayList;", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "Lkotlin/collections/ArrayList;", "onConvClearMessage", "onConvDraftChanged", "onConvExtensionChanged", "onConvLastMessageChanged", "onConvLocalExtensionChanged", "onConvNotificationChanged", "onConvStatusChanged", "onConvTopChanged", "onConvUTagsChanged", "onConvUnreadCountChanged", "onConvUserExtensionChanged", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SessionChangeListener extends SimpleConvChangeListener {

    @NotNull
    public final BaseSessionViewModel viewModel;

    public SessionChangeListener(@NotNull BaseSessionViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvStatusChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvLastMessageChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvBizTypeChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvUnreadCountChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvExtensionChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvLocalExtensionChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvUserExtensionChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvNotificationChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvTopChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvDraftChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvClearMessage(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvUTagsChanged(@Nullable ArrayList<AIMConversation> list) {
        this.viewModel.updateTargetSession$biz_messager_release(list);
    }
}
