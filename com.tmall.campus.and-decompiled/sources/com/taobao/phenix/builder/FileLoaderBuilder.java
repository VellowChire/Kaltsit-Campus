package com.taobao.phenix.builder;

import com.taobao.phenix.loader.file.DefaultFileLoader;
import com.taobao.phenix.loader.file.FileLoader;

/* JADX INFO: loaded from: classes6.dex */
public class FileLoaderBuilder {
    public FileLoader mFileLoader;
    public boolean mHaveBuilt;

    public synchronized FileLoader build() {
        if (this.mHaveBuilt) {
            return this.mFileLoader;
        }
        this.mHaveBuilt = true;
        if (this.mFileLoader == null) {
            this.mFileLoader = new DefaultFileLoader();
        }
        return this.mFileLoader;
    }
}
