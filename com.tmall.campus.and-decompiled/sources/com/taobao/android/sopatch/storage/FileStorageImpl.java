package com.taobao.android.sopatch.storage;

import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.sopatch.common.Global;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.model.SoPatchSoText;
import com.taobao.android.sopatch.model.SoPatchZipText;
import com.taobao.android.sopatch.utils.RuntimeAbiUtils;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
final class FileStorageImpl implements FileStorage {
    private static final String SO_PATCH_DB = "AdaLace.ada";
    private static final String SO_PATCH_ZIP = "result.zip";
    private static final String TMP_DIR = "tmp";
    private final File ROOT_DIR;
    private final File RUNTIME_ABI_DIR;
    private final File VERSION_DIR;

    public FileStorageImpl(File file) {
        File file2 = new File(file, Constants.SHARE_PREFERENCES_NAME);
        this.ROOT_DIR = file2;
        ensureDirExist(file2);
        File file3 = new File(file2, Global.instance().appVersion());
        this.VERSION_DIR = file3;
        ensureDirExist(file3);
        File file4 = new File(file3, RuntimeAbiUtils.getRuntimeAbi());
        this.RUNTIME_ABI_DIR = file4;
        ensureDirExist(file4);
    }

    private void ensureDirsExist() {
        ensureDirExist(this.ROOT_DIR);
        ensureDirExist(this.VERSION_DIR);
        ensureDirExist(this.RUNTIME_ABI_DIR);
    }

    @Override // com.taobao.android.sopatch.storage.FileStorage
    public File getSoFile(SoPatchSoText soPatchSoText) {
        ensureDirsExist();
        File file = new File(this.RUNTIME_ABI_DIR, "" + soPatchSoText.patchVersion());
        ensureDirExist(file);
        File file2 = new File(file, soPatchSoText.md5());
        ensureDirExist(file2);
        return ensureFileExist(new File(file2, soPatchSoText.name()));
    }

    @Override // com.taobao.android.sopatch.storage.FileStorage
    public File getZipFile(SoPatchZipText soPatchZipText) {
        ensureDirsExist();
        File file = new File(this.RUNTIME_ABI_DIR, "" + soPatchZipText.patchVersion());
        ensureDirExist(file);
        File file2 = new File(file, soPatchZipText.md5());
        ensureDirExist(file2);
        return ensureFileExist(new File(file2, SO_PATCH_ZIP));
    }

    @Override // com.taobao.android.sopatch.storage.FileStorage
    public File getTmpFile(String str) {
        ensureDirsExist();
        File file = new File(this.RUNTIME_ABI_DIR, TMP_DIR);
        ensureDirExist(file);
        return ensureFileExist(new File(file, str));
    }

    @Override // com.taobao.android.sopatch.storage.FileStorage
    public File getSoPatchCacheFile() {
        ensureDirsExist();
        File file = new File(this.VERSION_DIR, SO_PATCH_DB);
        try {
            if (file.isDirectory()) {
                file.delete();
            }
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
        return ensureFileExist(file);
    }

    private void ensureDirExist(File file) {
        try {
            if (file.exists() && file.isDirectory()) {
                return;
            }
            file.delete();
            file.mkdir();
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
    }

    private File ensureFileExist(File file) {
        try {
            if (!file.exists() || file.isDirectory()) {
                file.delete();
                file.createNewFile();
            }
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
        return file;
    }

    @Override // com.taobao.android.sopatch.storage.FileStorage
    public void deleteInvalidFiles() {
        if (this.ROOT_DIR.isDirectory()) {
            for (File file : this.ROOT_DIR.listFiles()) {
                deleteFileOrDir(file);
            }
        }
    }

    private void deleteFileOrDir(File file) {
        if (file.equals(this.VERSION_DIR)) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                deleteFileOrDir(file2);
            }
        }
        try {
            file.delete();
        } catch (Throwable th) {
            Logger.printThrowable(th);
        }
    }
}
