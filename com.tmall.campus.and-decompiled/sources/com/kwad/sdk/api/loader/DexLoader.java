package com.kwad.sdk.api.loader;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class DexLoader {
    private static final String DEX_ROOT_DIR_NAME = "ksad_dex";
    private static final String TAG = "DexLoader";
    private static final String TARGET_DEX_NAME = "dexJar.jar";
    private static final String dexJarCheckFileName = "ksaddex_makejar.check";
    private static final String dexJarFileName = "ksad_data.jar";
    private static String sDexPathRoot;

    private static boolean isTargetDexFileExist(Context context) {
        return false;
    }

    public static ClassLoader initDex(Context context, ClassLoader classLoader) {
        InterfaceC14427q interfaceC14427qM66523HH = C14428r.m66523HH();
        if (interfaceC14427qM66523HH != null) {
            interfaceC14427qM66523HH.onInit(context);
        }
        Log.w(TAG, "initDex liteApi: " + interfaceC14427qM66523HH);
        DexLoadError dexLoadError = new DexLoadError();
        String strPrepareDexFile = prepareDexFile(context, dexLoadError);
        Log.w(TAG, "initDex after prepareDexFile error: " + dexLoadError);
        if (!dexLoadError.success()) {
            if (interfaceC14427qM66523HH != null) {
                Log.w(TAG, "initDex after prepareDexFile reportDexLoadError: ");
                interfaceC14427qM66523HH.reportDexLoadError(context, dexLoadError);
            }
            return null;
        }
        ClassLoader classLoaderCreateDexClassLoader = createDexClassLoader(context, classLoader, strPrepareDexFile, dexLoadError);
        Log.w(TAG, "initDex after createDexClassLoader error: " + dexLoadError);
        if (dexLoadError.success()) {
            return classLoaderCreateDexClassLoader;
        }
        Log.w(TAG, "initDex after createDexClassLoader reportDexLoadError: ");
        if (interfaceC14427qM66523HH != null) {
            interfaceC14427qM66523HH.reportDexLoadError(context, dexLoadError);
        }
        return null;
    }

    private static String prepareDexFile(Context context, DexLoadError dexLoadError) throws Throwable {
        Log.d(TAG, "prepareDexFile start");
        String targetDexFilePath = getTargetDexFilePath(context);
        String checkFile = readCheckFile(context);
        String strObtainCheckMd5 = obtainCheckMd5(checkFile);
        int iObtainVersionCode = obtainVersionCode(checkFile);
        Log.d(TAG, "prepareDexFile after read check md5: " + strObtainCheckMd5);
        if (checkLocal(context, strObtainCheckMd5, iObtainVersionCode)) {
            Log.d(TAG, "prepareDexFile checkLocal success");
            return targetDexFilePath;
        }
        File fileCopyAssetsToData = copyAssetsToData(context, dexJarFileName, dexLoadError);
        Log.d(TAG, "prepareDexFile copyAssetsToData done");
        if (fileCopyAssetsToData != null && fileCopyAssetsToData.exists()) {
            String fileMD5 = C14435y.getFileMD5(fileCopyAssetsToData);
            if (Objects.equals(fileMD5, strObtainCheckMd5)) {
                targetDexFilePath = fileCopyAssetsToData.getAbsolutePath();
            } else {
                dexLoadError.setErrorCode(-4);
                dexLoadError.setErrorMsg("targetMd5:" + fileMD5 + ", assetJarFileMd5:" + strObtainCheckMd5);
            }
        }
        Log.d(TAG, "prepareDexFile end with: " + targetDexFilePath);
        return targetDexFilePath;
    }

    private static String obtainCheckMd5(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return null;
        }
        return strArrSplit[0];
    }

    private static int obtainVersionCode(String str) {
        if (str == null) {
            return -1;
        }
        String[] strArrSplit = str.split("\n");
        if (strArrSplit.length == 0) {
            return -1;
        }
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            String str2 = strArrSplit[i];
            if (str2.startsWith("versionCode:")) {
                try {
                    return Integer.parseInt(str2.replace("versionCode:", "").trim());
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }
        return -1;
    }

    private static boolean checkLocal(Context context, String str, int i) {
        Log.d(TAG, "checkLocal start assetCheckFileMd5: " + str + ", assetCheckVersionCode: " + i);
        if (i != 5041002) {
            return false;
        }
        File file = new File(getTargetDexFilePath(context));
        return file.exists() && Objects.equals(C14435y.getFileMD5(file), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    private static String readCheckFile(Context context) throws Throwable {
        Closeable closeable;
        Throwable th;
        ?? r5;
        InputStream inputStream;
        BufferedReader bufferedReader;
        InputStream inputStreamOpen;
        AssetManager assets = context.getAssets();
        try {
            try {
                inputStreamOpen = assets.open(dexJarCheckFileName);
            } catch (Throwable th2) {
                th = th2;
                r5 = assets;
            }
        } catch (IOException e) {
            e = e;
            inputStream = null;
            bufferedReader = null;
        } catch (Throwable th3) {
            closeable = null;
            th = th3;
            r5 = 0;
        }
        try {
            StringBuilder sb = new StringBuilder();
            bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append("\n");
                    } else {
                        String strTrim = sb.toString().trim();
                        closeQuietly(inputStreamOpen);
                        closeQuietly(bufferedReader);
                        return strTrim;
                    }
                } catch (IOException e2) {
                    e = e2;
                    inputStream = inputStreamOpen;
                    e.printStackTrace();
                    closeQuietly(inputStream);
                    closeQuietly(bufferedReader);
                    return null;
                }
            }
        } catch (IOException e3) {
            e = e3;
            bufferedReader = null;
            inputStream = inputStreamOpen;
        } catch (Throwable th4) {
            closeable = null;
            th = th4;
            r5 = inputStreamOpen;
            closeQuietly(r5);
            closeQuietly(closeable);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    private static File copyAssetsToData(Context context, String str, DexLoadError dexLoadError) throws Throwable {
        Closeable closeable;
        ?? r5;
        FileOutputStream fileOutputStream;
        File file;
        ?? r0 = 0;
        try {
            try {
                AssetManager assets = context.getAssets();
                File file2 = new File(getDexRootPath(context));
                if (!file2.exists()) {
                    file2.mkdir();
                }
                file = new File(getTargetDexFilePath(context));
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                str = assets.open(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
            r5 = 0;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            closeable = null;
            closeQuietly(r0);
            closeQuietly(closeable);
            throw th;
        }
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                int iM66517a = C14426p.m66517a(getTargetDexFilePath(context), (InputStream) str, C14426p.m66521bs(context));
                if (iM66517a != 1 && dexLoadError != null) {
                    dexLoadError.setErrorCode(iM66517a);
                }
                fileOutputStream.flush();
                file.setReadable(true);
                file.setWritable(false);
                closeQuietly(str);
                closeQuietly(fileOutputStream);
                return file;
            } catch (IOException e2) {
                e = e2;
                r5 = str;
                e.printStackTrace();
                if (dexLoadError != null) {
                    dexLoadError.setErrorCode(-3);
                    dexLoadError.setErrorMsg(e.getMessage());
                }
                closeQuietly(r5);
                closeQuietly(fileOutputStream);
                return null;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
            r5 = str;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            r0 = str;
            closeQuietly(r0);
            closeQuietly(closeable);
            throw th;
        }
    }

    private static void copyFile(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static String getDexRootPath(Context context) {
        String str = sDexPathRoot;
        if (str != null) {
            return str;
        }
        return context.getApplicationInfo().dataDir + File.separator + DEX_ROOT_DIR_NAME;
    }

    public static String getTargetDexFilePath(Context context) {
        return getDexRootPath(context) + File.separator + TARGET_DEX_NAME;
    }

    private static ClassLoader createDexClassLoader(Context context, ClassLoader classLoader, String str, DexLoadError dexLoadError) {
        try {
            String strM66565b = C14436z.m66565b(classLoader);
            Log.w(TAG, "createDexClassLoader parent classLoader is: " + classLoader + ", defaultLibPaths is:  " + strM66565b);
            ClassLoader classLoaderM66462a = C14417g.m66462a(context, classLoader, str, context.getCacheDir().getAbsolutePath(), strM66565b);
            Log.w(TAG, "createDexClassLoader KsAdSDKImpl class is: " + classLoaderM66462a.loadClass("com.kwad.sdk.KsAdSDKImpl"));
            return classLoaderM66462a;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            if (dexLoadError == null) {
                return null;
            }
            dexLoadError.setErrorMsg(e.getMessage());
            dexLoadError.setErrorCode(-1);
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            if (dexLoadError == null) {
                return null;
            }
            dexLoadError.setErrorMsg(th.getMessage());
            dexLoadError.setErrorCode(-2);
            return null;
        }
    }

    private static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
