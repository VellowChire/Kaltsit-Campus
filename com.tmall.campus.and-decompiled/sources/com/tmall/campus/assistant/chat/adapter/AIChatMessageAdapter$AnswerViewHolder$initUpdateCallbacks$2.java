package com.tmall.campus.assistant.chat.adapter;

import com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter;
import com.tmall.campus.assistant.chat.bean.AIChatMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AIChatMessageAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public /* synthetic */ class AIChatMessageAdapter$AnswerViewHolder$initUpdateCallbacks$2 extends FunctionReferenceImpl implements Function2<AIChatMessage, Integer, Unit> {
    public AIChatMessageAdapter$AnswerViewHolder$initUpdateCallbacks$2(Object obj) {
        super(2, obj, AIChatMessageAdapter.AnswerViewHolder.class, "updateStatus", "updateStatus(Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Unit mo86887invoke(AIChatMessage aIChatMessage, Integer num) {
        invoke(aIChatMessage, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull AIChatMessage p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AIChatMessageAdapter.AnswerViewHolder) this.receiver).updateStatus(p0, i);
    }
}
