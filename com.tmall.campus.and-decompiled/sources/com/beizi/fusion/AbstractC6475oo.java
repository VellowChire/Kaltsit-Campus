package com.beizi.fusion;

import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.oo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6475oo {
    /* JADX INFO: renamed from: a */
    public static void m23546a(AbstractC6283ig abstractC6283ig, C6550rg c6550rg) {
        AbstractC6265hp.f24506t.mo21250a(c6550rg, abstractC6283ig);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.oo$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class b extends Writer {

        /* JADX INFO: renamed from: a */
        private final Appendable f25605a;

        /* JADX INFO: renamed from: b */
        private final a f25606b = new a();

        /* JADX INFO: renamed from: com.beizi.fusion.oo$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public static class a implements CharSequence {

            /* JADX INFO: renamed from: a */
            private char[] f25607a;

            /* JADX INFO: renamed from: b */
            private String f25608b;

            private a() {
            }

            /* JADX INFO: renamed from: a */
            public void m23547a(char[] cArr) {
                this.f25607a = cArr;
                this.f25608b = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f25607a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f25607a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f25607a, i, i2 - i);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f25608b == null) {
                    this.f25608b = new String(this.f25607a);
                }
                return this.f25608b;
            }
        }

        public b(Appendable appendable) {
            this.f25605a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.f25606b.m23547a(cArr);
            this.f25605a.append(this.f25606b, i, i2 + i);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f25605a.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f25605a.append((char) i);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i, int i2) throws IOException {
            this.f25605a.append(charSequence, i, i2);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) throws IOException {
            Objects.requireNonNull(str);
            this.f25605a.append(str, i, i2 + i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Writer m23545a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }
}
