package com.taobao.android.sopatch.storage;

import android.text.TextUtils;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.model.SoPatchConfigure;
import com.taobao.android.sopatch.transfer.StringConfigureTransfer;
import com.taobao.android.sopatch.utils.CloseableUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchCache {
    private static final StringConfigureTransfer string2Configure = new StringConfigureTransfer();
    private static String lastContent = null;

    private SoPatchCache() {
    }

    public static SoPatchConfigure getSoPatchConfigureFromDb() {
        return getSoPatchConfigureFromFile(FileStorageProxy.getSoPatchCacheFile());
    }

    public static SoPatchConfigure getSoPatchConfigureFromFile(File file) {
        if (file == null) {
            return null;
        }
        String fileString = readFileString(file);
        lastContent = fileString;
        return string2Configure.transfer(fileString);
    }

    public static void updateSoPatchConfigureToDb(SoPatchConfigure soPatchConfigure) {
        String strAntiTransfer2 = string2Configure.antiTransfer(soPatchConfigure);
        if (TextUtils.equals(strAntiTransfer2, lastContent)) {
            return;
        }
        lastContent = strAntiTransfer2;
        writeStringToFile(strAntiTransfer2);
    }

    public static String readFileString(File file) {
        BufferedReader bufferedReader;
        try {
            try {
                if (file.exists()) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append(line);
                                } else {
                                    String string = sb.toString();
                                    CloseableUtils.close(bufferedReader);
                                    return string;
                                }
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                CloseableUtils.close(bufferedReader);
                                return null;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                        CloseableUtils.close(null);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            Logger.printThrowable(th3);
        }
        return null;
    }

    private static void writeStringToFile(String str) {
        BufferedWriter bufferedWriter;
        File soPatchCacheFile = FileStorageProxy.getSoPatchCacheFile();
        if (soPatchCacheFile != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    soPatchCacheFile.delete();
                    return;
                }
                BufferedWriter bufferedWriter2 = null;
                try {
                    try {
                        bufferedWriter = new BufferedWriter(new FileWriter(soPatchCacheFile));
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedWriter.write(str, 0, str.length());
                    CloseableUtils.close(bufferedWriter);
                } catch (Exception e2) {
                    e = e2;
                    bufferedWriter2 = bufferedWriter;
                    Logger.printThrowable(e);
                    CloseableUtils.close(bufferedWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter2 = bufferedWriter;
                    CloseableUtils.close(bufferedWriter2);
                    throw th;
                }
            } catch (Throwable th3) {
                Logger.printThrowable(th3);
            }
        }
    }
}
