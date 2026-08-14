package com.p1580ut.mini.exposure;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.MapUtils;
import com.alibaba.fastjson.JSONArray;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTPageHitHelper;
import com.p1580ut.mini.internal.ExposureViewHandle;
import com.p1580ut.mini.internal.ExposureViewTag;
import com.p1580ut.mini.internal.IExposureViewHandleExt;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class TrackerFrameLayout extends FrameLayout implements GestureDetector.OnGestureListener {
    private static final float CLICK_LIMIT = 20.0f;
    private static final String TAG = "TrackerFrameLayout";
    public static long TIME_INTERVAL = 100;
    public static final int TRIGGER_VIEW_CHANGED = 0;
    public static final int TRIGGER_VIEW_STATUS_CHANGED = 3;
    public static final int TRIGGER_WINDOW_CHANGED = 1;
    private static final int UT_EXPORSURE_MAX_LENGTH = 25600;
    private static final String UT_SCM_TAG = "scm";
    private static final String UT_SPM_TAG = "spm";
    private static final int eventId = 2201;
    private Map<String, ExposureView> currentViews;
    private long lastDispatchDrawSystemTimeMillis;
    private Rect mGlobalVisibleRect;
    private float mOriX;
    private float mOriY;
    private Runnable traceTask;
    private long traverseTime;
    private static HashMap<String, Object> mCommonInfo = new HashMap<>();
    private static HashMap<String, HashSet<String>> mHasExposureSet = new HashMap<>();
    private static Map<String, ArrayList> mHasExposrueMap = Collections.synchronizedMap(new HashMap());
    private static HashMap<String, Integer> mHasExposrueDataLength = new HashMap<>();
    private static final Object HasExposrueObjectLock = new Object();
    private static List<String> mImmediatelyCommitBlockList = new Vector();

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    static {
        UTPageHitHelper.addPageChangerListener(new PageChangerMonitor());
    }

    public TrackerFrameLayout(Context context) {
        super(context);
        this.currentViews = new ConcurrentHashMap();
        this.lastDispatchDrawSystemTimeMillis = 0L;
        this.mOriX = 0.0f;
        this.mOriY = 0.0f;
        this.traceTask = new Runnable() { // from class: com.ut.mini.exposure.TrackerFrameLayout.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.m1865d(TrackerFrameLayout.TAG, "=====traceTask=====");
                TrackerFrameLayout.this.trace(0, true);
            }
        };
        this.mGlobalVisibleRect = new Rect();
        addCommonArgsInfo();
        ExposureConfigMgr.updateExposureConfig();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (ExpLogger.enableLog) {
            ExpLogger.m83309d(TAG, "action:", Integer.valueOf(motionEvent.getAction()));
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mOriX = motionEvent.getX();
            this.mOriY = motionEvent.getY();
        } else if (action == 1) {
            Handler threadHandle = TrackerManager.getInstance().getThreadHandle();
            if (threadHandle != null) {
                threadHandle.removeCallbacks(this.traceTask);
                threadHandle.postDelayed(this.traceTask, 1000L);
            }
        } else if (action == 2) {
            if (Math.abs(motionEvent.getX() - this.mOriX) > 20.0f || Math.abs(motionEvent.getY() - this.mOriY) > 20.0f) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ExpLogger.m83309d(TAG, " begin");
                trace(0, false);
                if (ExpLogger.enableLog) {
                    ExpLogger.m83309d(TAG, "end costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--\n");
                }
            } else {
                ExpLogger.m83309d(TAG, "onInterceptTouchEvent ACTION_MOVE but not in click limit");
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (ExpLogger.enableLog) {
            ExpLogger.m83309d(TAG, "action:", Integer.valueOf(motionEvent.getAction()));
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ExpLogger.m83309d(TAG, "begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        trace(0, false);
        if (ExpLogger.enableLog) {
            ExpLogger.m83309d(TAG, "end costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ExpLogger.m83309d(TAG, "dispatchDraw");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastDispatchDrawSystemTimeMillis > 1000) {
            this.lastDispatchDrawSystemTimeMillis = jCurrentTimeMillis;
            addCommonArgsInfo();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchWindowFocusChanged(boolean z) {
        ExpLogger.m83309d(TAG, "begin");
        long jCurrentTimeMillis = System.currentTimeMillis();
        trace(1, false);
        if (ExpLogger.enableLog) {
            ExpLogger.m83309d(TAG, "end" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--");
        }
        super.dispatchWindowFocusChanged(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchVisibilityChanged(View view, int i) {
        if (i == 8) {
            ExpLogger.m83309d(TAG, "begin");
            long jCurrentTimeMillis = System.currentTimeMillis();
            trace(1, false);
            if (ExpLogger.enableLog) {
                ExpLogger.m83309d(TAG, "end costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "--");
            }
        } else {
            ExpLogger.m83309d(TAG, "visibility", Integer.valueOf(i));
        }
        super.dispatchVisibilityChanged(view, i);
    }

    @TargetApi(4)
    private void addCommonArgsInfo() {
        if (getContext() == null || !(getContext() instanceof Activity)) {
            return;
        }
        View decorView = ((Activity) getContext()).getWindow().getDecorView();
        mCommonInfo.clear();
        HashMap<String, String> map = TrackerManager.getInstance().commonInfoMap;
        if (map != null) {
            mCommonInfo.putAll(map);
        }
        HashMap map2 = (HashMap) decorView.getTag(ExposureUtils.ut_exprosure_common_info_tag);
        if (map2 != null && !map2.isEmpty()) {
            mCommonInfo.putAll(map2);
            ExpLogger.m83309d(TAG, "addCommonArgsInfo mCommonInfo ", map2);
        }
        ExpLogger.m83309d(TAG, "addCommonArgsInfo all mCommonInfo ", map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trace(int i, boolean z) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z || jCurrentTimeMillis - this.traverseTime >= TIME_INTERVAL) {
                ExpLogger.m83309d(TAG, "扫描开始");
                this.traverseTime = jCurrentTimeMillis;
                traverseViewTree(this);
                checkViewsStates(i);
                if (ExpLogger.enableLog) {
                    ExpLogger.m83309d(TAG, "扫描结束，耗时:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return;
                }
                return;
            }
            if (ExpLogger.enableLog) {
                ExpLogger.m83309d(TAG, "triggerTime interval is too close to " + TIME_INTERVAL + "ms");
            }
        } catch (Throwable th) {
            ExpLogger.m83310e(TAG, th, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    @TargetApi(4)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void traverseViewTree(View view) {
        String str;
        String str2;
        String pageUrl;
        if (view == null) {
            return;
        }
        if (!view.isShown()) {
            ExpLogger.m83309d(TAG, "view invisalbe,return");
            return;
        }
        if (ExposureUtils.isIngoneExposureView(view)) {
            ExpLogger.m83309d(TAG, "view ingone by user,return. view:", view);
            return;
        }
        Map<String, Object> map = null;
        if (ExposureUtils.isExposureViewForWeex(view)) {
            Context context = view.getContext();
            ExposureViewHandle exposureViewHandle = TrackerManager.getInstance().getExposureViewHandle();
            if (exposureViewHandle != null) {
                if (context == null || !(context instanceof Activity)) {
                    pageUrl = null;
                } else {
                    pageUrl = UTPageHitHelper.getInstance().getPageUrl(context);
                    if (TextUtils.isEmpty(pageUrl)) {
                        ExpLogger.m83312w(TAG, "Cannot get Current Page Url", context);
                    }
                }
                ExposureViewTag exposureViewTag = exposureViewHandle.getExposureViewTag(pageUrl, view);
                if (exposureViewTag != null) {
                    if (!TextUtils.isEmpty(exposureViewTag.block) && !TextUtils.isEmpty(exposureViewTag.viewId)) {
                        str2 = exposureViewTag.block;
                        str = exposureViewTag.viewId;
                        ExpLogger.m83309d(TAG, "weex block", str2, "viewId", str);
                    } else {
                        if (exposureViewTag.notExposure) {
                            ExposureUtils.clearExposureForWeex(view);
                            ExpLogger.m83312w(TAG, "clear exposure tag. view", view);
                        }
                        ExpLogger.m83312w(TAG, "block or viewId is valid,plase check input params!");
                        str = null;
                        str2 = null;
                        ExpLogger.m83309d(TAG, "weex block", str2, "viewId", str);
                    }
                } else {
                    str = null;
                    str2 = null;
                    ExpLogger.m83309d(TAG, "weex block", str2, "viewId", str);
                }
            } else {
                str = null;
                str2 = null;
            }
        }
        if (ExposureUtils.isExposureView(view)) {
            Object tag = view.getTag(ExposureUtils.ut_exprosure_tag);
            if (tag != null && (tag instanceof Map)) {
                map = (Map) tag;
                str2 = (String) map.get("UT_EXPROSURE_BLOCK");
                str = (String) map.get("UT_EXPROSURE_VIEWID");
            }
            ExpLogger.m83309d(TAG, "native block", str2, "viewId", str);
        }
        int i = 0;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            ExposureView exposureView = this.currentViews.get(String.valueOf(view.hashCode()));
            if (exposureView != null) {
                if (str.equalsIgnoreCase(exposureView.tag) && !exposureView.isSatisfyTimeRequired()) {
                    ExpLogger.m83309d(TAG, "this view has existed block", str2, "viewId", str);
                    return;
                }
                ExpLogger.m83309d(TAG, "this view status has change or time > timeThreshold, block", str2, " new viewId", str, "old viewId", exposureView.tag);
                checkViewState(3, exposureView);
            } else {
                for (ExposureView exposureView2 : this.currentViews.values()) {
                    if (str.equalsIgnoreCase(exposureView2.tag)) {
                        ExpLogger.m83309d(TAG, "this viewId has existed current view:", view, "oldView:", exposureView2.view, "viewId", str);
                        return;
                    }
                }
            }
            if (isExposured(str2, str)) {
                ExpLogger.m83309d(TAG, "this view has exposured block", str2, "viewId", str);
                if (ExposureUtils.isViewGroupExposureView(view)) {
                    ExpLogger.m83309d(TAG, "this view is ViewGroupExposureView", str2, "viewId", str);
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        int childCount = viewGroup.getChildCount();
                        while (i < childCount) {
                            traverseViewTree(viewGroup.getChildAt(i));
                            i++;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
            if (!TextUtils.isEmpty(currentPageName)) {
                UTTrackerListenerMgr.getInstance().viewBecomeVisible(currentPageName, str2, str);
            }
            double dViewSize = viewSize(view);
            if (dViewSize >= ExposureConfigMgr.dimThreshold) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ExposureView exposureView3 = new ExposureView(view);
                exposureView3.beginTime = jCurrentTimeMillis;
                exposureView3.tag = str;
                exposureView3.block = str2;
                exposureView3.viewData = map;
                exposureView3.lastCalTime = jCurrentTimeMillis;
                exposureView3.area = dViewSize;
                this.currentViews.put(String.valueOf(view.hashCode()), exposureView3);
                ExpLogger.m83309d(TAG, "找到元素", str);
            } else {
                ExpLogger.m83309d(TAG, "找到元素,但不满足曝光条件", str);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            int childCount2 = viewGroup2.getChildCount();
            while (i < childCount2) {
                traverseViewTree(viewGroup2.getChildAt(i));
                i++;
            }
        }
    }

    private void checkViewsStates(int i) {
        Map<String, ExposureView> map = this.currentViews;
        if (map == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, ExposureView>> it = this.currentViews.entrySet().iterator();
        while (it.hasNext()) {
            checkViewState(i, this.currentViews.get(String.valueOf(it.next().getValue().view.hashCode())));
        }
    }

    private void checkViewState(int i, ExposureView exposureView) {
        if (exposureView == null) {
            return;
        }
        if (isVisableToUser(exposureView.view)) {
            int i2 = exposureView.lastState;
            if (i2 == 0) {
                exposureView.lastState = 1;
                exposureView.beginTime = System.currentTimeMillis();
            } else if (i2 != 1) {
                if (i2 == 2) {
                    exposureView.lastState = 1;
                    exposureView.beginTime = System.currentTimeMillis();
                }
            } else if (i == 1 || i == 3) {
                exposureView.lastState = 2;
                exposureView.endTime = System.currentTimeMillis();
            }
        } else if (exposureView.lastState == 1) {
            exposureView.lastState = 2;
            exposureView.endTime = System.currentTimeMillis();
        }
        if (exposureView.isSatisfyTimeRequired()) {
            addToCommit(exposureView);
            this.currentViews.remove(String.valueOf(exposureView.view.hashCode()));
        } else if (exposureView.lastState == 2) {
            this.currentViews.remove(String.valueOf(exposureView.view.hashCode()));
            ExpLogger.m83309d(TAG, "时间不满足，元素", exposureView.tag);
        }
    }

    private boolean isVisableToUser(View view) {
        return viewSize(view) >= ExposureConfigMgr.dimThreshold;
    }

    private double viewSize(View view) {
        int width = view.getWidth() * view.getHeight();
        if (!view.getGlobalVisibleRect(this.mGlobalVisibleRect) || width <= 0) {
            return 0.0d;
        }
        return (((double) (this.mGlobalVisibleRect.width() * this.mGlobalVisibleRect.height())) * 1.0d) / ((double) width);
    }

    private boolean isExposured(String str, String str2) {
        HashSet<String> hashSet = mHasExposureSet.get(str);
        if (hashSet == null) {
            return false;
        }
        return hashSet.contains(str2);
    }

    private void setExposuredTag(String str, String str2) {
        HashSet<String> hashSet = mHasExposureSet.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            mHasExposureSet.put(str, hashSet);
        }
        hashSet.add(str2);
    }

    private void addToCommit(ExposureView exposureView) {
        String str;
        Map map;
        String str2 = exposureView.block;
        String str3 = exposureView.tag;
        if (isExposured(str2, str3)) {
            ExpLogger.m83309d(TAG, "isExposured block", str2, "viewId", str3);
            return;
        }
        setExposuredTag(str2, str3);
        Map<String, Object> map2 = exposureView.viewData;
        HashMap map3 = new HashMap();
        ExposureViewHandle exposureViewHandle = TrackerManager.getInstance().getExposureViewHandle();
        if (exposureViewHandle != null) {
            Context context = exposureView.view.getContext();
            Map<String, String> exposureViewProperties = exposureViewHandle.getExposureViewProperties(context != null ? UTPageHitHelper.getInstance().getPageUrl(context) : null, exposureView.view);
            if (exposureViewProperties != null) {
                map3.putAll(exposureViewProperties);
            }
        }
        if (map2 != null && map2.get("UT_EXPROSURE_ARGS") != null && (map = (Map) map2.get("UT_EXPROSURE_ARGS")) != null && map.size() > 0) {
            map3.putAll(map);
        }
        String str4 = (String) map3.remove("spm");
        String str5 = (String) map3.remove("scm");
        synchronized (HasExposrueObjectLock) {
            try {
                ArrayList arrayList = mHasExposrueMap.get(str2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    mHasExposrueMap.put(str2, arrayList);
                    View view = exposureView.view;
                    if (view != null) {
                        Object tag = view.getTag(ExposureUtils.ut_exposure_data_spm);
                        if (tag instanceof Map) {
                            String str6 = (String) ((Map) tag).get("x-spm-c");
                            String str7 = (String) ((Map) tag).get("x-spm-d");
                            if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                                Object rootViewTag = getRootViewTag(view, ExposureUtils.ut_exposure_root_spm);
                                if (rootViewTag instanceof Map) {
                                    String str8 = (String) ((Map) rootViewTag).get("x-spm-a");
                                    String str9 = (String) ((Map) rootViewTag).get("x-spm-b");
                                    if (!TextUtils.isEmpty(str8) && !TextUtils.isEmpty(str9)) {
                                        str4 = str8 + "." + str9 + "." + str6 + "." + str7;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    View view2 = exposureView.view;
                    if (view2 != null) {
                        Object tag2 = view2.getTag(ExposureUtils.ut_exposure_data_spm);
                        if (tag2 instanceof Map) {
                            String str10 = (String) ((Map) tag2).get("x-spm-c");
                            String str11 = (String) ((Map) tag2).get("x-spm-d");
                            if (!TextUtils.isEmpty(str10) && !TextUtils.isEmpty(str11)) {
                                String str12 = ((ExposureEntity) arrayList.get(0)).spm;
                                String[] strArrSplit = TextUtils.isEmpty(str12) ? null : str12.split("\\.");
                                if (strArrSplit != null && strArrSplit.length == 4) {
                                    str4 = strArrSplit[0] + "." + strArrSplit[1] + "." + str10 + "." + str11;
                                }
                            }
                        }
                    }
                }
                str = str4;
                ExposureEntity exposureEntity = new ExposureEntity(str, str5, map3, System.currentTimeMillis() - exposureView.beginTime, exposureView.area, str3);
                arrayList.add(exposureEntity);
                Integer num = mHasExposrueDataLength.get(str2);
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() + exposureEntity.length();
                mHasExposrueDataLength.put(str2, Integer.valueOf(iIntValue));
                if (iIntValue > UT_EXPORSURE_MAX_LENGTH || mImmediatelyCommitBlockList.contains(str2)) {
                    commitToUT(str2, mCommonInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        UTTrackerListenerMgr.getInstance().addExposureViewToCommit(str2, str3, str, str5, map3);
        ExpLogger.m83309d(TAG, "提交元素viewId ", str3, AtomString.ATOM_EXT_block, str2, "spm", str, "scm", str5, "args", map3);
    }

    private static Object getRootViewTag(View view, int i) {
        while (view != null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
            if (view != null && view.getTag(i) != null) {
                return view.getTag(i);
            }
        }
        return null;
    }

    private static void commitToUT(String str, HashMap<String, Object> map) {
        Map<String, String> mapConvertObjectMapToStringMap;
        ExpLogger.m83308d();
        ArrayList arrayListRemove = mHasExposrueMap.remove(str);
        HashMap map2 = new HashMap();
        if (map != null && map.size() > 0 && (mapConvertObjectMapToStringMap = MapUtils.convertObjectMapToStringMap(map)) != null) {
            map2.putAll(mapConvertObjectMapToStringMap);
        }
        map2.put("expdata", getExpData(arrayListRemove));
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(UTPageHitHelper.getInstance().getCurrentPageName(), 2201, str, null, null, map2).build());
        mHasExposrueDataLength.remove(str);
    }

    private static String getExpData(ArrayList<ExposureEntity> arrayList) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.addAll(arrayList);
        return jSONArray.toJSONString();
    }

    public static class ExposureEntity implements Serializable {
        public double area;
        public long duration;
        public Map<String, String> exargs;
        public String scm;
        public String spm;
        public String viewid;

        public ExposureEntity(String str, String str2, Map map, long j, double d, String str3) {
            this.spm = str;
            this.scm = str2;
            this.exargs = map;
            this.duration = j;
            this.area = d;
            this.viewid = str3;
        }

        public int length() {
            String str = this.spm;
            int length = str != null ? str.length() + 8 : 0;
            String str2 = this.scm;
            if (str2 != null) {
                length += str2.length() + 8;
            }
            Map<String, String> map = this.exargs;
            if (map != null) {
                for (String str3 : map.keySet()) {
                    if (str3 != null) {
                        length += str3.length();
                    }
                    String str4 = this.exargs.get(str3);
                    if (str4 != null) {
                        length += str4.toString().length();
                    }
                    length += 5;
                }
            }
            String str5 = this.viewid;
            if (str5 != null) {
                length += str5.length() + 11;
            }
            return length + 50;
        }
    }

    public void onPageDisAppear() {
        Handler threadHandle = TrackerManager.getInstance().getThreadHandle();
        if (threadHandle != null) {
            threadHandle.removeCallbacks(this.traceTask);
        }
        trace(1, true);
        commitExposureData();
        mImmediatelyCommitBlockList.clear();
        this.currentViews.clear();
        if (!ExposureConfigMgr.notClearTagAfterDisAppear) {
            mHasExposureSet.clear();
        }
        ExposureViewHandle exposureViewHandle = TrackerManager.getInstance().getExposureViewHandle();
        if (exposureViewHandle instanceof IExposureViewHandleExt) {
            ((IExposureViewHandleExt) exposureViewHandle).onExposureDataCleared();
        }
    }

    public static class PageChangerMonitor implements UTPageHitHelper.PageChangeListener {
        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageAppear(Object obj) {
            View viewFindViewById;
            if (obj instanceof Activity) {
                try {
                    viewFindViewById = ((Activity) obj).findViewById(R.id.content);
                } catch (Exception e) {
                    ExpLogger.m83310e(TrackerFrameLayout.TAG, e, new Object[0]);
                    viewFindViewById = null;
                }
                if (!(viewFindViewById instanceof ViewGroup)) {
                    ExpLogger.m83312w(TrackerFrameLayout.TAG, "contentView", viewFindViewById);
                    return;
                }
                View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                if (childAt instanceof TrackerFrameLayout) {
                    ((TrackerFrameLayout) childAt).trace(1, true);
                } else {
                    ExpLogger.m83312w(TrackerFrameLayout.TAG, "cannot found the trace view", childAt);
                }
            }
        }

        @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
        public void onPageDisAppear(Object obj) {
            View viewFindViewById;
            if (obj instanceof Activity) {
                try {
                    viewFindViewById = ((Activity) obj).findViewById(R.id.content);
                } catch (Exception e) {
                    ExpLogger.m83310e(TrackerFrameLayout.TAG, e, new Object[0]);
                    viewFindViewById = null;
                }
                if (!(viewFindViewById instanceof ViewGroup)) {
                    ExpLogger.m83312w(TrackerFrameLayout.TAG, "contentView", viewFindViewById);
                    return;
                }
                View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
                if (!(childAt instanceof TrackerFrameLayout)) {
                    ExpLogger.m83312w(TrackerFrameLayout.TAG, "cannot found the trace view ", childAt);
                } else {
                    ((TrackerFrameLayout) childAt).onPageDisAppear();
                }
            }
        }
    }

    public static void refreshExposureData() {
        mHasExposureSet.clear();
    }

    public static void refreshExposureData(String str) {
        ExpLogger.m83309d(TAG, "[refreshExposureData]block", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mHasExposureSet.remove(str);
    }

    public static void refreshExposureDataByViewId(String str, String str2) {
        HashSet<String> hashSet;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (hashSet = mHasExposureSet.get(str)) == null) {
            return;
        }
        hashSet.remove(str2);
    }

    public static void commitExposureData() {
        Object[] array;
        synchronized (HasExposrueObjectLock) {
            try {
                array = mHasExposrueMap.keySet().toArray();
            } catch (Throwable unused) {
                array = null;
            }
            if (array != null) {
                try {
                    if (array.length > 0) {
                        for (Object obj : array) {
                            commitToUT(obj + "", mCommonInfo);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            mHasExposrueMap.clear();
        }
    }

    public static void setCommitImmediatelyExposureBlock(String str) {
        mImmediatelyCommitBlockList.add(str);
    }
}
