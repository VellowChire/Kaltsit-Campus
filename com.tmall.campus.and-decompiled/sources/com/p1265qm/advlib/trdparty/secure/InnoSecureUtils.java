package com.p1265qm.advlib.trdparty.secure;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.p1265qm.advlib.trdparty.secure.bean.EncryptedData;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class InnoSecureUtils {
    private static final String TAG = "MyTestLog";
    private static int cpcVersion = 0;
    private static String localSdkVsersion = "3.1.2.200708";
    public static boolean newInterfaceInited = false;
    private static byte[] res;
    public static String sCid;
    public static int sVerifySign;
    private static String sign;

    /* JADX INFO: renamed from: v */
    private static String f64595v;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.secure.InnoSecureUtils$1 */
    public static class RunnableC173781 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$myPackage;

        public RunnableC173781(final Context val$myPackage, final String val$context) {
            this.val$context = val$myPackage;
            this.val$myPackage = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] unused = InnoSecureUtils.res = InnoSecureUtils.getRes(this.val$context, InnoSecureUtils.getn(), this.val$myPackage);
            String unused2 = InnoSecureUtils.sign = InnoSecureUtils.getSign(this.val$context);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.secure.InnoSecureUtils$2 */
    public static class RunnableC173792 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$myPackage;

        public RunnableC173792(final Context val$myPackage, final String val$context) {
            this.val$context = val$myPackage;
            this.val$myPackage = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                byte[] unused = InnoSecureUtils.res = InnoSecureUtils.getRes(this.val$context, InnoSecureUtils.getn(), this.val$myPackage);
                String unused2 = InnoSecureUtils.sign = InnoSecureUtils.getSign(this.val$context);
            } catch (Throwable unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.secure.InnoSecureUtils$3 */
    public static class RunnableC173803 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$myPackage;

        public RunnableC173803(final Context val$myPackage, final String val$context) {
            this.val$context = val$myPackage;
            this.val$myPackage = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] unused = InnoSecureUtils.res = InnoSecureUtils.getRes(this.val$context, InnoSecureUtils.getn(), this.val$myPackage);
            String unused2 = InnoSecureUtils.sign = InnoSecureUtils.getSign(this.val$context);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.secure.InnoSecureUtils$4 */
    public static class RunnableC173814 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$myPackage;

        public RunnableC173814(final Context val$myPackage, final String val$context) {
            this.val$context = val$myPackage;
            this.val$myPackage = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] unused = InnoSecureUtils.res = InnoSecureUtils.getRes(this.val$context, InnoSecureUtils.getn(), this.val$myPackage);
            String unused2 = InnoSecureUtils.sign = InnoSecureUtils.getSign(this.val$context);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.secure.InnoSecureUtils$5 */
    public static class RunnableC173825 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$myPackage;

        public RunnableC173825(final Context val$myPackage, final String val$context) {
            this.val$context = val$myPackage;
            this.val$myPackage = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] unused = InnoSecureUtils.res = InnoSecureUtils.getRes(this.val$context, InnoSecureUtils.getn(), this.val$myPackage);
            String unused2 = InnoSecureUtils.sign = InnoSecureUtils.getSign(this.val$context);
        }
    }

    static {
        try {
            System.loadLibrary("InnoSecure");
        } catch (Throwable th) {
            Log.e(TAG, "InnoSecure load failed:   " + th.toString());
        }
    }

    private static void checkLib(Context context) {
        try {
            System.loadLibrary("InnoSecure");
        } catch (Throwable unused) {
        }
    }

    private static void checkParams() {
        if (newInterfaceInited) {
            return;
        }
        Log.e(TAG, "此API已过时！！！请使用新方法代替！！！");
    }

    private static native byte[] decode(byte[] encode, String sign2, byte[] res2, int verifyCode);

    public static byte[] decodeSo(Context context, byte[] encode) {
        return decodeSo(context, encode, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] getRes(Context context, String name, String myPackage) {
        InputStream inputStreamOpenRawResource;
        if (myPackage == null || myPackage.equals("")) {
            myPackage = context.getPackageName();
        }
        try {
            int resource1 = getResource1(context, name, myPackage);
            if (resource1 == 0) {
                resource1 = getResource(context, name);
            }
            if (resource1 == 0) {
                return null;
            }
            try {
                inputStreamOpenRawResource = context.getResources().openRawResource(resource1);
            } catch (Exception e) {
                e.printStackTrace();
                inputStreamOpenRawResource = null;
            }
            if (inputStreamOpenRawResource != null) {
                try {
                    byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                    inputStreamOpenRawResource.read(bArr);
                    return bArr;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return null;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    private static int getResource(Context context, String imageName) {
        try {
            return context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    private static int getResource1(Context context, String name, String myPackage) {
        try {
            Field field = Class.forName(myPackage + ".R$drawable").getField(name);
            if (field == null) {
                return 0;
            }
            return field.getInt(name);
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public static synchronized String getSign(Context context) {
        try {
        } catch (Throwable th) {
            Log.e(TAG, "出错1:   " + th.toString());
            return "error";
        }
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toCharsString();
    }

    public static String getVersion(Context context) {
        return getVersion(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getn();

    private static native String getv(byte[] res2);

    public static void init(final Context context) {
        checkLib(context);
        try {
            res = getRes(context, getn(), null);
            sign = getSign(context);
        } catch (Throwable unused) {
        }
    }

    private static native byte[] secure(String time, String rand, String sign2, byte[] res2, String cid, int verifyCode);

    public static byte[] secureData(final Context context, byte[] encodeBytes, final String myPackage) {
        checkLib(context);
        if (encodeBytes == null) {
            return null;
        }
        try {
            UUID uuidRandomUUID = UUID.randomUUID();
            String string = (uuidRandomUUID == null || uuidRandomUUID.toString().length() != 36) ? "12345678-1234-1234-1234-123456789012" : uuidRandomUUID.toString();
            if (res == null || sign == null) {
                res = getRes(context, getn(), myPackage);
                sign = getSign(context);
            }
            if (res != null && sign != null) {
                if (TextUtils.isEmpty(sCid)) {
                    Log.e(TAG, "初始化未设置cid!!!!!");
                }
                return secureData(encodeBytes, encodeBytes.length, string, sign, res, sCid, sVerifySign);
            }
            return null;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return null;
            } catch (Throwable th2) {
                Log.e(TAG, "出错2:   " + th2.toString());
                return null;
            }
        }
    }

    private static native byte[] secureData(byte[] srcBytes, int length, String rand, String sign2, byte[] res2, String cid, int verifyCode);

    public static byte[] secureSo(Context context, String encode) {
        return secureSo(context, encode, null);
    }

    public static EncryptedData secureSoWithReturnCode(final Context context, String encode, final String myPackage) throws Exception {
        checkLib(context);
        EncryptedData encryptedData = new EncryptedData(0);
        if (encode != null) {
            try {
                if (!encode.equals("")) {
                    try {
                        UUID uuidRandomUUID = UUID.randomUUID();
                        String string = (uuidRandomUUID == null || uuidRandomUUID.toString().length() != 36) ? "12345678-1234-1234-1234-123456789012" : uuidRandomUUID.toString();
                        if (res == null || sign == null) {
                            res = getRes(context, getn(), myPackage);
                            sign = getSign(context);
                        }
                        byte[] bArr = res;
                        if (bArr == null) {
                            encryptedData.setResultCode(2);
                            return encryptedData;
                        }
                        String str = sign;
                        if (str == null) {
                            encryptedData.setResultCode(3);
                            return encryptedData;
                        }
                        encryptedData.setEncodedData(secure(encode, string, str, bArr, sCid, sVerifySign));
                        if (encryptedData.getEncodedData() == null || encryptedData.getEncodedData().length == 0) {
                            encryptedData.setResultCode(5);
                        }
                        return encryptedData;
                    } catch (Throwable th) {
                        encryptedData.setResultCode(4);
                        encryptedData.setExceptionInfo("1st: " + th.toString());
                        return encryptedData;
                    }
                }
            } catch (Throwable th2) {
                encryptedData.setResultCode(4);
                encryptedData.setExceptionInfo("2nd: " + th2.toString());
                return encryptedData;
            }
        }
        encryptedData.setResultCode(1);
        return encryptedData;
    }

    public static void setCid(String cid) {
        sCid = cid;
    }

    public static void setCpc(int cpc) {
        cpcVersion = cpc;
        if (cpc == 4) {
            setSdkVersion("3.0.0.190911");
        }
    }

    public static void setSdkVersion(String version) {
        localSdkVsersion = version;
    }

    public static byte[] decodeSo(final Context context, byte[] encode, final String myPackage) {
        String str;
        checkLib(context);
        if (encode != null) {
            try {
                if (encode.length != 0) {
                    try {
                        if (res == null || sign == null) {
                            res = getRes(context, getn(), myPackage);
                            sign = getSign(context);
                        }
                        byte[] bArr = res;
                        if (bArr != null && (str = sign) != null) {
                            return decode(encode, str, bArr, sVerifySign);
                        }
                    } catch (Throwable unused) {
                    }
                    return null;
                }
            } catch (Throwable th) {
                Log.e(TAG, "出错2:   " + th.toString());
            }
        }
        return null;
    }

    public static String getVersion(final Context context, final String myPackage) {
        checkLib(context);
        try {
            if (TextUtils.isEmpty(f64595v)) {
                return f64595v;
            }
            String vVar = getv(getRes(context, getn(), myPackage));
            f64595v = vVar;
            return vVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] secureSo(final Context context, String encode, final String myPackage) {
        checkLib(context);
        try {
            if (TextUtils.isEmpty(encode)) {
                return null;
            }
            try {
                UUID uuidRandomUUID = UUID.randomUUID();
                String string = (uuidRandomUUID == null || uuidRandomUUID.toString().length() != 36) ? "12345678-1234-1234-1234-123456789012" : uuidRandomUUID.toString();
                if (res == null || sign == null) {
                    res = getRes(context, getn(), myPackage);
                    sign = getSign(context);
                }
                if (res != null && sign != null) {
                    if (TextUtils.isEmpty(sCid)) {
                        Log.e(TAG, "初始化未设置cid!!!!!");
                    }
                    return secure(encode, string, sign, res, sCid, sVerifySign);
                }
                return null;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } catch (Throwable th2) {
            Log.e(TAG, "出错2:   " + th2.toString());
            return null;
        }
    }

    public static void init(final Context context, final String myPackage) {
        checkLib(context);
        try {
            res = getRes(context, getn(), myPackage);
            sign = getSign(context);
        } catch (Throwable unused) {
        }
    }
}
