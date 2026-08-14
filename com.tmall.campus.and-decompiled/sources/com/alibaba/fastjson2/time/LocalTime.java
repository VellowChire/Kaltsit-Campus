package com.alibaba.fastjson2.time;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalTime {
    public static final LocalTime[] HOURS = new LocalTime[24];
    public static final LocalTime MIDNIGHT;
    public static final LocalTime MIN;
    public final byte hour;
    public final byte minute;
    public final int nano;
    public final byte second;

    static {
        int i = 0;
        while (true) {
            LocalTime[] localTimeArr = HOURS;
            if (i < localTimeArr.length) {
                localTimeArr[i] = new LocalTime(i, 0, 0, 0);
                i++;
            } else {
                LocalTime localTime = localTimeArr[0];
                MIDNIGHT = localTime;
                MIN = localTime;
                return;
            }
        }
    }

    public LocalTime(int i, int i2, int i3, int i4) {
        this.hour = (byte) i;
        this.minute = (byte) i2;
        this.second = (byte) i3;
        this.nano = i4;
    }

    /* JADX INFO: renamed from: of */
    public static LocalTime m1929of(int i, int i2, int i3) {
        return new LocalTime(i, i2, i3, 0);
    }

    /* JADX INFO: renamed from: of */
    public static LocalTime m1930of(int i, int i2, int i3, int i4) {
        return new LocalTime(i, i2, i3, i4);
    }

    public static LocalTime ofNanoOfDay(long j) {
        LocalDateTime.checkSecondOfDay(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (((long) i) * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (((long) i2) * 60000000000L);
        int i3 = (int) (j3 / C11367C.NANOS_PER_SECOND);
        return create(i, i2, i3, (int) (j3 - (((long) i3) * C11367C.NANOS_PER_SECOND)));
    }

    public static LocalTime create(int i, int i2, int i3, int i4) {
        if ((i2 | i3 | i4) == 0) {
            return HOURS[i];
        }
        return new LocalTime(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocalTime.class != obj.getClass()) {
            return false;
        }
        LocalTime localTime = (LocalTime) obj;
        return this.hour == localTime.hour && this.minute == localTime.minute && this.second == localTime.second && this.nano == localTime.nano;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Byte.valueOf(this.hour), Byte.valueOf(this.minute), Byte.valueOf(this.second), Integer.valueOf(this.nano)});
    }
}
