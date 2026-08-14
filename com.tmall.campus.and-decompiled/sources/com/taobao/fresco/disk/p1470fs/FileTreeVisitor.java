package com.taobao.fresco.disk.p1470fs;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public interface FileTreeVisitor {
    void postVisitDirectory(File file);

    void preVisitDirectory(File file);

    void visitFile(File file);
}
