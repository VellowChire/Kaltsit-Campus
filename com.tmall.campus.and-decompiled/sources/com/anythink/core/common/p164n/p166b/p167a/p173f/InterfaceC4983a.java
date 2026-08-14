package com.anythink.core.common.p164n.p166b.p167a.p173f;

import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.f.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4983a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4983a f15976a = new InterfaceC4983a() { // from class: com.anythink.core.common.n.b.a.f.a.1
        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: a */
        public final InterfaceC5057w mo12380a(File file) {
            return C5048n.m13233a(file);
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: b */
        public final InterfaceC5056v mo12382b(File file) {
            try {
                return C5048n.m13238b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return C5048n.m13238b(file);
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: c */
        public final InterfaceC5056v mo12383c(File file) {
            try {
                return C5048n.m13242c(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return C5048n.m13242c(file);
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: d */
        public final void mo12384d(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete ".concat(String.valueOf(file)));
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: e */
        public final boolean mo12385e(File file) {
            return file.exists();
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: f */
        public final long mo12386f(File file) {
            return file.length();
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: a */
        public final void mo12381a(File file, File file2) throws IOException {
            mo12384d(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a
        /* JADX INFO: renamed from: g */
        public final void mo12387g(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    mo12387g(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(file2)));
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    InterfaceC5057w mo12380a(File file);

    /* JADX INFO: renamed from: a */
    void mo12381a(File file, File file2);

    /* JADX INFO: renamed from: b */
    InterfaceC5056v mo12382b(File file);

    /* JADX INFO: renamed from: c */
    InterfaceC5056v mo12383c(File file);

    /* JADX INFO: renamed from: d */
    void mo12384d(File file);

    /* JADX INFO: renamed from: e */
    boolean mo12385e(File file);

    /* JADX INFO: renamed from: f */
    long mo12386f(File file);

    /* JADX INFO: renamed from: g */
    void mo12387g(File file);
}
