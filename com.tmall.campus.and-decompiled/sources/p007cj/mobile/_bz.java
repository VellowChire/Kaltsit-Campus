package p007cj.mobile;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import p007cj.mobile.adsdk.lib.doodle.C1938_a;
import p007cj.mobile.adsdk.lib.doodle.C1939_b;

/* JADX INFO: loaded from: classes.dex */
public final class _bz implements Closeable {

    /* JADX INFO: renamed from: _a */
    public final String f420_a;

    /* JADX INFO: renamed from: _b */
    public final InterfaceC1474_a f421_b;

    /* JADX INFO: renamed from: _c */
    public final boolean f422_c;

    /* JADX INFO: renamed from: _d */
    public int f423_d;

    /* JADX INFO: renamed from: _e */
    public byte[] f424_e;

    /* JADX INFO: renamed from: _f */
    public byte[] f425_f;

    /* JADX INFO: renamed from: cj.mobile._bz$_a */
    public interface InterfaceC1474_a extends Closeable {
        /* JADX INFO: renamed from: _a */
        int mo478_a();

        /* JADX INFO: renamed from: _a */
        Bitmap mo479_a(BitmapFactory.Options options);

        /* JADX INFO: renamed from: _a */
        Bitmap mo480_a(Rect rect, BitmapFactory.Options options);

        /* JADX INFO: renamed from: _a */
        void mo481_a(MediaMetadataRetriever mediaMetadataRetriever);

        /* JADX INFO: renamed from: _a */
        void mo482_a(byte[] bArr);

        /* JADX INFO: renamed from: _b */
        byte[] mo483_b();
    }

    /* JADX INFO: renamed from: cj.mobile._bz$_b */
    public static class C1475_b implements InterfaceC1474_a {

        /* JADX INFO: renamed from: _a */
        public final RandomAccessFile f426_a;

        /* JADX INFO: renamed from: _b */
        public final FileDescriptor f427_b;

