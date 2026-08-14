package com.mvlock.supriseble.bluetooth.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/utils/Constants;", "", "Companion", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class Constants {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String INTENT_IP = "https://operationtest.doors-internet.com";

    @NotNull
    public static final String RELEASE_IP = "https://operationtest.doors-internet.com";

    @NotNull
    public static final String DEFAULT_TOKEN = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsImV4cCI6MTYyMDQ2MTY1MSwiaWF0IjoxNjIwNDU0NDUxfQ.boY30vicgyMKJgH7DMXK63P2JHhH3zKNehmPuVsMQsobcGzvZN61ilfJBLt-Z69f4sxFDHoslov98Aqz035sVg";

    @NotNull
    public static final String LOGIN_DECODE_KEY = "Mv__Lock";

    @NotNull
    public static final String UUID_SERVICE = "0000AFF0-0000-1000-8000-00805f9b34fb";

    @NotNull
    public static final String UUID_WRITE = "0000AFF1-0000-1000-8000-00805f9b34fb";

    @NotNull
    public static final String UUID_NOTIFY = "0000AFF2-0000-1000-8000-00805f9b34fb";

    /* JADX INFO: compiled from: Constants.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000b"}, m86443d2 = {"Lcom/mvlock/supriseble/bluetooth/utils/Constants$Companion;", "", "", "UUID_SERVICE", "Ljava/lang/String;", "getUUID_SERVICE", "()Ljava/lang/String;", "UUID_WRITE", "getUUID_WRITE", "<init>", "()V", "open_release"}, m86444k = 1, m86445mv = {1, 6, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String getUUID_SERVICE() {
            return Constants.UUID_SERVICE;
        }

        @NotNull
        public final String getUUID_WRITE() {
            return Constants.UUID_WRITE;
        }
    }
}
