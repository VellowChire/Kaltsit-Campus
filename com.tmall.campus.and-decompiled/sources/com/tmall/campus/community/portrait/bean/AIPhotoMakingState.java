package com.tmall.campus.community.portrait.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AIPhotoMakingState.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/AIPhotoMakingState;", "", "(Ljava/lang/String;I)V", "INITIALIZED", "PHOTO_UPLOADING", "PHOTO_UPLOAD_FAILED", "PHOTO_UPLOAD_SUCCESS", "PORTRAIT_GENERATING", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIPhotoMakingState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIPhotoMakingState[] $VALUES;
    public static final AIPhotoMakingState INITIALIZED = new AIPhotoMakingState("INITIALIZED", 0);
    public static final AIPhotoMakingState PHOTO_UPLOADING = new AIPhotoMakingState("PHOTO_UPLOADING", 1);
    public static final AIPhotoMakingState PHOTO_UPLOAD_FAILED = new AIPhotoMakingState("PHOTO_UPLOAD_FAILED", 2);
    public static final AIPhotoMakingState PHOTO_UPLOAD_SUCCESS = new AIPhotoMakingState("PHOTO_UPLOAD_SUCCESS", 3);
    public static final AIPhotoMakingState PORTRAIT_GENERATING = new AIPhotoMakingState("PORTRAIT_GENERATING", 4);

    private static final /* synthetic */ AIPhotoMakingState[] $values() {
        return new AIPhotoMakingState[]{INITIALIZED, PHOTO_UPLOADING, PHOTO_UPLOAD_FAILED, PHOTO_UPLOAD_SUCCESS, PORTRAIT_GENERATING};
    }

    @NotNull
    public static EnumEntries<AIPhotoMakingState> getEntries() {
        return $ENTRIES;
    }

    public static AIPhotoMakingState valueOf(String str) {
        return (AIPhotoMakingState) Enum.valueOf(AIPhotoMakingState.class, str);
    }

    public static AIPhotoMakingState[] values() {
        return (AIPhotoMakingState[]) $VALUES.clone();
    }

    private AIPhotoMakingState(String str, int i) {
    }

    static {
        AIPhotoMakingState[] aIPhotoMakingStateArr$values = $values();
        $VALUES = aIPhotoMakingStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aIPhotoMakingStateArr$values);
    }
}
