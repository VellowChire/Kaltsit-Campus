package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostScene.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/PostScene;", "", "(Ljava/lang/String;I)V", "CHAT", "POST_TAB", "PROFILE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostScene {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostScene[] $VALUES;
    public static final PostScene CHAT = new PostScene("CHAT", 0);
    public static final PostScene POST_TAB = new PostScene("POST_TAB", 1);
    public static final PostScene PROFILE = new PostScene("PROFILE", 2);

    private static final /* synthetic */ PostScene[] $values() {
        return new PostScene[]{CHAT, POST_TAB, PROFILE};
    }

    @NotNull
    public static EnumEntries<PostScene> getEntries() {
        return $ENTRIES;
    }

    public static PostScene valueOf(String str) {
        return (PostScene) Enum.valueOf(PostScene.class, str);
    }

    public static PostScene[] values() {
        return (PostScene[]) $VALUES.clone();
    }

    private PostScene(String str, int i) {
    }

    static {
        PostScene[] postSceneArr$values = $values();
        $VALUES = postSceneArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postSceneArr$values);
    }
}
