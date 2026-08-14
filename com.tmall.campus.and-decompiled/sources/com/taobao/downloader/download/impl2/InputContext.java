package com.taobao.downloader.download.impl2;

import android.os.Environment;
import android.text.TextUtils;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.download.protocol.DLConfig;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.util.FileUtil;
import com.taobao.downloader.util.Md5Util;
import com.taobao.downloader.util.Switcher;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class InputContext {
    public File downloadFile;
    public DLConfig mConfig;
    public SingleTask mTask;
    public File tempFile;
    public URL url;

    public InputContext(SingleTask singleTask) {
        this.mTask = singleTask;
        this.mConfig = new DLConfig(singleTask);
    }

    public void prepareDownload() throws MalformedURLException {
        if (this.url == null) {
            this.url = new URL(this.mTask.item.url);
            this.downloadFile = new File(this.mTask.storeDir, TextUtils.isEmpty(this.mTask.item.name) ? new File(this.url.getFile()).getName() : this.mTask.item.name);
            if (Switcher.useUniformTmpDir()) {
                this.tempFile = new File(FileUtil.getStorePath(Configuration.sContext, "tmp", !this.mTask.storeDir.startsWith(Environment.getDataDirectory().getPath())), Md5Util.getTextMd5(this.mTask.item.url + this.mTask.storeDir));
            } else {
                SingleTask singleTask = this.mTask;
                File file = new File(singleTask.storeDir, Md5Util.getTextMd5(singleTask.item.url));
                this.tempFile = file;
                if (!file.getParentFile().exists()) {
                    this.tempFile.getParentFile().mkdirs();
                }
            }
            if (!this.tempFile.getParentFile().canWrite()) {
                this.tempFile.getParentFile().setWritable(true);
            }
            SingleTask singleTask2 = this.mTask;
            if (singleTask2.param.useCache || !TextUtils.isEmpty(singleTask2.item.md5)) {
                return;
            }
            this.downloadFile.delete();
            this.tempFile.delete();
        }
    }

    public boolean hitFileCache() {
        if (this.downloadFile.exists()) {
            long j = this.mTask.item.size;
            if ((0 == j || j == this.downloadFile.length()) && Md5Util.isMd5Same(this.mTask.item.md5, this.downloadFile.getAbsolutePath())) {
                return true;
            }
        }
        return false;
    }

    public boolean hitTmpCache() {
        Item item = this.mTask.item;
        if ((0 == item.size && TextUtils.isEmpty(item.md5)) || !this.tempFile.exists()) {
            return false;
        }
        long j = this.mTask.item.size;
        return (0 == j || j == this.tempFile.length()) && Md5Util.isMd5Same(this.mTask.item.md5, this.tempFile.getAbsolutePath());
    }

    public long getPreviousFileSize() {
        if (!this.tempFile.exists()) {
            return 0L;
        }
        long length = this.tempFile.length();
        long j = this.mTask.item.size;
        if (0 == j || length < j) {
            return length;
        }
        this.tempFile.delete();
        return 0L;
    }

    public RandomAccessFile getRandomAccessFile() throws FileNotFoundException {
        return new RandomAccessFile(this.tempFile, "rw");
    }

    public boolean isHttpStatusCodeOk(long j, int i) {
        if (200 != i && 206 != i) {
            return false;
        }
        if (j <= 0) {
            return true;
        }
        if (206 == i) {
            j += this.tempFile.length();
        } else if (200 != i) {
            j = 0;
        }
        if (j != 0) {
            long j2 = this.mTask.item.size;
            if (j2 != 0 && j != j2) {
                return false;
            }
        }
        Item item = this.mTask.item;
        if (0 != item.size) {
            return true;
        }
        item.size = j;
        return true;
    }

    public int getFileErrorCode() {
        long j = this.mTask.item.size;
        if (0 == j || j == this.tempFile.length()) {
            return !Md5Util.isMd5Same(this.mTask.item.md5, this.tempFile.getAbsolutePath()) ? -15 : -14;
        }
        return -18;
    }
}
