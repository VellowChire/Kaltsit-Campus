package com.taobao.analysis.monitor;

import android.text.TextUtils;
import anet.channel.util.HttpUrl;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1580ut.mini.UTAnalytics;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.stat.FullTraceStatistic;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import mtopsdk.mtop.util.ErrorConstant;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class JankContinuousMonitor {
    public boolean mCheckEnable;
    public List<String> mExcludeBizCodes;
    public JankChecker mGlobalJankChecker;
    public List<String> mHostWhiteList;
    public long mJankCheckInterval;
    public float mJankThreshold;
    public JankChecker mPageJankChecker;

    public JankContinuousMonitor() {
        this.mHostWhiteList = new ArrayList();
        this.mExcludeBizCodes = new ArrayList();
        this.mCheckEnable = true;
        this.mHostWhiteList.add(MtopUnitStrategy.GUIDE_ONLINE_DOMAIN);
        this.mHostWhiteList.add(MtopUnitStrategy.TRADE_ONLINE_DOMAIN);
        this.mExcludeBizCodes.add("SUCCESS");
        this.mExcludeBizCodes.add("NO_DATA");
        this.mExcludeBizCodes.add("UserFuqiNotEnoughError");
        this.mExcludeBizCodes.add("WateringTimeLimitError");
        this.mExcludeBizCodes.add("ExceedFrequencyLimit");
        this.mExcludeBizCodes.add("TeamWateringTimeLimitError");
        this.mExcludeBizCodes.add("UserHasNoSeedError");
        this.mExcludeBizCodes.add(ErrorConstant.ERRCODE_FAIL_SYS_SESSION_EXPIRED);
        this.mExcludeBizCodes.add("FAIL_SYS_TRAFFIC_LIMIT");
        this.mExcludeBizCodes.add("FAIL_SYS_FLOWLIMIT");
        this.mExcludeBizCodes.add("FAIL_SYS_USER_VALIDATE");
        this.mJankThreshold = 0.3f;
        this.mJankCheckInterval = 10L;
        this.mGlobalJankChecker = new JankChecker("Global_MTopReq");
        this.mPageJankChecker = new JankChecker("Page_MTopReq");
    }

    public static class Holder {
        public static final JankContinuousMonitor INSTANCE = new JankContinuousMonitor();
    }

    public static JankContinuousMonitor getInstance() {
        return Holder.INSTANCE;
    }

    public void start(final String str, final FullTraceStatistic fullTraceStatistic) {
        if (this.mCheckEnable && !SceneIdentifier.isAppBackground()) {
            ThreadPoolExecutorFactory.submitJankDetectTask(new Runnable() { // from class: com.taobao.analysis.monitor.JankContinuousMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    if ("mtop".equals(fullTraceStatistic.reqType)) {
                        JankContinuousMonitor.this.mGlobalJankChecker.requestStart(str);
                        JankContinuousMonitor.this.mPageJankChecker.requestStart(str);
                    }
                }
            });
        }
    }

    public String getAfcId() {
        try {
            return UTAnalytics.getInstance().getDefaultTracker().getGlobalProperty("_afc_id");
        } catch (Throwable unused) {
            return null;
        }
    }

    public void end(final String str, final FullTraceStatistic fullTraceStatistic) {
        if (this.mCheckEnable && !SceneIdentifier.isAppBackground()) {
            ThreadPoolExecutorFactory.submitJankDetectTask(new Runnable() { // from class: com.taobao.analysis.monitor.JankContinuousMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    String str2;
                    if (fullTraceStatistic.ret == 0 && !JankContinuousMonitor.this.mExcludeBizCodes.contains(fullTraceStatistic.bizErrorCode)) {
                        str2 = "failed";
                    } else {
                        FullTraceStatistic fullTraceStatistic2 = fullTraceStatistic;
                        if (fullTraceStatistic2.bizRspCbEnd - fullTraceStatistic2.bizReqStart > C3774b.f5560a) {
                            str2 = "slow";
                        } else {
                            str2 = "normal";
                        }
                    }
                    String strPath = HttpUrl.parse(fullTraceStatistic.url).path();
                    if (TextUtils.isEmpty(strPath)) {
                        strPath = null;
                    } else {
                        String[] strArrSplit = strPath.split("/");
                        if (strArrSplit.length > 2) {
                            strPath = strArrSplit[2];
                        }
                    }
                    JankContinuousMonitor.this.mGlobalJankChecker.requestFinish(str, strPath, str2);
                    JankContinuousMonitor.this.mPageJankChecker.requestFinish(str, strPath, str2);
                }
            });
        }
    }

    public void setHostWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            this.mHostWhiteList = arrayList;
        } catch (Throwable unused) {
        }
    }

    public void setExcludeBizCodes(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            this.mExcludeBizCodes = arrayList;
        } catch (Throwable unused) {
        }
    }

    public void setJankThreshold(float f) {
        this.mJankThreshold = f;
    }

    public float getJankThreshold() {
        return this.mJankThreshold;
    }

    public void setJankCheckInterval(long j) {
        if (j < 0) {
            this.mCheckEnable = false;
        } else {
            this.mJankCheckInterval = j;
        }
    }

    public long getJankCheckInterval() {
        return this.mJankCheckInterval;
    }

    public void enterPage(final String str, final String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitJankDetectTask(new Runnable() { // from class: com.taobao.analysis.monitor.JankContinuousMonitor.3
            @Override // java.lang.Runnable
            public void run() {
                JankContinuousMonitor.this.mGlobalJankChecker.pageEnter(str, str2, jCurrentTimeMillis);
                JankContinuousMonitor.this.mPageJankChecker.pageEnter(str, str2, jCurrentTimeMillis);
            }
        });
    }

    public void exitPage(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitJankDetectTask(new Runnable() { // from class: com.taobao.analysis.monitor.JankContinuousMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                JankContinuousMonitor.this.mGlobalJankChecker.pageExit(str, jCurrentTimeMillis);
                JankContinuousMonitor.this.mPageJankChecker.pageExit(str, jCurrentTimeMillis);
            }
        });
    }

    public void createPage(String str) {
        ThreadPoolExecutorFactory.submitJankDetectTask(new Runnable() { // from class: com.taobao.analysis.monitor.JankContinuousMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                JankContinuousMonitor.this.mGlobalJankChecker.pageCreate();
                JankContinuousMonitor.this.mPageJankChecker.pageCreate();
            }
        });
    }

    public void destroyPage(String str) {
        ThreadPoolExecutorFactory.submitJankDetectTask(new Runnable() { // from class: com.taobao.analysis.monitor.JankContinuousMonitor.6
            @Override // java.lang.Runnable
            public void run() {
                JankContinuousMonitor.this.mGlobalJankChecker.pageDestroy();
                JankContinuousMonitor.this.mPageJankChecker.pageDestroy();
            }
        });
    }
}
