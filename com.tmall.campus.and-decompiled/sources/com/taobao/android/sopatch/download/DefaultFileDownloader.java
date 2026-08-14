package com.taobao.android.sopatch.download;

import com.taobao.android.sopatch.download.FileDownloader;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.utils.CloseableUtils;
import com.taobao.android.sopatch.utils.Input2OutputUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultFileDownloader implements FileDownloader {
    @Override // com.taobao.android.sopatch.download.FileDownloader
    public void download(String str, File file, FileDownloader.Callback callback) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(3000);
            boolean z = false;
            if (200 == httpURLConnection.getResponseCode()) {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = null;
                    }
                    try {
                        Input2OutputUtils.input2Output(inputStream2, fileOutputStream);
                        z = true;
                        Logger.m78500e("DefaultFileDownloader", str, "success");
                    } catch (Exception e2) {
                        e = e2;
                        inputStream = inputStream2;
                        try {
                            Logger.printThrowable(e);
                            CloseableUtils.close(inputStream);
                            CloseableUtils.close(fileOutputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            CloseableUtils.close(inputStream);
                            CloseableUtils.close(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStream2;
                        CloseableUtils.close(inputStream);
                        CloseableUtils.close(fileOutputStream);
                        throw th;
                    }
                } else {
                    fileOutputStream = null;
                }
                inputStream = inputStream2;
            } else {
                fileOutputStream = null;
            }
            CloseableUtils.close(inputStream);
            CloseableUtils.close(fileOutputStream);
            if (z) {
                callback.onSuccess();
                return;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        callback.onFail();
        Logger.m78500e("DefaultFileDownloader", str, "fail");
    }
}
