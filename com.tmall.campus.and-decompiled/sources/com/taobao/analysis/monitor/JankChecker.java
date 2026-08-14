package com.taobao.analysis.monitor;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.ALog;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.stat.FalcoJankStatistic;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class JankChecker {
    public PageRecord mCurrentPageRecord;
    public final String mJankModel;
    public JankTimer mJankTimer;
    public int mPopCount;
    public int mPushCount;
    public final Map<String, RequestRecord> mRequestRecords = new HashMap();
    public final Map<String, PageRecord> mPageRecords = new HashMap();

    public JankChecker(String str) {
        this.mJankModel = str;
    }

    public class RequestRecord {
        public String apiName;
        public String status;

        public RequestRecord() {
        }
    }

    public class PageRecord {
        public long pageLeaveTime;
        public String pageName;
        public long pageStartTime;
        public String pageUrl;

        public PageRecord(String str) {
            this.pageName = str;
        }

        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageName", this.pageName);
                jSONObject.put("pageUrl", this.pageUrl);
                jSONObject.put("pageStartTime", this.pageStartTime);
                jSONObject.put("pageLeaveTime", this.pageLeaveTime);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public void requestStart(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        RequestRecord requestRecord = new RequestRecord();
        requestRecord.status = "unfinished";
        this.mRequestRecords.put(str, requestRecord);
    }

    public void requestFinish(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || !this.mRequestRecords.containsKey(str)) {
            return;
        }
        RequestRecord requestRecord = this.mRequestRecords.get(str);
        requestRecord.apiName = str2;
        requestRecord.status = str3;
        checkJankStatus(1);
    }

    public void pageEnter(String str, String str2, long j) {
        PageRecord pageRecord = new PageRecord(str);
        pageRecord.pageUrl = str2;
        pageRecord.pageStartTime = j;
        this.mCurrentPageRecord = pageRecord;
        this.mPageRecords.put(str, pageRecord);
    }

    public void pageExit(String str, long j) {
        if (this.mPageRecords.containsKey(str)) {
            this.mPageRecords.get(str).pageLeaveTime = j;
            if (this.mJankModel.equals("Page_MTopReq")) {
                resetCheck();
            }
        }
    }

    public void pageCreate() {
        this.mPushCount++;
    }

    public void pageDestroy() {
        this.mPopCount++;
    }

    public final void checkJankStatus(int i) {
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<String, RequestRecord>> it = this.mRequestRecords.entrySet().iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            RequestRecord value = it.next().getValue();
            if (!"unfinished".equals(value.status)) {
                i2++;
                if (!"normal".equals(value.status)) {
                    i3++;
                    if ("slow".equals(value.status)) {
                        i4++;
                    }
                    jSONArray.put(value.apiName);
                }
            }
        }
        if (i == 1 && i2 < 10) {
            JankTimer jankTimer = this.mJankTimer;
            if (jankTimer == null) {
                JankTimer jankTimer2 = new JankTimer();
                this.mJankTimer = jankTimer2;
                jankTimer2.start();
                return;
            }
            jankTimer.reschedule();
            return;
        }
        if (i == 2 && i2 == 0) {
            resetCheck();
            return;
        }
        if (i3 / i2 < JankContinuousMonitor.getInstance().getJankThreshold()) {
            if (i == 2) {
                resetCheck();
                return;
            }
            return;
        }
        FalcoJankStatistic falcoJankStatistic = new FalcoJankStatistic();
        falcoJankStatistic.afc_id = JankContinuousMonitor.getInstance().getAfcId();
        falcoJankStatistic.processId = SceneIdentifier.getProcessId();
        falcoJankStatistic.processType = SceneIdentifier.getProcessName();
        falcoJankStatistic.processStart = SceneIdentifier.getProcessStartTime();
        falcoJankStatistic.type = this.mJankModel;
        falcoJankStatistic.totalCount = i2;
        falcoJankStatistic.jankCount = i3;
        falcoJankStatistic.slowJankCount = i4;
        falcoJankStatistic.pushCount = this.mPushCount;
        falcoJankStatistic.popCount = this.mPopCount;
        JSONArray jSONArray2 = new JSONArray();
        Iterator<Map.Entry<String, PageRecord>> it2 = this.mPageRecords.entrySet().iterator();
        while (it2.hasNext()) {
            jSONArray2.put(it2.next().getValue().toJson());
        }
        falcoJankStatistic.pageList = jSONArray2.toString();
        falcoJankStatistic.apiList = jSONArray.toString();
        AppMonitor.getInstance().commitStat(falcoJankStatistic);
        ALog.m356e("falco.JankChecker", "reportJank", null, "statistic", falcoJankStatistic, "event", Integer.valueOf(i));
        resetCheck();
    }

    public final void resetCheck() {
        this.mRequestRecords.clear();
        this.mPageRecords.clear();
        Map<String, PageRecord> map = this.mPageRecords;
        PageRecord pageRecord = this.mCurrentPageRecord;
        map.put(pageRecord.pageName, pageRecord);
        this.mPushCount = 0;
        this.mPopCount = 0;
        this.mJankTimer.stop();
        this.mJankTimer = null;
    }

    public class JankTimer implements Runnable {
        public long executeTime;
        public boolean started;

        public JankTimer() {
        }

        public void start() {
            this.started = true;
            submit(JankContinuousMonitor.getInstance().getJankCheckInterval() * 1000);
        }

        public void reschedule() {
            this.executeTime = System.currentTimeMillis() + (JankContinuousMonitor.getInstance().getJankCheckInterval() * 1000);
        }

        public void stop() {
            this.started = false;
        }

        public final void submit(long j) {
            this.executeTime = System.currentTimeMillis() + j;
            ThreadPoolExecutorFactory.submitJankDetectTask(this, j, TimeUnit.MILLISECONDS);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.started) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.executeTime;
                if (jCurrentTimeMillis >= j) {
                    JankChecker.this.checkJankStatus(2);
                } else {
                    submit(j - jCurrentTimeMillis);
                }
            }
        }
    }
}
