package com.tmall.campus.home.seckill;

import android.util.Log;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.tmall.campus.home.seckill.bean.SeckillInfo;
import com.tmall.campus.home.seckill.bean.SeckillStatus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeckillManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010\u0006\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000e\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R(\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010&\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R(\u0010+\u001a\u0004\u0018\u00010\u00032\b\u0010&\u001a\u0004\u0018\u00010\u00038F@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/SeckillManager;", "", "", "Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "activities", "", "setActivities", "(Ljava/util/List;)V", "", "secondInMillis", "", "isActivityEnd", "(J)Z", "needCountdownForNext", "checkCountdownExists", "seckillActivity", "isActivityTimerValid", "(Lcom/tmall/campus/home/seckill/bean/SeckillInfo;)Z", "seckillInfoList", "rearrangeActivities", "(Ljava/util/List;)Ljava/util/List;", "timeGap", "isLongerThan48Hours", "activity", "updateSeckillStatus", "(Lcom/tmall/campus/home/seckill/bean/SeckillInfo;)V", "", "validActivities", "Ljava/util/List;", "lastActivityEndTime", "J", "lastEndTime", "Ljava/lang/Long;", "isCountdownExits", "Z", "()Z", "setCountdownExits", "(Z)V", "<set-?>", "currentShowSeckillInfo", "Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "getCurrentShowSeckillInfo", "()Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "nextShowSeckillInfo", "getNextShowSeckillInfo", "<init>", "()V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSeckillManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeckillManager.kt\ncom/tmall/campus/home/seckill/SeckillManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1855#2,2:158\n288#2,2:160\n288#2,2:163\n1855#2,2:165\n1855#2,2:167\n1045#2:169\n1#3:162\n*S KotlinDebug\n*F\n+ 1 SeckillManager.kt\ncom/tmall/campus/home/seckill/SeckillManager\n*L\n27#1:158,2\n29#1:160,2\n42#1:163,2\n54#1:165,2\n71#1:167,2\n107#1:169\n*E\n"})
public final class SeckillManager {
    public static boolean isCountdownExits;
    public static long lastActivityEndTime;

    @Nullable
    public static Long lastEndTime;

    @NotNull
    public static final SeckillManager INSTANCE = new SeckillManager();

    @NotNull
    public static final List<SeckillInfo> validActivities = new ArrayList();

    public final boolean isLongerThan48Hours(long timeGap) {
        return timeGap > C5735bn.f21294e;
    }

    public final boolean isCountdownExits() {
        return isCountdownExits;
    }

