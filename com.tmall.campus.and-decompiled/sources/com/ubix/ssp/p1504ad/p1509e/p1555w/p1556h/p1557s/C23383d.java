package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.d */
/* JADX INFO: loaded from: classes7.dex */
class C23383d {

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.s.d$b */
    public static final class b implements Comparator<File> {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        private int m80493a(long j, long j2) {
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return m80493a(file.lastModified(), file2.lastModified());
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<File> m80488a(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return linkedList;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new b());
        return listAsList;
    }

    /* JADX INFO: renamed from: b */
    public static void m80489b(File file) throws IOException {
        if (!file.exists()) {
            if (!file.mkdirs()) {
                throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
            }
        } else {
            if (file.isDirectory()) {
                return;
            }
            throw new IOException("File " + file + " is not directory!");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m80490c(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            m80491d(file);
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        long j = length - 1;
        randomAccessFile.seek(j);
        byte b2 = randomAccessFile.readByte();
        randomAccessFile.seek(j);
        randomAccessFile.write(b2);
        randomAccessFile.close();
    }

    /* JADX INFO: renamed from: d */
    private static void m80491d(File file) throws IOException {
        if (file.delete() && file.createNewFile()) {
            return;
        }
        throw new IOException("Error recreate zero-size file " + file);
    }

    /* JADX INFO: renamed from: e */
    public static void m80492e(File file) throws IOException {
        if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
            return;
        }
        m80490c(file);
        file.lastModified();
    }
}
