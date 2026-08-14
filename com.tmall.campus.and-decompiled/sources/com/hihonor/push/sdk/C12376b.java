package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.ipc.HonorApiAvailability$PackageStates;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.hihonor.push.sdk.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12376b {
    /* JADX INFO: renamed from: a */
    public static String m56032a(byte[] bArr) {
        if (bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m56034a(Closeable closeable) {
        try {
            closeable.close();
        } catch (Exception e) {
            C12379c.m56047a("DeflateUtil", "close", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m56035a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes(StandardCharsets.UTF_8);
            for (int i = 0; i < length; i++) {
                StringBuilder sb = new StringBuilder();
                sb.append("0x");
                int i2 = i * 2;
                byte[] bArr2 = {bytes[i2]};
                Charset charset = StandardCharsets.UTF_8;
                sb.append(new String(bArr2, charset));
                bArr[i] = (byte) (((byte) (Byte.decode(sb.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i2 + 1]}, charset)).byteValue());
            }
        } catch (NumberFormatException e) {
            e.getMessage();
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m56036a(byte[] bArr, int i) {
        if (bArr == null) {
            return bArr;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (i < 0) {
                bArr[i2] = (byte) (bArr[i2] << (-i));
            } else {
                bArr[i2] = (byte) (bArr[i2] >> i);
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m56037a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr != null) {
            int length = bArr.length;
            if (bArr2.length != length) {
                return null;
            }
            bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
            }
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: b */
    public static int m56038b(Context context) {
        HonorApiAvailability$PackageStates honorApiAvailability$PackageStates;
        if (context == null) {
            throw new NullPointerException("context must not be null.");
        }
        RemoteServiceBean remoteServiceBeanM56028a = m56028a(context);
        String packageName = remoteServiceBeanM56028a.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
        } else {
            try {
                honorApiAvailability$PackageStates = context.getPackageManager().getApplicationInfo(packageName, 0).enabled ? HonorApiAvailability$PackageStates.ENABLED : HonorApiAvailability$PackageStates.DISABLED;
            } catch (PackageManager.NameNotFoundException unused) {
                honorApiAvailability$PackageStates = HonorApiAvailability$PackageStates.NOT_INSTALLED;
            }
        }
        if (HonorApiAvailability$PackageStates.NOT_INSTALLED.equals(honorApiAvailability$PackageStates)) {
            Log.i("HonorApiAvailability", "push service is not installed");
            return 8002008;
        }
        if (HonorApiAvailability$PackageStates.DISABLED.equals(honorApiAvailability$PackageStates)) {
            Log.i("HonorApiAvailability", "push service is disabled");
            return 8002007;
        }
        if (!TextUtils.equals(packageName, "android") || TextUtils.isEmpty(remoteServiceBeanM56028a.getPackageSignature())) {
            return 8002006;
        }
        return HonorPushErrorEnum.SUCCESS.statusCode;
    }

    /* JADX INFO: renamed from: a */
    public static <TResult> C12375a1 m56027a(Callable<TResult> callable) {
        ExecutorService executorService = C12411o0.f52709c.f52711b;
        C12409n0 c12409n0 = new C12409n0();
        try {
            executorService.execute(new RunnableC12433z0(c12409n0, callable));
        } catch (Exception e) {
            c12409n0.m56066a(e);
        }
        return c12409n0.f52707a;
    }

    /* JADX INFO: renamed from: a */
    public static void m56033a(Handler handler) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException("Must be called on the handler thread");
        }
    }

    /* JADX INFO: renamed from: a */
    public static <TResult> TResult m56030a(C12375a1 c12375a1) throws ExecutionException, InterruptedException {
        boolean z;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            synchronized (c12375a1.f52646a) {
                z = c12375a1.f52647b;
            }
            if (!z) {
                C12431y0 c12431y0 = new C12431y0();
                C12411o0 c12411o0 = C12411o0.f52709c;
                c12375a1.m56020a(new C12429x0(c12411o0.f52710a, c12431y0)).m56020a(new C12425v0(c12411o0.f52710a, c12431y0)).m56020a(new C12417r0(c12411o0.f52710a, c12431y0));
                c12431y0.f52753a.await();
            }
            if (c12375a1.m56025e()) {
                return (TResult) c12375a1.m56023c();
            }
            throw new ExecutionException(c12375a1.m56022b());
        }
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    /* JADX INFO: renamed from: a */
    public static RequestHeader m56026a() throws ApiException {
        String string;
        Context contextM56063a = C12404l.f52696e.m56063a();
        String strValueOf = null;
        try {
            Object obj = contextM56063a.getPackageManager().getApplicationInfo(contextM56063a.getPackageName(), 128).metaData.get("com.hihonor.push.app_id");
            if (obj != null) {
                strValueOf = String.valueOf(obj);
            }
        } catch (PackageManager.NameNotFoundException e) {
            C12379c.m56047a("ConfigUtils", "getPushAppId", e);
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            String strM56031a = m56031a(contextM56063a, contextM56063a.getPackageName());
            if (!TextUtils.isEmpty(strM56031a)) {
                RequestHeader requestHeader = new RequestHeader();
                requestHeader.setPackageName(contextM56063a.getPackageName());
                requestHeader.setAppId(strValueOf);
                requestHeader.setCertificateFingerprint(strM56031a);
                C12383d c12383d = C12383d.f52657b;
                requestHeader.setPushToken(c12383d.m56051b(contextM56063a));
                synchronized (c12383d) {
                    c12383d.m56049a(contextM56063a);
                    SharedPreferences sharedPreferences = C12383d.f52656a.f52687a;
                    string = sharedPreferences != null ? sharedPreferences.getString("key_aaid", "") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = UUID.randomUUID().toString().replace("-", "");
                        C12383d.f52656a.m56059a("key_aaid", string);
                    }
                }
                requestHeader.setAAID(string);
                requestHeader.setSdkVersion(70041301);
                return requestHeader;
            }
            C12379c.m56046a("checkPushConfig Parameter is missing.");
            throw HonorPushErrorEnum.ERROR_CERT_FINGERPRINT_EMPTY.toApiException();
        }
        C12379c.m56046a("checkPushConfig Parameter is missing");
        throw HonorPushErrorEnum.ERROR_NO_APPID.toApiException();
    }

    /* JADX INFO: renamed from: a */
    public static ApiException m56029a(Exception exc) {
        if (exc.getCause() instanceof ApiException) {
            return (ApiException) exc.getCause();
        }
        if (exc instanceof ApiException) {
            return (ApiException) exc;
        }
        return new ApiException(-1, exc.getMessage());
    }

    /* JADX INFO: renamed from: a */
    public static RemoteServiceBean m56028a(Context context) {
        RemoteServiceBean remoteServiceBean = new RemoteServiceBean();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("android", "com.hihonor.android.pushagentproxy.HiPushService"));
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 128);
        if (listQueryIntentServices.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            if (it.hasNext()) {
                ResolveInfo next = it.next();
                String str = next.serviceInfo.applicationInfo.packageName;
                String strM56031a = m56031a(context, str);
                remoteServiceBean.setPackageName(str);
                remoteServiceBean.setPackageServiceName(next.serviceInfo.name);
                remoteServiceBean.setPackageSignature(strM56031a);
            }
        }
        return remoteServiceBean;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0039 -> B:18:0x003a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m56031a(Context context, String str) {
        Signature[] signingCertificateHistory;
        String string;
        SigningInfo signingInfo;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT >= 30) {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, AMapEngineUtils.HALF_MAX_P20_WIDTH);
            if (packageInfo == null || (signingInfo = packageInfo.signingInfo) == null) {
                signingCertificateHistory = null;
            } else if (signingInfo.hasMultipleSigners()) {
                signingCertificateHistory = signingInfo.getApkContentsSigners();
            } else {
                signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            }
        } else {
            PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 64);
            if (packageInfo2 != null) {
                signingCertificateHistory = packageInfo2.signatures;
            }
        }
        if (signingCertificateHistory != null && signingCertificateHistory.length > 0) {
            int length = signingCertificateHistory.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                try {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(signingCertificateHistory[i].toByteArray());
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        String upperCase = Integer.toHexString(b & 255).toUpperCase(Locale.ENGLISH);
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                    }
                    string = sb.toString();
                } catch (NoSuchAlgorithmException unused) {
                    string = null;
                }
                if (string != null) {
                    arrayList.add(string);
                    break;
                }
                i++;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String) arrayList.get(0);
    }
}
