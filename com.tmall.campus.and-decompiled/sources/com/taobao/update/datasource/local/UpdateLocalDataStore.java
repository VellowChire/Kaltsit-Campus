package com.taobao.update.datasource.local;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.taobao.update.datasource.UpdateDataSource;
import com.taobao.update.datasource.local.UpdateInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateLocalDataStore {
    public static UpdateLocalDataStore INSTANCE;
    public String path;
    public SharedPreferences sharedPreferences;
    public UpdateInfo updateInfoCache;

    public UpdateLocalDataStore(Context context) {
        this.sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        File file = new File(context.getCacheDir().getPath(), "mtl_update.json");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.path = file.getAbsolutePath();
    }

    public static UpdateLocalDataStore getInstance(Context context) {
        if (INSTANCE == null) {
            if (context == null) {
                context = UpdateDataSource.sContext;
            }
            INSTANCE = new UpdateLocalDataStore(context);
        }
        return INSTANCE;
    }

    public void updateData(UpdateInfo updateInfo) {
        Map<String, UpdateInfo.UpdateData> map;
        if (updateInfo == null || (map = updateInfo.updateList) == null) {
            return;
        }
        UpdateInfo updateInfo2 = this.updateInfoCache;
        if (updateInfo2 == null) {
            this.updateInfoCache = updateInfo;
        } else {
            updateInfo2.updateList.putAll(map);
        }
        this.updateInfoCache.updateList.remove("cmd");
        this.updateInfoCache.lastUpdateTime = System.currentTimeMillis();
        writeToFile(JSON.toJSONString(this.updateInfoCache), this.path);
    }

    public void clearCache() {
        this.updateInfoCache = null;
        writeToFile("", this.path);
    }

    public UpdateInfo getCacheData() {
        return this.updateInfoCache;
    }

    public void resetData(UpdateInfo updateInfo) {
        this.updateInfoCache = updateInfo;
        updateInfo.lastUpdateTime = System.currentTimeMillis();
        writeToFile(JSON.toJSONString(this.updateInfoCache), this.path);
    }

    public void resetMemoryData(UpdateInfo updateInfo) {
        this.updateInfoCache = updateInfo;
        updateInfo.lastUpdateTime = System.currentTimeMillis();
    }

    public UpdateInfo getData() {
        if (this.updateInfoCache == null) {
            String fromFile = readFromFile(this.path);
            if (!TextUtils.isEmpty(fromFile)) {
                try {
                    this.updateInfoCache = (UpdateInfo) JSON.parseObject(fromFile, UpdateInfo.class);
                } catch (Throwable unused) {
                }
            }
        }
        return this.updateInfoCache;
    }

    public final String readFromFile(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            String strConvertStreamToString = convertStreamToString(fileInputStream);
            fileInputStream.close();
            return strConvertStreamToString;
        } catch (Throwable th) {
            Log.e("Exception", "File read failed: " + th.toString());
            return "";
        }
    }

    public final String convertStreamToString(InputStream inputStream) throws Exception {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
                sb.append("\n");
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    public final void writeToFile(String str, String str2) {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(str2)));
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (IOException e) {
            Log.e("Exception", "File write failed: " + e.toString());
        }
    }
}
