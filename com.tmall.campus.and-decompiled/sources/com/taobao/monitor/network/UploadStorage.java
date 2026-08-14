package com.taobao.monitor.network;

import android.text.TextUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.storage.ProcedureStorage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class UploadStorage {
    public static volatile UploadStorage singleton;
    public String namespace;
    public UploadLifecycle uploadLifecycle;

    public interface UploadLifecycle {
        String onDataLoaded(File file, String str);

        void onEnd();

        void onSend(String str, String str2);

        void onStart(boolean z);
    }

    public static UploadStorage getInstance() {
        if (singleton == null) {
            synchronized (UploadStorage.class) {
                try {
                    if (singleton == null) {
                        singleton = new UploadStorage();
                    }
                } finally {
                }
            }
        }
        return singleton;
    }

    public void setNamespace(String str) {
        this.namespace = str;
    }

    public void setUploadLifecycle(UploadLifecycle uploadLifecycle) {
        this.uploadLifecycle = uploadLifecycle;
    }

    public void upload(boolean z) {
        UploadLifecycle uploadLifecycle = this.uploadLifecycle;
        if (uploadLifecycle != null) {
            uploadLifecycle.onStart(z);
        }
        File saveDir = ProcedureStorage.getSaveDir();
        if (!saveDir.exists() || !saveDir.isDirectory()) {
            UploadLifecycle uploadLifecycle2 = this.uploadLifecycle;
            if (uploadLifecycle2 != null) {
                uploadLifecycle2.onEnd();
                return;
            }
            return;
        }
        File[] fileArrListFiles = saveDir.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            UploadLifecycle uploadLifecycle3 = this.uploadLifecycle;
            if (uploadLifecycle3 != null) {
                uploadLifecycle3.onEnd();
                return;
            }
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                String fileContent = readFileContent(file);
                file.delete();
                UploadLifecycle uploadLifecycle4 = this.uploadLifecycle;
                if (uploadLifecycle4 != null) {
                    fileContent = uploadLifecycle4.onDataLoaded(file, fileContent);
                }
                String topic = getTopic(file);
                NetworkSenderProxy.instance().send(topic, fileContent, false);
                UploadLifecycle uploadLifecycle5 = this.uploadLifecycle;
                if (uploadLifecycle5 != null) {
                    uploadLifecycle5.onSend(topic, fileContent);
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (z) {
                    file.delete();
                    DataLoggerUtils.log("UploadStorage", "上传文件失败：", file.getName());
                }
            }
        }
        UploadLifecycle uploadLifecycle6 = this.uploadLifecycle;
        if (uploadLifecycle6 != null) {
            uploadLifecycle6.onEnd();
        }
    }

    public final String getTopic(File file) {
        String name = file.getName();
        if (TextUtils.isEmpty(name)) {
            return this.namespace + "/error";
        }
        return this.namespace + "/" + name.split("_")[0];
    }

    public final String readFileContent(File file) throws Exception {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            if (sb.length() > 0) {
                                sb.append("\n");
                            }
                            sb.append(line);
                        } catch (IOException e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        return sb.toString();
    }
}
