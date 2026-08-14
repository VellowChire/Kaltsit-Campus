package com.taobao.android.sopatch.utils;

import android.text.TextUtils;
import com.taobao.android.sopatch.download.FileDownloader;
import com.taobao.android.sopatch.download.TBFileDownloader;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.model.SoPatchFactory;
import com.taobao.android.sopatch.model.SoPatchSoText;
import com.taobao.android.sopatch.model.SoPatchZipText;
import com.taobao.android.sopatch.storage.FileStorageProxy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchZipUtils {
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r0.clear();
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00b8 -> B:59:0x00ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<SoPatchSoText> extraSoPatchFromZip(SoPatchZipText soPatchZipText) throws Throwable {
        ZipFile zipFile;
        Enumeration<? extends ZipEntry> enumerationEntries;
        ArrayList arrayList = new ArrayList();
        File zipFile2 = FileStorageProxy.getZipFile(soPatchZipText);
        if (zipFile2 == null || !zipFile2.exists() || !zipFile2.isFile() || (!(zipFile2.getName().endsWith(".zip") || zipFile2.getName().endsWith(".aar")) || zipFile2.length() == 0)) {
            return arrayList;
        }
        String runtimeAbi = RuntimeAbiUtils.getRuntimeAbi();
        ZipFile zipFile3 = null;
        try {
            try {
                try {
                    zipFile = new ZipFile(zipFile2);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            Logger.printThrowable(e2);
        }
        try {
            enumerationEntries = zipFile.entries();
        } catch (Exception e3) {
            e = e3;
            zipFile3 = zipFile;
            arrayList.clear();
            Logger.printThrowable(e);
            if (zipFile3 != null) {
                zipFile3.close();
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            zipFile3 = zipFile;
            if (zipFile3 != null) {
                try {
                    zipFile3.close();
                } catch (Exception e4) {
                    Logger.printThrowable(e4);
                }
            }
            throw th;
        }
        while (true) {
            if (!enumerationEntries.hasMoreElements()) {
                break;
            }
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            String name = zipEntryNextElement.getName();
            if (!zipEntryNextElement.isDirectory() && name.contains(runtimeAbi) && name.endsWith(".so")) {
                String fileName = FileUtils.getFileName(name);
                SoPatchSoText soText = soPatchZipText.getSoText(fileName);
                if (SoPatchUtils.checkSoPatchValid(soText)) {
                    arrayList.add(soText);
                } else {
                    File tmpFile = FileStorageProxy.getTmpFile(fileName, zipEntryNextElement.getSize());
                    String strExtra2FileReturnMd5 = extra2FileReturnMd5(zipFile, zipEntryNextElement, tmpFile);
                    if (TextUtils.isEmpty(strExtra2FileReturnMd5)) {
                        break;
                    }
                    SoPatchSoText soPatchSoTextCreateSoPatchSoText = SoPatchFactory.createSoPatchSoText(fileName, strExtra2FileReturnMd5, tmpFile.length(), soPatchZipText.patchVersion());
                    FileUtils.moveFile2Target(tmpFile, FileStorageProxy.getSoFile(soPatchSoTextCreateSoPatchSoText));
                    arrayList.add(soPatchSoTextCreateSoPatchSoText);
                    return arrayList;
                }
            }
        }
        zipFile.close();
        return arrayList;
    }

    private static String extra2FileReturnMd5(ZipFile zipFile, ZipEntry zipEntry, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (file != null) {
            try {
                inputStream = zipFile.getInputStream(zipEntry);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        try {
                            String strInput2OutputReturnMd5 = Input2OutputUtils.input2OutputReturnMd5(inputStream, fileOutputStream);
                            CloseableUtils.close(inputStream);
                            CloseableUtils.close(fileOutputStream);
                            return strInput2OutputReturnMd5;
                        } catch (Exception e) {
                            e = e;
                            Logger.printThrowable(e);
                            CloseableUtils.close(inputStream);
                            CloseableUtils.close(fileOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        CloseableUtils.close(inputStream2);
                        CloseableUtils.close(fileOutputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    inputStream2 = inputStream;
                    CloseableUtils.close(inputStream2);
                    CloseableUtils.close(fileOutputStream);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = null;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                CloseableUtils.close(inputStream2);
                CloseableUtils.close(fileOutputStream);
                throw th;
            }
        }
        return null;
    }

    public static boolean checkZipFileExistAndMd5Valid(SoPatchZipText soPatchZipText) {
        File zipFile = FileStorageProxy.getZipFile(soPatchZipText);
        if (zipFile == null || !zipFile.exists()) {
            return false;
        }
        return TextUtils.equals(soPatchZipText.md5(), MD5Utils.getFileMD5(zipFile));
    }

    public static void downloadZipFile(SoPatchZipText soPatchZipText, FileDownloader.Callback callback) {
        File zipFile = FileStorageProxy.getZipFile(soPatchZipText);
        if (zipFile != null) {
            new TBFileDownloader().download(soPatchZipText.url(), zipFile, callback);
        } else {
            callback.onFail();
        }
    }
}
