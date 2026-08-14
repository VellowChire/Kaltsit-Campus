package com.tmall.campus.permission;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PermissionScene.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/permission/PermissionScene;", "", "(Ljava/lang/String;I)V", "CHAT_SEND_IMAGE", "MODIFY_AVATAR", "IMPORT_COURSE_SCAN", "COURSE_REMINDER", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PermissionScene {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermissionScene[] $VALUES;
    public static final PermissionScene CHAT_SEND_IMAGE = new PermissionScene("CHAT_SEND_IMAGE", 0);
    public static final PermissionScene MODIFY_AVATAR = new PermissionScene("MODIFY_AVATAR", 1);
    public static final PermissionScene IMPORT_COURSE_SCAN = new PermissionScene("IMPORT_COURSE_SCAN", 2);
    public static final PermissionScene COURSE_REMINDER = new PermissionScene("COURSE_REMINDER", 3);

    private static final /* synthetic */ PermissionScene[] $values() {
        return new PermissionScene[]{CHAT_SEND_IMAGE, MODIFY_AVATAR, IMPORT_COURSE_SCAN, COURSE_REMINDER};
    }

    @NotNull
    public static EnumEntries<PermissionScene> getEntries() {
        return $ENTRIES;
    }

    public static PermissionScene valueOf(String str) {
        return (PermissionScene) Enum.valueOf(PermissionScene.class, str);
    }

    public static PermissionScene[] values() {
        return (PermissionScene[]) $VALUES.clone();
    }

    private PermissionScene(String str, int i) {
    }

    static {
        PermissionScene[] permissionSceneArr$values = $values();
        $VALUES = permissionSceneArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionSceneArr$values);
    }
}
