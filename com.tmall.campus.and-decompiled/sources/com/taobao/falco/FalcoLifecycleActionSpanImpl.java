package com.taobao.falco;

import android.text.TextUtils;
import com.taobao.analysis.p1452v3.Tracer;
import com.taobao.android.launcher.statistics.common.SimpleContext;
import com.taobao.opentracing.api.tag.IntTag;
import com.taobao.opentracing.api.tag.LongTag;
import com.taobao.opentracing.api.tag.StringTag;
import com.taobao.opentracing.impl.Reference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoLifecycleActionSpanImpl extends FalcoTouchActionSpanImpl {
    public static final StringTag ENV_FALCO_ID = new StringTag("envFalcoId");
    public static final StringTag AFC_ID = new StringTag("afcId");
    public static final StringTag AFC_ROUTER_URL = new StringTag("afcRouterURL");
    public static final StringTag PARENT_AFC_ID = new StringTag("parentAfcId");
    public static final StringTag SYSTEM_RECOVERY = new StringTag("systemRecovery");
    public static final StringTag INSTALLATION = new StringTag("installation");
    public static final StringTag LAUNCH_TYPE = new StringTag("launchType");
    public static final IntTag LAUNCH_STATUS = new IntTag("launchStatus");
    public static final StringTag LAUNCH_URL = new StringTag("launchURL");
    public static final IntTag LOW_POWER_MODE = new IntTag("lowPowerMode");
    public static final IntTag TEMPERATURE = new IntTag("temperature");
    public static final StringTag LEAVE_TYPE = new StringTag("leaveType");
    public static final StringTag BF_TYPE = new StringTag("BFType");
    public static final StringTag FROM_PAGE_NAME = new StringTag("fromPageName");
    public static final StringTag FROM_PAGE_URL = new StringTag("fromPageURL");
    public static final IntTag START_CONTEXT_FIXED = new IntTag("startContextFixed");
    public static final LongTag PROCESS_START = new LongTag("processStart");
    public static final LongTag LAUNCH_START = new LongTag("launchStart");
    public static final LongTag AFC_ROUTER_START = new LongTag("afcRouterStart");
    public static final LongTag AFC_ROUTER_END = new LongTag("afcRouterEnd");
    public static final LongTag LEAVE_TIME = new LongTag("leaveTime");

    public FalcoLifecycleActionSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list);
    }

    @Override // com.taobao.falco.FalcoTouchActionSpanImpl, com.taobao.analysis.p1452v3.FalcoSpanImpl
    public void finishOnSite(long j, String str) {
        super.finishOnSite(j, str);
        START_CONTEXT_FIXED.set(this, Integer.valueOf(SimpleContext.originContextEmpty(SimpleContext.obtain()) ? 1 : 0));
    }

    public void envFalcoId(String str) {
        setNoEmptyStringWithoutLock(ENV_FALCO_ID, str);
    }

    public void afcId(String str) {
        setNoEmptyStringWithoutLock(AFC_ID, str);
    }

    public void afcRouterUrl(String str) {
        setNoEmptyStringWithoutLock(AFC_ROUTER_URL, str);
    }

    public void parentAfcId(String str) {
        setNoEmptyStringWithoutLock(PARENT_AFC_ID, str);
    }

    public void systemRecovery(String str) {
        setNoEmptyStringWithoutLock(SYSTEM_RECOVERY, str);
    }

    public void installation(String str) {
        setNoEmptyStringWithoutLock(INSTALLATION, str);
    }

    public void launchType(String str) {
        setNoEmptyStringWithoutLock(LAUNCH_TYPE, str);
    }

    public void launchStatus(int i) {
        setNonNegativeIntWithoutLock(LAUNCH_STATUS, i);
    }

    public void launchUrl(String str) {
        setNoEmptyStringWithoutLock(LAUNCH_URL, str);
    }

    public void lowPowerMode(int i) {
        setNonNegativeIntWithoutLock(LOW_POWER_MODE, i);
    }

    public void temperature(int i) {
        setNonNegativeIntWithoutLock(TEMPERATURE, i);
    }

    public void leaveType(String str) {
        setNoEmptyStringWithoutLock(LEAVE_TYPE, str);
    }

    public void backgroundOrForegroundType(String str) {
        setNoEmptyStringWithoutLock(BF_TYPE, str);
    }

    public void fromPageName(String str) {
        setNoEmptyStringWithoutLock(FROM_PAGE_NAME, str);
    }

    public void fromPageUrl(String str) {
        setNoEmptyStringWithoutLock(FROM_PAGE_URL, str);
    }

    public void processStart(long j) {
        setGreaterZeroLongWithoutLock(PROCESS_START, j);
    }

    public void launchStart(long j) {
        setGreaterZeroLongWithoutLock(LAUNCH_START, j);
    }

    public void afcRouterStart(long j) {
        setGreaterZeroLongWithoutLock(AFC_ROUTER_START, j);
    }

    public void afcRouterEnd(long j) {
        setGreaterZeroLongWithoutLock(AFC_ROUTER_END, j);
    }

    public void leaveTime(long j) {
        setGreaterZeroLongWithoutLock(LEAVE_TIME, j);
    }

    public void copyPropsFrom(FalcoLoadActionSpanImpl falcoLoadActionSpanImpl) {
        Map<String, ?> mapTags = falcoLoadActionSpanImpl.tags();
        if (mapTags.isEmpty()) {
            return;
        }
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.TECH_STACK);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.FROM_PAGE_NAME);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.FROM_PAGE_URL);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_NAME);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_URL);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.TRANSITION_TYPE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.TOPIC);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.IS_FIRST_LOAD);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.IS_HIT_CACHE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.ERROR_CODE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.LEAVE_TYPE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.CONTAINER_COLD_LAUNCH);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.RENDER_TYPE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.HIT_SNAPSHOT);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.KERNEL_TYPE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.CONTAINER_APP_ID);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_TYPE);
        copyStringWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_LEVEL);
        this.startTimeMicroseconds = falcoLoadActionSpanImpl.startTime();
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.BIZ_USER_ACTION_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.OPEN_PAGE);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.ROUTE_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.ROUTE_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_CREATE_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_CREATE_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.CONTAINER_INIT_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.ENGINE_INIT_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.ENGINE_INIT_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.CONTAINER_INIT_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.MAIN_DOC_REQUEST_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.MAIN_DOC_REQUEST_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_READY_VISIBLE_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_READY_VISIBLE_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_READY_FIRST_FRAME_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_READY_FIRST_FRAME_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_FIRST_FRAME_RENDER_START);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_FIRST_FRAME_RENDER_END);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_BIZ_DISPLAY_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_DISPLAY_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_FCP_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_FMP_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_FSP_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.PAGE_INTERACTIVE_TIME);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.TAP_RESPONSE);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.BIZ_FIRST_SCREEN);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.FIRST_SCREEN);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.INTERACTIVE);
        copyTimestampWithoutLockFrom(mapTags, FalcoLoadActionSpanImpl.LEAVE_TIME);
        if (falcoLoadActionSpanImpl.isFromSystemRecovery()) {
            systemRecovery("1");
        }
    }

    public final void copyStringWithoutLockFrom(Map<String, ?> map, StringTag stringTag) {
        Object obj = map.get(stringTag.getKey());
        String str = obj instanceof String ? (String) obj : null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setTagWithoutLock(stringTag.getKey(), str);
    }

    public final void copyTimestampWithoutLockFrom(Map<String, ?> map, LongTag longTag) {
        Object obj = map.get(longTag.getKey());
        long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : -1L;
        if (jLongValue > 0) {
            setTagWithoutLock(longTag.getKey(), Long.valueOf(jLongValue));
        }
    }

    public final void setGreaterZeroLongWithoutLock(LongTag longTag, long j) {
        if (j > 0) {
            setTagWithoutLock(longTag.getKey(), Long.valueOf(j));
        }
    }

    public final void setNonNegativeIntWithoutLock(IntTag intTag, int i) {
        if (i >= 0) {
            setTagWithoutLock(intTag.getKey(), Integer.valueOf(i));
        }
    }

    public final void setNoEmptyStringWithoutLock(StringTag stringTag, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setTagWithoutLock(stringTag.getKey(), str);
    }
}
