package org.extra.relinker.elf;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: org.extra.relinker.elf.i */
/* JADX INFO: loaded from: classes8.dex */
public class C25665i implements Closeable {

    /* JADX INFO: renamed from: a */
    public final int f78517a = 1179403647;

    /* JADX INFO: renamed from: b */
    public final FileChannel f78518b;

    public C25665i(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f78518b = new FileInputStream(file).getChannel();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC25660d m86670a() throws IOException {
        this.f78518b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m86677e(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sM86671a = m86671a(byteBufferAllocate, 4L);
        boolean z = m86671a(byteBufferAllocate, 5L) == 2;
        if (sM86671a == 1) {
            return new C25663g(z, this);
        }
        if (sM86671a == 2) {
            return new C25664h(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    /* JADX INFO: renamed from: b */
    public List m86674b() throws IOException {
        long j;
        AbstractC25659c abstractC25659cMo86666a;
        this.f78518b.position(0L);
        ArrayList arrayList = new ArrayList();
        AbstractC25660d abstractC25660dM86670a = m86670a();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC25660dM86670a.f78501a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = abstractC25660dM86670a.f78506f;
        int i = 0;
        if (j2 == 65535) {
            j2 = abstractC25660dM86670a.mo86668a(0).f78514a;
        }
        long j3 = 0;
        while (true) {
            if (j3 >= j2) {
                j = 0;
                break;
            }
            AbstractC25661e abstractC25661eMo86667a = abstractC25660dM86670a.mo86667a(j3);
            if (abstractC25661eMo86667a.f78510a == 2) {
                j = abstractC25661eMo86667a.f78511b;
                break;
            }
            j3++;
        }
        if (j == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j4 = 0;
        do {
            abstractC25659cMo86666a = abstractC25660dM86670a.mo86666a(j, i);
            long j5 = abstractC25659cMo86666a.f78499a;
            if (j5 == 1) {
                arrayList2.add(Long.valueOf(abstractC25659cMo86666a.f78500b));
            } else if (j5 == 5) {
                j4 = abstractC25659cMo86666a.f78500b;
            }
            i++;
        } while (abstractC25659cMo86666a.f78499a != 0);
        if (j4 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jM86669a = m86669a(abstractC25660dM86670a, j2, j4);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(m86676d(byteBufferAllocate, ((Long) it.next()).longValue() + jM86669a));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public long m86675c(ByteBuffer byteBuffer, long j) throws IOException {
        m86672a(byteBuffer, j, 8);
        return byteBuffer.getLong();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f78518b.close();
    }

    /* JADX INFO: renamed from: d */
    public String m86676d(ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sM86671a = m86671a(byteBuffer, j);
            if (sM86671a == 0) {
                return sb.toString();
            }
            sb.append((char) sM86671a);
            j = j2;
        }
    }

    /* JADX INFO: renamed from: e */
    public long m86677e(ByteBuffer byteBuffer, long j) throws IOException {
        m86672a(byteBuffer, j, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    /* JADX INFO: renamed from: a */
    public final long m86669a(AbstractC25660d abstractC25660d, long j, long j2) {
        for (long j3 = 0; j3 < j; j3++) {
            AbstractC25661e abstractC25661eMo86667a = abstractC25660d.mo86667a(j3);
            if (abstractC25661eMo86667a.f78510a == 1) {
                long j4 = abstractC25661eMo86667a.f78512c;
                if (j4 <= j2 && j2 <= abstractC25661eMo86667a.f78513d + j4) {
                    return (j2 - j4) + abstractC25661eMo86667a.f78511b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    /* JADX INFO: renamed from: a */
    public short m86671a(ByteBuffer byteBuffer, long j) throws IOException {
        m86672a(byteBuffer, j, 1);
        return (short) (byteBuffer.get() & 255);
    }

    /* JADX INFO: renamed from: a */
    public void m86672a(ByteBuffer byteBuffer, long j, int i) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.f78518b.read(byteBuffer, j + j2);
            if (i2 == -1) {
                throw new EOFException();
            }
            j2 += (long) i2;
        }
        byteBuffer.position(0);
    }

    /* JADX INFO: renamed from: b */
    public int m86673b(ByteBuffer byteBuffer, long j) throws IOException {
        m86672a(byteBuffer, j, 2);
        return byteBuffer.getShort() & 65535;
    }
}
