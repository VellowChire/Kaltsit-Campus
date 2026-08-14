package com.tmall.campus.p1481ad.ubixad.utils;

import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.p1481ad.bean.AdConfigData;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.utils.TimeUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProgramConfigUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\bJ#\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/utils/ProgramConfigUtils;", "", "", "nodeId", "", "index", "", "handleCloseStatus", "(Ljava/lang/String;Ljava/lang/Integer;)V", "", "checkProgramAd", "(Ljava/lang/String;Ljava/lang/Integer;)Z", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "updatePlayCounts", "getCloseStatus", "status", "updateCloseStatus", "(Ljava/lang/String;Ljava/lang/Integer;Z)V", "", "getPlayDate", "(Ljava/lang/String;Ljava/lang/Integer;)J", "time", "updatePlayDate", "(Ljava/lang/String;Ljava/lang/Integer;J)V", "playCounts", "I", "lastPlayDate", "J", "closeStatus", "Z", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProgramConfigUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgramConfigUtils.kt\ncom/tmall/campus/ad/ubixad/utils/ProgramConfigUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class ProgramConfigUtils {

    @NotNull
    public static final ProgramConfigUtils INSTANCE = new ProgramConfigUtils();
    public static boolean closeStatus;
    public static long lastPlayDate;
    public static int playCounts;

    public static /* synthetic */ boolean checkProgramAd$default(ProgramConfigUtils programConfigUtils, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return programConfigUtils.checkProgramAd(str, num);
    }

    public final boolean checkProgramAd(@NotNull String nodeId, @Nullable Integer index) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        AdConfigData adConfig = AdConfigManager.INSTANCE.getAdConfig(nodeId);
        boolean z = adConfig.getSwitch();
        int fatiqueNum = adConfig.getFatiqueNum();
        boolean enableShow = adConfig.getEnableShow();
        if (!z || !enableShow) {
            return false;
        }
        lastPlayDate = getPlayDate(nodeId, index);
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        playCounts = ((Number) kVPreferences.get("program_ad_play_counts" + nodeId, 0)).intValue();
        closeStatus = getCloseStatus(nodeId, index);
        if (!TimeUtils.INSTANCE.isToday(lastPlayDate)) {
            lastPlayDate = System.currentTimeMillis();
            playCounts = 0;
            closeStatus = false;
            kVPreferences.put("program_ad_play_counts" + nodeId, Integer.valueOf(playCounts));
            updatePlayDate(nodeId, index, lastPlayDate);
            updateCloseStatus(nodeId, index, false);
        }
        return !closeStatus && playCounts < fatiqueNum;
    }

    public static /* synthetic */ void updatePlayCounts$default(ProgramConfigUtils programConfigUtils, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        programConfigUtils.updatePlayCounts(str, num);
    }

    public final void updatePlayCounts(@NotNull String nodeId, @Nullable Integer count) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        int iIntValue = ((Number) kVPreferences.get("program_ad_play_counts" + nodeId, 0)).intValue();
        if (count == null) {
            kVPreferences.put("program_ad_play_counts" + nodeId, Integer.valueOf(iIntValue + 1));
            return;
        }
        kVPreferences.put("program_ad_play_counts" + nodeId, Integer.valueOf(iIntValue + count.intValue()));
    }

    public final boolean getCloseStatus(String nodeId, Integer index) {
        if (index != null) {
            int iIntValue = index.intValue();
            return ((Boolean) KVPreferences.INSTANCE.get("program_ad_close" + nodeId + iIntValue, Boolean.FALSE)).booleanValue();
        }
        return ((Boolean) KVPreferences.INSTANCE.get("program_ad_close" + nodeId, Boolean.FALSE)).booleanValue();
    }

    public final void updateCloseStatus(String nodeId, Integer index, boolean status) {
        Unit unit;
        if (index != null) {
            int iIntValue = index.intValue();
            KVPreferences.INSTANCE.put("program_ad_close" + nodeId + iIntValue, Boolean.valueOf(status));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            KVPreferences.INSTANCE.put("program_ad_close" + nodeId, Boolean.valueOf(status));
        }
    }

    public final long getPlayDate(String nodeId, Integer index) {
        if (index != null) {
            int iIntValue = index.intValue();
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            if (!kVPreferences.containsKey("program_ad_play_date" + nodeId + iIntValue)) {
                kVPreferences.put("program_ad_play_date" + nodeId + iIntValue, Long.valueOf(System.currentTimeMillis()));
            }
            return ((Number) kVPreferences.get("program_ad_play_date" + nodeId + iIntValue, Long.valueOf(System.currentTimeMillis()))).longValue();
        }
        KVPreferences kVPreferences2 = KVPreferences.INSTANCE;
        if (!kVPreferences2.containsKey("program_ad_play_date" + nodeId)) {
            kVPreferences2.put("program_ad_play_date" + nodeId, Long.valueOf(System.currentTimeMillis()));
        }
        return ((Number) kVPreferences2.get("program_ad_play_date" + nodeId, Long.valueOf(System.currentTimeMillis()))).longValue();
    }

    public final void updatePlayDate(String nodeId, Integer index, long time) {
        Unit unit;
        if (index != null) {
            int iIntValue = index.intValue();
            KVPreferences.INSTANCE.put("program_ad_play_date" + nodeId + iIntValue, Long.valueOf(time));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            KVPreferences.INSTANCE.put("program_ad_play_date" + nodeId, Long.valueOf(time));
        }
    }

    public static /* synthetic */ void handleCloseStatus$default(String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        handleCloseStatus(str, num);
    }

    @JvmStatic
    public static final void handleCloseStatus(@NotNull String nodeId, @Nullable Integer index) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        INSTANCE.updateCloseStatus(nodeId, index, true);
    }
}
