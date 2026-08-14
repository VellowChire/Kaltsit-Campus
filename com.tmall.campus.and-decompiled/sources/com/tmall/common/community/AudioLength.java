package com.tmall.common.community;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostAudioView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/common/community/AudioLength;", "", "(Ljava/lang/String;I)V", "SHORT", "MEDIUM", "LONG", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AudioLength {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AudioLength[] $VALUES;
    public static final AudioLength SHORT = new AudioLength("SHORT", 0);
    public static final AudioLength MEDIUM = new AudioLength("MEDIUM", 1);
    public static final AudioLength LONG = new AudioLength("LONG", 2);

    private static final /* synthetic */ AudioLength[] $values() {
        return new AudioLength[]{SHORT, MEDIUM, LONG};
    }

    @NotNull
    public static EnumEntries<AudioLength> getEntries() {
        return $ENTRIES;
    }

    public static AudioLength valueOf(String str) {
        return (AudioLength) Enum.valueOf(AudioLength.class, str);
    }

    public static AudioLength[] values() {
        return (AudioLength[]) $VALUES.clone();
    }

    private AudioLength(String str, int i) {
    }

    static {
        AudioLength[] audioLengthArr$values = $values();
        $VALUES = audioLengthArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(audioLengthArr$values);
    }
}