        public C1475_b(File file) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, C13009t.f54750k);
            this.f426_a = randomAccessFile;
            this.f427_b = randomAccessFile.getFD();
            file.getPath();
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final int mo478_a() throws IOException {
            int iM562_a = _df.m562_a(new FileInputStream(this.f427_b));
            this.f426_a.seek(0L);
            return iM562_a;
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final Bitmap mo479_a(BitmapFactory.Options options) throws IOException {
            if (!options.inJustDecodeBounds) {
                return BitmapFactory.decodeFileDescriptor(this.f427_b, null, options);
            }
            BitmapFactory.decodeFileDescriptor(this.f427_b, null, options);
            this.f426_a.seek(0L);
            return null;
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final Bitmap mo480_a(Rect rect, BitmapFactory.Options options) {
            return BitmapRegionDecoder.newInstance(this.f427_b, false).decodeRegion(rect, options);
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final void mo481_a(MediaMetadataRetriever mediaMetadataRetriever) {
            mediaMetadataRetriever.setDataSource(this.f427_b);
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final void mo482_a(byte[] bArr) throws IOException {
            this.f426_a.readFully(bArr);
            this.f426_a.seek(0L);
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _b */
        public final byte[] mo483_b() throws Throwable {
            byte[] bArrM1071_a = _ov.m1071_a((InputStream) new FileInputStream(this.f427_b));
            this.f426_a.seek(0L);
            return bArrM1071_a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f426_a.close();
        }
    }

    public _bz(String str, InterfaceC1474_a interfaceC1474_a, boolean z) {
        this.f420_a = str;
        this.f421_b = interfaceC1474_a;
        this.f422_c = z;
    }

    /* JADX INFO: renamed from: _b */
    public final Bitmap m475_b(BitmapFactory.Options options) {
        byte[] bArr = this.f425_f;
        return bArr != null ? BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options) : this.f421_b.mo479_a(options);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX INFO: renamed from: _c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m476_c() {
        int i;
        if (this.f423_d == 0) {
            if (this.f424_e == null) {
                byte[] bArr = new byte[26];
                this.f424_e = bArr;
                byte[] bArr2 = this.f425_f;
                if (bArr2 != null) {
                    System.arraycopy(bArr2, 0, bArr, 0, 26);
                } else {
                    this.f421_b.mo482_a(bArr);
                }
            }
            byte[] bArr3 = this.f424_e;
            int iM695_a = _fz.m695_a(0, bArr3);
            int i2 = iM695_a >>> 8;
            if (i2 == 16767231) {
                i = 7;
            } else if (iM695_a == -1991225785) {
                i = (bArr3[25] & 255) >= 3 ? 8 : 9;
            } else if (i2 == 4671814) {
                i = 6;
            } else {
                int iM695_a2 = _fz.m695_a(2, bArr3);
                if (iM695_a == 1380533830 && iM695_a2 == 1464156752) {
                    int iM695_a3 = _fz.m695_a(3, bArr3);
                    byte b = bArr3[20];
                    i = iM695_a3 == 1448097880 ? (b & 2) != 0 ? 14 : (b & 16) != 0 ? 10 : 11 : (iM695_a3 == 1448097868 && (b & 8) == 0) ? 13 : 12;
                } else if ((iM695_a >>> 16) == 16973) {
                    i = 15;
                } else if (iM695_a == 440786851) {
                    i = 5;
                } else if (_fz.m695_a(1, bArr3) == 1718909296) {
                    int i3 = iM695_a2 >>> 8;
                    int i4 = iM695_a2 >>> 16;
                    i = (i3 == 6910831 || i3 == 7172148 || i4 == 20036) ? 2 : i4 == 29044 ? 3 : i4 == 13159 ? 4 : (((-16711681) & iM695_a2) == 1828742705 || i4 == 26725) ? 16 : 1;
                }
            }
            this.f423_d = i;
        }
        return this.f423_d;
    }

    /* JADX INFO: renamed from: _d */
    public final boolean m477_d() {
        if (this.f424_e == null) {
            byte[] bArr = new byte[26];
            this.f424_e = bArr;
            byte[] bArr2 = this.f425_f;
            if (bArr2 != null) {
                System.arraycopy(bArr2, 0, bArr, 0, 26);
            } else {
                this.f421_b.mo482_a(bArr);
            }
        }
        byte[] bArr3 = this.f424_e;
        int i = (bArr3[1] & 255) | ((bArr3[0] & 255) << 8);
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f421_b.close();
    }

    /* JADX INFO: renamed from: cj.mobile._bz$_c */
    public static class C1476_c implements InterfaceC1474_a {

        /* JADX INFO: renamed from: _a */
        public final InputStream f428_a;

        /* JADX INFO: renamed from: _b */
        public final String f429_b;

        /* JADX INFO: renamed from: _c */
        public final Uri f430_c;

        /* JADX INFO: renamed from: _d */
        public AssetFileDescriptor f431_d = null;

        /* JADX INFO: renamed from: _e */
        public File f432_e = null;

        /* JADX INFO: renamed from: _f */
        public RandomAccessFile f433_f = null;

        public C1476_c(String str, InputStream inputStream, Uri uri) {
            this.f429_b = str;
            this.f428_a = inputStream.markSupported() ? inputStream : new _lo(inputStream);
            this.f430_c = uri;
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final Bitmap mo479_a(BitmapFactory.Options options) throws IOException {
            if (!options.inJustDecodeBounds) {
                return BitmapFactory.decodeStream(this.f428_a, null, options);
            }
            this.f428_a.mark(Integer.MAX_VALUE);
            BitmapFactory.decodeStream(this.f428_a, null, options);
            InputStream inputStream = this.f428_a;
            if (inputStream instanceof _lo) {
                _lo _loVar = (_lo) inputStream;
                _loVar.f1807_d = 0;
                _loVar.f1808_e = -1;
                _loVar.f1809_f = 0;
            } else {
                inputStream.reset();
            }
            return null;
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final Bitmap mo480_a(Rect rect, BitmapFactory.Options options) {
            return BitmapRegionDecoder.newInstance(this.f428_a, false).decodeRegion(rect, options);
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _b */
        public final byte[] mo483_b() throws Throwable {
            this.f428_a.mark(Integer.MAX_VALUE);
            byte[] bArrM1071_a = _ov.m1071_a(this.f428_a);
            InputStream inputStream = this.f428_a;
            if (inputStream instanceof _lo) {
                _lo _loVar = (_lo) inputStream;
                _loVar.f1807_d = 0;
                _loVar.f1808_e = -1;
                _loVar.f1809_f = 0;
            } else {
                inputStream.reset();
            }
            return bArrM1071_a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            _ov.m1068_a(this.f431_d);
            _ov.m1068_a(this.f433_f);
            _ov.m1069_a(this.f432_e);
            this.f428_a.close();
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final void mo481_a(MediaMetadataRetriever mediaMetadataRetriever) throws Throwable {
            Uri uri = this.f430_c;
            if (uri != null) {
                mediaMetadataRetriever.setDataSource(_ov.f2299_a, uri);
                return;
            }
            if (!this.f429_b.startsWith("http")) {
                if (!this.f429_b.startsWith("file:///android_asset/")) {
                    throw new IllegalStateException("Not support");
                }
                AssetFileDescriptor assetFileDescriptorOpenFd = _ov.f2299_a.getAssets().openFd(this.f429_b.substring(22));
                this.f431_d = assetFileDescriptorOpenFd;
                mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor());
                return;
            }
            InputStream inputStream = this.f428_a;
            if (inputStream instanceof _lo) {
                _lo _loVar = (_lo) inputStream;
                _loVar.f1807_d = 0;
                _loVar.f1808_e = -1;
                _loVar.f1809_f = 0;
                String str = this.f429_b;
                C1938_a c1938_a = C1939_b.f2511_a;
                File fileM1172_a = C1939_b.m1172_a(inputStream, new _b0(str), false);
                this.f432_e = fileM1172_a;
                if (!fileM1172_a.exists()) {
                    throw new IOException("Download failed");
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f432_e, C13009t.f54750k);
                this.f433_f = randomAccessFile;
                mediaMetadataRetriever.setDataSource(randomAccessFile.getFD());
                return;
            }
            StringBuilder sbM779_a = _ib.m779_a("Wrong stream type: ");
            sbM779_a.append(this.f428_a.getClass());
            throw new IllegalStateException(sbM779_a.toString());
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final void mo482_a(byte[] bArr) throws IOException {
            this.f428_a.mark(Integer.MAX_VALUE);
            InputStream inputStream = this.f428_a;
            int length = bArr.length;
            int i = 0;
            do {
                int i2 = inputStream.read(bArr, i, length - i);
                if (i2 <= 0) {
                    break;
                } else {
                    i += i2;
                }
            } while (i < length);
            InputStream inputStream2 = this.f428_a;
            if (inputStream2 instanceof _lo) {
                _lo _loVar = (_lo) inputStream2;
                _loVar.f1807_d = 0;
                _loVar.f1808_e = -1;
                _loVar.f1809_f = 0;
                return;
            }
            inputStream2.reset();
        }

        @Override // p007cj.mobile._bz.InterfaceC1474_a
        /* JADX INFO: renamed from: _a */
        public final int mo478_a() throws IOException {
            this.f428_a.mark(Integer.MAX_VALUE);
            int iM562_a = _df.m562_a(this.f428_a);
            InputStream inputStream = this.f428_a;
            if (inputStream instanceof _lo) {
                _lo _loVar = (_lo) inputStream;
                _loVar.f1807_d = 0;
                _loVar.f1808_e = -1;
                _loVar.f1809_f = 0;
            } else {
                inputStream.reset();
            }
            return iM562_a;
        }
    }
}
