package com.tmall.campus.utils;

import android.util.Log;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SourceTTID.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/utils/SourceTTID;", "", "", "updateSourceTTID", "()V", "", "getSourceTTID", "()Ljava/lang/String;", "sourceTTID", "Ljava/lang/String;", "<init>", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SourceTTID {

    @NotNull
    public static final SourceTTID INSTANCE = new SourceTTID();

    @Nullable
    public static String sourceTTID;

    public final synchronized void updateSourceTTID() {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        String str = (String) kVPreferences.get("source_ttid", "");
        sourceTTID = str;
        if (str == null || str.length() == 0) {
            String mTLChannelId = AppInfo.INSTANCE.getMTLChannelId();
            sourceTTID = mTLChannelId;
            if (mTLChannelId != null && mTLChannelId.length() != 0) {
                kVPreferences.put("source_ttid", sourceTTID);
                return;
            }
            Log.e("SourceTTID", "source ttid is null!");
        }
    }

    @Nullable
    public final synchronized String getSourceTTID() {
        String str = sourceTTID;
        if (str != null && str.length() > 0) {
            return sourceTTID;
        }
        String str2 = (String) KVPreferences.INSTANCE.get("source_ttid", "");
        sourceTTID = str2;
        return str2;
    }
}
