package com.kwai.library.ipneigh;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.kwai.library.ipneigh.a */
/* JADX INFO: loaded from: classes5.dex */
final class C15683a {

    /* JADX INFO: renamed from: com.kwai.library.ipneigh.a$b */
    public interface b<T> {
        /* JADX INFO: renamed from: b */
        T mo71647b(BufferedReader bufferedReader);
    }

    /* JADX INFO: renamed from: iO */
    public static String m71645iO(String str) {
        try {
            return (String) m71643a(str, new b<String>() { // from class: com.kwai.library.ipneigh.a.1
                @Override // com.kwai.library.ipneigh.C15683a.b
                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String mo71647b(BufferedReader bufferedReader) {
                    return m71646a(bufferedReader);
                }

                /* JADX INFO: renamed from: a */
                private static String m71646a(BufferedReader bufferedReader) throws IOException {
                    String line = bufferedReader.readLine();
                    while (bufferedReader.readLine() != null) {
                    }
                    return line;
                }
            });
        } catch (IOException | InterruptedException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static <T> T m71643a(String str, b<T> bVar) throws Throwable {
        BufferedReader bufferedReader;
        Process process = null;
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            try {
                a aVar = new a(processExec.getErrorStream());
                aVar.start();
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                try {
                    T tMo71647b = bVar.mo71647b(bufferedReader);
                    aVar.join();
                    processExec.waitFor();
                    processExec.destroy();
                    closeQuietly(bufferedReader);
                    return tMo71647b;
                } catch (Throwable th) {
                    th = th;
                    process = processExec;
                    if (process != null) {
                        process.destroy();
                    }
                    closeQuietly(bufferedReader);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.kwai.library.ipneigh.a$a */
    public static class a extends Thread {
        private final InputStream bvl;

        public a(InputStream inputStream) {
            super("NoopStreamConsumer");
            this.bvl = inputStream;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws Throwable {
            BufferedReader bufferedReader;
            Throwable th;
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(this.bvl));
                do {
                    try {
                    } catch (IOException unused) {
                        bufferedReader2 = bufferedReader;
                        C15683a.closeQuietly(bufferedReader2);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        C15683a.closeQuietly(bufferedReader);
                        throw th;
                    }
                } while (bufferedReader.readLine() != null);
                C15683a.closeQuietly(bufferedReader);
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
    }
}
