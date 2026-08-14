package mtopsdk.common.util;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Character;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.xstate.XState;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class MtopUtils {
    public static final int MTOP_BIZID = 4099;
    private static final String TAG = "mtopsdk.MtopUtils";
    private static volatile Context mContext = null;
    private static volatile String mProcessName = null;
    private static final int mask = Integer.MAX_VALUE;
    private static AtomicInteger counter = new AtomicInteger();
    private static AtomicInteger ssrCounter = new AtomicInteger();
    public static final List<String> apiWhiteList = Collections.singletonList("mtop.common.gettimestamp$*");
    private static final char[] UPPER_CASE_ENCRYPT_CHARS = {'E', 'T', 'A', 'O', 'I', 'N', 'S', 'R', 'H', 'L', 'D', 'C', 'U', 'M', 'F', 'P', 'G', 'W', 'Y', 'B', 'V', 'K', 'X', 'J', 'Q', 'Z'};
    private static final char[] LOWER_CASE_ENCRYPT_CHARS = {'e', 't', 'a', 'o', 'i', 'n', 's', 'r', 'h', 'l', 'd', 'c', 'u', 'm', 'f', 'p', 'g', 'w', 'y', 'b', 'v', 'k', 'x', 'j', 'q', 'z'};
    private static final char[] NUMBER_ENCRYPT_CHARS = {'8', '6', '1', '5', '9', '2', '3', '0', '4', '7'};

    public static long convertTimeFormatGMT2Long(String str) {
        Date date;
        if (StringUtils.isBlank(str)) {
            return -1L;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            date = simpleDateFormat.parse(str);
        } catch (Exception unused) {
            TBSdkLog.m86610e(TAG, "[convertTimeFormatGMT2Long]parse gmt timeformat error");
            date = null;
        }
        if (date != null) {
            return date.getTime() / 1000;
        }
        return -1L;
    }

    public static int createIntSeqNo() {
        return counter.incrementAndGet() & Integer.MAX_VALUE;
    }

    public static int createSsrIntSeqNo() {
        return ssrCounter.incrementAndGet() & Integer.MAX_VALUE;
    }

    @TargetApi(3)
    public static boolean isMainThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    @TargetApi(4)
    public static boolean isApkDebug(Context context) {
        if (context == null) {
            context = getContext();
        }
        if (context == null) {
            TBSdkLog.m86610e(TAG, "[isApkDebug] context is null!");
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String urlDecode(String str, String str2) {
        if (StringUtils.isBlank(str)) {
            return str;
        }
        try {
            return URLDecoder.decode(str, str2);
        } catch (Exception e) {
            TBSdkLog.m86613e(TAG, "[urlDecode] URLDecoder decode error. input=" + str + ", charset= " + str2, e);
            return null;
        }
    }

    public static Serializable readObject(File file, String str) {
        FileInputStream fileInputStream;
        Serializable serializable;
        Throwable th;
        File file2;
        try {
            file2 = new File(file, str);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            serializable = null;
        }
        try {
            if (!file2.exists()) {
                return null;
            }
            fileInputStream = new FileInputStream(file2);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                serializable = (Serializable) objectInputStream.readObject();
                try {
                    objectInputStream.close();
                } catch (Throwable th3) {
                    th = th3;
                    TBSdkLog.m86620w(TAG, String.format("readObject error.fileDir={%s},fileName={%s}", file, str), th);
                    if (fileInputStream != null) {
                    }
                    return serializable;
                }
            } catch (Throwable th4) {
                th = th4;
                serializable = null;
                th = th;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
            return serializable;
            TBSdkLog.m86620w(TAG, String.format("readObject error.fileDir={%s},fileName={%s}", file, str), th);
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return serializable;
        } catch (Throwable th5) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th5;
        }
        th = th;
    }

    public static boolean writeObject(Serializable serializable, File file, String str) {
        Throwable th;
        File file2;
        boolean z;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            file2 = new File(file, str + new Random().nextInt(10));
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                objectOutputStream.writeObject(serializable);
                objectOutputStream.flush();
                objectOutputStream.close();
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
                z = true;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                try {
                    TBSdkLog.m86620w(TAG, String.format("writeObject error.fileDir={%s},fileName={%s},object={%s}", file, str, serializable), th);
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    z = false;
                } catch (Throwable th4) {
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            file2 = null;
        }
        return z ? file2.renameTo(new File(file, str)) : z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(3:48|3|(5:65|4|5|62|6))|(6:7|(1:9)(1:67)|50|14|47|34)|12|60|13|50|14|47|34|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0067 A[PHI: r1 r2 r3
  0x0067: PHI (r1v4 byte[]) = (r1v0 byte[]), (r1v0 byte[]), (r1v5 byte[]) binds: [B:25:0x004d, B:32:0x0064, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r2v5 java.io.ByteArrayOutputStream) = (r2v3 java.io.ByteArrayOutputStream), (r2v4 java.io.ByteArrayOutputStream), (r2v6 java.io.ByteArrayOutputStream) binds: [B:25:0x004d, B:32:0x0064, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x0067: PHI (r3v5 java.io.FileInputStream) = (r3v3 java.io.FileInputStream), (r3v4 java.io.FileInputStream), (r3v6 java.io.FileInputStream) binds: [B:25:0x004d, B:32:0x0064, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] readFile(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        byte[] bArr;
        byte[] byteArray = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(str));
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bArr = new byte[4096];
                    } catch (FileNotFoundException unused) {
                        TBSdkLog.m86617w(TAG, String.format("readFile error.filePath={%s} is not found.", str));
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (fileInputStream != null) {
                        }
                        return byteArray;
                    } catch (Throwable th) {
                        th = th;
                        TBSdkLog.m86620w(TAG, String.format("readFile error.filePath={%s}", str), th);
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (fileInputStream != null) {
                        }
                        return byteArray;
                    }
                } catch (FileNotFoundException unused4) {
                    byteArrayOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                }
            } finally {
            }
        } catch (FileNotFoundException unused5) {
            byteArrayOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
            fileInputStream.close();
            return byteArray;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        fileInputStream.close();
        return byteArray;
    }

    public static String convertUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("//")) {
                str = "http:" + str;
            }
            try {
                int iIndexOf = str.indexOf("?");
                if (iIndexOf != -1) {
                    str = str.substring(0, iIndexOf);
                } else {
                    int iIndexOf2 = str.indexOf("#");
                    if (iIndexOf2 != -1) {
                        str = str.substring(0, iIndexOf2);
                    }
                }
                return str;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static Context getContext() {
        if (mContext == null) {
            synchronized (MtopUtils.class) {
                if (mContext == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                        mContext = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
                    } catch (Exception unused) {
                        TBSdkLog.m86610e(TAG, "getContext through reflection error.");
                    }
                }
            }
        }
        return mContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        mtopsdk.common.util.MtopUtils.mProcessName = r2.processName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (mtopsdk.common.util.TBSdkLog.isLogEnable(mtopsdk.common.util.TBSdkLog.LogEnable.InfoEnable) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        mtopsdk.common.util.TBSdkLog.m86614i(mtopsdk.common.util.MtopUtils.TAG, "get current processName succeed,processName=" + mtopsdk.common.util.MtopUtils.mProcessName);
     */
    @TargetApi(3)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getCurrentProcessName(Context context) {
        if (context == null) {
            return mProcessName;
        }
        if (mProcessName == null) {
            synchronized (MtopUtils.class) {
                if (mProcessName == null) {
                    try {
                        int iMyPid = Process.myPid();
                        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                        if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                if (next.pid == iMyPid) {
                                    break;
                                }
                            }
                        }
                    } catch (Exception e) {
                        TBSdkLog.m86613e(TAG, "get current processName failed.", e);
                    }
                }
            }
        }
        return mProcessName;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r3.importance == 100) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        mtopsdk.common.util.TBSdkLog.m86610e(mtopsdk.common.util.MtopUtils.TAG, "get current process is background succeed, result=" + r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isCurrentProcessBackground(Context context) {
        if (!SwitchConfig.getInstance().getProcessBgMethodNew()) {
            return XState.isAppBackground();
        }
        boolean z = false;
        if (context == null) {
            return false;
        }
        try {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == iMyPid) {
                        break;
                    }
                }
            }
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "get current process whether background exception, " + th.getMessage());
        }
        return z;
    }

    public static boolean isAppOpenMock(Context context) {
        if (context == null) {
            context = getContext();
        }
        if (context == null) {
            TBSdkLog.m86610e(TAG, "[isAppOpenMock] context is null!");
            return false;
        }
        try {
            byte[] file = readFile(context.getFilesDir().getCanonicalPath() + "/mock/openMock.json");
            if (file != null) {
                try {
                    return new JSONObject(new String(file)).getBoolean("openMock");
                } catch (Exception e) {
                    TBSdkLog.m86613e(TAG, "[isAppOpenMock]parse openMock flag error in isOpenMock.json .", e);
                }
            }
            return false;
        } catch (IOException e2) {
            TBSdkLog.m86613e(TAG, "[isAppOpenMock] parse ExternalFilesDir/mock/openMock.json filePath error.", e2);
            return false;
        }
    }

    public static String caesarEncrypt(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = UPPER_CASE_ENCRYPT_CHARS[cCharAt - 'A'];
            } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                cCharAt = LOWER_CASE_ENCRYPT_CHARS[cCharAt - 'a'];
            } else if (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = NUMBER_ENCRYPT_CHARS[cCharAt - '0'];
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static final boolean isContainChineseCharacter(String str) {
        Character.UnicodeBlock unicodeBlockOf;
        if (str == null) {
            return false;
        }
        for (char c : str.toCharArray()) {
            try {
                unicodeBlockOf = Character.UnicodeBlock.of(c);
            } catch (Throwable unused) {
                if (c < 19968) {
                    continue;
                } else if (c <= 40959) {
                    return true;
                }
            }
            if (unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.GENERAL_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION || unicodeBlockOf == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                return true;
            }
        }
        return false;
    }
}
