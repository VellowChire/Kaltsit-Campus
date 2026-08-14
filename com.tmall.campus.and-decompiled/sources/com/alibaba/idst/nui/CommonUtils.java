package com.alibaba.idst.nui;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CommonUtils {
    private static final String TAG = "CommonUtils";
    private static String targetDataDir = "asr_my";

    public static float clamp(float v, float low, float high) {
        return v < high ? v > low ? v : low : high;
    }

    public static int clamp(int v, int low, int high) {
        return v < high ? v > low ? v : low : high;
    }

    private static String getAssetsVersion(Context context) {
        try {
            InputStream inputStreamOpen = context.getAssets().open("nui.json");
            byte[] bArr = new byte[4096];
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i > 0) {
                    stringBuffer.append(new String(bArr, 0, i, SymbolExpUtil.CHARSET_UTF8));
                } else {
                    inputStreamOpen.close();
                    Log.i("CommonUtils", "read nui.json==>" + stringBuffer.toString());
                    String string = new JSONObject(stringBuffer.toString()).getString("assets_version");
                    Log.i("CommonUtils", "assets version is " + string.toString());
                    return string;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static synchronized boolean copyAssetsData(Context context) {
        String modelPath = getModelPath(context);
        String assetsVersion = getAssetsVersion(context);
        AssetManager assets = context.getApplicationContext().getAssets();
        SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.ALISR_PREFS, 0);
        if (shouldUpdateAssetsData(sharedPreferences, assetsVersion, context)) {
            if (!copyList(assets, getCopyList(assets), modelPath, false)) {
                return false;
            }
            sharedPreferences.edit().putString("version", assetsVersion).apply();
            Log.d("CommonUtils", "Copy assets files");
        }
        return true;
    }

    public static synchronized boolean copyAssetsToExplicitPath(Context context, String path) {
        AssetManager assets = context.getApplicationContext().getAssets();
        if (!copyList(assets, getCopyList(assets), path, false)) {
            return false;
        }
        Log.d("CommonUtils", "Copy assets files");
        return true;
    }

    public static synchronized boolean copyTtsAssetsData(Context context) {
        String modelPath = getModelPath(context);
        AssetManager assets = context.getApplicationContext().getAssets();
        if (!copyList(assets, getCopyList(assets), modelPath, false)) {
            return false;
        }
        Log.d("CommonUtils", "Copy assets files");
        return true;
    }

    public static synchronized boolean copyTtsAssetsDataAndCover(Context context) {
        String modelPath = getModelPath(context);
        AssetManager assets = context.getApplicationContext().getAssets();
        if (!copyList(assets, getCopyList(assets), modelPath, true)) {
            return false;
        }
        Log.d("CommonUtils", "Copy assets files");
        return true;
    }

    public static synchronized boolean setExternalAssetFile(Context context, String file) {
        String modelPath;
        modelPath = getModelPath(context);
        return copyFileOrDir(context.getApplicationContext().getAssets(), file, modelPath + "/" + file, false);
    }

    public static String readContent(Context context, String path) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(path);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = inputStreamOpen.read();
                if (i != -1) {
                    byteArrayOutputStream.write(i);
                } else {
                    return byteArrayOutputStream.toString();
                }
            }
        } catch (Exception e) {
            Log.e("CommonUtils", "read asset file error , " + path + " , " + e.toString());
            return null;
        }
    }

    private static boolean shouldUpdateAssetsData(SharedPreferences prefs, String newVersion, Context context) {
        String modelPath = getModelPath(context);
        StringBuilder sb = new StringBuilder();
        sb.append(modelPath);
        sb.append("/nui.json");
        return (new File(sb.toString()).exists() && prefs.getString("version", "default").equals(newVersion)) ? false : true;
    }

    public static boolean setTargetDataDir(String target) {
        if (target.length() == 0) {
            return false;
        }
        targetDataDir = target;
        return true;
    }

    public static String getModelPath(Context context) {
        return context.getApplicationContext().getFilesDir().toString() + "/" + targetDataDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static List<String> getCopyList(AssetManager assetManager) throws Throwable {
        IOException e;
        BufferedReader bufferedReader;
        String str = "ali_copylist.txt";
        ArrayList arrayList = new ArrayList();
        String str2 = "copylist.txt";
        try {
            String[] list = assetManager.list("");
            int i = 0;
            while (true) {
                if (i < list.length) {
                    if (list[i].equals("ali_copylist.txt")) {
                        break;
                    }
                    i++;
                } else {
                    str = "copylist.txt";
                    break;
                }
            }
            str2 = str;
        } catch (IOException e2) {
            Log.e("CommonUtils", "cannot find file: ", e2);
        }
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                Log.i("CommonUtils", "ready to open " + str2);
                bufferedReader = new BufferedReader(new InputStreamReader(assetManager.open(str2)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!line.trim().startsWith("#") && !line.trim().isEmpty()) {
                            arrayList.add(line);
                        }
                    } catch (IOException e3) {
                        e = e3;
                        Log.e("CommonUtils", "Abort reading copy list file", e);
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return arrayList;
                    }
                }
                bufferedReader.close();
            } catch (IOException e4) {
                Log.e("CommonUtils", "Fail to close copy list file", e4);
            }
        } catch (IOException e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            assetManager = 0;
            if (assetManager != 0) {
                try {
                    assetManager.close();
                } catch (IOException e6) {
                    Log.e("CommonUtils", "Fail to close copy list file", e6);
                }
            }
            throw th;
        }
        return arrayList;
    }

    public static boolean copyList(AssetManager assetManager, List<String> files, String toPath, boolean cover) {
        boolean zCopyFileOrDir = true;
        for (String str : files) {
            Log.d("CommonUtils", "coping " + str);
            zCopyFileOrDir = copyFileOrDir(assetManager, str, toPath + "/" + str, cover);
            if (!zCopyFileOrDir) {
                break;
            }
        }
        return zCopyFileOrDir;
    }

    private static boolean copyFileOrDir(AssetManager assetManager, String fromPath, String toPath, boolean cover) {
        try {
            String[] list = assetManager.list(fromPath);
            boolean zCopyFileOrDir = true;
            if (list.length == 0) {
                return copyAsset(assetManager, fromPath, toPath, cover) & true;
            }
            File file = new File(toPath);
            if (!file.exists()) {
                Log.d("CommonUtils", "create folder " + toPath);
                file.mkdirs();
            }
            for (int i = 0; i < list.length; i++) {
                if (!list[i].equals("") && list[i] != null) {
                    zCopyFileOrDir = copyFileOrDir(assetManager, fromPath + "/" + list[i], toPath + "/" + list[i], cover);
                    if (!zCopyFileOrDir) {
                        return zCopyFileOrDir;
                    }
                }
            }
            return zCopyFileOrDir;
        } catch (Exception e) {
            Log.e("CommonUtils", "Abort copying asset files", e);
            return false;
        }
    }

    public static boolean copyAsset(Context context, String fromAssetPath, String toPath) {
        return copyAsset(context.getApplicationContext().getAssets(), fromAssetPath, toPath, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean copyAsset(AssetManager assetManager, String fromAssetPath, String toPath, boolean cover) throws Throwable {
        FileOutputStream fileOutputStream;
        if (fromAssetPath.length() > 0 && fromAssetPath.charAt(0) == '/') {
            fromAssetPath = fromAssetPath.substring(1);
        }
        InputStream inputStream = null;
        if (cover) {
            try {
                File file = new File(toPath);
                if (file.exists()) {
                    file.delete();
                    Log.i("CommonUtils", " remoing [" + file + "] first");
                }
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
                try {
                    Log.e("CommonUtils", "Abort copying asset files from [" + fromAssetPath + "] to [" + toPath + "]", e);
                    if (inputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e2) {
                            Log.e("CommonUtils", "" + e2);
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e3) {
                            Log.e("CommonUtils", "", e3);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
                if (inputStream != null) {
                }
                if (fileOutputStream != null) {
                }
            }
        }
        Log.i("CommonUtils", "copying asset files from [" + fromAssetPath + "] to [" + toPath + "]");
        InputStream inputStreamOpen = assetManager.open(fromAssetPath);
        try {
            new File(toPath).createNewFile();
            fileOutputStream = new FileOutputStream(toPath);
        } catch (Exception e4) {
            inputStream = inputStreamOpen;
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            copyFile(inputStreamOpen, fileOutputStream);
            fileOutputStream.flush();
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException e5) {
                    Log.e("CommonUtils", "" + e5);
                }
            }
            try {
                fileOutputStream.close();
            } catch (IOException e6) {
                Log.e("CommonUtils", "", e6);
            }
            return true;
        } catch (Exception e7) {
            inputStream = inputStreamOpen;
            e = e7;
            Log.e("CommonUtils", "Abort copying asset files from [" + fromAssetPath + "] to [" + toPath + "]", e);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    Log.e("CommonUtils", "" + e8);
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e9) {
                    Log.e("CommonUtils", "", e9);
                }
            }
            return false;
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen;
            th = th;
            if (inputStream != null) {
            }
            if (fileOutputStream != null) {
            }
        }
    }

    private static void copyFile(InputStream in, OutputStream out) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = in.read(bArr);
            if (i == -1) {
                return;
            } else {
                out.write(bArr, 0, i);
            }
        }
    }

    public static byte[] getBytes(short[] s) {
        int length;
        if (s == null || (length = s.length) == 0) {
            return null;
        }
        byte[] bArr = new byte[length + length];
        int i = 0;
        for (short s2 : s) {
            int i2 = i + 1;
            bArr[i] = (byte) (s2 & 255);
            i += 2;
            bArr[i2] = (byte) ((s2 >> 8) & 255);
        }
        return bArr;
    }

    public static int getVoiceVolume(short[] sArr) {
        short s = 0;
        for (short s2 : sArr) {
            int i = s2;
            if (s2 < 0) {
                i = -s2;
            }
            short s3 = (short) i;
            if (s3 > s) {
                s = s3;
            }
        }
        short s4 = (short) (s >> 7);
        if (s4 > 100) {
            return 100;
        }
        return s4;
    }

    public static int[] bytesToInts(byte[] bytes) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    public static int getVoiceVolume(byte[] pcm, int nchannel) {
        int i;
        int[] iArrBytesToInts = bytesToInts(pcm);
        int length = iArrBytesToInts.length / nchannel;
        long j = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (nchannel != 1) {
                i = iArrBytesToInts[(i2 * nchannel) + 5];
            } else {
                i = iArrBytesToInts[i2 * nchannel];
            }
            j += (long) (i * i);
        }
        Log.i("CommonUtils", "energy=" + j);
        return (int) (Math.log10(j / (((double) length) * 1.0d)) * 10.0d);
    }

    private static boolean isFile(String file) {
        return !file.endsWith("/");
    }

    public static boolean shouldDebug() {
        return new File(Environment.getExternalStorageDirectory().getPath() + "/AliSROpenDebugMode").exists();
    }

    private static String[] getFileNames(Context context, String path) {
        try {
            return context.getAssets().list(path);
        } catch (IOException e) {
            Log.e("CommonUtils", "getFileNames: list ", e);
            return null;
        }
    }

    public static String fillHardwareInfo(String ticket) {
        try {
            JSONObject jSONObject = new JSONObject(ticket);
            if (jSONObject.has("service_mode")) {
                String string = jSONObject.getString("service_mode");
                Log.d("CommonUtils", "service_mode: " + string);
                if (string != "1") {
                    if (string == "4") {
                    }
                }
                Log.i("CommonUtils", "Will not obtain hardware information.");
                return ticket;
            }
            if (jSONObject.has("mode_type")) {
                String string2 = jSONObject.getString("mode_type");
                Log.d("CommonUtils", "mode_type: " + string2);
                if (string2 == "2") {
                    Log.i("CommonUtils", "Will not obtain hardware information.");
                    return ticket;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("brand", Build.BRAND);
            jSONObject2.put("model", Build.MODEL);
            jSONObject.put("hardware_info", jSONObject2.toString());
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }
}
