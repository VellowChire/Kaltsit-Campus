package com.tmall.campus.utils;

import android.app.ActivityManager;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DeviceInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/utils/DeviceInfo;", "", "", "getRom", "()J", "getFreeRom", "getRam", "<init>", "()V", "CpNetEnum", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DeviceInfo {

    @NotNull
    public static final DeviceInfo INSTANCE = new DeviceInfo();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DeviceInfo.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/utils/DeviceInfo$CpNetEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "TYPE_NONE", "TYPE_OTHER", "TYPE_WIFI", "TYPE_2G", "TYPE_3G", "TYPE_4G", "TYPE_5G", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class CpNetEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CpNetEnum[] $VALUES;
        private final int value;
        public static final CpNetEnum TYPE_NONE = new CpNetEnum("TYPE_NONE", 0, -1);
        public static final CpNetEnum TYPE_OTHER = new CpNetEnum("TYPE_OTHER", 1, 0);
        public static final CpNetEnum TYPE_WIFI = new CpNetEnum("TYPE_WIFI", 2, 1);
        public static final CpNetEnum TYPE_2G = new CpNetEnum("TYPE_2G", 3, 2);
        public static final CpNetEnum TYPE_3G = new CpNetEnum("TYPE_3G", 4, 3);
        public static final CpNetEnum TYPE_4G = new CpNetEnum("TYPE_4G", 5, 4);
        public static final CpNetEnum TYPE_5G = new CpNetEnum("TYPE_5G", 6, 5);

        private static final /* synthetic */ CpNetEnum[] $values() {
            return new CpNetEnum[]{TYPE_NONE, TYPE_OTHER, TYPE_WIFI, TYPE_2G, TYPE_3G, TYPE_4G, TYPE_5G};
        }

        @NotNull
        public static EnumEntries<CpNetEnum> getEntries() {
            return $ENTRIES;
        }

        public static CpNetEnum valueOf(String str) {
            return (CpNetEnum) Enum.valueOf(CpNetEnum.class, str);
        }

        public static CpNetEnum[] values() {
            return (CpNetEnum[]) $VALUES.clone();
        }

        private CpNetEnum(String str, int i, int i2) {
            this.value = i2;
        }

        public final int getValue() {
            return this.value;
        }

        static {
            CpNetEnum[] cpNetEnumArr$values = $values();
            $VALUES = cpNetEnumArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(cpNetEnumArr$values);
        }
    }

    public final long getRom() {
        File dataDirectory = Environment.getDataDirectory();
        Intrinsics.checkNotNullExpressionValue(dataDirectory, "getDataDirectory(...)");
        StatFs statFs = new StatFs(dataDirectory.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    public final long getFreeRom() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    public final long getRam() {
        Object systemService = AppInfo.getAppContext().getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
