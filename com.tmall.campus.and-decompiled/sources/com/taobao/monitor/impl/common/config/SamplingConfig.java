package com.taobao.monitor.impl.common.config;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SamplingConfig {
    public static final List<String> LAUNCH_SAMPLING_PAGES = new ArrayList();

    public static void setSamplingWhenLaunch(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LAUNCH_SAMPLING_PAGES.add(str);
    }

    public static boolean inPage(String str) {
        return !TextUtils.isEmpty(str) && LAUNCH_SAMPLING_PAGES.contains(str);
    }

    public static void initSpecialSamplePage(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            float fNextFloat = new Random(System.currentTimeMillis()).nextFloat();
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.split(SymbolExpUtil.SYMBOL_COLON);
                    if (strArrSplit2.length == 2 && fNextFloat < Float.parseFloat(strArrSplit2[1])) {
                        setSamplingWhenLaunch(strArrSplit2[0]);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
