package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24478bl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.xiaomi.push.db */
/* JADX INFO: loaded from: classes8.dex */
public class C24243db {

    /* JADX INFO: renamed from: a */
    public static String f76274a = "/MiPushLog";

    /* JADX INFO: renamed from: a */
    public int f76275a;

    /* JADX INFO: renamed from: a */
    public boolean f76278a;

    /* JADX INFO: renamed from: b */
    public String f76280b;

    /* JADX INFO: renamed from: c */
    public String f76281c;

    /* JADX INFO: renamed from: a */
    @SuppressLint({"SimpleDateFormat"})
    public final SimpleDateFormat f76276a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: b */
    public int f76279b = 2097152;

    /* JADX INFO: renamed from: a */
    public ArrayList<File> f76277a = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public C24243db m84404a(File file) {
        if (file.exists()) {
            this.f76277a.add(file);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24243db m84405a(Date date, Date date2) {
        String str;
        if (date.after(date2)) {
            this.f76280b = this.f76276a.format(date2);
            str = this.f76276a.format(date);
        } else {
            this.f76280b = this.f76276a.format(date);
            str = this.f76276a.format(date2);
        }
        this.f76281c = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public File m84406a(Context context, Date date, Date date2, File file) throws Throwable {
        File file2;
        File file3;
        if ("com.xiaomi.xmsf".equalsIgnoreCase(context.getPackageName())) {
            file2 = new File(context.getExternalFilesDir(null), "dump");
            if (!file2.exists()) {
                file2 = context.getFilesDir();
            }
            m84404a(new File(file2, "xmsf.log.1"));
            file3 = new File(file2, "xmsf.log");
        } else {
            file2 = new File(context.getExternalFilesDir(null) + f76274a);
            m84404a(new File(file2, "log0.txt"));
            file3 = new File(file2, "log1.txt");
        }
        m84404a(file3);
        if (!file2.isDirectory()) {
            return null;
        }
        File file4 = new File(file, date.getTime() + "-" + date2.getTime() + ".zip");
        if (file4.exists()) {
            return null;
        }
        m84405a(date, date2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file5 = new File(file, "log.txt");
        m84409a(file5);
        AbstractC24090b.m83717c("LOG: filter cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        if (file5.exists()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C24532z.m86371a(file4, file5);
            AbstractC24090b.m83717c("LOG: zip cost = " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            file5.delete();
            if (file4.exists()) {
                return file4;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m84407a(int i) {
        if (i != 0) {
            this.f76279b = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84408a(BufferedReader bufferedReader, BufferedWriter bufferedWriter, Pattern pattern) throws IOException {
        char[] cArr = new char[4096];
        int i = bufferedReader.read(cArr);
        boolean z = false;
        while (i != -1 && !z) {
            String str = new String(cArr, 0, i);
            Matcher matcher = pattern.matcher(str);
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= i || !matcher.find(i2)) {
                    break;
                }
                int iStart = matcher.start();
                String strSubstring = str.substring(iStart, this.f76280b.length() + iStart);
                if (this.f76278a) {
                    if (strSubstring.compareTo(this.f76281c) > 0) {
                        z = true;
                        i = iStart;
                        break;
                    }
                } else if (strSubstring.compareTo(this.f76280b) >= 0) {
                    this.f76278a = true;
                    i3 = iStart;
                }
                int iIndexOf = str.indexOf(10, iStart);
                if (iIndexOf == -1) {
                    iIndexOf = this.f76280b.length();
                }
                i2 = iStart + iIndexOf;
            }
            if (this.f76278a) {
                int i4 = i - i3;
                this.f76275a += i4;
                bufferedWriter.write(cArr, i3, i4);
                if (z || this.f76275a > this.f76279b) {
                    return;
                }
            }
            i = bufferedReader.read(cArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84409a(File file) throws Throwable {
        BufferedReader bufferedReader;
        String str;
        Pattern patternCompile = Pattern.compile("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}");
        BufferedWriter bufferedWriter = null;
        bufferedReader = null;
        bufferedReader = null;
        bufferedReader = null;
        BufferedReader bufferedReader2 = null;
        bufferedWriter = null;
        bufferedWriter = null;
        bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
                try {
                    bufferedWriter2.write("model :" + Build.MODEL + "; os :" + Build.VERSION.INCREMENTAL + "; uid :" + C24478bl.m86183a() + "; lng :" + Locale.getDefault().toString() + "; sdk :45; andver :" + Build.VERSION.SDK_INT + "\n");
                    this.f76275a = 0;
                    Iterator<File> it = this.f76277a.iterator();
                    while (it.hasNext()) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(it.next())));
                        try {
                            m84408a(bufferedReader, bufferedWriter2, patternCompile);
                            bufferedReader.close();
                            bufferedReader2 = bufferedReader;
                        } catch (FileNotFoundException e) {
                            e = e;
                            bufferedWriter = bufferedWriter2;
                            str = "LOG: filter error = " + e.getMessage();
                            AbstractC24090b.m83717c(str);
                            C24532z.m86369a(bufferedWriter);
                            C24532z.m86369a(bufferedReader);
                            return;
                        } catch (IOException e2) {
                            e = e2;
                            bufferedWriter = bufferedWriter2;
                            str = "LOG: filter error = " + e.getMessage();
                            AbstractC24090b.m83717c(str);
                            C24532z.m86369a(bufferedWriter);
                            C24532z.m86369a(bufferedReader);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            bufferedWriter = bufferedWriter2;
                            C24532z.m86369a(bufferedWriter);
                            C24532z.m86369a(bufferedReader);
                            throw th;
                        }
                    }
                    bufferedWriter2.write(C24234ct.m84345a().m84365c());
                    C24532z.m86369a(bufferedWriter2);
                    C24532z.m86369a(bufferedReader2);
                } catch (FileNotFoundException e3) {
                    e = e3;
                    bufferedReader = bufferedReader2;
                } catch (IOException e4) {
                    e = e4;
                    bufferedReader = bufferedReader2;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            bufferedReader = null;
        } catch (IOException e6) {
            e = e6;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
    }
}
