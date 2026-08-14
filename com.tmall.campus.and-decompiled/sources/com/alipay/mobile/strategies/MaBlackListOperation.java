package com.alipay.mobile.strategies;

import android.text.TextUtils;
import com.alipay.mobile.mascanengine.MaScanResult;
import com.alipay.mobile.mascanengine.MultiMaScanResult;
import com.alipay.p046ma.MaBuryRecord;
import com.alipay.p046ma.MaLogger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MaBlackListOperation {
    public static final String MA_STRING_BLACK_LISTS = "scan_black_list";
    public static final String MA_SYNC_BLACK_LISTS = "sync_black_list";
    public static final String SCAN_LAZY_RECOGNIZE_TIME = "scan_lazy_recognize_time";
    public static final String TAG = "MaBlackListOperation";
    private List<String> cfgBlackList = new ArrayList();
    public boolean hitBlackList;
    private long mDurationDelay;
    private long mStartTimestamp;

    public void setEnableFunction(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mDurationDelay = 0L;
            return;
        }
        try {
            int i = Integer.parseInt(str);
            if (i > 0) {
                this.mDurationDelay = i;
                MaLogger.m2324d(TAG, "enable frames delay: framesDelay is " + str);
            }
        } catch (Exception e) {
            MaLogger.m2325e(TAG, e.getMessage());
            this.mDurationDelay = 0L;
        }
    }

    public void addToBlackList(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = ";";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MaLogger.m2324d(TAG, "addToBlackList() : " + str);
        String[] strArrSplit = str.split(str2);
        if (strArrSplit == null || strArrSplit.length == 0) {
            return;
        }
        for (String str3 : strArrSplit) {
            String strTrim = str3.toLowerCase().trim();
            if (!TextUtils.isEmpty(strTrim) && !this.cfgBlackList.contains(strTrim)) {
                this.cfgBlackList.add(strTrim);
            }
        }
    }

    public boolean inBlackLists(String str) {
        List<String> list;
        boolean z = false;
        if (this.mDurationDelay < 0) {
            return false;
        }
        if (!TextUtils.isEmpty(str) && (list = this.cfgBlackList) != null && !list.isEmpty()) {
            String lowerCase = str.toLowerCase();
            for (String str2 : this.cfgBlackList) {
                if (!lowerCase.startsWith(str2)) {
                    if (!lowerCase.startsWith("http://" + str2)) {
                        if (lowerCase.startsWith("https://" + str2)) {
                        }
                    }
                }
                z = true;
            }
            if (z) {
                this.hitBlackList = true;
                MaLogger.m2324d(TAG, "----> " + str + " <---- in black list");
            }
        }
        return z;
    }

    public MultiMaScanResult preOperateResults(MultiMaScanResult multiMaScanResult) {
        MaScanResult[] maScanResultArr;
        if (multiMaScanResult != null && (maScanResultArr = multiMaScanResult.maScanResults) != null && maScanResultArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (MaScanResult maScanResult : multiMaScanResult.maScanResults) {
                if (maScanResult != null && !inBlackLists(maScanResult.text)) {
                    arrayList.add(maScanResult);
                }
            }
            if (multiMaScanResult.maScanResults.length >= 2 && arrayList.size() > 0 && arrayList.size() != multiMaScanResult.maScanResults.length) {
                MaBuryRecord.recordTwoCodeHasBlackList(((MaScanResult) arrayList.get(0)).text);
            }
            if (arrayList.isEmpty() && this.mStartTimestamp == 0) {
                this.mStartTimestamp = System.currentTimeMillis();
            }
            long jCurrentTimeMillis = this.mStartTimestamp > 0 ? System.currentTimeMillis() - this.mStartTimestamp : -1L;
            MaLogger.m2324d(TAG, "mDurationDelay:" + this.mDurationDelay + ", mStartTimestamp: " + this.mStartTimestamp + ", curSustainedDuration: " + jCurrentTimeMillis);
            long j = this.mDurationDelay;
            if (j <= 0 || jCurrentTimeMillis > j * 1000) {
                if (arrayList.isEmpty()) {
                    arrayList.add(multiMaScanResult.maScanResults[0]);
                }
                multiMaScanResult.maScanResults = (MaScanResult[]) arrayList.toArray(new MaScanResult[arrayList.size()]);
            } else {
                MaLogger.m2324d(TAG, "optResults.isEmpty:" + arrayList.isEmpty());
                if (!arrayList.isEmpty()) {
                    multiMaScanResult.maScanResults = (MaScanResult[]) arrayList.toArray(new MaScanResult[arrayList.size()]);
                    return multiMaScanResult;
                }
                multiMaScanResult.candidate = true;
                return multiMaScanResult;
            }
        }
        return multiMaScanResult;
    }

    public boolean isDelayEnd() {
        if (this.mDurationDelay <= 0) {
            MaLogger.m2324d(TAG, "isDelayEnd(): mDurationDelay<=0");
            return true;
        }
        if (this.mStartTimestamp <= 0) {
            MaLogger.m2324d(TAG, "isDelayEnd(): mStartTimestamp<=0");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        MaLogger.m2324d(TAG, "isDelayEnd(): curTimestamp=" + jCurrentTimeMillis);
        return jCurrentTimeMillis - this.mStartTimestamp > this.mDurationDelay * 1000;
    }
}
