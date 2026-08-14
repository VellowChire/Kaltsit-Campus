package com.smartdigimkt.p1417u3;

import android.content.Context;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4679u;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1368m4.C18246d;
import com.smartdigimkt.p1380o4.C18413a;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.LongCompanionObject;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.u3.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C19033l {

    /* JADX INFO: renamed from: m */
    public static volatile C19033l f70199m;

    /* JADX INFO: renamed from: f */
    public Context f70205f;

    /* JADX INFO: renamed from: g */
    public File f70206g;

    /* JADX INFO: renamed from: h */
    public AtomicInteger f70207h;

    /* JADX INFO: renamed from: a */
    public int f70200a = 5;

    /* JADX INFO: renamed from: b */
    public int f70201b = 10;

    /* JADX INFO: renamed from: c */
    public long f70202c = C4598c.f12292a;

    /* JADX INFO: renamed from: d */
    public String f70203d = "";

    /* JADX INFO: renamed from: e */
    public String f70204e = "";

    /* JADX INFO: renamed from: i */
    public boolean f70208i = false;

    /* JADX INFO: renamed from: j */
    public final C19030i f70209j = new C19030i(this);

    /* JADX INFO: renamed from: k */
    public final C19031j f70210k = new C19031j(this);

    /* JADX INFO: renamed from: l */
    public final Object f70211l = new Object();

    /* JADX INFO: renamed from: a */
    public static C19033l m77944a() {
        if (f70199m == null) {
            synchronized (C19033l.class) {
                try {
                    if (f70199m == null) {
                        f70199m = new C19033l();
                    }
                } finally {
                }
            }
        }
        return f70199m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ee, code lost:
    
        if (r2 == 0) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m77950b() {
        ?? r3;
        ?? r2;
        BufferedReader bufferedReader;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        Object obj;
        String line;
        int iOptInt;
        long j;
        this.f70208i = true;
        ?? r22 = 0;
        r22 = 0;
        r22 = 0;
        r22 = 0;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(this.f70206g));
                } catch (Exception unused) {
                }
            } catch (Error unused2) {
            } catch (Exception unused3) {
            } catch (OutOfMemoryError | StackOverflowError unused4) {
            }
        } catch (Throwable th) {
            th = th;
            r3 = r22;
        }
        try {
            try {
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                i = 0;
                while (i < this.f70201b && (line = bufferedReader.readLine()) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(line);
                        try {
                            iOptInt = jSONObject.optInt(C4679u.f13498a, 0);
                            try {
                                j = Long.parseLong(jSONObject.optString("timestamp"));
                            } catch (Throwable unused5) {
                            }
                        } catch (Throwable unused6) {
                            iOptInt = 0;
                        }
                        boolean z = j > 0 && System.currentTimeMillis() - j > 604800000;
                        if (iOptInt > 5 || z) {
                            arrayList2.add(jSONObject.toString());
                        } else {
                            jSONObject.put(C4679u.f13498a, iOptInt + 1);
                            arrayList.add(jSONObject.toString());
                        }
                    } catch (Throwable unused7) {
                    }
                    i++;
                }
                bufferedReader.close();
            } catch (OutOfMemoryError | StackOverflowError unused8) {
                r22 = bufferedReader;
                this.f70208i = false;
                System.gc();
                if (r22 != 0) {
                    r2 = r22;
                    r2.close();
                    r22 = r2;
                }
            }
        } catch (Error unused9) {
            r22 = bufferedReader;
            this.f70208i = false;
            if (r22 != 0) {
                r2 = r22;
                r2.close();
                r22 = r2;
            }
        } catch (Exception unused10) {
            r22 = bufferedReader;
            this.f70208i = false;
            r2 = r22;
        } catch (Throwable th2) {
            th = th2;
            r3 = bufferedReader;
            if (r3 != 0) {
                try {
                    r3.close();
                } catch (Exception unused11) {
                }
            }
            throw th;
        }
        if (i == 0) {
            this.f70208i = false;
            try {
                bufferedReader.close();
            } catch (Exception unused12) {
            }
            return;
        }
        if (!arrayList2.isEmpty()) {
            m77945a(arrayList2.size());
            m77950b();
            try {
                bufferedReader.close();
            } catch (Exception unused13) {
            }
            return;
        }
        m77948a(arrayList);
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a != null) {
            int i2 = c19181aM78058a.f70631B;
            if (i2 != 1) {
                C18246d c18246d = new C18246d(i2, arrayList);
                C19030i c19030i = this.f70209j;
                c18246d.mo76528a(0, (InterfaceC18021b) c19030i);
                obj = c19030i;
            } else {
                C18413a c18413a = new C18413a(arrayList);
                String str = c19181aM78058a.f70634E;
                c18413a.f68116a = 1;
                c18413a.f68117b = str;
                c18413a.m77402a(this.f70210k);
                obj = str;
            }
        } else {
            C18246d c18246d2 = new C18246d(0, arrayList);
            C19030i c19030i2 = this.f70209j;
            c18246d2.mo76528a(0, (InterfaceC18021b) c19030i2);
            obj = c19030i2;
        }
        bufferedReader.close();
        r22 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef A[Catch: all -> 0x0096, Error -> 0x0149, OutOfMemoryError | StackOverflowError -> 0x0153, OutOfMemoryError | StackOverflowError -> 0x0153, Exception -> 0x016c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0153, blocks: (B:10:0x001f, B:12:0x0079, B:14:0x008c, B:17:0x0099, B:19:0x00a1, B:29:0x00d5, B:29:0x00d5, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:46:0x0105, B:46:0x0105, B:50:0x0116, B:50:0x0116, B:53:0x011d, B:53:0x011d, B:56:0x0126, B:56:0x0126, B:59:0x012f, B:59:0x012f, B:49:0x0114, B:49:0x0114, B:45:0x0103, B:45:0x0103, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:90:0x001f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103 A[Catch: all -> 0x0096, Error -> 0x0149, OutOfMemoryError | StackOverflowError -> 0x0153, OutOfMemoryError | StackOverflowError -> 0x0153, Exception -> 0x016c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0153, blocks: (B:10:0x001f, B:12:0x0079, B:14:0x008c, B:17:0x0099, B:19:0x00a1, B:29:0x00d5, B:29:0x00d5, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:46:0x0105, B:46:0x0105, B:50:0x0116, B:50:0x0116, B:53:0x011d, B:53:0x011d, B:56:0x0126, B:56:0x0126, B:59:0x012f, B:59:0x012f, B:49:0x0114, B:49:0x0114, B:45:0x0103, B:45:0x0103, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:90:0x001f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114 A[Catch: all -> 0x0096, Error -> 0x0149, OutOfMemoryError | StackOverflowError -> 0x0153, OutOfMemoryError | StackOverflowError -> 0x0153, Exception -> 0x016c, TryCatch #0 {OutOfMemoryError | StackOverflowError -> 0x0153, blocks: (B:10:0x001f, B:12:0x0079, B:14:0x008c, B:17:0x0099, B:19:0x00a1, B:29:0x00d5, B:29:0x00d5, B:39:0x00eb, B:39:0x00eb, B:41:0x00ef, B:41:0x00ef, B:42:0x00f6, B:42:0x00f6, B:46:0x0105, B:46:0x0105, B:50:0x0116, B:50:0x0116, B:53:0x011d, B:53:0x011d, B:56:0x0126, B:56:0x0126, B:59:0x012f, B:59:0x012f, B:49:0x0114, B:49:0x0114, B:45:0x0103, B:45:0x0103, B:35:0x00e2, B:35:0x00e2, B:36:0x00e5, B:36:0x00e5, B:38:0x00e8, B:38:0x00e8), top: B:90:0x001f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141 A[Catch: all -> 0x0147, TryCatch #5 {all -> 0x0147, blocks: (B:4:0x0009, B:8:0x0011, B:60:0x013d, B:62:0x0141, B:80:0x0175, B:81:0x0177, B:73:0x0160, B:75:0x0164, B:76:0x016b, B:65:0x0149, B:67:0x014d, B:70:0x0156, B:72:0x015a, B:77:0x016c, B:79:0x0170, B:83:0x0179, B:10:0x001f, B:12:0x0079, B:14:0x008c, B:17:0x0099, B:19:0x00a1, B:29:0x00d5, B:39:0x00eb, B:41:0x00ef, B:42:0x00f6, B:46:0x0105, B:50:0x0116, B:53:0x011d, B:56:0x0126, B:59:0x012f, B:49:0x0114, B:45:0x0103, B:35:0x00e2, B:36:0x00e5, B:38:0x00e8, B:69:0x0153), top: B:94:0x0009, inners: #4, #10 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77946a(Context context) {
        AtomicInteger atomicInteger;
        int i;
        long j;
        LineNumberReader lineNumberReader;
        synchronized (this.f70211l) {
            try {
                if (this.f70205f == null && context != null) {
                    C19229g.m78213f().m78214a();
                    this.f70205f = context.getApplicationContext();
                    try {
                        try {
                            try {
                                StringBuilder sb = new StringBuilder();
                                sb.append(this.f70205f.getApplicationContext().getFilesDir().getAbsolutePath());
                                String str = File.separator;
                                sb.append(str);
                                sb.append("log");
                                sb.append(str);
                                sb.append("sdm_agent_log");
                                this.f70203d = sb.toString();
                                this.f70204e = this.f70205f.getApplicationContext().getFilesDir().getAbsolutePath() + str + "log" + str + "sdm_temp_log";
                                if (this.f70206g == null) {
                                    File file = new File(this.f70203d);
                                    this.f70206g = file;
                                    if (!file.getParentFile().exists()) {
                                        this.f70206g.getParentFile().mkdirs();
                                    }
                                    if (!this.f70206g.exists()) {
                                        this.f70206g.createNewFile();
                                    }
                                }
                                LineNumberReader lineNumberReader2 = null;
                                try {
                                    try {
                                        lineNumberReader = new LineNumberReader(new FileReader(this.f70206g));
                                    } catch (IOException unused) {
                                    }
                                    try {
                                        lineNumberReader.skip(LongCompanionObject.MAX_VALUE);
                                        int lineNumber = lineNumberReader.getLineNumber();
                                        if (this.f70207h == null) {
                                            this.f70207h = new AtomicInteger(lineNumber);
                                        }
                                        lineNumberReader.close();
                                        this.f70207h.get();
                                        lineNumberReader.close();
                                    } catch (Exception unused2) {
                                        lineNumberReader2 = lineNumberReader;
                                        if (lineNumberReader2 != null) {
                                            lineNumberReader2.close();
                                        }
                                        if (this.f70207h == null) {
                                        }
                                        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                                        i = c19181aM78058a.f70676p;
                                        if (i != 0) {
                                        }
                                        this.f70200a = i;
                                        this.f70201b = i * 2;
                                        j = c19181aM78058a.f70677q;
                                        if (j != 0) {
                                        }
                                        this.f70202c = j;
                                        if (this.f70205f != null) {
                                            C19202e.m78157a().m78163a(new RunnableC19032k(this), 0L, 13);
                                        }
                                        if (this.f70207h == null) {
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        lineNumberReader2 = lineNumberReader;
                                        if (lineNumberReader2 != null) {
                                            try {
                                                lineNumberReader2.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused4) {
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (this.f70207h == null) {
                                    this.f70207h = new AtomicInteger(0);
                                }
                                C19181a c19181aM78058a2 = C19111d.m78055c().m78058a();
                                i = c19181aM78058a2.f70676p;
                                if (i != 0) {
                                    i = this.f70200a;
                                }
                                this.f70200a = i;
                                this.f70201b = i * 2;
                                j = c19181aM78058a2.f70677q;
                                if (j != 0) {
                                    j = this.f70202c;
                                }
                                this.f70202c = j;
                                if (this.f70205f != null && C19229g.m78213f().f70870e && AbstractC19247k.m78341g(this.f70205f)) {
                                    C19202e.m78157a().m78163a(new RunnableC19032k(this), 0L, 13);
                                }
                            } catch (OutOfMemoryError | StackOverflowError unused5) {
                                System.gc();
                                if (this.f70207h == null) {
                                    atomicInteger = new AtomicInteger(0);
                                }
                            }
                        } catch (Error unused6) {
                            if (this.f70207h == null) {
                                atomicInteger = new AtomicInteger(0);
                            }
                        } catch (Exception unused7) {
                            if (this.f70207h == null) {
                                atomicInteger = new AtomicInteger(0);
                            }
                        }
                        if (this.f70207h == null) {
                            atomicInteger = new AtomicInteger(0);
                            this.f70207h = atomicInteger;
                        }
                    } catch (Throwable th3) {
                        if (this.f70207h == null) {
                            this.f70207h = new AtomicInteger(0);
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006f, code lost:
    
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0075, code lost:
    
        if (r0 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r0 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r0.close();
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m77947a(C18240c c18240c, boolean z) {
        FileWriter fileWriter;
        String string;
        try {
            if (this.f70206g == null || this.f70207h == null) {
                m77946a(C19229g.m78213f().m78225d());
            }
            if (this.f70206g != null && this.f70207h != null) {
                C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                if (c19181aM78058a != null) {
                    int i = c19181aM78058a.f70676p;
                    if (i == 0) {
                        i = this.f70200a;
                    }
                    this.f70200a = i;
                    this.f70201b = i * 2;
                    this.f70202c = c19181aM78058a.f70677q;
                }
                FileWriter fileWriter2 = null;
                try {
                    try {
                        try {
                            string = c18240c.m77296a().toString();
                            fileWriter = new FileWriter(this.f70206g, true);
                        } catch (IOException unused) {
                        }
                    } catch (Error unused2) {
                    } catch (Exception unused3) {
                    } catch (OutOfMemoryError | StackOverflowError unused4) {
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                }
                try {
                    fileWriter.append((CharSequence) string);
                    fileWriter.append((CharSequence) "\n");
                    fileWriter.flush();
                    fileWriter.close();
                    this.f70207h.incrementAndGet();
                    fileWriter.close();
                } catch (Exception unused5) {
                    fileWriter2 = fileWriter;
                } catch (OutOfMemoryError | StackOverflowError unused6) {
                    fileWriter2 = fileWriter;
                    System.gc();
                } catch (Error unused7) {
                    fileWriter2 = fileWriter;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (IOException unused8) {
                        }
                    }
                    throw th;
                }
                m77949a(z);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77949a(boolean z) {
        String line;
        AtomicInteger atomicInteger;
        try {
            if (this.f70205f == null) {
                return;
            }
            if (C19229g.m78213f().f70870e) {
                if (!this.f70208i && (z || ((atomicInteger = this.f70207h) != null && atomicInteger.get() >= this.f70200a))) {
                    this.f70208i = true;
                    BufferedReader bufferedReader = null;
                    try {
                        try {
                            try {
                                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f70206g));
                                try {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i = 0; i < this.f70201b && (line = bufferedReader2.readLine()) != null; i++) {
                                        arrayList.add(line);
                                    }
                                    C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                                    if (c19181aM78058a != null) {
                                        int i2 = c19181aM78058a.f70631B;
                                        if (i2 != 1) {
                                            new C18246d(i2, arrayList).mo76528a(0, (InterfaceC18021b) this.f70209j);
                                        } else {
                                            C18413a c18413a = new C18413a(arrayList);
                                            String str = c19181aM78058a.f70634E;
                                            c18413a.f68116a = 1;
                                            c18413a.f68117b = str;
                                            c18413a.m77402a(this.f70210k);
                                        }
                                    } else {
                                        new C18246d(0, arrayList).mo76528a(0, (InterfaceC18021b) this.f70209j);
                                    }
                                    bufferedReader2.close();
                                } catch (Exception unused) {
                                    bufferedReader = bufferedReader2;
                                    this.f70208i = false;
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (OutOfMemoryError | StackOverflowError unused2) {
                                    bufferedReader = bufferedReader2;
                                    this.f70208i = false;
                                    System.gc();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (Throwable unused3) {
                                    bufferedReader = bufferedReader2;
                                    this.f70208i = false;
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                }
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                            }
                        } catch (Exception unused5) {
                        } catch (OutOfMemoryError | StackOverflowError unused6) {
                        } catch (Throwable unused7) {
                        }
                    } catch (Exception unused8) {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        r0.close();
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m77945a(int i) {
        File file;
        BufferedReader bufferedReader;
        FileWriter fileWriter;
        int i2;
        int i3;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                file = new File(this.f70204e);
                if (!file.exists()) {
                    file.createNewFile();
                }
                bufferedReader = new BufferedReader(new FileReader(this.f70206g));
            } catch (IOException unused) {
            }
        } catch (Exception unused2) {
        } catch (OutOfMemoryError | StackOverflowError unused3) {
        } catch (Error unused4) {
        } catch (Throwable unused5) {
        }
        try {
            fileWriter = new FileWriter(file);
            i2 = 0;
            i3 = 0;
        } catch (Exception unused6) {
            bufferedReader2 = bufferedReader;
        } catch (OutOfMemoryError | StackOverflowError unused7) {
            bufferedReader2 = bufferedReader;
            try {
                System.gc();
            } catch (Throwable th) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (Error unused9) {
            bufferedReader2 = bufferedReader;
        } catch (Throwable unused10) {
            bufferedReader2 = bufferedReader;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            i3++;
            if (i3 > i) {
                fileWriter.append((CharSequence) line);
                fileWriter.append((CharSequence) "\n");
            }
        }
        fileWriter.flush();
        fileWriter.close();
        bufferedReader.close();
        AtomicInteger atomicInteger = this.f70207h;
        if (atomicInteger.get() - i >= 0) {
            i2 = this.f70207h.get() - i;
        }
        atomicInteger.set(i2);
        this.f70206g.delete();
        file.renameTo(this.f70206g);
        bufferedReader.close();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77948a(ArrayList arrayList) {
        BufferedWriter bufferedWriter;
        if (this.f70206g != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            arrayList.size();
            BufferedReader bufferedReader = null;
            try {
                try {
                    File file = new File(this.f70204e);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f70206g));
                    try {
                        bufferedWriter = new BufferedWriter(new FileWriter(file));
                        for (int i = 0; i < size; i++) {
                            try {
                                if (bufferedReader2.readLine() == null) {
                                    break;
                                }
                            } catch (Throwable unused) {
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (bufferedWriter != null) {
                                    bufferedWriter.close();
                                }
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            bufferedWriter.write((String) it.next());
                            bufferedWriter.newLine();
                        }
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                bufferedWriter.write(line);
                                bufferedWriter.newLine();
                            } else {
                                try {
                                    break;
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        bufferedReader2.close();
                        bufferedWriter.close();
                        this.f70206g.delete();
                        file.renameTo(this.f70206g);
                        bufferedReader2.close();
                        bufferedWriter.close();
                    } catch (Throwable unused3) {
                        bufferedWriter = null;
                    }
                } catch (Throwable unused4) {
                }
            } catch (Throwable unused5) {
                bufferedWriter = null;
            }
        }
    }
}
