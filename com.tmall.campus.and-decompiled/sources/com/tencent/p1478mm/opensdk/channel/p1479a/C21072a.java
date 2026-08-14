package com.tencent.p1478mm.opensdk.channel.p1479a;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.p1478mm.opensdk.constants.Build;
import com.tencent.p1478mm.opensdk.constants.ConstantsAPI;
import com.tencent.p1478mm.opensdk.utils.C21080b;
import com.tencent.p1478mm.opensdk.utils.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.tencent.mm.opensdk.channel.a.a */
/* JADX INFO: loaded from: classes7.dex */
public class C21072a {

    /* JADX INFO: renamed from: com.tencent.mm.opensdk.channel.a.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f71353a;

        /* JADX INFO: renamed from: b */
        public String f71354b;

        /* JADX INFO: renamed from: c */
        public String f71355c;

        /* JADX INFO: renamed from: d */
        public long f71356d;

        /* JADX INFO: renamed from: e */
        public Bundle f71357e;
    }

    /* JADX INFO: renamed from: a */
    public static int m78626a(Bundle bundle, String str, int i) {
        if (bundle == null) {
            return i;
        }
        try {
            return bundle.getInt(str, i);
        } catch (Exception e) {
            Log.m78639e("MicroMsg.IntentUtil", "getIntExtra exception:" + e.getMessage());
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m78627a(int i, String str) {
        try {
            switch (i) {
                case 1:
                    return Integer.valueOf(str);
                case 2:
                    return Long.valueOf(str);
                case 3:
                    return str;
                case 4:
                    return Boolean.valueOf(str);
                case 5:
                    return Float.valueOf(str);
                case 6:
                    return Double.valueOf(str);
                default:
                    Log.m78639e("MicroMsg.SDK.PluginProvider.Resolver", "unknown type");
                    return null;
            }
        } catch (Exception e) {
            Log.m78639e("MicroMsg.SDK.PluginProvider.Resolver", "resolveObj exception:" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m78628a(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        try {
            return bundle.getString(str);
        } catch (Exception e) {
            Log.m78639e("MicroMsg.IntentUtil", "getStringExtra exception:" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78629a(Context context, a aVar) {
        String str;
        String str2;
        if (context == null || aVar == null) {
            str = "send fail, invalid argument";
        } else {
            if (!C21080b.m78647b(aVar.f71354b)) {
                if (C21080b.m78647b(aVar.f71353a)) {
                    str2 = null;
                } else {
                    str2 = aVar.f71353a + ".permission.MM_MESSAGE";
                }
                Intent intent = new Intent(aVar.f71354b);
                Bundle bundle = aVar.f71357e;
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
                String packageName = context.getPackageName();
                intent.putExtra(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
                intent.putExtra(ConstantsAPI.APP_PACKAGE, packageName);
                intent.putExtra(ConstantsAPI.CONTENT, aVar.f71355c);
                intent.putExtra(ConstantsAPI.APP_SUPORT_CONTENT_TYPE, aVar.f71356d);
                intent.putExtra(ConstantsAPI.CHECK_SUM, m78631a(aVar.f71355c, Build.SDK_INT, packageName));
                context.sendBroadcast(intent, str2);
                Log.m78638d("MicroMsg.SDK.MMessage", "send mm message, intent=" + intent + ", perm=" + str2);
                return true;
            }
            str = "send fail, action is null";
        }
        Log.m78639e("MicroMsg.SDK.MMessage", str);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0108: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:89:0x0108 */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m78630a(String str, int i) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ?? r8;
        ByteArrayOutputStream byteArrayOutputStream3;
        Object obj;
        ?? r3;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        Exception e;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream2;
        IOException e2;
        HttpURLConnection httpURLConnection3;
        InputStream inputStream3;
        MalformedURLException e3;
        HttpURLConnection httpURLConnection4;
        InputStream inputStream4;
        ByteArrayOutputStream byteArrayOutputStream4;
        ByteArrayOutputStream byteArrayOutputStream5;
        ByteArrayOutputStream byteArrayOutputStream6;
        HttpURLConnection httpURLConnection5;
        HttpURLConnection httpURLConnection6;
        HttpURLConnection httpURLConnection7;
        HttpURLConnection httpURLConnection8;
        ByteArrayOutputStream byteArrayOutputStream7;
        ?? r2 = 0;
        if (str != null) {
            int length = str.length();
            try {
                if (length != 0) {
                    try {
                        httpURLConnection8 = (HttpURLConnection) new URL(str).openConnection();
                        try {
                        } catch (MalformedURLException e4) {
                            e3 = e4;
                            inputStream4 = null;
                            byteArrayOutputStream6 = null;
                            httpURLConnection7 = httpURLConnection8;
                        } catch (IOException e5) {
                            e2 = e5;
                            inputStream3 = null;
                            byteArrayOutputStream5 = null;
                            httpURLConnection6 = httpURLConnection8;
                        } catch (Exception e6) {
                            e = e6;
                            inputStream2 = null;
                            byteArrayOutputStream4 = null;
                            httpURLConnection5 = httpURLConnection8;
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream3 = null;
                            r8 = httpURLConnection8;
                            if (r8 != 0) {
                            }
                            if (r2 != 0) {
                            }
                            if (byteArrayOutputStream3 == null) {
                            }
                        }
                    } catch (MalformedURLException e7) {
                        e3 = e7;
                        httpURLConnection4 = null;
                        inputStream4 = null;
                    } catch (IOException e8) {
                        e2 = e8;
                        httpURLConnection3 = null;
                        inputStream3 = null;
                    } catch (Exception e9) {
                        e = e9;
                        httpURLConnection2 = null;
                        inputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = null;
                        inputStream = null;
                    }
                    if (httpURLConnection8 == null) {
                        Log.m78639e("MicroMsg.SDK.NetUtil", "open connection failed.");
                        if (httpURLConnection8 != null) {
                            try {
                                httpURLConnection8.disconnect();
                            } catch (Throwable unused) {
                            }
                        }
                        return null;
                    }
                    try {
                        httpURLConnection8.setRequestMethod("GET");
                        httpURLConnection8.setConnectTimeout(i);
                        httpURLConnection8.setReadTimeout(i);
                        if (httpURLConnection8.getResponseCode() >= 300) {
                            Log.m78639e("MicroMsg.SDK.NetUtil", "httpURLConnectionGet 300");
                            try {
                                httpURLConnection8.disconnect();
                            } catch (Throwable unused2) {
                            }
                            return null;
                        }
                        InputStream inputStream5 = httpURLConnection8.getInputStream();
                        try {
                            byteArrayOutputStream7 = new ByteArrayOutputStream();
                        } catch (MalformedURLException e10) {
                            inputStream4 = inputStream5;
                            e3 = e10;
                            httpURLConnection4 = httpURLConnection8;
                            byteArrayOutputStream6 = null;
                            httpURLConnection7 = httpURLConnection4;
                        } catch (IOException e11) {
                            inputStream3 = inputStream5;
                            e2 = e11;
                            httpURLConnection3 = httpURLConnection8;
                            byteArrayOutputStream5 = null;
                            httpURLConnection6 = httpURLConnection3;
                            Log.m78639e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e2.getMessage());
                            if (httpURLConnection6 != null) {
                                try {
                                    httpURLConnection6.disconnect();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (inputStream3 != null) {
                                try {
                                    inputStream3.close();
                                } catch (Throwable unused4) {
                                }
                            }
                            if (byteArrayOutputStream5 != null) {
                                try {
                                    byteArrayOutputStream5.close();
                                } catch (Throwable unused5) {
                                }
                            }
                            return null;
                        } catch (Exception e12) {
                            inputStream2 = inputStream5;
                            e = e12;
                            httpURLConnection2 = httpURLConnection8;
                            byteArrayOutputStream4 = null;
                            httpURLConnection5 = httpURLConnection2;
                            Log.m78639e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                            if (httpURLConnection5 != null) {
                                try {
                                    httpURLConnection5.disconnect();
                                } catch (Throwable unused6) {
                                }
                            }
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (Throwable unused7) {
                                }
                            }
                            if (byteArrayOutputStream4 != null) {
                                try {
                                    byteArrayOutputStream4.close();
                                } catch (Throwable unused8) {
                                }
                            }
                            return null;
                        } catch (Throwable th3) {
                            inputStream = inputStream5;
                            th = th3;
                            httpURLConnection = httpURLConnection8;
                            r2 = inputStream;
                            byteArrayOutputStream3 = null;
                            r8 = httpURLConnection;
                            if (r8 != 0) {
                                try {
                                    r8.disconnect();
                                } catch (Throwable unused9) {
                                }
                            }
                            if (r2 != 0) {
                                try {
                                    r2.close();
                                } catch (Throwable unused10) {
                                }
                            }
                            if (byteArrayOutputStream3 == null) {
                                throw th;
                            }
                            try {
                                byteArrayOutputStream3.close();
                                throw th;
                            } catch (Throwable unused11) {
                                throw th;
                            }
                        }
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i2 = inputStream5.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                byteArrayOutputStream7.write(bArr, 0, i2);
                            }
                            byte[] byteArray = byteArrayOutputStream7.toByteArray();
                            Log.m78638d("MicroMsg.SDK.NetUtil", "httpGet end");
                            try {
                                httpURLConnection8.disconnect();
                            } catch (Throwable unused12) {
                            }
                            try {
                                inputStream5.close();
                            } catch (Throwable unused13) {
                            }
                            try {
                                byteArrayOutputStream7.close();
                            } catch (Throwable unused14) {
                            }
                            return byteArray;
                        } catch (MalformedURLException e13) {
                            inputStream4 = inputStream5;
                            e3 = e13;
                            byteArrayOutputStream6 = byteArrayOutputStream7;
                            httpURLConnection7 = httpURLConnection8;
                        } catch (IOException e14) {
                            inputStream3 = inputStream5;
                            e2 = e14;
                            byteArrayOutputStream5 = byteArrayOutputStream7;
                            httpURLConnection6 = httpURLConnection8;
                            Log.m78639e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e2.getMessage());
                            if (httpURLConnection6 != null) {
                            }
                            if (inputStream3 != null) {
                            }
                            if (byteArrayOutputStream5 != null) {
                            }
                            return null;
                        } catch (Exception e15) {
                            inputStream2 = inputStream5;
                            e = e15;
                            byteArrayOutputStream4 = byteArrayOutputStream7;
                            httpURLConnection5 = httpURLConnection8;
                            Log.m78639e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e.getMessage());
                            if (httpURLConnection5 != null) {
                            }
                            if (inputStream2 != null) {
                            }
                            if (byteArrayOutputStream4 != null) {
                            }
                            return null;
                        } catch (Throwable th4) {
                            byteArrayOutputStream2 = byteArrayOutputStream7;
                            r3 = inputStream5;
                            th = th4;
                            obj = httpURLConnection8;
                            byteArrayOutputStream3 = byteArrayOutputStream2;
                            r2 = r3;
                            r8 = obj;
                            if (r8 != 0) {
                            }
                            if (r2 != 0) {
                            }
                            if (byteArrayOutputStream3 == null) {
                            }
                        }
                    } catch (MalformedURLException e16) {
                        e3 = e16;
                        inputStream4 = null;
                        httpURLConnection4 = httpURLConnection8;
                    } catch (IOException e17) {
                        e2 = e17;
                        inputStream3 = null;
                        httpURLConnection3 = httpURLConnection8;
                    } catch (Exception e18) {
                        e = e18;
                        inputStream2 = null;
                        httpURLConnection2 = httpURLConnection8;
                    } catch (Throwable th5) {
                        th = th5;
                        inputStream = null;
                        httpURLConnection = httpURLConnection8;
                    }
                    byteArrayOutputStream6 = null;
                    httpURLConnection7 = httpURLConnection4;
                    Log.m78639e("MicroMsg.SDK.NetUtil", "httpGet ex:" + e3.getMessage());
                    if (httpURLConnection7 != null) {
                        try {
                            httpURLConnection7.disconnect();
                        } catch (Throwable unused15) {
                        }
                    }
                    if (inputStream4 != null) {
                        try {
                            inputStream4.close();
                        } catch (Throwable unused16) {
                        }
                    }
                    if (byteArrayOutputStream6 != null) {
                        try {
                            byteArrayOutputStream6.close();
                        } catch (Throwable unused17) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th6) {
                th = th6;
                byteArrayOutputStream2 = byteArrayOutputStream;
                r3 = length;
                obj = str;
            }
        }
        Log.m78639e("MicroMsg.SDK.NetUtil", "httpGet, url is null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m78631a(String str, int i, String str2) {
        String str3;
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(i);
        stringBuffer.append(str2);
        stringBuffer.append("mMcShCsTr");
        byte[] bytes = stringBuffer.toString().substring(1, 9).getBytes();
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i2 = 0;
            for (byte b : bArrDigest) {
                int i3 = i2 + 1;
                cArr2[i2] = cArr[(b >>> 4) & 15];
                i2 += 2;
                cArr2[i3] = cArr[b & 15];
            }
            str3 = new String(cArr2);
        } catch (Exception unused) {
            str3 = null;
        }
        return str3.getBytes();
    }
}
