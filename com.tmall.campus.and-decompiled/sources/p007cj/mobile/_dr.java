package p007cj.mobile;

import com.kuaishou.weapon.p887p0.C13009t;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import p007cj.mobile._fs.CallableC1537_c;
import p007cj.mobile.utils.videocache.file.FileCache;

/* JADX INFO: loaded from: classes.dex */
public final class _dr implements _az {

    /* JADX INFO: renamed from: _a */
    public final _cc f751_a;

    /* JADX INFO: renamed from: _b */
    public File f752_b;

    /* JADX INFO: renamed from: _c */
    public RandomAccessFile f753_c;

    public _dr(File file, _cc _ccVar) throws _i0 {
        File file2;
        try {
            if (_ccVar == null) {
                throw new NullPointerException();
            }
            this.f751_a = _ccVar;
            _dt.m586_a(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + FileCache.TEMP_POSTFIX);
            }
            this.f752_b = file2;
            this.f753_c = new RandomAccessFile(this.f752_b, zExists ? C13009t.f54750k : "rw");
        } catch (IOException e) {
            throw new _i0("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // p007cj.mobile._az
    /* JADX INFO: renamed from: _a */
    public final synchronized int mo430_a(byte[] bArr, long j) {
        try {
            this.f753_c.seek(j);
        } catch (IOException e) {
            throw new _i0(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", 8192, Long.valueOf(j), Long.valueOf(available()), Integer.valueOf(bArr.length)), e);
        }
        return this.f753_c.read(bArr, 0, 8192);
    }

    @Override // p007cj.mobile._az
    /* JADX INFO: renamed from: _a */
    public final synchronized void mo431_a() {
        if (mo433_b()) {
            return;
        }
        close();
        File file = new File(this.f752_b.getParentFile(), this.f752_b.getName().substring(0, this.f752_b.getName().length() - 9));
        if (!this.f752_b.renameTo(file)) {
            StringBuilder sbM779_a = _ib.m779_a("Error renaming file ");
            sbM779_a.append(this.f752_b);
            sbM779_a.append(" to ");
            sbM779_a.append(file);
            sbM779_a.append(" for completion!");
            throw new _i0(sbM779_a.toString());
        }
        this.f752_b = file;
        try {
            this.f753_c = new RandomAccessFile(this.f752_b, C13009t.f54750k);
            _cc _ccVar = this.f751_a;
            File file2 = this.f752_b;
            _fs _fsVar = (_fs) _ccVar;
            _fsVar.getClass();
            _fs.f1038_a.submit(_fsVar.new CallableC1537_c(file2));
        } catch (IOException e) {
            StringBuilder sbM779_a2 = _ib.m779_a("Error opening ");
            sbM779_a2.append(this.f752_b);
            sbM779_a2.append(" as disc cache");
            throw new _i0(sbM779_a2.toString(), e);
        }
    }

    @Override // p007cj.mobile._az
    /* JADX INFO: renamed from: _a */
    public final synchronized void mo432_a(int i, byte[] bArr) {
        try {
            if (mo433_b()) {
                throw new _i0("Error append cache: cache file " + this.f752_b + " is completed!");
            }
            this.f753_c.seek(available());
            this.f753_c.write(bArr, 0, i);
        } catch (IOException e) {
            throw new _i0(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.f753_c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // p007cj.mobile._az
    /* JADX INFO: renamed from: _b */
    public final synchronized boolean mo433_b() {
        return !this.f752_b.getName().endsWith(FileCache.TEMP_POSTFIX);
    }

    @Override // p007cj.mobile._az
    public final synchronized long available() {
        try {
        } catch (IOException e) {
            StringBuilder sbM779_a = _ib.m779_a("Error reading length of file ");
            sbM779_a.append(this.f752_b);
            throw new _i0(sbM779_a.toString(), e);
        }
        return (int) this.f753_c.length();
    }

    @Override // p007cj.mobile._az
    public final synchronized void close() {
        try {
            this.f753_c.close();
            _cc _ccVar = this.f751_a;
            File file = this.f752_b;
            _fs _fsVar = (_fs) _ccVar;
            _fsVar.getClass();
            _fs.f1038_a.submit(_fsVar.new CallableC1537_c(file));
        } catch (IOException e) {
            StringBuilder sbM779_a = _ib.m779_a("Error closing file ");
            sbM779_a.append(this.f752_b);
            throw new _i0(sbM779_a.toString(), e);
        }
    }
}
