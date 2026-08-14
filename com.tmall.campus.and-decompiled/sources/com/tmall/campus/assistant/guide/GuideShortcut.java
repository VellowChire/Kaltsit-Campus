package com.tmall.campus.assistant.guide;

import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.broadcast.LoginAction;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GuideShortcut.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0004R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/assistant/guide/GuideShortcut;", "", "", "init", "()V", "", "getRecentSessionId", "()Ljava/lang/String;", ChannelProtocol.SessionId, "recordRecentSessionId", "(Ljava/lang/String;)V", AtomString.ATOM_EXT_clear, "recentSessionId", "Ljava/lang/String;", "", "recentSessionTime", "J", "recentSessionUserId", "<init>", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class GuideShortcut {

    @NotNull
    public static final GuideShortcut INSTANCE = new GuideShortcut();

    @Nullable
    public static volatile String recentSessionId;
    public static volatile long recentSessionTime;

    @Nullable
    public static volatile String recentSessionUserId;

    public final void init() {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        recentSessionId = (String) kVPreferences.get("ai_recent_session_id", "");
        recentSessionTime = ((Number) kVPreferences.get("ai_recent_session_time", 0L)).longValue();
        recentSessionUserId = (String) kVPreferences.get("ai_recent_session_user_id", "");
        UserCenter.INSTANCE.registerGlobalActionHandler(new Function2<LoginAction, Boolean, Unit>() { // from class: com.tmall.campus.assistant.guide.GuideShortcut.init.1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(LoginAction loginAction, Boolean bool) {
                invoke(loginAction, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull LoginAction action, boolean z) {
                String uIDSync;
                Intrinsics.checkNotNullParameter(action, "action");
                if (action != LoginAction.NOTIFY_LOGIN_SUCCESS || (uIDSync = UserCenter.INSTANCE.getUIDSync()) == null || uIDSync.length() == 0 || Intrinsics.areEqual(uIDSync, GuideShortcut.recentSessionUserId)) {
                    return;
                }
                GuideShortcut.INSTANCE.clear();
            }
        });
    }

    @Nullable
    public final String getRecentSessionId() {
        if (recentSessionId == null || System.currentTimeMillis() - recentSessionTime >= 600000) {
            return null;
        }
        return recentSessionId;
    }

    public final void recordRecentSessionId(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        recentSessionId = sessionId;
        recentSessionTime = System.currentTimeMillis();
        recentSessionUserId = UserCenter.INSTANCE.getUIDSync();
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.put("ai_recent_session_id", sessionId);
        kVPreferences.put("ai_recent_session_time", Long.valueOf(recentSessionTime));
        String str = recentSessionUserId;
        if (str == null) {
            str = "";
        }
        kVPreferences.put("ai_recent_session_user_id", str);
    }

    public final void clear() {
        recentSessionId = null;
        recentSessionTime = 0L;
        recentSessionUserId = null;
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.remove("ai_recent_session_id");
        kVPreferences.remove("ai_recent_session_time");
        kVPreferences.remove("ai_recent_session_user_id");
    }
}
