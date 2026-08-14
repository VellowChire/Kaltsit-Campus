package com.byazt.p356et;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.SparseArray;
import com.anythink.china.p097a.C4422c;
import com.byazt.p340e.C7603l;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.InterfaceC8204mj;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p513m.C8880a;
import com.byazt.p513m.C8884mj;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9075xj;
import com.byazt.p545nl.C9151a;
import com.byazt.p558o.C9268t;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.C9878i;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.EnumC11046w;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import okhttp3.internal.http2.StreamResetException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.et.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 581, 80})
public class C7703w {

    /* JADX INFO: renamed from: fo */
    public static Boolean f32843fo = null;

    /* JADX INFO: renamed from: g */
    public static ConnectivityManager f32844g = null;

    /* JADX INFO: renamed from: vf */
    public static final String f32848vf = "w";

    /* JADX INFO: renamed from: z */
    public static Boolean f32851z;

    /* JADX INFO: renamed from: a */
    public static final Pattern f32841a = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");

    /* JADX INFO: renamed from: t */
    public static String f32847t = null;

    /* JADX INFO: renamed from: dt */
    public static volatile SparseArray<Boolean> f32842dt = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    public static volatile SparseArray<List<InterfaceC9075xj>> f32845i = new SparseArray<>();

    /* JADX INFO: renamed from: w */
    public static final char[] f32849w = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: mj */
    public static Pattern f32846mj = null;

    /* JADX INFO: renamed from: y */
    public static Pattern f32850y = null;

