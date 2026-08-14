package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CardEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/CardEvent;", "", "(Ljava/lang/String;I)V", "FIRST_GET_CARD", "TASK_CENTER", "HONG_FLOWER_EXCHANGE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CardEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardEvent[] $VALUES;
    public static final CardEvent FIRST_GET_CARD = new CardEvent("FIRST_GET_CARD", 0);
    public static final CardEvent TASK_CENTER = new CardEvent("TASK_CENTER", 1);
    public static final CardEvent HONG_FLOWER_EXCHANGE = new CardEvent("HONG_FLOWER_EXCHANGE", 2);

    private static final /* synthetic */ CardEvent[] $values() {
        return new CardEvent[]{FIRST_GET_CARD, TASK_CENTER, HONG_FLOWER_EXCHANGE};
    }

    @NotNull
    public static EnumEntries<CardEvent> getEntries() {
        return $ENTRIES;
    }

    public static CardEvent valueOf(String str) {
        return (CardEvent) Enum.valueOf(CardEvent.class, str);
    }

    public static CardEvent[] values() {
        return (CardEvent[]) $VALUES.clone();
    }

    private CardEvent(String str, int i) {
    }

    static {
        CardEvent[] cardEventArr$values = $values();
        $VALUES = cardEventArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cardEventArr$values);
    }
}
