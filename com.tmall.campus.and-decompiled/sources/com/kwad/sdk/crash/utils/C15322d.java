package com.kwad.sdk.crash.utils;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15322d {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> m69822a(String[] strArr, int i) throws Throwable {
        Process processM69823f;
        OutputStream outputStream;
        InputStream inputStream;
        InputStream errorStream;
        ?? bufferedReader;
        ?? r5;
        ArrayList arrayList = new ArrayList(20);
        InputStream inputStream2 = null;
        try {
            processM69823f = m69823f(strArr);
            try {
                inputStream = processM69823f.getInputStream();
                try {
                    outputStream = processM69823f.getOutputStream();
                    try {
                        errorStream = processM69823f.getErrorStream();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                            try {
                                for (String line = bufferedReader.readLine(); line != null && arrayList.size() < 0; line = bufferedReader.readLine()) {
                                    arrayList.add(line);
                                }
                                processM69823f.waitFor();
                                if (processM69823f.exitValue() != 0) {
                                    throw new IOException("Command line returned OS error code '" + processM69823f.exitValue() + "' for command " + Arrays.asList(strArr));
                                }
                                C15320b.closeQuietly(inputStream);
                                C15320b.closeQuietly(outputStream);
                                C15320b.closeQuietly(errorStream);
                                C15320b.closeQuietly((Closeable) bufferedReader);
                                processM69823f.destroy();
                                return arrayList;
                            } catch (InterruptedException e) {
                                e = e;
                                inputStream2 = processM69823f;
                                bufferedReader = bufferedReader;
                                try {
                                    throw new IOException("Command line threw an InterruptedException for command " + Arrays.asList(strArr), e);
                                } catch (Throwable th) {
                                    th = th;
                                    processM69823f = inputStream2;
                                    inputStream2 = inputStream;
                                    r5 = bufferedReader;
                                    C15320b.closeQuietly(inputStream2);
                                    C15320b.closeQuietly(outputStream);
                                    C15320b.closeQuietly(errorStream);
                                    C15320b.closeQuietly((Closeable) r5);
                                    if (processM69823f != null) {
                                        processM69823f.destroy();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream2 = inputStream;
                                r5 = bufferedReader;
                                C15320b.closeQuietly(inputStream2);
                                C15320b.closeQuietly(outputStream);
                                C15320b.closeQuietly(errorStream);
                                C15320b.closeQuietly((Closeable) r5);
                                if (processM69823f != null) {
                                }
                                throw th;
                            }
                        } catch (InterruptedException e2) {
                            e = e2;
                            bufferedReader = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader = 0;
                        }
                    } catch (InterruptedException e3) {
                        e = e3;
                        errorStream = null;
                        bufferedReader = errorStream;
                        inputStream2 = processM69823f;
                        bufferedReader = bufferedReader;
                        throw new IOException("Command line threw an InterruptedException for command " + Arrays.asList(strArr), e);
                    } catch (Throwable th4) {
                        th = th4;
                        errorStream = null;
                        bufferedReader = errorStream;
                        inputStream2 = inputStream;
                        r5 = bufferedReader;
                        C15320b.closeQuietly(inputStream2);
                        C15320b.closeQuietly(outputStream);
                        C15320b.closeQuietly(errorStream);
                        C15320b.closeQuietly((Closeable) r5);
                        if (processM69823f != null) {
                        }
                        throw th;
                    }
                } catch (InterruptedException e4) {
                    e = e4;
                    outputStream = null;
                    errorStream = outputStream;
                    bufferedReader = errorStream;
                    inputStream2 = processM69823f;
                    bufferedReader = bufferedReader;
                    throw new IOException("Command line threw an InterruptedException for command " + Arrays.asList(strArr), e);
                } catch (Throwable th5) {
                    th = th5;
                    outputStream = null;
                    errorStream = null;
                }
            } catch (InterruptedException e5) {
                e = e5;
                inputStream = null;
                outputStream = null;
            } catch (Throwable th6) {
                th = th6;
                outputStream = null;
                errorStream = outputStream;
                r5 = errorStream;
                C15320b.closeQuietly(inputStream2);
                C15320b.closeQuietly(outputStream);
                C15320b.closeQuietly(errorStream);
                C15320b.closeQuietly((Closeable) r5);
                if (processM69823f != null) {
                }
                throw th;
            }
        } catch (InterruptedException e6) {
            e = e6;
            inputStream = null;
            outputStream = null;
            errorStream = null;
            bufferedReader = 0;
        } catch (Throwable th7) {
            th = th7;
            processM69823f = null;
            outputStream = null;
        }
    }

    /* JADX INFO: renamed from: f */
    private static Process m69823f(String[] strArr) {
        return Runtime.getRuntime().exec(strArr);
    }
}
