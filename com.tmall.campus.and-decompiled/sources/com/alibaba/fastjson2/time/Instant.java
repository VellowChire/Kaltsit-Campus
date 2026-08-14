package com.alibaba.fastjson2.time;

import com.alibaba.fastjson2.util.IOUtils;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class Instant {
    public static final Instant EPOCH = new Instant(0, 0);
    public final long epochSecond;
    public final int nanos;

    public static Instant ofEpochMilli(long j) {
        return create(IOUtils.floorDiv(j, 1000L), ((int) IOUtils.floorMod(j, 1000L)) * 1000000);
    }

    /* JADX INFO: renamed from: of */
    public static Instant m1924of(Date date) {
        return ofEpochMilli(date.getTime());
    }

    /* JADX INFO: renamed from: of */
    public static Instant m1923of(Timestamp timestamp) {
        return ofEpochSecond(timestamp.getTime() / 1000, timestamp.getNanos());
    }

    public static Instant ofEpochSecond(long j, long j2) {
        return create(IOUtils.addExact(j, IOUtils.floorDiv(j2, C11367C.NANOS_PER_SECOND)), (int) IOUtils.floorMod(j2, C11367C.NANOS_PER_SECOND));
    }

    public Instant(long j, int i) {
        this.epochSecond = j;
        this.nanos = i;
    }

    public static Instant create(long j, int i) {
        if ((((long) i) | j) == 0) {
            return EPOCH;
        }
        if (j < -31557014167219200L || j > 31556889864403199L) {
            throw new DateTimeException("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j, i);
    }

    public long toEpochMilli() {
        long j = this.epochSecond;
        if (j < 0 && this.nanos > 0) {
            return IOUtils.addExact(IOUtils.multiplyExact(j + 1, 1000L), (this.nanos / 1000000) - 1000);
        }
        return IOUtils.addExact(IOUtils.multiplyExact(j, 1000L), this.nanos / 1000000);
    }

    public Date toDate() {
        return new Date(toEpochMilli());
    }

    public String toString() {
        return "Instant(" + this.epochSecond + ", " + this.nanos + ")";
    }
}
