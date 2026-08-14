package com.taobao.android.virtual_thread.adapter.trans;

import androidx.annotation.NonNull;
import com.taobao.android.virtual_thread.adapter.utils.CloseableUtils;
import com.taobao.android.virtual_thread.logger.Logger;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class File2MapTransfer implements Transfer<File, Map<String, String>> {
    private static final String TAG = "File2MapTransfer";

    public static File2MapTransfer create() {
        return new File2MapTransfer();
    }

    private File2MapTransfer() {
    }

    @Override // com.taobao.android.virtual_thread.adapter.trans.Transfer
    @NonNull
    public Map<String, String> load(File file) throws Throwable {
        HashMap map = new HashMap();
        BufferedReader bufferedReader = null;
        try {
            try {
                if (file.exists()) {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            Logger.m78509e(TAG, line);
                            if (!line.startsWith("#")) {
                                String[] strArrSplit = line.split("=");
                                if (strArrSplit.length == 2) {
                                    map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            Logger.printThrowable(e);
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            CloseableUtils.close(bufferedReader);
                            throw th;
                        }
                    }
                    bufferedReader = bufferedReader2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        CloseableUtils.close(bufferedReader);
        return map;
    }

    @Override // com.taobao.android.virtual_thread.adapter.trans.Transfer
    public void store(Map<String, String> map, File file) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    bufferedWriter.append((CharSequence) String.valueOf(entry.getKey())).append((CharSequence) "=").append((CharSequence) entry.getValue()).append((CharSequence) "\n");
                }
                bufferedWriter.close();
            } finally {
            }
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
    }
}
