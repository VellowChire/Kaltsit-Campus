package com.tmall.campus.ainote.detail;

import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NoteBackgroundManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/NoteBackgroundManager;", "", "", "getNoteTheme", "()Ljava/lang/String;", "type", "", "saveNoteTheme", "(Ljava/lang/String;)V", "<init>", "()V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class NoteBackgroundManager {

    @NotNull
    public static final NoteBackgroundManager INSTANCE = new NoteBackgroundManager();

    @NotNull
    public final String getNoteTheme() {
        return (String) KVPreferences.INSTANCE.get("note_bg_type", "LINED");
    }

    public final void saveNoteTheme(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        KVPreferences.INSTANCE.put("note_bg_type", type);
    }
}
