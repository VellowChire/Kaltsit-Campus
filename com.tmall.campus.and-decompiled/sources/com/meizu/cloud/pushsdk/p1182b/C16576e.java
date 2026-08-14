package com.meizu.cloud.pushsdk.p1182b;

import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.ooooo.oOO000o;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import org.json.HTTP;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16576e {

    /* JADX INFO: renamed from: a */
    public final SimpleDateFormat f61590a = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: b */
    public final C16575d f61591b = new C16575d("lo");

    /* JADX INFO: renamed from: c */
    public BufferedWriter f61592c;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.e$a */
    public class a implements Comparator<File> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            long jLastModified = file.lastModified() - file2.lastModified();
            if (jLastModified > 0) {
                return -1;
            }
            return jLastModified == 0 ? 0 : 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72436a() throws IOException {
        BufferedWriter bufferedWriter = this.f61592c;
        if (bufferedWriter != null) {
            bufferedWriter.flush();
            this.f61592c.close();
            this.f61592c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72437a(File file) {
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.meizu.cloud.pushsdk.b.e.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.getName().endsWith(".log.txt");
            }
        });
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length > 7) {
                Arrays.sort(fileArrListFiles, new a());
                for (int i = 7; i < fileArrListFiles.length; i++) {
                    fileArrListFiles[i].delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72438a(String str) throws IOException {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("create " + str + " dir failed!!!");
        }
        String str2 = this.f61590a.format(new Date());
        File file2 = new File(str, str2 + ".log.txt");
        if (!file2.exists()) {
            if (file2.createNewFile()) {
                m72437a(file);
            } else {
                Log.e("EncryptionWriter", "create new file " + str2 + " failed !!!");
            }
        }
        this.f61592c = new BufferedWriter(new FileWriter(file2, true));
    }

    /* JADX INFO: renamed from: a */
    public void m72439a(String str, String str2, String str3) throws IOException {
        if (this.f61592c != null) {
            this.f61592c.write(this.f61591b.m72434a((str + str2 + TextNode.PADDING_TEXT + str3).getBytes()));
            this.f61592c.write(HTTP.CRLF);
        }
    }
}
