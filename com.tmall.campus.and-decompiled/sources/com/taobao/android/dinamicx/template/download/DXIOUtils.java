package com.taobao.android.dinamicx.template.download;

import android.content.res.AssetManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes6.dex */
public class DXIOUtils {
    private static final int BUFFER_SIZE = 8192;
    private static final int MAX_BUFFER_SIZE = 2147483639;
    private static volatile ConcurrentHashMap<String, String> writingTemplate = new ConcurrentHashMap<>(50);

    public static boolean deleteDir(@NonNull File file, @NonNull long[] jArr) {
        if (jArr.length < 1 || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            jArr[0] = jArr[0] + file.length();
            return file.delete();
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return file.delete();
        }
        boolean zDeleteDir = false;
        for (File file2 : fileArrListFiles) {
            zDeleteDir = deleteDir(file2, jArr);
        }
        return zDeleteDir ? file.delete() : zDeleteDir;
    }

    public static byte[] readAllBytes(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(DXTemplateNamePathUtil.ASSET_DIR)) {
            return readFromAssetsPath(str);
        }
        return readFromFilePath(str);
    }

    public static JSONObject readPresetTemplateInfo(String str, String str2) {
        byte[] allBytes;
        try {
            allBytes = readAllBytes(DXTemplateNamePathUtil.ASSET_DIR + str + str2);
        } catch (Throwable unused) {
            if (DinamicXEngine.isDebug()) {
                StringBuilder sb = new StringBuilder(str);
                sb.append("未使用内置模板索引文件" + str2);
                DXLog.m78483w("DXTemplateInfoManager", sb.toString());
            }
            allBytes = null;
        }
        if (allBytes != null && allBytes.length != 0) {
            try {
                return JSON.parseObject(new String(allBytes));
            } catch (Throwable th) {
                if (DinamicXEngine.isDebug()) {
                    StringBuilder sb2 = new StringBuilder(str);
                    sb2.append("内置模板索引文件格式错误" + str2);
                    DXLog.m78475e("DXTemplateInfoManager", th, sb2.toString());
                }
            }
        }
        return null;
    }

    public static byte[] readFromAssetsPath(String str) throws IOException {
        return read(DinamicXEngine.getApplicationContext().getAssets().open(str));
    }

    public static byte[] read(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        if (inputStream == null) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(2048);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused2) {
                }
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException unused5) {
                    throw th;
                }
            }
        } catch (Throwable th3) {
            byteArrayOutputStream = null;
            th = th3;
        }
    }

    public static String getTextFromFile(File file) {
        try {
            return new String(readFromFile(file));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r7 != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        return java.util.Arrays.copyOf(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] readFromFile(File file) throws IOException {
        int i;
        long length = file.length();
        if (length > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        int iMax = (int) length;
        byte[] bArrCopyOf = new byte[iMax];
        int i2 = 0;
        while (true) {
            int i3 = fileInputStream.read(bArrCopyOf, i2, iMax - i2);
            if (i3 > 0) {
                i2 += i3;
            } else {
                if (i3 < 0 || (i = fileInputStream.read()) < 0) {
                    break;
                }
                if (iMax <= MAX_BUFFER_SIZE - iMax) {
                    iMax = Math.max(iMax << 1, 8192);
                } else {
                    if (iMax == MAX_BUFFER_SIZE) {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                    iMax = MAX_BUFFER_SIZE;
                }
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, iMax);
                bArrCopyOf[i2] = (byte) i;
                i2++;
            }
        }
    }

    private static byte[] readFromFilePath(String str) throws IOException {
        return readFromFile(new File(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static boolean writeTemplateToFile(String str, byte[] bArr, boolean z) throws Throwable {
        if (DXConfigCenter.downloadOptimize() && writingTemplate.containsKey(str)) {
            DXRemoteLog.remoteLoge("存在正在写的文件 " + str);
            DinamicXEngine.isDebug();
            DXError dXError = new DXError("dinamicx");
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_TEMPLATE, DXMonitorConstant.DX_MONITOR_TEMPLATE_WRITE, DXError.DX_TEMPLATE_IO_WRITE_ERROR_60039);
            dXErrorInfo.reason = Thread.currentThread().getName() + "存在正在写的文件 " + str;
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
            return false;
        }
        File file = new File(str);
        File file2 = new File(file.getParent());
        BufferedOutputStream bufferedOutputStream = null;
        ?? r6 = -1;
        try {
            try {
                if (DXConfigCenter.downloadOptimize()) {
                    writingTemplate.put(str, "");
                }
                ?? Mkdirs = file2.exists() ? -1 : file2.mkdirs();
                if (DXConfigCenter.isBugfixForDownload() && file.exists() && !z) {
                    DXRemoteLog.remoteLoge(str + "file 已经存在，无需在进行写入");
                    try {
                        if (DXConfigCenter.downloadOptimize()) {
                            writingTemplate.remove(str);
                        }
                    } catch (IOException unused) {
                    }
                    return true;
                }
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bufferedOutputStream2.write(bArr);
                    try {
                        bufferedOutputStream2.close();
                        if (DXConfigCenter.downloadOptimize()) {
                            writingTemplate.remove(str);
                        }
                    } catch (IOException unused2) {
                    }
                    return true;
                } catch (Exception e) {
                    e = e;
                    bufferedOutputStream = bufferedOutputStream2;
                    r6 = Mkdirs;
                    if (file.exists()) {
                        file.delete();
                    }
                    DXError dXError2 = new DXError("DinamicX_File");
                    DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_TEMPLATE, DXMonitorConstant.DX_MONITOR_TEMPLATE_WRITE, DXError.DX_TEMPLATE_IO_WRITE_ERROR);
                    dXErrorInfo2.reason = Thread.currentThread().getName() + TextNode.PADDING_TEXT + str + " dir.exist？ " + file2.exists() + "   mkdirRet " + r6 + " getFreeSpace " + file2.getFreeSpace() + str + DXExceptionUtil.getStackTrace(e);
                    dXError2.dxErrorInfoList.add(dXErrorInfo2);
                    DXAppMonitor.trackerError(dXError2);
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused3) {
                            return false;
                        }
                    }
                    if (DXConfigCenter.downloadOptimize()) {
                        writingTemplate.remove(str);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused4) {
                            throw th;
                        }
                    }
                    if (DXConfigCenter.downloadOptimize()) {
                        writingTemplate.remove(str);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean unzip(DXTemplateItem dXTemplateItem, byte[] bArr, String str, IDXUnzipCallback iDXUnzipCallback, @NonNull DXError dXError) {
        boolean z;
        ZipInputStream zipInputStream;
        if (dXTemplateItem == null || bArr == null || iDXUnzipCallback == null || TextUtils.isEmpty(str)) {
            dXError.dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, DXError.DX_TEMPLATE_UNZIP_REQUIRED_PARAMS_MISSING_ERROR));
            return false;
        }
        HashMap map = new HashMap();
        try {
            zipInputStream = new ZipInputStream(new BufferedInputStream(new ByteArrayInputStream(bArr)));
        } catch (Throwable th) {
            map.clear();
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, 60001);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            dXError.dxErrorInfoList.add(dXErrorInfo);
            z = false;
        }
        loop0: while (true) {
            z = false;
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    break loop0;
                }
                try {
                    byte[] bArr2 = new byte[8192];
                    String name = nextEntry.getName();
                    if (!nextEntry.getName().contains("../") && !nextEntry.isDirectory()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        StringBuilder sb = new StringBuilder();
                        try {
                            sb.append(str);
                            sb.append(name);
                            String string = sb.toString();
                            File file = new File(new File(string).getParent());
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            while (true) {
                                int i = zipInputStream.read(bArr2, 0, 8192);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i);
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (dXTemplateItem.packageInfo == null) {
                                dXTemplateItem.packageInfo = new DXTemplatePackageInfo();
                            }
                            if (DXTemplateNamePathUtil.DX_MAIN_TEMPLATE_NAME.equalsIgnoreCase(name)) {
                                dXTemplateItem.packageInfo.mainFilePath = string;
                            } else {
                                DXTemplatePackageInfo dXTemplatePackageInfo = dXTemplateItem.packageInfo;
                                if (dXTemplatePackageInfo.subFilePathDict == null) {
                                    dXTemplatePackageInfo.initSubFilePathDict();
                                }
                                dXTemplateItem.packageInfo.subFilePathDict.put(name, string);
                            }
                            map.put(string, byteArray);
                            byteArrayOutputStream.flush();
                            z = true;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                if (z) {
                    DXTemplatePackageInfo dXTemplatePackageInfo2 = dXTemplateItem.packageInfo;
                    if (dXTemplatePackageInfo2 == null || TextUtils.isEmpty(dXTemplatePackageInfo2.mainFilePath)) {
                        DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, 60001);
                        dXErrorInfo2.reason = "模板zip中缺少main.dx";
                        dXError.dxErrorInfoList.add(dXErrorInfo2);
                        return false;
                    }
                    if (DXConfigCenter.mergeDownload()) {
                        boolean zOnUnzipFinished = iDXUnzipCallback.onUnzipFinished(dXTemplateItem, map);
                        DXRemoteLog.remoteLoge(dXTemplateItem.getIdentifier() + "onUnzipFinished " + zOnUnzipFinished);
                        return zOnUnzipFinished;
                    }
                    iDXUnzipCallback.onUnzipFinished(dXTemplateItem, map);
                }
                return z;
            }
            DXError.DXErrorInfo dXErrorInfo3 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, 60001);
            dXErrorInfo3.reason = DXExceptionUtil.getStackTrace(th);
            dXError.dxErrorInfoList.add(dXErrorInfo3);
        }
        zipInputStream.close();
        if (z) {
        }
        return z;
    }

    public static String[] getAssetsFileNameList(String str) {
        AssetManager assets;
        if (TextUtils.isEmpty(str) || (assets = DinamicXEngine.getApplicationContext().getAssets()) == null) {
            return null;
        }
        try {
            return assets.list(str);
        } catch (IOException unused) {
            return null;
        }
    }
}
