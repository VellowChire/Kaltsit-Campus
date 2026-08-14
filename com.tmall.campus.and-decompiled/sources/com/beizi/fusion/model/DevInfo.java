package com.beizi.fusion.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.beizi.fusion.AbstractC6107c7;
import com.beizi.fusion.AbstractC6236go;
import com.beizi.fusion.AbstractC6558ro;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.C6260hk;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Calendar;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class DevInfo {
    private static final String KEY_SDK_UID_NEW = "SDK_UID_KEY_NEW";
    private static final String KEY_SDK_UID_ORIG = "SDK_UID_KEY";
    private static final int algorithmVersion = 1;
    private String cnOaid;
    private Context context;
    private String density;
    private String densityDpi;
    private String devType;
    private String gaid;
    private String honorOaid;
    private String language;
    private String msaOaid;
    private String oaid;
    private String resolution;
    private String romVersion;
    private String root;
    private String screenSize;
    private String sdkUID;
    private String sdkUIDOrig;
    private String smOaid;

    /* JADX INFO: renamed from: os */
    private String f25319os = AbstractC6107c7.m20413a();
    private String platform = "2";
    private String brand = AbstractC6107c7.m20416b();
    private String model = AbstractC6107c7.m20420d();

    public DevInfo(Context context) {
        this.context = context;
        this.sdkUID = AbstractC6236go.m21586b(context, KEY_SDK_UID_NEW);
        this.sdkUIDOrig = AbstractC6236go.m21586b(context, KEY_SDK_UID_ORIG);
        this.devType = AbstractC6107c7.m20414a(context);
        getScreenInformation(context);
        this.language = Locale.getDefault().getLanguage();
        this.root = AbstractC6670vo.m25105b();
        if (TextUtils.isEmpty(this.sdkUID)) {
            generateSdkUID(context, this.brand, this.model);
        }
        this.romVersion = getCurrentRomVersion();
    }

    private String generateCurrentTimeMillis() {
        Calendar calendar = Calendar.getInstance(Locale.CHINA);
        calendar.clear();
        calendar.set(2020, 0, 1, 0, 0, 0);
        return String.valueOf(System.currentTimeMillis() - calendar.getTimeInMillis());
    }

    private String generateFourDigitRandom() {
        Random random = new Random();
        return "" + random.nextInt(10) + random.nextInt(10) + random.nextInt(10) + random.nextInt(10);
    }

    private void generateSdkUID(Context context, String str, String str2) {
        String strGenerateFourDigitRandom = generateFourDigitRandom();
        String strGenerateCurrentTimeMillis = generateCurrentTimeMillis();
        String str3 = AbstractC6558ro.m24329a(str + "_" + str2 + "_" + AbstractC6670vo.m25110d(context) + "_1_" + strGenerateFourDigitRandom + "_" + strGenerateCurrentTimeMillis) + "_1_" + strGenerateFourDigitRandom + "_" + strGenerateCurrentTimeMillis;
        this.sdkUID = str3;
        AbstractC6236go.m21585a(context, KEY_SDK_UID_NEW, str3);
    }

    private String getCurrentRomVersion() {
        try {
            C6260hk c6260hkM21847a = C6260hk.m21847a();
            c6260hkM21847a.m21856c();
            return c6260hkM21847a.m21855b();
        } catch (Throwable unused) {
            return null;
        }
    }

    private void getScreenInformation(Context context) {
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            this.resolution = displayMetrics.widthPixels + "_" + displayMetrics.heightPixels;
            float f = ((float) displayMetrics.heightPixels) / displayMetrics.ydpi;
            float f2 = ((float) displayMetrics.widthPixels) / displayMetrics.xdpi;
            double dSqrt = Math.sqrt((double) ((f2 * f2) + (f * f)));
            this.screenSize = String.format("%.2f", Double.valueOf(Math.round(dSqrt * r3) / Math.pow(10.0d, 2.0d)));
            this.density = context.getResources().getDisplayMetrics().density + "";
            this.densityDpi = context.getResources().getDisplayMetrics().densityDpi + "";
        } catch (Throwable unused) {
        }
    }

    public String getBrand() {
        return this.brand;
    }

    public String getCnOaid() {
        return this.cnOaid;
    }

    public String getDensity() {
        return this.density;
    }

    public String getDensityDpi() {
        return this.densityDpi;
    }

    public String getDevType() {
        return this.devType;
    }

    public String getGaid() {
        return this.gaid;
    }

    public String getHonorOaid() {
        return this.honorOaid;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getModel() {
        return this.model;
    }

    public String getMsaOaid() {
        return this.msaOaid;
    }

    public String getOaid() {
        return this.oaid;
    }

    public String getOs() {
        return this.f25319os;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getResolution() {
        return this.resolution;
    }

    public String getRomVersion() {
        return this.romVersion;
    }

    public String getRoot() {
        return this.root;
    }

    public String getScreenSize() {
        return this.screenSize;
    }

    public String getSdkUID() {
        return this.sdkUID;
    }

    public String getSdkUIDOrig() {
        return this.sdkUIDOrig;
    }

    public String getSmOaid() {
        return this.smOaid;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setCnOaid(String str) {
        this.cnOaid = str;
    }

    public void setDensity(String str) {
        this.density = str;
    }

    public void setDensityDpi(String str) {
        this.densityDpi = str;
    }

    public void setDevType(String str) {
        this.devType = str;
    }

    public void setGaid(String str) {
        this.gaid = str;
    }

    public void setHonorOaid(String str) {
        this.honorOaid = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setMsaOaid(String str) {
        this.msaOaid = str;
    }

    public void setOaid(String str) {
        this.oaid = str;
    }

    public void setOs(String str) {
        this.f25319os = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setRomVersion(String str) {
        this.romVersion = str;
    }

    public void setRoot(String str) {
        this.root = str;
    }

    public void setScreenSize(String str) {
        this.screenSize = str;
    }

    public void setSdkUID(String str) {
        this.sdkUID = str;
    }

    public void setSdkUIDOrig(String str) {
        this.sdkUIDOrig = str;
    }

    public void setSmOaid(String str) {
        this.smOaid = str;
    }
}