    @Nullable
    public final SeckillInfo getCurrentShowSeckillInfo() {
        Object next;
        Log.d("SeckillManager", "get(): " + isCountdownExits);
        if (!isCountdownExits) {
            return (SeckillInfo) CollectionsKt___CollectionsKt.firstOrNull((List) validActivities);
        }
        Iterator<T> it = validActivities.iterator();
        while (it.hasNext()) {
            INSTANCE.updateSeckillStatus((SeckillInfo) it.next());
        }
        Iterator<T> it2 = validActivities.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            SeckillInfo seckillInfo = (SeckillInfo) next;
            if (seckillInfo.getStatus() == SeckillStatus.PREHEATING || seckillInfo.getStatus() == SeckillStatus.ONGOING) {
                break;
            }
        }
        SeckillInfo seckillInfo2 = (SeckillInfo) next;
        if (seckillInfo2 == null) {
            return seckillInfo2;
        }
        lastEndTime = seckillInfo2.getEndTime();
        return seckillInfo2;
    }

    @Nullable
    public final SeckillInfo getNextShowSeckillInfo() {
        Object next;
        Iterator<T> it = validActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((SeckillInfo) next).getStatus() != SeckillStatus.END) {
                break;
            }
        }
        return (SeckillInfo) next;
    }

    public final void setActivities(@Nullable List<SeckillInfo> activities) {
        Log.d("SeckillManager", "setActivities: ");
        ArrayList arrayList = new ArrayList();
        validActivities.clear();
        lastActivityEndTime = 0L;
        checkCountdownExists(activities);
        if (activities != null) {
            for (SeckillInfo seckillInfo : activities) {
                if (seckillInfo != null) {
                    if (isCountdownExits) {
                        if (INSTANCE.isActivityTimerValid(seckillInfo)) {
                            arrayList.add(seckillInfo);
                        }
                    } else if (SeckillInfoExtensionsKt.isContentValid(seckillInfo)) {
                        arrayList.add(seckillInfo);
                    }
                }
            }
        }
        validActivities.addAll(rearrangeActivities(arrayList));
    }

    public final void checkCountdownExists(List<SeckillInfo> activities) {
        boolean z = false;
        if (activities != null) {
            for (SeckillInfo seckillInfo : activities) {
                if (seckillInfo != null && Intrinsics.areEqual(seckillInfo.getShowCountDown(), Boolean.TRUE)) {
                    z = true;
                }
            }
        }
        isCountdownExits = z;
    }

    public final boolean isActivityTimerValid(SeckillInfo seckillActivity) {
        Long preheatTime = seckillActivity.getPreheatTime();
        Long activeTime = seckillActivity.getActiveTime();
        Long endTime = seckillActivity.getEndTime();
        if (!Intrinsics.areEqual(seckillActivity.getShowCountDown(), Boolean.TRUE) || activeTime == null || endTime == null || !SeckillInfoExtensionsKt.isContentValid(seckillActivity) || endTime.longValue() <= activeTime.longValue()) {
            return false;
        }
        if (preheatTime != null && (endTime.longValue() <= preheatTime.longValue() || activeTime.longValue() < preheatTime.longValue())) {
            return false;
        }
        if (Intrinsics.areEqual(preheatTime, activeTime)) {
            seckillActivity.setPreheatTime(null);
        }
        if (preheatTime == null || !isLongerThan48Hours(activeTime.longValue() - preheatTime.longValue())) {
            return !isLongerThan48Hours(endTime.longValue() - activeTime.longValue());
        }
        return false;
    }

    public final List<SeckillInfo> rearrangeActivities(List<SeckillInfo> seckillInfoList) {
        return !isCountdownExits ? seckillInfoList : CollectionsKt___CollectionsKt.sortedWith(seckillInfoList, new Comparator() { // from class: com.tmall.campus.home.seckill.SeckillManager$rearrangeActivities$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt__ComparisonsKt.compareValues(((SeckillInfo) t).getActiveTime(), ((SeckillInfo) t2).getActiveTime());
            }
        });
    }

    public final void updateSeckillStatus(SeckillInfo activity) {
        if (isCountdownExits) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (SeckillInfoExtensionsKt.isTimerValid(activity)) {
                if (activity.getPreheatTime() != null) {
                    Long preheatTime = activity.getPreheatTime();
                    long jLongValue = preheatTime != null ? preheatTime.longValue() : 0L;
                    Long activeTime = activity.getActiveTime();
                    if (jCurrentTimeMillis < (activeTime != null ? activeTime.longValue() : 0L) && jLongValue <= jCurrentTimeMillis) {
                        activity.setStatus(SeckillStatus.PREHEATING);
                        return;
                    }
                    Long activeTime2 = activity.getActiveTime();
                    long jLongValue2 = activeTime2 != null ? activeTime2.longValue() : 0L;
                    Long endTime = activity.getEndTime();
                    if (jCurrentTimeMillis < (endTime != null ? endTime.longValue() : 0L) && jLongValue2 <= jCurrentTimeMillis) {
                        activity.setStatus(SeckillStatus.ONGOING);
                        return;
                    }
                    Long endTime2 = activity.getEndTime();
                    if (jCurrentTimeMillis > (endTime2 != null ? endTime2.longValue() : 0L)) {
                        activity.setStatus(SeckillStatus.END);
                        return;
                    }
                    return;
                }
                Long activeTime3 = activity.getActiveTime();
                long jLongValue3 = activeTime3 != null ? activeTime3.longValue() - C5735bn.f21294e : 0L;
                Long activeTime4 = activity.getActiveTime();
                if (jCurrentTimeMillis < (activeTime4 != null ? activeTime4.longValue() : 0L) && jLongValue3 <= jCurrentTimeMillis) {
                    activity.setStatus(SeckillStatus.PREHEATING);
                    return;
                }
                Long activeTime5 = activity.getActiveTime();
                long jLongValue4 = activeTime5 != null ? activeTime5.longValue() : 0L;
                Long endTime3 = activity.getEndTime();
                if (jCurrentTimeMillis < (endTime3 != null ? endTime3.longValue() : 0L) && jLongValue4 <= jCurrentTimeMillis) {
                    activity.setStatus(SeckillStatus.ONGOING);
                    return;
                }
                Long endTime4 = activity.getEndTime();
                if (jCurrentTimeMillis > (endTime4 != null ? endTime4.longValue() : 0L)) {
                    activity.setStatus(SeckillStatus.END);
                }
            }
        }
    }

    public final boolean isActivityEnd(long secondInMillis) {
        Long l = lastEndTime;
        return SeckillInfoExtensionsKt.second(Long.valueOf(l != null ? l.longValue() : System.currentTimeMillis())) == SeckillInfoExtensionsKt.second(Long.valueOf(secondInMillis));
    }

    public final boolean needCountdownForNext(long secondInMillis) {
        if (getNextShowSeckillInfo() == null) {
            return false;
        }
        SeckillInfo nextShowSeckillInfo = getNextShowSeckillInfo();
        Long preheatTime = nextShowSeckillInfo != null ? nextShowSeckillInfo.getPreheatTime() : null;
        SeckillInfo nextShowSeckillInfo2 = getNextShowSeckillInfo();
        Long activeTime = nextShowSeckillInfo2 != null ? nextShowSeckillInfo2.getActiveTime() : null;
        Log.d("SeckillView", "needCountdownForNext: " + secondInMillis + ' ' + preheatTime);
        if (preheatTime == null) {
            if (!isLongerThan48Hours((activeTime != null ? activeTime.longValue() : 0L) - secondInMillis)) {
                return false;
            }
        }
        return preheatTime == null || secondInMillis <= preheatTime.longValue();
    }
}
