package p007cj.mobile.utils;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.MediaMetadataRetriever;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.anythink.core.api.ATSDK;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kwad.sdk.api.KsAdSDK;
import com.ubixnow.ooooo.oOO000o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.content.shortvideo.ShortVideoBean;
import p007cj.mobile.p010ad.codeUtil.BDCode;
import p007cj.mobile.p010ad.codeUtil.FWCode;
import p007cj.mobile.p010ad.codeUtil.HicCode;
import p007cj.mobile.p010ad.codeUtil.HuiXCode;
import p007cj.mobile.p010ad.codeUtil.JDCode;
import p007cj.mobile.p010ad.codeUtil.JTCode;
import p007cj.mobile.p010ad.codeUtil.JYCode;
import p007cj.mobile.p010ad.codeUtil.KSCode;
import p007cj.mobile.p010ad.codeUtil.OctopusCode;
import p007cj.mobile.p010ad.codeUtil.QXCode;
import p007cj.mobile.p010ad.codeUtil.QuMengCode;
import p007cj.mobile.p010ad.codeUtil.SigMobCode;
import p007cj.mobile.p010ad.codeUtil.TBCode;
import p007cj.mobile.p010ad.codeUtil.TTCode;
import p007cj.mobile.p010ad.codeUtil.TaKuCode;
import p007cj.mobile.p010ad.codeUtil.TencentCode;
import p007cj.mobile.p010ad.codeUtil.WangMCode;
import p007cj.mobile.p010ad.codeUtil.ZFCode;
import p007cj.mobile.p015wm.appsdkdex.WMAdSdk;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static String changeDate(String str) {
        Date date;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            date = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(str);
        } catch (Exception e) {
            e.printStackTrace();
            date = new Date();
        }
        long time = jCurrentTimeMillis - date.getTime();
        if (time < 60000) {
            return "刚刚";
        }
        if (time < C12930bg.f54279s) {
            return ((time / 1000) / 60) + "分钟前";
        }
        if (time < 86400000) {
            return (((time / 1000) / 60) / 60) + "小时前";
        }
        if (time >= 259200000) {
            return new SimpleDateFormat(oOO000o.OooO00o).format(date);
        }
        return ((((time / 1000) / 60) / 60) / 24) + "天前";
    }

    public static boolean checkAppInstalled(Context context, String str) {
        PackageInfo packageInfo;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static int dpToPx(Context context, float f) {
        return Math.round(f * context.getResources().getDisplayMetrics().density);
    }

    public static String getFWCode() {
        try {
            PtgSDKConfig ptgSDKConfig = PtgAdSdk.config;
            return new FWCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getHuiXCode() {
        try {
            Class.forName("com.hxad.sdk.HXSDK");
            return new HuiXCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getJDCode() {
        try {
            Class.forName("com.jd.ad.sdk.bl.initsdk.JADYunSdk");
            return new JDCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getJYCode() {
        try {
            Class.forName("cn.jy.ad.sdk.AdSdk");
            return new JYCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getKsCode() {
        try {
            AtomicBoolean atomicBoolean = KsAdSDK.sHasInit;
            return new KSCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static void getListViewHeight(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int measuredHeight = 0;
        for (int i = 0; i < adapter.getCount(); i++) {
            View view = adapter.getView(i, null, listView);
            view.measure(0, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = measuredHeight + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(layoutParams);
    }

    public static String getMD5(String str) {
        if (str == null || str.equals("")) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String getQXCode() {
        try {
            Class.forName("com.qlick.adx.sdk.api.QlickSdk");
            return new QXCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getSigCode() {
        try {
            Class.forName("com.sigmob.windad.WindAds");
            return new SigMobCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getTBCode() {
        try {
            Class.forName("com.windmill.sdk.WindMillAd");
            return new TBCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getTKCode() {
        try {
            int i = ATSDK.PERSONALIZED;
            return new TaKuCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getWMCode() {
        try {
            boolean z = WMAdSdk.dexq;
            return new WangMCode().getVersion();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getZFCode() {
        try {
            Class.forName("cj.mobile.zf.ZFCJAdSdk");
            return new ZFCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getZyCode() {
        try {
            Class.forName("cj.mobile.zy.ad.LYAd");
            return new OctopusCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static void hasSimCard(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || telephonyManager.getSimState() != 5) {
                Common.isHasSim = 0;
            }
        } catch (Exception unused) {
        }
    }

    public static boolean isEmulator() {
        String cpuInfo = readCpuInfo();
        return cpuInfo.isEmpty() || cpuInfo.contains("intel") || cpuInfo.contains("amd");
    }

    public static boolean isHaveDeviceId() {
        return Environment.getExternalStoragePublicDirectory(".cjdd").exists();
    }

    public static void offPersonal(boolean z) {
        Common.offPersonal = z;
    }

    public static void privacyCompliance(Application application, boolean z) {
        Common.privacyCompliance = z;
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String readCpuInfo() {
        try {
            Process processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), SymbolExpUtil.CHARSET_UTF8));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return stringBuffer.toString().toLowerCase();
                }
                stringBuffer.append(line);
            }
        } catch (IOException unused) {
            return "asdasd";
        }
    }

    public static void retriveVideoFrameFromVideo(final ShortVideoBean shortVideoBean, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.utils.Utils.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                MediaMetadataRetriever mediaMetadataRetriever = null;
                try {
                    MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever2.setDataSource(str, new HashMap());
                        shortVideoBean.setBitmap(mediaMetadataRetriever2.getFrameAtTime(1000L, 3));
                        mediaMetadataRetriever2.release();
                    } catch (Exception unused) {
                        mediaMetadataRetriever = mediaMetadataRetriever2;
                        if (mediaMetadataRetriever != null) {
                            mediaMetadataRetriever.release();
                        }
                    } catch (Throwable th) {
                        th = th;
                        mediaMetadataRetriever = mediaMetadataRetriever2;
                        if (mediaMetadataRetriever != null) {
                            mediaMetadataRetriever.release();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        });
    }

    public static void saveFile(File file, String str) {
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            LogUtils.logV("saveFile", e.getLocalizedMessage());
        } catch (IOException e2) {
            LogUtils.logV("saveFile", e2.getLocalizedMessage());
        }
    }

    public static void setCanUseAppList(boolean z) {
    }

    public static String getBDCode() {
        try {
            return new BDCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getCsjCode() {
        try {
            return new TTCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getGDTCode() {
        try {
            return new TencentCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getJTCode() {
        try {
            return new JTCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static String getQMCode() {
        try {
            return new QuMengCode().getVersionCode();
        } catch (Exception unused) {
            return "no_ad";
        }
    }

    public static void printAdCode(Context context) {
        try {
            new TTCode().printVersionCode();
        } catch (Exception unused) {
        }
        try {
            new TencentCode().printVersionCode();
        } catch (Exception unused2) {
        }
        try {
            AtomicBoolean atomicBoolean = KsAdSDK.sHasInit;
            new KSCode().printVersionCode();
        } catch (Exception unused3) {
        }
        try {
            Class.forName("com.sigmob.windad.WindAds");
            new SigMobCode().printVersionCode();
        } catch (Exception unused4) {
        }
        try {
            new BDCode().printVersionCode();
        } catch (Exception unused5) {
        }
        try {
            new QuMengCode().printVersionCode();
        } catch (Exception unused6) {
        }
        try {
            int i = ATSDK.PERSONALIZED;
            new TaKuCode().printVersionCode();
        } catch (Exception unused7) {
        }
        try {
            Class.forName("cj.mobile.zy.ad.LYAd");
            new OctopusCode().printVersionCode();
        } catch (Exception unused8) {
        }
        try {
            Class.forName("cn.jy.ad.sdk.AdSdk");
            new JYCode().printVersionCode();
        } catch (Exception unused9) {
        }
        try {
            boolean z = WMAdSdk.dexq;
            new WangMCode().printVersionCode();
        } catch (Exception unused10) {
        }
        try {
            Class.forName("com.hxad.sdk.HXSDK");
            new HuiXCode().printVersionCode();
        } catch (Exception unused11) {
        }
        try {
            PtgSDKConfig ptgSDKConfig = PtgAdSdk.config;
            new FWCode().printVersionCode();
        } catch (Exception unused12) {
        }
        try {
            Class.forName("com.jd.ad.sdk.bl.initsdk.JADYunSdk");
            new JDCode().printVersionCode();
        } catch (Exception unused13) {
        }
        try {
            new JTCode().printVersionCode();
        } catch (Exception unused14) {
        }
        try {
            Class.forName("cj.mobile.zf.ZFCJAdSdk");
            new ZFCode().printVersionCode();
        } catch (Exception unused15) {
        }
        try {
            Class.forName("com.windmill.sdk.WindMillAd");
            new TBCode().printVersionCode();
        } catch (Exception unused16) {
        }
        try {
            Class.forName("com.qlick.adx.sdk.api.QlickSdk");
            new QXCode().printVersionCode();
        } catch (Exception unused17) {
        }
        try {
            Class.forName("com.hxad.sdk.ling.ic.bh.BHAdSdk");
            new HicCode().printVersionCode();
        } catch (Exception unused18) {
        }
    }
}
