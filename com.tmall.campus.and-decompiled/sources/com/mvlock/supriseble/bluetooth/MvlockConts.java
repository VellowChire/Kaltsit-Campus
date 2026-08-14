package com.mvlock.supriseble.bluetooth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MvlockConts.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/MvlockConts;", "", "Companion", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MvlockConts {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MvLOCK_HANDLER_OPEN_LOCK = 1;
    public static final int MvLOCK_HANDLER_ADMIN_ADMIN = 2;
    public static final int MvLOCK_HANDLER_RESET = 3;
    public static final int MvLOCK_HANDLER_UPDATE_TIME = 4;
    public static final int MvLOCK_HANDLER_UPDATE_PSWD = 5;
    public static final int MvLOCK_HANDLER_ADD_FINGER = 6;
    public static final int MvLOCK_HANDLER_STAART_ADD_CARD = 7;
    public static final int MvLOCK_HANDLER_ADD_CARD = 8;
    public static final int MvLOCK_HANDLER_DELET_CARD = 9;
    public static final int MvLOCK_HANDLER_SIGN_CARD = 10;
    public static final int MvLOCK_HANDLER_DELETE_FINGER = 11;
    public static final int MvLOCK_HANDLER_ADD_PSWD = 12;
    public static final int MvLOCK_HANDLER_DELETE_PSWD = 15;
    public static final int CosLOCK_HANDLER_SYNC = 13;
    public static final int CosLOCK_HANDLER_DELETE_LIMIT_PWD = 14;

    /* JADX INFO: compiled from: MvlockConts.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/MvlockConts$Companion;", "", "", "MvLOCK_HANDLER_OPEN_LOCK", "I", "getMvLOCK_HANDLER_OPEN_LOCK", "()I", "<init>", "()V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final int getMvLOCK_HANDLER_OPEN_LOCK() {
            return MvlockConts.MvLOCK_HANDLER_OPEN_LOCK;
        }
    }
}
