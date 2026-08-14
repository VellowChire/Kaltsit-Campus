package com.taobao.android.dinamicx.monitor;

import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXLog;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXFontSize {
    private static final String SUFFIX_AP = "ap";
    private static final String SUFFIX_NP = "np";
    private static final Map<String, String> cacheMap = new ConcurrentHashMap(512);
    private static final Map<Double, Double> cacheMapD = new ConcurrentHashMap(512);
    private static volatile DXFontSize instance;
    private int currentFontSizeLevel = 1;
    private IDXFontSize worker;

    public interface IDXFontSize {
        int getCurrentFontSizeLevel();

        double sizeByFactor(double d);

        double sizeByFactor(double d, double d2);

        double sizeByFactor(double d, double d2, double d3, double d4, double d5);

        void updateFontSize(int i);
    }

    public static DXFontSize getInstance() {
        if (instance == null) {
            synchronized (DXFontSize.class) {
                try {
                    if (instance == null) {
                        instance = new DXFontSize();
                        return instance;
                    }
                    return instance;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public int getCurrentFontSize() {
        IDXFontSize iDXFontSize = this.worker;
        if (iDXFontSize == null) {
            return this.currentFontSizeLevel;
        }
        return iDXFontSize.getCurrentFontSizeLevel();
    }

    public void updateFontSizeLevelForPreview(int i) {
        IDXFontSize iDXFontSize = this.worker;
        if (iDXFontSize != null) {
            iDXFontSize.updateFontSize(i);
        }
    }

    public void registerFontSizeWorker(IDXFontSize iDXFontSize) {
        this.worker = iDXFontSize;
    }

    public void updateFontSizeLevel(int i) {
        this.currentFontSizeLevel = i;
        cacheMap.clear();
        cacheMapD.clear();
    }

    public Double sizeByFactor(Double d) {
        if (this.worker == null) {
            return d;
        }
        Map<Double, Double> map = cacheMapD;
        if (map.containsKey(d)) {
            return map.get(d);
        }
        Double dValueOf = Double.valueOf(new BigDecimal(this.worker.sizeByFactor(d.doubleValue())).setScale(1, 4).doubleValue());
        map.put(d, dValueOf);
        return dValueOf;
    }

    public Double sizeByFactor(Double d, Double d2) {
        return this.currentFontSizeLevel == 4 ? d2 : sizeByFactor(d);
    }

    public Double sizeByFactor(Double d, Double d2, Double d3, Double d4, Double d5) {
        int i = this.currentFontSizeLevel;
        return i == 4 ? d5 : i == 3 ? d4 : i == 2 ? d3 : i == 0 ? d : d2;
    }

    public String sizeByFactor(String str) {
        String str2;
        if (this.worker == null) {
            return str;
        }
        Map<String, String> map = cacheMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        try {
            if (str.contains("np")) {
                String str3 = String.format(Locale.CHINA, "%.1f", Double.valueOf(this.worker.sizeByFactor(Double.parseDouble(str.replace("np", ""))))) + "np";
                map.put(str, str3);
                return str3;
            }
            if (str.contains("ap")) {
                String strReplace = str.replace("ap", "");
                str2 = String.format(Locale.CHINA, "%.1f", Double.valueOf(this.worker.sizeByFactor(Double.parseDouble(strReplace))));
                map.put(str, str2);
                map.put(strReplace, str2);
            } else {
                str2 = String.format(Locale.CHINA, "%.1f", Double.valueOf(this.worker.sizeByFactor(Double.parseDouble(str))));
                map.put(str, str2);
                map.put(str + "ap", str2);
            }
            return str2;
        } catch (NumberFormatException unused) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78483w("DinamicX", str, "写法错误，解析出错");
            }
            cacheMap.put(str, str);
            return str;
        }
    }

    public String sizeByFactor(String str, String str2) {
        return this.currentFontSizeLevel == 4 ? str2 : sizeByFactor(str);
    }

    public String sizeByFactor(String str, String str2, String str3, String str4, String str5) {
        int i = this.currentFontSizeLevel;
        return i == 4 ? str5 : i == 3 ? str4 : i == 2 ? str3 : i == 0 ? str : str2;
    }
}
