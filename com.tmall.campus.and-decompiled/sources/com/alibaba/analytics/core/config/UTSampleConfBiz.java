package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.p1580ut.device.UTDevice;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UTSampleConfBiz extends UTOrangeConfBiz {
    public static UTSampleConfBiz mInstance;
    public int mDeviceSample;
    public Random mRandom;
    public Map<String, UTSampleItem> mSampleItemMap;

    public static UTSampleConfBiz getInstance() {
        if (mInstance == null) {
            mInstance = new UTSampleConfBiz();
        }
        return mInstance;
    }

    public UTSampleConfBiz() {
        this.mDeviceSample = 0;
        this.mRandom = null;
        this.mSampleItemMap = null;
        String utdid = UTDevice.getUtdid(Variables.getInstance().getContext());
        if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
            this.mDeviceSample = 0;
        } else {
            this.mDeviceSample = Math.abs(StringUtils.hashCode(utdid)) % 10000;
        }
        Logger.m1865d("UTSampleConfBiz", "deviceSample", Integer.valueOf(this.mDeviceSample));
        this.mRandom = new Random();
        this.mSampleItemMap = new HashMap();
    }

    public synchronized boolean isSampleSuccess(Map<String, String> map) {
        try {
        } catch (Exception e) {
            Logger.m1867e("UTSampleConfBiz", e, new Object[0]);
            return false;
        }
        return isSampleSuccess(Integer.parseInt(map.get(LogField.EVENTID.toString())), map.get(LogField.ARG1.toString()));
    }

    public synchronized boolean isSampleSuccess(int i, String str) {
        int iNextInt;
        try {
            if (Variables.getInstance().getDebugSamplingOption()) {
                return true;
            }
            if (this.mSampleItemMap.size() == 0) {
                return true;
            }
            if (i == 19998 || i == 19997) {
                iNextInt = this.mDeviceSample;
            } else {
                iNextInt = this.mRandom.nextInt(10000);
            }
            UTSampleResult sampleResult = getSampleResult(i, str, iNextInt);
            if (sampleResult.getResult()) {
                return true;
            }
            if (sampleResult.isRuleExist()) {
                return false;
            }
            UTSampleResult sampleResult2 = getSampleResult(i - (i % 10), str, iNextInt);
            if (sampleResult2.getResult()) {
                return true;
            }
            if (sampleResult2.isRuleExist()) {
                return false;
            }
            UTSampleResult sampleResult3 = getSampleResult(i - (i % 100), str, iNextInt);
            if (sampleResult3.getResult()) {
                return true;
            }
            if (sampleResult3.isRuleExist()) {
                return false;
            }
            UTSampleResult sampleResult4 = getSampleResult(i - (i % 1000), str, iNextInt);
            if (sampleResult4.getResult()) {
                return true;
            }
            if (sampleResult4.isRuleExist()) {
                return false;
            }
            UTSampleResult sampleResult5 = getSampleResult(-1, str, iNextInt);
            if (sampleResult5.getResult()) {
                return true;
            }
            return sampleResult5.isRuleExist() ? false : false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final UTSampleResult getSampleResult(int i, String str, int i2) {
        String strValueOf = String.valueOf(i);
        UTSampleResult uTSampleResult = new UTSampleResult();
        if (this.mSampleItemMap.containsKey(strValueOf)) {
            UTSampleItem uTSampleItem = this.mSampleItemMap.get(strValueOf);
            uTSampleResult.setIsRuleExist(true);
            uTSampleResult.setResult(uTSampleItem.isSampleSuccess(str, i2));
            return uTSampleResult;
        }
        uTSampleResult.setResult(false);
        return uTSampleResult;
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public void onNonOrangeConfigurationArrive(String str) {
        super.onNonOrangeConfigurationArrive(str);
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public synchronized void onOrangeConfigurationArrive(String str, Map<String, String> map) {
        UTSampleItem json;
        this.mSampleItemMap.clear();
        for (String str2 : map.keySet()) {
            String str3 = map.get(str2);
            if (str3 != null && (json = parseJson(str3)) != null) {
                this.mSampleItemMap.put(str2, json);
            }
        }
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public String[] getOrangeGroupnames() {
        return new String[]{"ut_sample"};
    }

    public static class UTSampleResult {
        public boolean mIsRuleExist;
        public boolean mResult;

        public UTSampleResult() {
            this.mResult = false;
            this.mIsRuleExist = false;
        }

        public void setResult(boolean z) {
            this.mResult = z;
        }

        public boolean getResult() {
            return this.mResult;
        }

        public void setIsRuleExist(boolean z) {
            this.mIsRuleExist = z;
        }

        public boolean isRuleExist() {
            return this.mIsRuleExist;
        }
    }

    public static class UTSampleItem {
        public Map<String, Integer> mArg1SampleMap;
        public int mDefaultConfigSample;

        public final boolean isSuccess(int i, int i2) {
            return i != 0 && i2 < i;
        }

        public UTSampleItem() {
            this.mDefaultConfigSample = 0;
            this.mArg1SampleMap = new HashMap();
        }

        public boolean isSampleSuccess(String str, int i) {
            if (str != null) {
                try {
                    Iterator<String> it = this.mArg1SampleMap.keySet().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        if (next.startsWith("%") && next.endsWith("%")) {
                            next = next.substring(1, next.length() - 1);
                        }
                        if (str.equals(next)) {
                            return isSuccess(this.mArg1SampleMap.get(next).intValue(), i);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            return isSuccess(this.mDefaultConfigSample, i);
        }
    }

    public static UTSampleItem parseJson(String str) {
        try {
            UTSampleItem uTSampleItem = new UTSampleItem();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(C3719b.f5133m)) {
                uTSampleItem.mDefaultConfigSample = jSONObject.optInt(C3719b.f5133m);
            }
            if (jSONObject.has("arg1")) {
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg1");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, Integer.valueOf(Integer.parseInt(jSONObjectOptJSONObject.optString(next))));
                    }
                }
                uTSampleItem.mArg1SampleMap = map;
            }
            return uTSampleItem;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