    /* JADX INFO: renamed from: a */
    public static boolean m33474a(long j) {
        return j == -1;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33484dt(int i) {
        return i == 206 || i == 200;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33509t(int i) {
        return i == 200 || i == 201 || i == 0;
    }

    /* JADX INFO: renamed from: vf */
    public static double m33517vf(long j) {
        return j / 1048576.0d;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33549vf(int i) {
        return i == 0 || i == 2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m33531vf(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        return m33532vf(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: vf */
    public static String m33532vf(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        if (i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2 * 2;
        char[] cArr = new char[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            byte b = bArr[i5 + i];
            int i6 = i4 + 1;
            char[] cArr2 = f32849w;
            cArr[i4] = cArr2[(b & 255) >> 4];
            i4 += 2;
            cArr[i6] = cArr2[b & 15];
        }
        return new String(cArr, 0, i3);
    }

    /* JADX INFO: renamed from: vf */
    public static String m33526vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            try {
                bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) & 255);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        try {
            return new String(bArr, SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m33520vf(InterfaceC8204mj interfaceC8204mj) {
        if (interfaceC8204mj == null) {
            return -1L;
        }
        String strM33467a = m33467a(interfaceC8204mj, Constants.Protocol.CONTENT_LENGTH);
        if (TextUtils.isEmpty(strM33467a) && C7702vf.m33461vf(1)) {
            return m33463a(interfaceC8204mj);
        }
        try {
            return Long.parseLong(strM33467a);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m33463a(InterfaceC8204mj interfaceC8204mj) {
        if (interfaceC8204mj == null) {
            return -1L;
        }
        String strM33467a = m33467a(interfaceC8204mj, "Content-Range");
        if (TextUtils.isEmpty(strM33467a)) {
            return -1L;
        }
        try {
            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(strM33467a);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            C8763vf.m40736dt(f32848vf, "parse content-length from content-range failed " + e);
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public static long m33464a(String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException unused) {
                C8763vf.m40736dt(f32848vf, "parse instance length failed with " + str);
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: fo */
    private static String m33489fo(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            if (f32846mj == null) {
                f32846mj = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
            }
            matcher = f32846mj.matcher(str);
        } catch (Exception unused) {
        }
        if (matcher.find()) {
            return matcher.group(1);
        }
        if (f32850y == null) {
            f32850y = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
        }
        Matcher matcher2 = f32850y.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static String m33523vf(InterfaceC8204mj interfaceC8204mj, String str) {
        String strM33489fo = m33489fo(interfaceC8204mj.mo32907vf("Content-Disposition"));
        return TextUtils.isEmpty(strM33489fo) ? m33498i(str) : strM33489fo;
    }

    /* JADX INFO: renamed from: vf */
    public static C9878i m33522vf(DownloadInfo downloadInfo, String str, String str2, int i) throws BaseException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new BaseException(1021, new IOException("path must be not empty"));
        }
        File file = new File(str, str2);
        if (file.exists() && file.isDirectory()) {
            throw new BaseException(1035, new IOException(String.format("path is :%s, path is directory:%B:", str, Boolean.valueOf(file.isDirectory()))));
        }
        if (!file.exists()) {
            try {
                File file2 = new File(str);
                if (!file2.exists() || !file2.isDirectory()) {
                    if (!file2.exists()) {
                        if (!file2.mkdirs() && !file2.exists()) {
                            boolean zMkdirs = false;
                            if (C8187vf.m37104vf(downloadInfo).m37116vf("opt_mkdir_failed", 0) != 1) {
                                throw new BaseException(1030, "download savePath directory can not created:" + str);
                            }
                            int i2 = 0;
                            while (!zMkdirs) {
                                int i3 = i2 + 1;
                                if (i2 >= 3) {
                                    break;
                                }
                                try {
                                    Thread.sleep(10L);
                                    zMkdirs = file2.mkdirs();
                                    i2 = i3;
                                } catch (InterruptedException unused) {
                                }
                            }
                            if (!zMkdirs) {
                                if (m33480dt(downloadInfo.getSavePath()) < 16384) {
                                    throw new BaseException(1006, "download savePath directory can not created:" + str);
                                }
                                throw new BaseException(1030, "download savePath directory can not created:" + str);
                            }
                        }
                    } else {
                        file2.delete();
                        if (!file2.mkdirs() && !file2.exists()) {
                            throw new BaseException(1031, "download savePath is not directory:path=" + str);
                        }
                        throw new BaseException(1031, "download savePath is not directory:" + str);
                    }
                }
                file.createNewFile();
            } catch (IOException e) {
                throw new BaseException(1036, e);
            }
        }
        return new C9878i(file, i);
    }

    /* JADX INFO: renamed from: vf */
    public static List<C9876a> m33534vf(List<C9876a> list) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        for (C9876a c9876a : list) {
            if (c9876a != null) {
                if (c9876a.m47573dt()) {
                    sparseArray.put(c9876a.m47587tn(), c9876a);
                    List<C9876a> list2 = (List) sparseArray2.get(c9876a.m47587tn());
                    if (list2 != null) {
                        Iterator<C9876a> it = list2.iterator();
                        while (it.hasNext()) {
                            it.next().m47594vf(c9876a);
                        }
                        c9876a.m47595vf(list2);
                    }
                } else {
                    C9876a c9876a2 = (C9876a) sparseArray.get(c9876a.m47568a());
                    if (c9876a2 != null) {
                        List<C9876a> listM47582mj = c9876a2.m47582mj();
                        if (listM47582mj == null) {
                            listM47582mj = new ArrayList<>();
                            c9876a2.m47595vf(listM47582mj);
                        }
                        c9876a.m47594vf(c9876a2);
                        listM47582mj.add(c9876a);
                    } else {
                        List arrayList = (List) sparseArray2.get(c9876a.m47568a());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            sparseArray2.put(c9876a.m47568a(), arrayList);
                        }
                        arrayList.add(c9876a);
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList2.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList2.isEmpty() ? list : arrayList2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m33529vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return String.format("%s%s%s", str, File.separator, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static String m33530vf(String str, String str2, String str3) {
        String strM33529vf;
        if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            strM33529vf = m33529vf(str2, str3);
        } else {
            strM33529vf = m33529vf(str, str3);
        }
        if (TextUtils.isEmpty(strM33529vf)) {
            return null;
        }
        return String.format("%s.tp", strM33529vf);
    }

    /* JADX INFO: renamed from: a */
    public static String m33468a(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        return !TextUtils.isEmpty(str2) ? str2 : str;
    }

    /* JADX INFO: renamed from: t */
    public static String m33505t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("%s.tp", str);
    }

    /* JADX INFO: renamed from: a */
    public static long m33465a(List<C9876a> list) {
        Iterator<C9876a> it = list.iterator();
        long jM47581lg = 0;
        while (it.hasNext()) {
            jM47581lg += it.next().m47581lg();
        }
        return jM47581lg;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33539vf(DownloadInfo downloadInfo) {
        m33542vf(downloadInfo, true);
    }

    /* JADX INFO: renamed from: vf */
    public static void m33542vf(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        if (z) {
            try {
                m33506t(downloadInfo.getSavePath(), downloadInfo.getName());
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                return;
            }
        }
        m33506t(downloadInfo.getTempPath(), downloadInfo.getTempName());
        if (downloadInfo.isSavePathRedirected()) {
            m33470a(downloadInfo);
        }
        if (z) {
            String strM33498i = m33498i(downloadInfo.getUrl());
            if (TextUtils.isEmpty(strM33498i) || TextUtils.isEmpty(downloadInfo.getSavePath()) || !downloadInfo.getSavePath().contains(strM33498i)) {
                return;
            }
            m33570z(downloadInfo.getSavePath());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33470a(DownloadInfo downloadInfo) {
        C8187vf c8187vfM37102vf;
        JSONObject jSONObjectM37112dt;
        if (downloadInfo == null || (jSONObjectM37112dt = (c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId())).m37112dt("download_dir")) == null) {
            return;
        }
        String strOptString = jSONObjectM37112dt.optString("ins_desc");
        if (!TextUtils.isEmpty(strOptString)) {
            m33506t(downloadInfo.getSavePath(), strOptString);
        }
        String title = downloadInfo.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = downloadInfo.getName();
        }
        String strM33528vf = m33528vf(title, c8187vfM37102vf);
        String savePath = downloadInfo.getSavePath();
        if (TextUtils.isEmpty(strM33528vf) || TextUtils.isEmpty(savePath)) {
            return;
        }
        File file = new File(strM33528vf);
        for (File file2 = new File(savePath); file != null && file2 != null && file2.isDirectory() && TextUtils.equals(file.getName(), file2.getName()); file2 = file2.getParentFile()) {
            m33570z(file2.getPath());
            file = file.getParentFile();
        }
    }

    /* JADX INFO: renamed from: z */
    private static boolean m33570z(String str) {
        String str2 = f32848vf;
        C8826qa.m41121a(str2, "deleteDirIfEmpty on thread: " + Thread.currentThread());
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.isDirectory()) {
                if (file.delete()) {
                    return true;
                }
                C8826qa.m41121a(str2, "deleteDirIfEmpty return false");
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static void m33506t(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str, str2);
        if (file.exists()) {
            C8826qa.m41125dt(f32848vf, "deleteFile: " + str + "/" + str2);
            file.delete();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33552vf(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str) || context.checkCallingOrSelfPermission(str) != 0) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33513t(DownloadInfo downloadInfo) {
        return m33555vf(downloadInfo, downloadInfo.isForce(), downloadInfo.getMd5());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33555vf(DownloadInfo downloadInfo, boolean z, String str) {
        if (!z && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            try {
                if (new File(downloadInfo.getSavePath(), downloadInfo.getName()).exists()) {
                    if (m33514t(downloadInfo.getSavePath(), downloadInfo.getName(), str)) {
                        return true;
                    }
                }
            } catch (OutOfMemoryError e) {
                C8826qa.m41139vf(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33485dt(DownloadInfo downloadInfo) {
        boolean z = false;
        if (!downloadInfo.isDeleteCacheIfCheckFailed() && TextUtils.isEmpty(downloadInfo.getLastModified())) {
            C8763vf.m40734a(f32848vf, "dcache::last modify is emtpy, so just return cache");
        } else {
            C8763vf.m40734a(f32848vf, "dcache::curt=" + System.currentTimeMillis() + " expired=" + downloadInfo.getCacheExpiredTime());
            if (System.currentTimeMillis() > downloadInfo.getCacheExpiredTime()) {
                z = true;
            }
        }
        C8763vf.m40734a(f32848vf, "cacheExpired::dcache::name=" + downloadInfo.getName() + " expired=" + z);
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static int m33462a(String str, String str2, String str3) {
        return C9268t.m43778vf(str3, new File(str, str2));
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33514t(String str, String str2, String str3) {
        return m33549vf(m33462a(str, str2, str3));
    }

    /* JADX INFO: renamed from: vf */
    public static int m33518vf(File file, String str) {
        return C9268t.m43778vf(str, file);
    }

    /* JADX INFO: renamed from: a */
    public static String m33466a(int i) {
        String str = "ttmd5 check code = " + i + ", ";
        if (i != 99) {
            switch (i) {
                case 0:
                    return str + "md5 match";
                case 1:
                    return str + "md5 not match";
                case 2:
                    return str + "md5 empty";
                case 3:
                    return str + "ttmd5 version not support";
                case 4:
                    return str + "ttmd5 tag parser error";
                case 5:
                    return str + "file not exist";
                case 6:
                    return str + "get file md5 error";
                default:
                    return str;
            }
        }
        return str + "unknown error";
    }

    /* JADX INFO: renamed from: dt */
    public static long m33480dt(String str) throws BaseException {
        try {
            return new StatFs(str).getAvailableBytes();
        } catch (IllegalArgumentException e) {
            throw new BaseException(1050, e);
        } catch (Throwable th) {
            throw new BaseException(1052, th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33540vf(DownloadInfo downloadInfo, InterfaceC9048e interfaceC9048e, InterfaceC9075xj interfaceC9075xj) {
        BaseException baseException;
        boolean z;
        boolean z2;
        String str = f32848vf;
        C8763vf.m40734a(str, "saveFileAsTargetName targetName is " + downloadInfo.getTargetFilePath());
        try {
            synchronized (f32842dt) {
                try {
                    Boolean bool = f32842dt.get(downloadInfo.getId());
                    Boolean bool2 = Boolean.TRUE;
                    if (bool == bool2) {
                        C8763vf.m40734a(str, "has another same task is saving temp file");
                        if (interfaceC9075xj != null) {
                            List<InterfaceC9075xj> arrayList = f32845i.get(downloadInfo.getId());
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                                f32845i.put(downloadInfo.getId(), arrayList);
                            }
                            arrayList.add(interfaceC9075xj);
                        }
                        return;
                    }
                    C8763vf.m40734a(str, "saveTempFileStatusMap put id:" + downloadInfo.getId());
                    f32842dt.put(downloadInfo.getId(), bool2);
                    File file = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
                    File file2 = new File(downloadInfo.getSavePath(), downloadInfo.getName());
                    boolean zM33567y = m33567y(downloadInfo.getSavePath());
                    if (file2.exists()) {
                        C8763vf.m40734a(str, "targetFile exist");
                        int iM33518vf = m33518vf(file2, downloadInfo.getMd5());
                        if (m33549vf(iM33518vf)) {
                            C8763vf.m40734a(str, "tempFile not exist , targetFile exists and md5 check valid");
                            downloadInfo.setTTMd5CheckStatus(iM33518vf);
                            if (interfaceC9075xj != null) {
                                interfaceC9075xj.mo42340vf();
                            }
                            m33537vf(downloadInfo.getId(), true, (BaseException) null);
                            return;
                        }
                        if (file.exists()) {
                            z2 = true;
                        } else {
                            BaseException baseException2 = new BaseException(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist and target file is exist but md5 verify invalid :%s", downloadInfo.getTempPath(), downloadInfo.getTempName(), downloadInfo.getSavePath(), downloadInfo.getName(), m33466a(iM33518vf)));
                            if (interfaceC9075xj != null) {
                                interfaceC9075xj.mo42341vf(baseException2);
                            }
                            m33537vf(downloadInfo.getId(), false, baseException2);
                            z2 = false;
                        }
                        if (zM33567y && !file2.delete()) {
                            if (z2) {
                                BaseException baseException3 = new BaseException(1037, "delete targetPath file existed with md5 check invalid status:" + m33466a(iM33518vf));
                                if (interfaceC9075xj != null) {
                                    interfaceC9075xj.mo42341vf(baseException3);
                                }
                                m33537vf(downloadInfo.getId(), false, baseException3);
                                return;
                            }
                            if (interfaceC9048e != null) {
                                C10873vf.m53040vf(interfaceC9048e, downloadInfo, new BaseException(1038, "tempFile is not exist and target file is exist but md5 verify invalid, delete target file failed"), downloadInfo.getStatus());
                            }
                        }
                        if (!z2) {
                            return;
                        }
                    } else if (!file.exists()) {
                        BaseException baseException4 = new BaseException(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist", downloadInfo.getTempPath(), downloadInfo.getTempName(), downloadInfo.getSavePath(), downloadInfo.getName()));
                        if (interfaceC9075xj != null) {
                            interfaceC9075xj.mo42341vf(baseException4);
                        }
                        m33537vf(downloadInfo.getId(), false, baseException4);
                        return;
                    }
                    try {
                        int iM37116vf = C8187vf.m37102vf(downloadInfo.getId()).m37116vf("download_finish_check_ttmd5", 2);
                        if (iM37116vf > 0) {
                            int iM33518vf2 = m33518vf(file, downloadInfo.getMd5());
                            downloadInfo.setTTMd5CheckStatus(iM33518vf2);
                            if (iM37116vf >= 2 && !m33549vf(iM33518vf2)) {
                                BaseException baseException5 = new BaseException(1034, m33466a(iM33518vf2));
                                if (interfaceC9075xj != null) {
                                    interfaceC9075xj.mo42341vf(baseException5);
                                }
                                m33537vf(downloadInfo.getId(), false, baseException5);
                                m33542vf(downloadInfo, zM33567y);
                                return;
                            }
                        }
                        z = !m33478a(file, file2);
                        baseException = null;
                    } catch (BaseException e) {
                        if (C8187vf.m37102vf(downloadInfo.getId()).m37119vf("fix_file_rename_failed")) {
                            baseException = e;
                            z = true;
                        } else {
                            baseException = e;
                            z = false;
                        }
                    }
                    if (z) {
                        if (baseException == null) {
                            baseException = new BaseException(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s)", downloadInfo.getTempPath(), downloadInfo.getTempName(), downloadInfo.getSavePath(), downloadInfo.getName()));
                        }
                        if (interfaceC9075xj != null) {
                            interfaceC9075xj.mo42341vf(baseException);
                        }
                        m33537vf(downloadInfo.getId(), false, baseException);
                        return;
                    }
                    if (interfaceC9075xj != null) {
                        interfaceC9075xj.mo42340vf();
                    }
                    m33537vf(downloadInfo.getId(), true, (BaseException) null);
                } finally {
                }
            }
        } catch (Throwable th) {
            C8763vf.m40734a(f32848vf, "saveFileAsTargetName throwable " + th.getMessage());
            if (interfaceC9075xj != null) {
                interfaceC9075xj.mo42341vf(new BaseException(1038, m33469a(th, "saveFileAsTargetName")));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m33537vf(int i, boolean z, BaseException baseException) {
        synchronized (f32842dt) {
            try {
                List<InterfaceC9075xj> list = f32845i.get(i);
                if (list != null) {
                    for (InterfaceC9075xj interfaceC9075xj : list) {
                        if (interfaceC9075xj != null) {
                            if (z) {
                                interfaceC9075xj.mo42340vf();
                            } else {
                                interfaceC9075xj.mo42341vf(baseException);
                            }
                        }
                    }
                }
                C8763vf.m40734a(f32848vf, "handleTempSaveCallback id:" + i);
                f32842dt.remove(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33541vf(DownloadInfo downloadInfo, String str) throws BaseException {
        if (downloadInfo == null || TextUtils.isEmpty(str) || str.equals(downloadInfo.getName())) {
            return;
        }
        File file = new File(downloadInfo.getSavePath(), str);
        File file2 = new File(downloadInfo.getSavePath(), downloadInfo.getName());
        C8826qa.m41125dt(f32848vf, "copyFileFromExistFileWithSameName: existFile:" + file.getPath() + " targetFile:" + file2.getPath());
        if (file2.exists() && !file2.canWrite()) {
            throw new BaseException(1001, "targetPath file exists but read-only");
        }
        if (!m33557vf(file, file2)) {
            throw new BaseException(1001, String.format("Can't copy the exist file(%s/%s) to the target file(%s/%s)", downloadInfo.getSavePath(), str, downloadInfo.getSavePath(), downloadInfo.getName()));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33557vf(File file, File file2) throws BaseException {
        return m33558vf(file, file2, true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33558vf(File file, File file2, boolean z) throws BaseException {
        if (file != null && file2 != null) {
            try {
                if (file.exists() && !file.isDirectory() && !file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                        throw new BaseException(1053, "Destination '" + parentFile + "' directory cannot be created");
                    }
                    C8826qa.m41125dt(f32848vf, "copyFile: srcFile:" + file.getPath() + " destFile:" + file2.getPath());
                    if (file2.exists() && !file2.canWrite()) {
                        throw new IOException("Destination '" + file2 + "' exists but is read-only");
                    }
                    m33471a(file, file2, z);
                    return true;
                }
            } catch (BaseException e) {
                throw e;
            } catch (Throwable th) {
                m33544vf(th, "CopyFile");
                return false;
            }
        }
        return false;
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: a */
    private static void m33471a(File file, File file2, boolean z) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileOutputStream.getChannel();
                    try {
                        long size = channel.size();
                        long j = 0;
                        while (j < size) {
                            long j2 = size - j;
                            long jTransferFrom = channel2.transferFrom(channel, j, j2 > 31457280 ? 31457280L : j2);
                            if (jTransferFrom == 0) {
                                break;
                            } else {
                                j += jTransferFrom;
                            }
                        }
                        if (channel2 != null) {
                            channel2.close();
                        }
                        fileOutputStream.close();
                        channel.close();
                        fileInputStream.close();
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            if (z) {
                                file2.setLastModified(file.lastModified());
                                return;
                            }
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } finally {
                        try {
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33478a(File file, File file2) throws BaseException {
        String str = f32848vf;
        C8826qa.m41125dt(str, "moveFile1: src:" + file.getPath() + " dest:" + file2.getPath());
        boolean zRenameTo = file.renameTo(file2);
        if (!zRenameTo) {
            zRenameTo = m33557vf(file, file2);
            try {
                C8826qa.m41125dt(str, "moveFile2: src:" + file.getPath() + " dest:" + file2.getPath());
                file.delete();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return zRenameTo;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33486dt(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return new File(str, str2).exists();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33550vf(int i, String str) {
        if (C7702vf.m33461vf(16777216)) {
            return i == 206 || i == 1;
        }
        if (i >= 400) {
            return false;
        }
        return i == 206 || i == 1 || "bytes".equals(str);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33511t(InterfaceC8204mj interfaceC8204mj) {
        if (interfaceC8204mj == null) {
            return false;
        }
        return C7702vf.m33461vf(8) ? "chunked".equals(interfaceC8204mj.mo32907vf("Transfer-Encoding")) || m33520vf(interfaceC8204mj) == -1 : m33520vf(interfaceC8204mj) == -1;
    }

    /* JADX INFO: renamed from: vf */
    public static List<C9879t> m33536vf(List<C9879t> list, String str, C9876a c9876a) {
        return m33535vf(list, str, c9876a.m47579ju(), c9876a.m47583qa());
    }

    /* JADX INFO: renamed from: vf */
    public static List<C9879t> m33535vf(List<C9879t> list, String str, long j, long j2) {
        String str2;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (C9879t c9879t : list) {
                if (c9879t != null) {
                    arrayList.add(c9879t);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new C9879t("If-Match", str));
        }
        arrayList.add(new C9879t("Accept-Encoding", "identity"));
        if (j2 <= 0) {
            str2 = String.format("bytes=%s-", String.valueOf(j));
        } else {
            str2 = String.format("bytes=%s-%s", String.valueOf(j), String.valueOf(j2));
        }
        arrayList.add(new C9879t("Range", str2));
        C8763vf.m40734a(f32848vf, " range CurrentOffset:" + j + " EndOffset:" + j2 + ", range = " + str2);
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33551vf(int i, String str, String str2) {
        return i == -3 && !m33486dt(str, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static ConnectivityManager m33521vf(Context context) {
        ConnectivityManager connectivityManager = f32844g;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
        f32844g = connectivityManager2;
        return connectivityManager2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33475a(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManagerM33521vf = m33521vf(context);
            if (connectivityManagerM33521vf != null && (activeNetworkInfo = connectivityManagerM33521vf.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                if (1 == activeNetworkInfo.getType()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33510t(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManagerM33521vf = m33521vf(context);
            if (connectivityManagerM33521vf == null || (activeNetworkInfo = connectivityManagerM33521vf.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m33498i(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return m33531vf(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public static String m33482dt(Context context) {
        String str = f32847t;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strM33488fo = m33488fo();
        f32847t = strM33488fo;
        if (!TextUtils.isEmpty(strM33488fo)) {
            return f32847t;
        }
        String strM33569z = m33569z();
        f32847t = strM33569z;
        if (!TextUtils.isEmpty(strM33569z)) {
            return f32847t;
        }
        String strM33497i = m33497i(context);
        f32847t = strM33497i;
        if (!TextUtils.isEmpty(strM33497i)) {
            return f32847t;
        }
        String strM33492g = m33492g();
        f32847t = strM33492g;
        return strM33492g;
    }

    /* JADX INFO: renamed from: g */
    private static String m33492g() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i <= 0) {
                    break;
                }
                sb.append((char) i);
            }
            if (C8763vf.m40744vf()) {
                C8763vf.m40734a("Process", "get processName = " + sb.toString());
            }
            String string = sb.toString();
            m33547vf(bufferedReader);
            return string;
        } catch (Throwable unused2) {
            m33547vf(bufferedReader);
            return null;
        }
    }

    /* JADX INFO: renamed from: fo */
    private static String m33488fo() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            String processName = Application.getProcessName();
            if (!TextUtils.isEmpty(processName) && C8763vf.m40744vf()) {
                C8763vf.m40734a("Process", "processName = " + processName);
            }
            return processName;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    private static String m33569z() {
        String str;
        Throwable th;
        Object objInvoke;
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            objInvoke = declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable th2) {
            str = null;
            th = th2;
        }
        if (!(objInvoke instanceof String)) {
            return null;
        }
        str = (String) objInvoke;
        try {
            if (!TextUtils.isEmpty(str) && C8763vf.m40744vf()) {
                C8763vf.m40734a("Process", "processName = " + str);
            }
        } catch (Throwable th3) {
            th = th3;
            C8826qa.m41139vf(th);
        }
        return str;
        C8826qa.m41139vf(th);
        return str;
    }

    /* JADX INFO: renamed from: i */
    private static String m33497i(Context context) {
        if (context == null) {
            return null;
        }
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (C8763vf.m40744vf()) {
                            C8763vf.m40734a("Process", "processName = " + runningAppProcessInfo.processName);
                        }
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33548vf() {
        Boolean bool = f32843fo;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strM33482dt = m33482dt(C9018t.m42238k());
        boolean z = (strM33482dt == null || !strM33482dt.contains(SymbolExpUtil.SYMBOL_COLON)) && strM33482dt != null && strM33482dt.equals(C9018t.m42238k().getPackageName());
        f32843fo = Boolean.valueOf(z);
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33473a() {
        return !m33508t() && C9018t.m42259t() && C7603l.m32839vf(true).mo32864mj();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m33508t() {
        Boolean bool = f32851z;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strM33482dt = m33482dt(C9018t.m42238k());
        if (strM33482dt != null) {
            if (strM33482dt.equals(C9018t.m42238k().getPackageName() + ":downloader")) {
                f32851z = Boolean.TRUE;
            } else {
                f32851z = Boolean.FALSE;
            }
        }
        return f32851z.booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public static boolean m33564w(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String strM33482dt = m33482dt(C9018t.m42238k());
        return strM33482dt != null && strM33482dt.equals(str);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33483dt() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: mj */
    public static String m33502mj(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33560vf(Throwable th) {
        if (th == null) {
            return false;
        }
        String strM33490fo = m33490fo(th);
        if (th instanceof SocketTimeoutException) {
            return true;
        }
        return !TextUtils.isEmpty(strM33490fo) && (strM33490fo.contains("time out") || strM33490fo.contains("Time-out"));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33479a(Throwable th) {
        if (th == null) {
            return false;
        }
        String strM33490fo = m33490fo(th);
        if (!(th instanceof C8880a) || (((C8880a) th).m41295vf() != 403 && (TextUtils.isEmpty(strM33490fo) || !strM33490fo.contains("403")))) {
            return !TextUtils.isEmpty(strM33490fo) && strM33490fo.contains("Forbidden");
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33515t(Throwable th) {
        if (th == null) {
            return false;
        }
        String strM33490fo = m33490fo(th);
        return !TextUtils.isEmpty(strM33490fo) && strM33490fo.contains("network not available");
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m33487dt(Throwable th) {
        if (th == null) {
            return false;
        }
        String strM33490fo = m33490fo(th);
        return !TextUtils.isEmpty(strM33490fo) && strM33490fo.contains("Exception in connect");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m33500i(Throwable th) {
        if (th == null) {
            return false;
        }
        String strM33490fo = m33490fo(th);
        return !TextUtils.isEmpty(strM33490fo) && strM33490fo.contains("Precondition Failed");
    }

    /* JADX INFO: renamed from: w */
    public static boolean m33565w(Throwable th) {
        if (th == null) {
            return false;
        }
        String strM33490fo = m33490fo(th);
        return !TextUtils.isEmpty(strM33490fo) && strM33490fo.contains("Requested Range Not Satisfiable");
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m33503mj(Throwable th) {
        return C9018t.m42241m().mo42206vf(th);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33553vf(BaseException baseException) {
        return baseException != null && baseException.getErrorCode() == 1051;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33476a(BaseException baseException) {
        if (!(baseException instanceof C8880a)) {
            return false;
        }
        C8880a c8880a = (C8880a) baseException;
        return c8880a.m41295vf() == 412 || c8880a.m41295vf() == 416;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33512t(BaseException baseException) {
        if (baseException == null) {
            return false;
        }
        if (baseException.getErrorCode() != 1011) {
            return baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33544vf(Throwable th, String str) throws BaseException {
        String str2 = !TextUtils.isEmpty(str) ? str : "";
        if (th instanceof BaseException) {
            BaseException baseException = (BaseException) th;
            baseException.setErrorMsg(str2 + "-" + baseException.getErrorMessage());
            throw baseException;
        }
        if (th instanceof SSLHandshakeException) {
            throw new BaseException(1011, m33469a(th, str2));
        }
        if (m33560vf(th)) {
            throw new BaseException(1048, m33469a(th, str2));
        }
        if (m33500i(th)) {
            throw new C8880a(1004, TTAdConstant.IMAGE_URL_CODE, m33469a(th, str2));
        }
        if (m33565w(th)) {
            throw new C8880a(1004, 416, m33469a(th, str2));
        }
        if (m33479a(th)) {
            throw new BaseException(1047, m33469a(th, str2));
        }
        if (m33515t(th)) {
            throw new BaseException(1049, m33469a(th, str2));
        }
        if (m33487dt(th)) {
            throw new BaseException(1041, m33469a(th, str2));
        }
        if (th instanceof IOException) {
            m33507t(th, str);
            m33543vf((IOException) th, str);
            return;
        }
        throw new BaseException(1000, m33469a(th, str2));
    }

    /* JADX INFO: renamed from: t */
    private static void m33507t(Throwable th, String str) throws C8884mj {
        C8884mj c8884mjMo42204vf = C9018t.m42241m().mo42204vf(th, null);
        if (c8884mjMo42204vf == null) {
            c8884mjMo42204vf = C9018t.m42241m().mo42204vf(th.getCause(), null);
        }
        if (c8884mjMo42204vf == null) {
            return;
        }
        throw new C8884mj(c8884mjMo42204vf.getErrorCode(), m33469a(c8884mjMo42204vf, str)).m41299vf(c8884mjMo42204vf.m41300vf());
    }

    /* JADX INFO: renamed from: vf */
    public static void m33543vf(IOException iOException, String str) throws BaseException {
        if (str == null) {
            str = "";
        }
        String strM33469a = m33469a(iOException, str);
        if (iOException instanceof ConnectException) {
            throw new BaseException(1041, strM33469a);
        }
        if (iOException instanceof UnknownHostException) {
            throw new BaseException(1055, strM33469a);
        }
        if (iOException instanceof NoRouteToHostException) {
            throw new BaseException(1056, strM33469a);
        }
        if (iOException instanceof UnknownServiceException) {
            throw new BaseException(1057, strM33469a);
        }
        if (iOException instanceof PortUnreachableException) {
            throw new BaseException(1058, strM33469a);
        }
        if (iOException instanceof SocketTimeoutException) {
            throw new BaseException(1048, strM33469a);
        }
        if (iOException instanceof SocketException) {
            throw new BaseException(1059, strM33469a);
        }
        if (iOException instanceof HttpRetryException) {
            throw new BaseException(1060, strM33469a);
        }
        if (iOException instanceof ProtocolException) {
            throw new BaseException(1061, strM33469a);
        }
        if (iOException instanceof MalformedURLException) {
            throw new BaseException(1062, strM33469a);
        }
        if (iOException instanceof FileNotFoundException) {
            throw new BaseException(1063, strM33469a);
        }
        if (iOException instanceof InterruptedIOException) {
            throw new BaseException(1064, strM33469a);
        }
        if (iOException instanceof UnsupportedEncodingException) {
            throw new BaseException(1065, strM33469a);
        }
        if (iOException instanceof EOFException) {
            throw new BaseException(1066, strM33469a);
        }
        if (iOException instanceof StreamResetException) {
            throw new BaseException(1067, strM33469a);
        }
        if (iOException instanceof SSLException) {
            throw new BaseException(1011, strM33469a);
        }
        if (m33568y(iOException)) {
            throw new BaseException(1006, strM33469a);
        }
        throw new BaseException(1023, strM33469a);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m33568y(Throwable th) {
        if (th == null) {
            return false;
        }
        if (th instanceof BaseException) {
            BaseException baseException = (BaseException) th;
            int errorCode = baseException.getErrorCode();
            if (errorCode == 1006) {
                return true;
            }
            if (errorCode == 1023 || errorCode == 1039 || errorCode == 1040 || errorCode == 1054 || errorCode == 1064) {
                String message = baseException.getMessage();
                return !TextUtils.isEmpty(message) && message.contains("ENOSPC");
            }
        } else if (th instanceof IOException) {
            String strM33490fo = m33490fo(th);
            if (!TextUtils.isEmpty(strM33490fo) && strM33490fo.contains("ENOSPC")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m33493g(Throwable th) {
        if (!(th instanceof BaseException)) {
            return false;
        }
        int errorCode = ((BaseException) th).getErrorCode();
        return errorCode == 1055 || errorCode == 1023 || errorCode == 1041 || errorCode == 1022 || errorCode == 1048 || errorCode == 1056 || errorCode == 1057 || errorCode == 1058 || errorCode == 1059 || errorCode == 1060 || errorCode == 1061 || errorCode == 1067 || errorCode == 1049 || errorCode == 1047 || errorCode == 1051 || errorCode == 1004 || errorCode == 1011 || errorCode == 1002 || errorCode == 1013;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33554vf(BaseException baseException, DownloadInfo downloadInfo) {
        if (baseException == null) {
            return false;
        }
        int errorCode = baseException.getErrorCode();
        if (errorCode == 1000 || errorCode == 1032 || errorCode == 1033 || errorCode == 1034 || errorCode == 1008 || errorCode == 1026 || errorCode == 1027 || errorCode == 1044 || errorCode == 1020) {
            return true;
        }
        return (errorCode == 1049 || errorCode == 1055 || errorCode == 1006 || downloadInfo == null || downloadInfo.getCurBytes() >= C4422c.f10208x) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static String m33469a(Throwable th, String str) {
        if (str == null) {
            return m33490fo(th);
        }
        return str + "-" + m33490fo(th);
    }

    /* JADX INFO: renamed from: fo */
    public static String m33490fo(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            return th.toString();
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
            return "throwable getMsg error";
        }
    }

    /* JADX INFO: renamed from: i */
    public static EnumC11046w m33495i(int i) {
        EnumC11046w enumC11046w = EnumC11046w.MAIN;
        EnumC11046w enumC11046w2 = EnumC11046w.SUB;
        if (i != enumC11046w2.ordinal()) {
            enumC11046w2 = EnumC11046w.NOTIFICATION;
            if (i != enumC11046w2.ordinal()) {
                return enumC11046w;
            }
        }
        return enumC11046w2;
    }

    /* JADX INFO: renamed from: vf */
    public static <K> HashMap<Integer, K> m33533vf(SparseArray<K> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        HashMap<Integer, K> map = new HashMap<>();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            map.put(Integer.valueOf(iKeyAt), sparseArray.valueAt(i));
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static <K> void m33538vf(SparseArray<K> sparseArray, Map<Integer, K> map) {
        if (map == null || sparseArray == null) {
            return;
        }
        for (Integer num : map.keySet()) {
            if (num != null) {
                sparseArray.put(num.intValue(), map.get(num));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m33494i(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return -1L;
        }
        List<C9876a> listMo32705t = C9018t.m42251pw().mo32705t(downloadInfo.getId());
        if (downloadInfo.getChunkCount() == 1) {
            return downloadInfo.getCurBytes();
        }
        if (listMo32705t != null && listMo32705t.size() > 1) {
            long jM33481dt = m33481dt(listMo32705t);
            if (jM33481dt >= 0) {
                return jM33481dt;
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: dt */
    private static long m33481dt(List<C9876a> list) {
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        long jM47576h = -1;
        for (C9876a c9876a : list) {
            if (c9876a != null && (c9876a.m47576h() <= c9876a.m47583qa() || c9876a.m47583qa() == 0)) {
                if (jM47576h == -1 || jM47576h > c9876a.m47576h()) {
                    jM47576h = c9876a.m47576h();
                }
            }
        }
        return jM47576h;
    }

    /* JADX INFO: renamed from: w */
    public static long m33562w(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0L;
        }
        List<C9876a> listMo32705t = C9018t.m42251pw().mo32705t(downloadInfo.getId());
        int chunkCount = downloadInfo.getChunkCount();
        boolean z = chunkCount > 1;
        if (!downloadInfo.isBreakpointAvailable()) {
            return 0L;
        }
        if (z) {
            if (listMo32705t == null || chunkCount != listMo32705t.size()) {
                return 0L;
            }
            return m33465a(listMo32705t);
        }
        return downloadInfo.getCurBytes();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33561vf(List<C9879t> list, List<C9879t> list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        return new HashSet(list).equals(new HashSet(list2));
    }

    /* JADX INFO: renamed from: vf */
    public static void m33547vf(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m33546vf(Cursor... cursorArr) {
        if (cursorArr == null) {
            return;
        }
        for (Cursor cursor : cursorArr) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m33527vf(String str, int i) {
        if (i == 0) {
            return "";
        }
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    /* JADX INFO: renamed from: vf */
    public static String m33528vf(String str, C8187vf c8187vf) {
        JSONObject jSONObjectM37112dt;
        if (c8187vf != null && (jSONObjectM37112dt = c8187vf.m37112dt("download_dir")) != null) {
            String strOptString = jSONObjectM37112dt.optString("dir_name");
            if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("/")) {
                strOptString = strOptString.substring(1);
            }
            if (TextUtils.isEmpty(strOptString)) {
                return strOptString;
            }
            if (!strOptString.contains("%s")) {
                strOptString = strOptString + str;
            } else {
                try {
                    strOptString = String.format(strOptString, str);
                } catch (Throwable unused) {
                }
            }
            return strOptString.length() > 255 ? strOptString.substring(strOptString.length() - 255) : strOptString;
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    public static String m33496i() {
        return m33524vf(Downloader.getInstance(C9018t.m42238k()).getGlobalSaveDir(), true);
    }

    /* JADX INFO: renamed from: w */
    public static String m33563w() {
        return m33524vf(Downloader.getInstance(C9018t.m42238k()).getGlobalSaveTempDir(), false);
    }

    /* JADX INFO: renamed from: vf */
    private static String m33524vf(File file, boolean z) {
        Context contextM42238k = C9018t.m42238k();
        if (m33556vf(file)) {
            return file.getAbsolutePath();
        }
        int i = contextM42238k.getApplicationInfo().targetSdkVersion;
        if (Build.VERSION.SDK_INT >= 29 && ((i == 29 && !Environment.isExternalStorageLegacy()) || i > 29)) {
            if (C8187vf.m37100t().m37110a("fix_save_external_dir") <= 0) {
                File fileM42947vf = C9151a.m42947vf(contextM42238k, Environment.DIRECTORY_DOWNLOADS);
                if (m33556vf(fileM42947vf)) {
                    return fileM42947vf.getAbsolutePath();
                }
            }
        } else {
            if (z) {
                File fileM33501mj = m33501mj();
                if (m33556vf(fileM33501mj)) {
                    return fileM33501mj.getAbsolutePath();
                }
            }
            if (C8187vf.m37100t().m37110a("fix_save_external_dir") <= 0) {
                File fileM42947vf2 = C9151a.m42947vf(contextM42238k, Environment.DIRECTORY_DOWNLOADS);
                if (m33556vf(fileM42947vf2)) {
                    return fileM42947vf2.getAbsolutePath();
                }
            }
        }
        return C9151a.m42946vf(contextM42238k).getAbsolutePath();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m33567y(String str) {
        Context contextM42238k;
        if (C8187vf.m37100t().m37110a("save_path_security") > 0 && (contextM42238k = C9018t.m42238k()) != null && !TextUtils.isEmpty(str) && !str.startsWith("/data")) {
            if (!str.contains("Android/data/" + contextM42238k.getPackageName())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33556vf(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists() || file.mkdirs()) {
                return file.isDirectory();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: mj */
    public static File m33501mj() {
        String externalStorageState;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception unused) {
            externalStorageState = "";
        }
        if ("mounted".equals(externalStorageState)) {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m33545vf(List<C9879t> list, DownloadInfo downloadInfo) {
        long throttleNetSpeed = downloadInfo.getThrottleNetSpeed();
        if (throttleNetSpeed > 0) {
            list.add(new C9879t("extra_throttle_net_speed", String.valueOf(throttleNetSpeed)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33472a(List<C9879t> list, DownloadInfo downloadInfo) {
        long ttnetProtectTimeout = downloadInfo.getTtnetProtectTimeout();
        if (ttnetProtectTimeout > 300) {
            list.add(new C9879t("extra_ttnet_protect_timeout", String.valueOf(ttnetProtectTimeout)));
        }
    }

    /* JADX INFO: renamed from: t */
    public static long m33504t(long j) {
        return System.currentTimeMillis() - j;
    }

    /* JADX INFO: renamed from: a */
    public static String m33467a(InterfaceC8204mj interfaceC8204mj, String str) {
        if (interfaceC8204mj == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String strMo32907vf = interfaceC8204mj.mo32907vf(str);
        if (!C8187vf.m37100t().m37111a("fix_get_http_resp_head_ignore_case", true)) {
            return strMo32907vf;
        }
        if (TextUtils.isEmpty(strMo32907vf)) {
            strMo32907vf = interfaceC8204mj.mo32907vf(str.toLowerCase());
        }
        return TextUtils.isEmpty(strMo32907vf) ? interfaceC8204mj.mo32907vf(str.toUpperCase()) : strMo32907vf;
    }

    /* JADX INFO: renamed from: vf */
    public static int m33519vf(Object obj, int i) {
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m33525vf(Object obj, String str) {
        try {
            return (String) obj;
        } catch (ClassCastException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33559vf(Object obj, boolean z) {
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException unused) {
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33477a(BaseException baseException, DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.isOnlyWifi() && m33510t(C9018t.m42238k());
    }

    /* JADX INFO: renamed from: y */
    public static boolean m33566y() {
        Context contextM42238k = C9018t.m42238k();
        return (contextM42238k == null || m33475a(contextM42238k) || !m33510t(contextM42238k)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static long m33491g(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            Matcher matcher = Pattern.compile("max-age=([0-9]+)").matcher(str);
            if (!matcher.find()) {
                return 0L;
            }
            try {
                j = Long.parseLong(matcher.group(1));
                return j;
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                return 0L;
            }
        } catch (Throwable th2) {
            C8826qa.m41139vf(th2);
            return j;
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m33499i(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM33498i = m33498i(str2);
        return (TextUtils.isEmpty(strM33498i) || str.contains(strM33498i)) ? str : new File(str, strM33498i).getAbsolutePath();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33516t(List<C9879t> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (C9879t c9879t : list) {
            if (c9879t != null && !TextUtils.isEmpty(c9879t.m47636vf()) && !TextUtils.isEmpty(c9879t.m47635a()) && "download-tc21-1-15".equals(c9879t.m47636vf()) && "download-tc21-1-15".equals(c9879t.m47635a())) {
                return true;
            }
        }
        return false;
    }
}
