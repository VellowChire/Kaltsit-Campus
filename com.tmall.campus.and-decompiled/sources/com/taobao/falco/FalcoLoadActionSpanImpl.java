package com.taobao.falco;

import android.net.Uri;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.ali.user.mobile.utils.UTConstans;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpanImpl;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.p1452v3.Tracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.tag.LongTag;
import com.taobao.opentracing.api.tag.StringTag;
import com.taobao.opentracing.api.tag.Tag;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoLoadActionSpanImpl extends FalcoSpanImpl implements FalcoLoadActionSpan {
    public static volatile FalcoDiagnosisLogReporter diagnosisLogReporter;
    public long bizDisplayT;
    public volatile FalcoLoadActionSpan currentSubSpan;
    public volatile long displayT;
    public final String falcoId;
    public long fcpTime;
    public long firstFrameRenderE;
    public long fspTime;
    public volatile FalcoGcActionMonitor gcActionMonitor;
    public volatile boolean hasTouched;
    public boolean isStopCalculate;
    public volatile boolean isSystemRecovery;
    public String leaveType;
    public List<LongTag> milestoneMetricsSet;
    public volatile String originPageName;
    public long pageCode;
    public volatile String pageName;
    public String pageUrl;
    public volatile long tti;
    public long userActionT;
    public volatile boolean withoutTouchActionSpan;
    public static final StringTag FALCO_ID = new StringTag("falcoId");
    public static final StringTag FROM_TOUCH_FALCO_ID = new StringTag("touchFalcoId");
    public static final StringTag FROM_LOAD_FALCO_ID = new StringTag("parentFalcoId");
    public static final StringTag TOUCH_CATEGORY = new StringTag("touchCategory");
    public static final StringTag TECH_STACK = new StringTag("techStack");
    public static final StringTag USER_ID = new StringTag("uid");
    public static final StringTag FROM_PAGE_NAME = new StringTag("fromPageName");
    public static final StringTag FROM_SUB_PAGE_NAME = new StringTag("fromSubPageName");
    public static final StringTag FROM_PAGE_URL = new StringTag("fromPageURL");
    public static final StringTag PAGE_NAME = new StringTag("pageName");
    public static final StringTag PAGE_URL = new StringTag("pageURL");
    public static final StringTag PAGE_SPM = new StringTag("pageSpm");
    public static final StringTag PAGE_SCM = new StringTag("pageScm");
    public static final StringTag PAGE_TYPE = new StringTag("pageType");
    public static final StringTag PAGE_LEVEL = new StringTag("pageLevel");
    public static final StringTag IS_PRE_LOAD = new StringTag("isPreload");
    public static final StringTag TRANSITION_TYPE = new StringTag("transition");
    public static final StringTag TOPIC = new StringTag("topic");
    public static final StringTag AB_BUCKET_IDS = new StringTag("abBucketIds");
    public static final StringTag IS_FIRST_LOAD = new StringTag("isFirstLoad");
    public static final StringTag ERROR_CODE = new StringTag("errorCode");
    public static final LongTag TOUCH_START_TIME = new LongTag("touchStartT");
    public static final LongTag BIZ_USER_ACTION_TIME = new LongTag("bizStartTime");
    public static final LongTag OPEN_PAGE = new LongTag("openPage");
    public static final LongTag ROUTE_START = new LongTag("routeS");
    public static final LongTag ROUTE_END = new LongTag("routeE");
    public static final LongTag PAGE_START_TIME = new LongTag("pageStartT");
    public static final LongTag PAGE_CREATE_START = new LongTag("pageCreateS");
    public static final LongTag CONTAINER_INIT_START = new LongTag("containerInitS");
    public static final LongTag CONTAINER_INIT_END = new LongTag("containerInitE");
    public static final LongTag ENGINE_INIT_START = new LongTag("engineInitS");
    public static final LongTag ENGINE_INIT_END = new LongTag("engineInitE");
    public static final LongTag PAGE_CREATE_END = new LongTag("pageCreateE");
    public static final LongTag MAIN_DOC_REQUEST_START = new LongTag("mainDocRequestS");
    public static final LongTag MAIN_DOC_REQUEST_END = new LongTag("mainDocRequestE");
    public static final LongTag PAGE_READY_VISIBLE_START = new LongTag("readyVisibleS");
    public static final LongTag PAGE_READY_VISIBLE_END = new LongTag("readyVisibleE");
    public static final LongTag PAGE_READY_FIRST_FRAME_START = new LongTag("readyFirstFrameS");
    public static final LongTag PAGE_READY_FIRST_FRAME_END = new LongTag("readyFirstFrameE");
    public static final LongTag PAGE_FIRST_FRAME_RENDER_START = new LongTag("firstFrameRenderS");
    public static final LongTag PAGE_FIRST_FRAME_RENDER_END = new LongTag("firstFrameRenderE");
    public static final LongTag PAGE_BIZ_DISPLAY_TIME = new LongTag("bizDisplayT");
    public static final LongTag PAGE_DISPLAY_TIME = new LongTag("displayT");
    public static final LongTag PAGE_FCP_TIME = new LongTag("fcp");
    public static final LongTag PAGE_FMP_TIME = new LongTag("fmp");
    public static final LongTag PAGE_FSP_TIME = new LongTag("fsp");
    public static final LongTag PAGE_FFSP_TIME = new LongTag("ffsp");
    public static final LongTag PAGE_INTERACTIVE_TIME = new LongTag("tti");
    public static final StringTag CONTAINER_COLD_LAUNCH = new StringTag("containerColdLaunch");
    public static final StringTag RENDER_TYPE = new StringTag("renderType");
    public static final StringTag HIT_SNAPSHOT = new StringTag("hitSnapshot");
    public static final StringTag KERNEL_TYPE = new StringTag("kernelType");
    public static final StringTag CONTAINER_APP_ID = new StringTag("containerAppId");
    public static final StringTag IS_HIT_CACHE = new StringTag("isHitCache");
    public static final StringTag IS_RECOVERY = new StringTag("systemRecovery");
    public static final LongTag LEAVE_TIME = new LongTag("leaveTime");
    public static final StringTag LEAVE_TYPE = new StringTag("leaveType");
    public static final StringTag LOW_BUYER = new StringTag("lowBuyer");
    public static final StringTag ERROR_DESC = new StringTag("errorDesc");
    public static final StringTag ERROR_SIGNAL = new StringTag("errorSignal");
    public static final LongTag TAP_RESPONSE = new LongTag("tapResponse");
    public static final LongTag BIZ_FIRST_SCREEN = new LongTag("bizFirstScreen");
    public static final LongTag FIRST_SCREEN = new LongTag("firstScreen");
    public static final LongTag INTERACTIVE = new LongTag("interactive");

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public boolean shouldExportSpanStartLog() {
        return false;
    }

    public FalcoLoadActionSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list, "MobileService");
        this.userActionT = -1L;
        this.firstFrameRenderE = -1L;
        this.bizDisplayT = -1L;
        this.fspTime = -1L;
        this.fcpTime = -1L;
        this.isStopCalculate = false;
        this.milestoneMetricsSet = new CopyOnWriteArrayList();
        this.displayT = -1L;
        this.tti = -1L;
        this.userActionT = j;
        setTagInternal(USER_ID, FalcoUtils.userId());
        String strFalcoId = FalcoUtils.falcoId();
        this.falcoId = strFalcoId;
        setTagInternal(FALCO_ID, strFalcoId);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public String getFalcoId() {
        return this.falcoId;
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void techStack(String str) {
        setTagInternal(TECH_STACK, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void fromPageName(String str) {
        setTagInternal(FROM_PAGE_NAME, str);
    }

    public void fromTouchFalcoId(String str) {
        setTagInternal(FROM_TOUCH_FALCO_ID, str);
    }

    public void fromPageFalcoId(String str) {
        setTagInternal(FROM_LOAD_FALCO_ID, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void fromPageUrl(String str) {
        setTagInternal(FROM_PAGE_URL, limitString(str, 512));
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageName(String str) {
        this.pageName = str;
        setTagInternal(PAGE_NAME, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageUrl(String str) {
        this.pageUrl = str;
        setTagInternal(PAGE_URL, limitString(str, 512));
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void transitionType(String str) {
        setTagInternal(TRANSITION_TYPE, str);
    }

    public void setLoadErrorCode(String str) {
        setTagInternal(ERROR_CODE, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void userActionStart(Long l) {
        this.userActionT = OTSpan.checkTimeMicros(l);
        long jStartTime = startTime();
        this.startTimeMicroseconds = this.userActionT;
        for (LongTag longTag : this.milestoneMetricsSet) {
            setTagInternal(longTag, Long.valueOf((((Long) getTagItem(longTag.getKey())).longValue() + jStartTime) - startTime()));
        }
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public long getUserActionStart() {
        return this.userActionT;
    }

    public void openPage(Long l) {
        milestoneMetrics(OPEN_PAGE, l.longValue());
    }

    public void routeStart(Long l) {
        milestoneMetrics(ROUTE_START, l.longValue());
    }

    public void routeEnd(Long l) {
        milestoneMetrics(ROUTE_END, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageCreateStart(Long l) {
        milestoneMetrics(PAGE_CREATE_START, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void containerInitStart(Long l) {
        milestoneMetrics(CONTAINER_INIT_START, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageCreateEnd(Long l) {
        milestoneMetrics(PAGE_CREATE_END, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void mainDocRequestStart(Long l) {
        milestoneMetrics(MAIN_DOC_REQUEST_START, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void mainDocRequestEnd(Long l) {
        milestoneMetrics(MAIN_DOC_REQUEST_END, l.longValue());
    }

    public void pageReadyFirstFrameStart(Long l) {
        milestoneMetrics(PAGE_READY_FIRST_FRAME_START, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageFirstFrameRenderStart(Long l) {
        milestoneMetrics(PAGE_FIRST_FRAME_RENDER_START, l.longValue());
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageFirstFrameRenderEnd(Long l) {
        long jCheckTimeMicros = OTSpan.checkTimeMicros(l);
        this.firstFrameRenderE = jCheckTimeMicros;
        milestoneMetrics(PAGE_FIRST_FRAME_RENDER_END, jCheckTimeMicros);
        long j = this.userActionT;
        if (j >= 0) {
            long j2 = this.firstFrameRenderE - j;
            setTagInternal(TAP_RESPONSE, Long.valueOf(j2));
            printTapResponseLog(j2);
        }
    }

    public void pageDisplayTime(Long l) {
        this.displayT = OTSpan.checkTimeMicros(l);
        milestoneMetrics(PAGE_DISPLAY_TIME, this.displayT);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageFcpTime(Long l) {
        long jCheckTimeMicros = OTSpan.checkTimeMicros(l);
        this.fcpTime = jCheckTimeMicros;
        milestoneMetrics(PAGE_FCP_TIME, jCheckTimeMicros);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageFspTime(Long l) {
        long jCheckTimeMicros = OTSpan.checkTimeMicros(l);
        this.fspTime = jCheckTimeMicros;
        setTagInternal(PAGE_FSP_TIME, Long.valueOf(jCheckTimeMicros - startTime()));
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageFFSPTime(Long l) {
        setTagInternal(PAGE_FFSP_TIME, Long.valueOf(OTSpan.checkTimeMicros(l) - startTime()));
    }

    public void pageInteractiveTime(Long l) {
        this.tti = OTSpan.checkTimeMicros(l);
        milestoneMetrics(PAGE_INTERACTIVE_TIME, this.tti);
    }

    public void topic(String str) {
        setTagInternal(TOPIC, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void firstLoad(boolean z) {
        setTagInternal(IS_FIRST_LOAD, z ? "1" : "0");
    }

    public void hitCache(boolean z) {
        setTagInternal(IS_HIT_CACHE, z ? "1" : "0");
    }

    public void fromRecovery(boolean z) {
        this.isSystemRecovery = z;
        setTagInternal(IS_RECOVERY, z ? "1" : "0");
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void copyPropsFromSpan(FalcoLoadActionSpan falcoLoadActionSpan) {
        FalcoTouchActionSpan recentTouchActionSpan;
        copyPropsFromSpanInner(falcoLoadActionSpan);
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null || (recentTouchActionSpan = falcoTracer.getRecentTouchActionSpan()) == null) {
            return;
        }
        userActionStart(Long.valueOf(recentTouchActionSpan.getRecentTouchTime()));
    }

    public final void copyPropsFromSpanInner(FalcoLoadActionSpan falcoLoadActionSpan) {
        falcoLoadActionSpan.bindSubLoadActionSpan(this);
        this.startTimeMicroseconds = falcoLoadActionSpan.startTime();
        Map<String, ?> mapTags = falcoLoadActionSpan.tags();
        if (mapTags.isEmpty()) {
            return;
        }
        fromPageName((String) mapTags.get(FROM_PAGE_NAME.getKey()));
        fromPageUrl((String) mapTags.get(FROM_PAGE_URL.getKey()));
        pageName((String) mapTags.get(PAGE_NAME.getKey()));
        pageUrl((String) mapTags.get(PAGE_URL.getKey()));
        transitionType((String) mapTags.get(TRANSITION_TYPE.getKey()));
        topic((String) mapTags.get(TOPIC.getKey()));
        setLoadErrorCode((String) mapTags.get(ERROR_CODE.getKey()));
        firstLoad("1".equals(mapTags.get(IS_FIRST_LOAD.getKey())));
        hitCache("1".equals(mapTags.get(IS_HIT_CACHE.getKey())));
        techStack((String) mapTags.get(TECH_STACK.getKey()));
        fromPageFalcoId((String) mapTags.get(FROM_LOAD_FALCO_ID.getKey()));
        fromTouchFalcoId((String) mapTags.get(FROM_TOUCH_FALCO_ID.getKey()));
        pageLevel((String) mapTags.get(PAGE_LEVEL.getKey()));
        touchCategory((String) mapTags.get(TOUCH_CATEGORY.getKey()));
        if (falcoLoadActionSpan.getUserActionStart() != -1) {
            this.userActionT = falcoLoadActionSpan.getUserActionStart();
        }
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public void finishOnSite(long j, String str) {
        FalcoExceptionReporterImpl.getCurrentExceptionRecord();
        FalcoGcActionMonitor falcoGcActionMonitorRemoveGcActionMonitor = removeGcActionMonitor();
        if (falcoGcActionMonitorRemoveGcActionMonitor != null) {
            falcoGcActionMonitorRemoveGcActionMonitor.recycle();
        }
        try {
            if (!TextUtils.isEmpty(this.pageUrl)) {
                Uri uri = Uri.parse(this.pageUrl);
                String queryParameter = uri.getQueryParameter(UTConstans.Args.UT_SPM);
                if (!TextUtils.isEmpty(queryParameter)) {
                    setTagInternal(PAGE_SPM, queryParameter);
                    String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        setTagInternal(PAGE_SCM, queryParameter2);
                    }
                }
            }
        } catch (Exception unused) {
        }
        setTagInternal(LOW_BUYER, SceneIdentifier.isLowBuyer() ? "1" : "0");
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public void finishMayDelayed(long j, String str) {
        long j2 = this.bizDisplayT;
        if (j2 >= 0) {
            long j3 = this.firstFrameRenderE;
            if (j3 >= 0) {
                setTagInternal(BIZ_FIRST_SCREEN, Long.valueOf(j2 - j3));
            }
        }
        if (this.displayT >= 0 && this.firstFrameRenderE >= 0) {
            setTagInternal(FIRST_SCREEN, Long.valueOf(this.displayT - this.firstFrameRenderE));
        }
        if (this.tti >= 0 && this.displayT >= 0) {
            setTagInternal(INTERACTIVE, Long.valueOf(this.tti - this.displayT));
        }
        milestoneMetrics(LEAVE_TIME, j);
        reportIfException();
    }

    public void leaveType(String str) {
        this.leaveType = str;
        setTagInternal(LEAVE_TYPE, str);
    }

    public void touchStartTime(Long l) {
        setTagInternal(TOUCH_START_TIME, Long.valueOf(OTSpan.checkTimeMicros(l)));
    }

    public boolean pageCreated() {
        return tags().containsKey(PAGE_CREATE_START.getKey());
    }

    public void pageStartTime(Long l) {
        milestoneMetrics(PAGE_START_TIME, l.longValue());
    }

    public final long convertOffset(Long l) {
        return OTSpan.checkTimeMicros(l) - startTime();
    }

    public final String limitString(String str, int i) {
        return (str == null || str.length() <= i) ? str : str.substring(0, i);
    }

    public void pageCode(long j) {
        this.pageCode = j;
    }

    public long getPageCode() {
        return this.pageCode;
    }

    public void stopCalculate() {
        this.isStopCalculate = true;
    }

    public boolean isStopCalculate() {
        return this.isStopCalculate;
    }

    public void setHasTouchedFlag(boolean z) {
        this.hasTouched = z;
    }

    public boolean getHasTouchedFlag() {
        return this.hasTouched;
    }

    public void setWithoutTouchActionSpan(boolean z) {
        this.withoutTouchActionSpan = z;
    }

    public boolean getWithoutTouchActionSpan() {
        return this.withoutTouchActionSpan;
    }

    public boolean isFromSystemRecovery() {
        return this.isSystemRecovery;
    }

    public void setGcActionMonitor(FalcoGcActionMonitor falcoGcActionMonitor) {
        this.gcActionMonitor = falcoGcActionMonitor;
    }

    public FalcoGcActionMonitor removeGcActionMonitor() {
        FalcoGcActionMonitor falcoGcActionMonitor = this.gcActionMonitor;
        this.gcActionMonitor = null;
        return falcoGcActionMonitor;
    }

    public void touchCategory(String str) {
        setTagInternal(TOUCH_CATEGORY, str);
    }

    @Override // com.taobao.opentracing.impl.OTSpan, com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, Number number) {
        return this;
    }

    @Override // com.taobao.opentracing.impl.OTSpan, com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, String str2) {
        return this;
    }

    public final <T> void setTagInternal(Tag<T> tag, T t) {
        super.setTag(tag, t);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageType(String str) {
        setTagInternal(PAGE_TYPE, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void pageLevel(String str) {
        setTagInternal(PAGE_LEVEL, str);
    }

    @Override // com.taobao.falco.FalcoLoadActionSpan
    public void bindSubLoadActionSpan(FalcoLoadActionSpan falcoLoadActionSpan) {
        this.currentSubSpan = falcoLoadActionSpan;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public List<String> leadingKeysForTagsOutput() {
        return OrderedTagKeyHolder.DEFAULT.leading;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public List<String> trailingKeysForTagsOutput() {
        return OrderedTagKeyHolder.DEFAULT.trailing;
    }

    public void setOriginPageName(String str) {
        this.originPageName = str;
    }

    public String getOriginPageName() {
        return this.originPageName;
    }

    public String getPageName() {
        return this.pageName;
    }

    public long getPageDisplayTime() {
        return this.displayT;
    }

    public long getPageInteractiveTime() {
        return this.tti;
    }

    public final void printTapResponseLog(long j) {
        releaseLog("pageName=" + getTagItem(PAGE_NAME.getKey()) + SymbolExpUtil.SYMBOL_COMMA + "falcoId=" + getFalcoId() + SymbolExpUtil.SYMBOL_COMMA + "tapResponse=" + j);
    }

    public final void milestoneMetrics(LongTag longTag, long j) {
        setTagInternal(longTag, Long.valueOf(convertOffset(Long.valueOf(j))));
        this.milestoneMetricsSet.add(longTag);
    }

    public final void reportIfException() {
        if (!Tracer.getInstance().isDiagnosisReportEnable()) {
            ALog.m356e("falco.LoadActionSpan", "[reportIfException]", null, "error", "not enabled");
            return;
        }
        Object tagItem = getTagItem(TECH_STACK.getKey());
        String str = tagItem instanceof String ? (String) tagItem : null;
        if (TextUtils.isEmpty(str)) {
            ALog.m356e("falco.LoadActionSpan", "[reportIfException]", null, "error", "techStack is null");
            return;
        }
        long jLongValue = -1;
        if ("native".equals(str)) {
            Object tagItem2 = getTagItem(PAGE_DISPLAY_TIME.getKey());
            if (tagItem2 instanceof Long) {
                jLongValue = ((Long) tagItem2).longValue();
            }
        } else if ("h5".equals(str) || "weex".equals(str)) {
            Object tagItem3 = getTagItem(PAGE_FSP_TIME.getKey());
            if (tagItem3 instanceof Long) {
                jLongValue = ((Long) tagItem3).longValue();
            }
        }
        if (jLongValue > Tracer.getInstance().diagnosisTriggerThreshold()) {
            if (diagnosisLogReporter == null) {
                diagnosisLogReporter = new FalcoDiagnosisLogReporter("fsp_slowest_monitor", Tracer.getInstance().diagnosisTriggerPeriod());
            }
            diagnosisLogReporter.sceneTrigger(tags());
        }
    }

    public static final class OrderedTagKeyHolder {
        public static final OrderedTagKeyHolder DEFAULT = new OrderedTagKeyHolder();
        public final List<String> leading;
        public final List<String> trailing;

        public OrderedTagKeyHolder() {
            ArrayList arrayList = new ArrayList(6);
            this.leading = arrayList;
            ArrayList arrayList2 = new ArrayList(2);
            this.trailing = arrayList2;
            arrayList.add(FalcoLoadActionSpanImpl.FALCO_ID.getKey());
            arrayList.add(FalcoLoadActionSpanImpl.FROM_LOAD_FALCO_ID.getKey());
            arrayList.add(FalcoSpanImpl.ENV_FALCO_ID.getKey());
            arrayList.add(FalcoLoadActionSpanImpl.FROM_TOUCH_FALCO_ID.getKey());
            arrayList.add(FalcoLoadActionSpanImpl.PAGE_NAME.getKey());
            arrayList.add(FalcoLoadActionSpanImpl.FROM_PAGE_NAME.getKey());
            arrayList2.add(FalcoLoadActionSpanImpl.PAGE_URL.getKey());
            arrayList2.add(FalcoLoadActionSpanImpl.FROM_PAGE_URL.getKey());
        }
    }
}
