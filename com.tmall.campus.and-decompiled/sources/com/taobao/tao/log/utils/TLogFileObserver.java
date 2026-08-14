package com.taobao.tao.log.utils;

import android.os.FileObserver;
import androidx.annotation.Nullable;
import com.taobao.tao.log.TLog;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class TLogFileObserver extends FileObserver {
    private static final String TAG = "TLogFileObserver";
    private final String logFileDir;

    public TLogFileObserver(String path) {
        super(path, 3904);
        this.logFileDir = path;
    }

    @Override // android.os.FileObserver
    public void onEvent(int event, @Nullable String path) {
        if (path != null) {
            try {
                if (path.contains(File.separator) || !path.endsWith(TLogFileManager.LOG_SUFFIX_TLOG) || !path.contains(TLogFileManager.LOG_SUFFIX_TLOG)) {
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (event == 64) {
            TLog.loge(TAG, "", "The file had been moved: " + this.logFileDir + File.separator + path);
            return;
        }
        if (event == 256) {
            TLog.loge(TAG, "", "The file had been created: " + this.logFileDir + File.separator + path);
            return;
        }
        if (event == 512) {
            TLog.loge(TAG, "", "The file had been deleted: " + this.logFileDir + File.separator + path);
            return;
        }
        if (event == 1024) {
            TLog.loge(TAG, "", "The log dir had been deleted: " + this.logFileDir);
            return;
        }
        if (event != 2048) {
            return;
        }
        TLog.loge(TAG, "", "The log dir had been moved: " + this.logFileDir);
    }
}
