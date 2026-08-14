package p007cj.mobile.utils;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.listener.CJAppAdListener;
import p007cj.mobile.listener.LYLogListener;

/* JADX INFO: loaded from: classes.dex */
public class Common {
    public static final String GroM = "gm";
    public static CJAppAdListener appClickListener = null;
    public static String appKey = null;
    public static final String bdStr = "bd";
    public static final String beiZiStr = "as";
    public static final String csjStr = "csj";
    public static final String fwStr = "fw";
    public static final String gdtStr = "gdt";
    public static int height = 0;
    public static final String hicStr = "hic";
    public static final String hwStr = "hw";
    public static final String hxStr = "hx";
    public static boolean isGroMore = false;
    public static boolean isInit = false;
    public static int isInitSuccessBD = 0;
    public static int isInitSuccessBZ = 0;
    public static int isInitSuccessCSJ = 0;
    public static int isInitSuccessGDT = 0;
    public static int isInitSuccessHW = 0;
    public static int isInitSuccessJY = 0;
    public static int isInitSuccessKS = 0;
    public static int isInitSuccessQM = 0;
    public static int isInitSuccessQX = 0;
    public static int isInitSuccessSIG = 0;
    public static int isInitSuccessTK = 0;
    public static int isInitSuccessWM = 0;
    public static int isInitSuccessZY = 0;
    public static boolean isLoadBD = false;
    public static boolean isLoadBZ = false;
    public static boolean isLoadCSJ = false;
    public static boolean isLoadFW = false;
    public static boolean isLoadGDT = false;
    public static boolean isLoadGM = false;
    public static boolean isLoadHIC = false;
    public static boolean isLoadHW = false;
    public static boolean isLoadHX = false;
    public static boolean isLoadJD = false;
    public static boolean isLoadJT = false;
    public static boolean isLoadJY = false;
    public static boolean isLoadKS = false;
    public static boolean isLoadQM = false;
    public static boolean isLoadQX = false;
    public static boolean isLoadSIG = false;
    public static boolean isLoadTB = false;
    public static boolean isLoadTK = false;
    public static boolean isLoadWM = false;
    public static boolean isLoadZF = false;
    public static boolean isLoadZY = false;
    public static final String jdStr = "jd";
    public static final String jtStr = "jt";
    public static final String julStr = "jun";
    public static final String jyStr = "jy";
    public static final String ksStr = "ks";
    public static LYLogListener logListener = null;
    public static final String octopusStr = "zy";
    public static final String qumengStr = "qm";
    public static final String qxStr = "qx";
    public static String rewardMd5Secret = null;
    public static int shakeAngle = 0;
    public static int shakeTime = 0;
    public static int shakeVelocity = 0;
    public static final String sigStr = "sig";
    public static final int singleTimeOut = 3000;
    public static final String supplyStr = "sup";
    public static final String syStr = "sy";
    public static final String tbStr = "tb";
    public static final String tkStr = "tk";
    public static final int versionCode = 30506;
    public static final String versionName = "a.3.5.6";
    public static int width = 0;
    public static final String wmStr = "wm";
    public static final String zfStr = "zf";
    public static ExecutorService fixedThreadPool = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue());
    public static String TOKEN = "";
    public static int isHasSim = 1;
    public static String oaid = "";
    public static String imei = "";
    public static String androidId = "";
    public static String userId = "";
    public static boolean isDebug = true;
    public static boolean isLogService = true;
    public static String KsAppKey = "";
    public static String ttAppKey = "";
    public static String bdAppKey = "";
    public static String sigAppKey = "";
    public static String sigToken = "";
    public static String sigMillAppKey = "";
    public static String beiZiAppKey = "";
    public static boolean isOpenShake = true;
    public static HandlerThread threadFallsSort = new HandlerThread("MyThreadFallsSort");
    public static int maxGDTRewardCount = 111111;
    public static boolean privacyCompliance = false;
    public static boolean isCanGetOaid = true;
    public static boolean isCanUseAppList = true;
    public static boolean offPersonal = false;
    public static int initState = 0;
    public static Handler handlerCommon = new Handler(Looper.getMainLooper());

    public static void ThreadFallsStart() {
        try {
            if (threadFallsSort.isAlive()) {
                return;
            }
            threadFallsSort.start();
        } catch (Exception e) {
            LogUtils.logI("threadFallsSort", e.getMessage());
        }
    }

    public static String createRequestId() {
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        Random random = new Random();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(jCurrentTimeMillis);
        for (int i = 0; i < 4; i++) {
            stringBuffer.append("-");
            for (int i2 = 1; i2 < 5; i2++) {
                stringBuffer.append(charArray[random.nextInt(62)]);
            }
        }
        return Utils.getMD5(stringBuffer.toString());
    }

    public static int getLastPrice(Context context, String str) {
        return SPUtils.getInt(context, "price-" + str);
    }

    public static String getLastType(Context context, String str) {
        return SPUtils.getString(context, "type-" + str);
    }

    public static String getSecret() {
        String str = rewardMd5Secret;
        String str2 = "";
        if (str != null) {
            char[] charArray = str.toCharArray();
            for (int i = 0; i < charArray.length; i++) {
                if (i % 2 == 0) {
                    str2 = str2 + charArray[i];
                }
            }
        }
        return str2;
    }

    public static String getTOKEN() {
        String str = TOKEN;
        if (str == null || str.equals("")) {
            new CommonSet().initToken();
        }
        return TOKEN;
    }

    public static void setLastAdInfo(Context context, String str, String str2, int i) {
        SPUtils.putString(context, "type-" + str, str2);
        SPUtils.putInt(context, "price-" + str, i);
    }

    public static void setRewardMd5Secret(String str) {
        rewardMd5Secret = str;
    }

    public static void setToken(String str) {
        TOKEN = str;
    }
}
