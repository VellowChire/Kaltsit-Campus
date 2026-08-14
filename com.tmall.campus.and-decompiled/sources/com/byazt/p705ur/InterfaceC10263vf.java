package com.byazt.p705ur;

import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p492kw.InterfaceC8747tn;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ur.vf */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10263vf {

    /* JADX INFO: renamed from: vf */
    public static final InterfaceC10263vf f46554vf = new InterfaceC10263vf() { // from class: com.byazt.ur.vf.1
        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: vf */
        public InterfaceC8747tn mo50254vf(File file) throws FileNotFoundException {
            return C8741l.m40583vf(file);
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: a */
        public InterfaceC8739jq mo50250a(File file) throws FileNotFoundException {
            try {
                return C8741l.m40573a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return C8741l.m40573a(file);
            }
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: t */
        public InterfaceC8739jq mo50253t(File file) throws FileNotFoundException {
            try {
                return C8741l.m40575t(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return C8741l.m40575t(file);
            }
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        public void delete(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete ".concat(String.valueOf(file)));
            }
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: dt */
        public boolean mo50251dt(File file) {
            return file.exists();
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: i */
        public long mo50252i(File file) {
            return file.length();
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: vf */
        public void mo50255vf(File file, File file2) throws IOException {
            delete(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        @Override // com.byazt.p705ur.InterfaceC10263vf
        /* JADX INFO: renamed from: w */
        public void mo50256w(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    mo50256w(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(file2)));
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    InterfaceC8739jq mo50250a(File file) throws FileNotFoundException;

    void delete(File file) throws IOException;

    /* JADX INFO: renamed from: dt */
    boolean mo50251dt(File file);

    /* JADX INFO: renamed from: i */
    long mo50252i(File file);

    /* JADX INFO: renamed from: t */
    InterfaceC8739jq mo50253t(File file) throws FileNotFoundException;

    /* JADX INFO: renamed from: vf */
    InterfaceC8747tn mo50254vf(File file) throws FileNotFoundException;

    /* JADX INFO: renamed from: vf */
    void mo50255vf(File file, File file2) throws IOException;

    /* JADX INFO: renamed from: w */
    void mo50256w(File file) throws IOException;
}
