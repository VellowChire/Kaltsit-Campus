package com.tmall.campus.assistant.chat.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AIChatMessage.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/MessageStatus;", "", "(Ljava/lang/String;I)V", "THINKING", "OUTPUTTING", "DONE", "FAIL", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MessageStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MessageStatus[] $VALUES;
    public static final MessageStatus THINKING = new MessageStatus("THINKING", 0);
    public static final MessageStatus OUTPUTTING = new MessageStatus("OUTPUTTING", 1);
    public static final MessageStatus DONE = new MessageStatus("DONE", 2);
    public static final MessageStatus FAIL = new MessageStatus("FAIL", 3);

    private static final /* synthetic */ MessageStatus[] $values() {
        return new MessageStatus[]{THINKING, OUTPUTTING, DONE, FAIL};
    }

    @NotNull
    public static EnumEntries<MessageStatus> getEntries() {
        return $ENTRIES;
    }

    public static MessageStatus valueOf(String str) {
        return (MessageStatus) Enum.valueOf(MessageStatus.class, str);
    }

    public static MessageStatus[] values() {
        return (MessageStatus[]) $VALUES.clone();
    }

    private MessageStatus(String str, int i) {
    }

    static {
        MessageStatus[] messageStatusArr$values = $values();
        $VALUES = messageStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(messageStatusArr$values);
    }
}
