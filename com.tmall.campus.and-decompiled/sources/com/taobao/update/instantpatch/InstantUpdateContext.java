package com.taobao.update.instantpatch;

import android.text.TextUtils;
import com.taobao.update.framework.TaskContext;
import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class InstantUpdateContext extends TaskContext {
    public String path;
    public String workDir;

    public String getPatchPath() {
        if (this.context == null) {
            return null;
        }
        if (TextUtils.isEmpty(this.workDir)) {
            this.workDir = new File(this.context.getExternalCacheDir(), "instantpatch").getAbsolutePath();
        }
        return this.workDir;
    }
}
