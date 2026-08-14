package com.taobao.falco;

import android.text.TextUtils;
import com.taobao.analysis.p1452v3.FalcoSpanImpl;
import com.taobao.analysis.p1452v3.Tracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.falco.FalcoTouchActionSpan;
import com.taobao.opentracing.api.tag.LongTag;
import com.taobao.opentracing.api.tag.StringTag;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoTouchActionSpanImpl extends FalcoSpanImpl implements FalcoTouchActionSpan {
    public volatile String category;
    public volatile FalcoTouchActionSpan.Point touchDownPoint;
    public volatile long touchDownTime;
    public volatile FalcoTouchActionSpan.Point touchMoveStartPoint;
    public volatile long touchMoveStartTime;
    public volatile long touchMoveTime;
    public volatile float touchMoveX;
    public volatile float touchMoveY;
    public volatile FalcoTouchActionSpan.Point touchUpPoint;
    public volatile long touchUpTime;
    public static final StringTag FALCO_ID = new StringTag("falcoId");
    public static final StringTag PARENT_FALCO_ID = new StringTag("parentFalcoId");
    public static final StringTag LOAD_FALCO_ID = new StringTag("loadFalcoId");
    public static final StringTag FROM_LOAD_FALCO_ID = new StringTag("fromLoadFalcoId");
    public static final StringTag CATEGORY = new StringTag("category");
    public static final StringTag USER_ID = new StringTag("uid");
    public static final StringTag PAGE_NAME = new StringTag("pageName");
    public static final StringTag PAGE_URL = new StringTag("pageURL");
    public static final LongTag TOUCH_DOWN_TIME = new LongTag("touchDownT");
    public static final LongTag TOUCH_UP_TIME = new LongTag("touchUpT");
    public static final StringTag TOUCH_DOWN_POINT = new StringTag("touchDownPoint");
    public static final StringTag TOUCH_UP_POINT = new StringTag("touchUpPoint");
    public static final StringTag RAGE_CLICKS_GROUP_ID = new StringTag("rageClicksGroupId");
    public static final LongTag TOUCH_MOVE_START_TIME = new LongTag("touchMoveST");
    public static final StringTag TOUCH_MOVE_START_POINT = new StringTag("touchMoveSPoint");
    public static final LongTag TOUCH_MOVE_END_TIME = new LongTag("touchMoveET");
    public static final StringTag TOUCH_MOVE_END_POINT = new StringTag("touchMoveEPoint");
    public static final StringTag WINDOW_SIZE = new StringTag("windowSize");
    public static final StringTag LOW_BUYER = new StringTag("lowBuyer");

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public boolean shouldExportSpanStartLog() {
        return false;
    }

    public FalcoTouchActionSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list, "MobileService");
        this.touchDownTime = -1L;
        this.touchDownPoint = null;
        this.touchUpTime = -1L;
        this.touchUpPoint = null;
        this.touchMoveStartTime = -1L;
        this.touchMoveStartPoint = null;
        this.touchMoveTime = -1L;
        this.touchMoveX = -1.0f;
        this.touchMoveY = -1.0f;
        FALCO_ID.set(this, FalcoUtils.falcoId());
        USER_ID.set(this, FalcoUtils.userId());
    }

    public String getFalcoId() {
        return (String) getTagItem(FALCO_ID.getKey());
    }

    public void pageName(String str) {
        PAGE_NAME.set(this, str);
    }

    public void pageUrl(String str) {
        PAGE_URL.set(this, limitString(str, 512));
    }

    public void touchDownTime(Long l) {
        this.touchDownTime = OTSpan.checkTimeMicros(l);
        TOUCH_DOWN_TIME.set(this, Long.valueOf(convertOffset(Long.valueOf(this.touchDownTime))));
    }

    public void touchUpTime(Long l) {
        this.touchUpTime = OTSpan.checkTimeMicros(l);
        TOUCH_UP_TIME.set(this, Long.valueOf(convertOffset(Long.valueOf(this.touchUpTime))));
    }

    public void touchDownLocation(float f, float f2) {
        this.touchDownPoint = new FalcoTouchActionSpan.Point(f, f2);
        TOUCH_DOWN_POINT.set(this, f + SymbolExpUtil.SYMBOL_COMMA + f2);
    }

    public void touchUpLocation(float f, float f2) {
        this.touchUpPoint = new FalcoTouchActionSpan.Point(f, f2);
        TOUCH_UP_POINT.set(this, f + SymbolExpUtil.SYMBOL_COMMA + f2);
    }

    public void rageClicksGroupId(String str) {
        RAGE_CLICKS_GROUP_ID.set(this, str);
    }

    @Override // com.taobao.falco.FalcoTouchActionSpan
    public String getPageName() {
        return (String) getTagItem(PAGE_NAME.getKey());
    }

    @Override // com.taobao.falco.FalcoTouchActionSpan
    public String getPageUrl() {
        return (String) getTagItem(PAGE_URL.getKey());
    }

    @Override // com.taobao.falco.FalcoTouchActionSpan
    public long getTouchUpTime() {
        return this.touchUpTime;
    }

    public void touchMoveTime(Long l) {
        this.touchMoveTime = OTSpan.checkTimeMicros(l);
        if (this.touchMoveStartTime <= 0) {
            this.touchMoveStartTime = this.touchMoveTime;
        }
    }

    public void touchMoveLocation(float f, float f2) {
        this.touchMoveX = f;
        this.touchMoveY = f2;
        if (this.touchMoveStartPoint == null) {
            this.touchMoveStartPoint = new FalcoTouchActionSpan.Point(f, f2);
        }
    }

    public void screenSize(int i, int i2) {
        WINDOW_SIZE.set(this, i + SymbolExpUtil.SYMBOL_COMMA + i2);
    }

    public FalcoTouchActionSpan.Point getTouchDownLocation() {
        return this.touchDownPoint;
    }

    @Override // com.taobao.falco.FalcoTouchActionSpan
    public long getRecentTouchTime() {
        if (this.touchUpTime > 0) {
            return this.touchUpTime;
        }
        if (this.touchMoveTime > 0) {
            return this.touchMoveTime;
        }
        return this.touchDownTime;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public List<String> leadingKeysForTagsOutput() {
        return OrderedTagKeyHolder.DEFAULT.leading;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public List<String> trailingKeysForTagsOutput() {
        return OrderedTagKeyHolder.DEFAULT.trailing;
    }

    @Override // com.taobao.analysis.p1452v3.FalcoSpanImpl
    public void finishOnSite(long j, String str) {
        if (this.touchMoveStartTime > 0) {
            TOUCH_MOVE_START_TIME.set(this, Long.valueOf(convertOffset(Long.valueOf(this.touchMoveStartTime))));
        }
        if (this.touchMoveStartPoint != null) {
            TOUCH_MOVE_START_POINT.set(this, this.touchMoveStartPoint.f71289x + SymbolExpUtil.SYMBOL_COMMA + this.touchMoveStartPoint.f71290y);
        }
        if (this.touchMoveTime > 0) {
            TOUCH_MOVE_END_TIME.set(this, Long.valueOf(convertOffset(Long.valueOf(this.touchMoveTime))));
        }
        if (this.touchMoveX >= 0.0f && this.touchMoveY >= 0.0f) {
            TOUCH_MOVE_END_POINT.set(this, this.touchMoveX + SymbolExpUtil.SYMBOL_COMMA + this.touchMoveY);
        }
        if (!TextUtils.isEmpty(this.category)) {
            CATEGORY.set(this, this.category);
        }
        LOW_BUYER.set(this, SceneIdentifier.isLowBuyer() ? "1" : "0");
    }

    private long convertOffset(Long l) {
        return OTSpan.checkTimeMicros(l) - startTime();
    }

    public void setLoadFalcoId(String str) {
        LOAD_FALCO_ID.set(this, str);
    }

    public void parentFalcoId(String str) {
        PARENT_FALCO_ID.set(this, str);
    }

    public void fromLoadFalcoId(String str) {
        FROM_LOAD_FALCO_ID.set(this, str);
    }

    public void category(String str) {
        this.category = str;
    }

    public String getCategory() {
        return this.category;
    }

    private String limitString(String str, int i) {
        return (str == null || str.length() <= i) ? str : str.substring(0, i);
    }

    public static final class OrderedTagKeyHolder {
        public static final OrderedTagKeyHolder DEFAULT = new OrderedTagKeyHolder();
        public final List<String> leading;
        public final List<String> trailing;

        public OrderedTagKeyHolder() {
            ArrayList arrayList = new ArrayList(5);
            this.leading = arrayList;
            ArrayList arrayList2 = new ArrayList(1);
            this.trailing = arrayList2;
            arrayList.add(FalcoTouchActionSpanImpl.FALCO_ID.getKey());
            arrayList.add(FalcoTouchActionSpanImpl.FROM_LOAD_FALCO_ID.getKey());
            arrayList.add(FalcoSpanImpl.ENV_FALCO_ID.getKey());
            arrayList.add(FalcoTouchActionSpanImpl.LOAD_FALCO_ID.getKey());
            arrayList.add(FalcoTouchActionSpanImpl.PAGE_NAME.getKey());
            arrayList2.add(FalcoTouchActionSpanImpl.PAGE_URL.getKey());
        }
    }
}
