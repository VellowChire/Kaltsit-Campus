package com.octopus.p1218ad.internal.p1261d.p1262a;

import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.a.d */
/* JADX INFO: compiled from: Files.java */
/* JADX INFO: loaded from: classes6.dex */
class C17258d {
    /* JADX INFO: renamed from: a */
    public static void m75208a(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            throw new IOException("File " + file + " is not directory!");
        }
        if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<File> m75209b(File file) {
        LinkedList linkedList = new LinkedList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return linkedList;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new a());
        return listAsList;
    }

    /* JADX INFO: renamed from: c */
    public static void m75210c(File file) throws IOException {
        if (file.exists()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (file.setLastModified(jCurrentTimeMillis)) {
                return;
            }
            m75211d(file);
            if (file.lastModified() < jCurrentTimeMillis) {
                C17238f.m75101d(C17238f.f63749r, "Last modified date {} is not set for file {}" + new Date(file.lastModified()) + file.getAbsolutePath());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m75211d(File file) throws IOException {
        long length = file.length();
        if (length == 0) {
            m75212e(file);
            return;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        long j = length - 1;
        randomAccessFile.seek(j);
        byte b = randomAccessFile.readByte();
        randomAccessFile.seek(j);
        randomAccessFile.write(b);
        randomAccessFile.close();
    }

    /* JADX INFO: renamed from: e */
    private static void m75212e(File file) throws IOException {
        if (file.delete() && file.createNewFile()) {
            return;
        }
        throw new IOException("Error recreate zero-size file " + file);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.a.d$a */
    /* JADX INFO: compiled from: Files.java */
    public static final class a implements Comparator<File> {
        private a() {
        }

        /* JADX INFO: renamed from: a */
        private int m75213a(long j, long j2) {
            if (j < j2) {
                return -1;
            }
            return j == j2 ? 0 : 1;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return m75213a(file.lastModified(), file2.lastModified());
        }
    }
}
