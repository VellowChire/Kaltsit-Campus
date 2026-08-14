package com.tmall.campus.messager.chat;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MessageOp.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/MessageOp;", "", "(Ljava/lang/String;I)V", "Copy", "Recall", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MessageOp {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MessageOp[] $VALUES;
    public static final MessageOp Copy = new MessageOp("Copy", 0);
    public static final MessageOp Recall = new MessageOp("Recall", 1);

    private static final /* synthetic */ MessageOp[] $values() {
        return new MessageOp[]{Copy, Recall};
    }

    @NotNull
    public static EnumEntries<MessageOp> getEntries() {
        return $ENTRIES;
    }

    public static MessageOp valueOf(String str) {
        return (MessageOp) Enum.valueOf(MessageOp.class, str);
    }

    public static MessageOp[] values() {
        return (MessageOp[]) $VALUES.clone();
    }

    private MessageOp(String str, int i) {
    }

    static {
        MessageOp[] messageOpArr$values = $values();
        $VALUES = messageOpArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(messageOpArr$values);
    }
}
