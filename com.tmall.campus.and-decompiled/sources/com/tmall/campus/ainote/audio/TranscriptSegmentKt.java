package com.tmall.campus.ainote.audio;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TranscriptSegment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, m86443d2 = {"formatTranscriptDuration", "", "elapsedMs", "", "biz_ainote_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TranscriptSegmentKt {
    @NotNull
    public static final String formatTranscriptDuration(long j) {
        int iCoerceAtLeast = (int) (RangesKt___RangesKt.coerceAtLeast(j, 0L) / 1000);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iCoerceAtLeast / 3600), Integer.valueOf((iCoerceAtLeast % 3600) / 60), Integer.valueOf(iCoerceAtLeast % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
