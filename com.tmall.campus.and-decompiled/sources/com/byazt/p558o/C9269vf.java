package com.byazt.p558o;

import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.byazt.o.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1293, 16})
public class C9269vf implements InterfaceC9267a {

    /* JADX INFO: renamed from: vf */
    public final RandomAccessFile f41168vf;

    public C9269vf(File file) throws FileNotFoundException {
        this.f41168vf = new RandomAccessFile(file, C13009t.f54750k);
    }

    @Override // com.byazt.p558o.InterfaceC9267a
    /* JADX INFO: renamed from: vf */
    public long mo43774vf() throws IOException {
        return this.f41168vf.length();
    }

    @Override // com.byazt.p558o.InterfaceC9267a
    /* JADX INFO: renamed from: vf */
    public int mo43773vf(byte[] bArr, int i, int i2) throws IOException {
        return this.f41168vf.read(bArr, i, i2);
    }

    @Override // com.byazt.p558o.InterfaceC9267a
    /* JADX INFO: renamed from: vf */
    public void mo43775vf(long j, long j2) throws IOException {
        this.f41168vf.seek(j);
    }

    @Override // com.byazt.p558o.InterfaceC9267a
    /* JADX INFO: renamed from: a */
    public void mo43772a() throws IOException {
        this.f41168vf.close();
    }
}
