package com.byazt.p477kd;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.byazt.p459jg.C8515a;
import com.byazt.p459jg.C8520vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: com.byazt.kd.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, 15})
public class C8595t extends AbstractC8598y<C8520vf, C8515a> {

    /* JADX INFO: renamed from: w */
    public static final /* synthetic */ boolean f38121w = true;

    /* JADX INFO: renamed from: a */
    public final byte f38122a;

    /* JADX INFO: renamed from: dt */
    public List<C8591i> f38123dt;

    /* JADX INFO: renamed from: i */
    public List<C8591i> f38124i;

    /* JADX INFO: renamed from: t */
    public byte[] f38125t;

    /* JADX INFO: renamed from: vf */
    public final byte f38126vf;

    /* JADX INFO: renamed from: lg */
    public static final byte[] f38119lg = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: qa */
    public static final byte[] f38120qa = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    /* JADX INFO: renamed from: cz */
    public static final ThreadLocal<CRC32> f38118cz = new ThreadLocal<>();

    /* JADX INFO: renamed from: vf */
    private CRC32 m39795vf() {
        ThreadLocal<CRC32> threadLocal = f38118cz;
        CRC32 crc32 = threadLocal.get();
        if (crc32 != null) {
            return crc32;
        }
        CRC32 crc322 = new CRC32();
        threadLocal.set(crc322);
        return crc322;
    }

    public C8595t(C8520vf c8520vf, C8597w c8597w) {
        super(c8520vf);
        this.f38123dt = new ArrayList();
        this.f38124i = new ArrayList();
        this.f38126vf = c8597w.f38134h;
        this.f38122a = c8597w.f38135ju;
        int i = c8597w.f38139z * 1000;
        short s = c8597w.f38136l;
        int i2 = i / (s == 0 ? (short) 100 : s);
        this.f38144l = i2;
        if (i2 < 10) {
            this.f38144l = 100;
        }
        this.f38146y = c8597w.f38137t;
        this.f38141g = c8597w.f38138y;
        this.f38140fo = c8597w.f38133g;
        this.f38147z = c8597w.f38132fo;
    }

    /* JADX INFO: renamed from: vf */
    private int m39794vf(C8515a c8515a) throws IOException {
        int i;
        Iterator<C8591i> it = this.f38124i.iterator();
        int i2 = 33;
        while (it.hasNext()) {
            i2 += it.next().f38107dt + 12;
        }
        for (C8591i c8591i : this.f38123dt) {
            if (c8591i instanceof C8589fo) {
                i = c8591i.f38107dt + 12;
            } else if (c8591i instanceof C8594mj) {
                i = c8591i.f38107dt + 8;
            }
            i2 += i;
        }
        int length = i2 + f38120qa.length;
        c8515a.mo39020t(length);
        c8515a.m39026vf(f38119lg);
        c8515a.m39019a(13);
        int iM39024vf = c8515a.m39024vf();
        c8515a.m39021vf(C8593l.f38112vf);
        c8515a.m39019a(this.f38146y);
        c8515a.m39019a(this.f38141g);
        c8515a.m39026vf(this.f38125t);
        CRC32 crc32M39795vf = m39795vf();
        crc32M39795vf.reset();
        crc32M39795vf.update(c8515a.m39022a(), iM39024vf, 17);
        c8515a.m39019a((int) crc32M39795vf.getValue());
        for (C8591i c8591i2 : this.f38124i) {
            if (!(c8591i2 instanceof C8599z)) {
                ((C8520vf) this.f38145mj).mo39028d_();
                ((C8520vf) this.f38145mj).mo39033vf(c8591i2.f38109mj);
                ((C8520vf) this.f38145mj).mo39032vf(c8515a.m39022a(), c8515a.m39024vf(), c8591i2.f38107dt + 12);
                c8515a.m39023dt(c8591i2.f38107dt + 12);
            }
        }
        for (C8591i c8591i3 : this.f38123dt) {
            if (c8591i3 instanceof C8589fo) {
                ((C8520vf) this.f38145mj).mo39028d_();
                ((C8520vf) this.f38145mj).mo39033vf(c8591i3.f38109mj);
                ((C8520vf) this.f38145mj).mo39032vf(c8515a.m39022a(), c8515a.m39024vf(), c8591i3.f38107dt + 12);
                c8515a.m39023dt(c8591i3.f38107dt + 12);
            } else if (c8591i3 instanceof C8594mj) {
                c8515a.m39019a(c8591i3.f38107dt - 4);
                int iM39024vf2 = c8515a.m39024vf();
                c8515a.m39021vf(C8589fo.f38066vf);
                ((C8520vf) this.f38145mj).mo39028d_();
                ((C8520vf) this.f38145mj).mo39033vf(c8591i3.f38109mj + 12);
                ((C8520vf) this.f38145mj).mo39032vf(c8515a.m39022a(), c8515a.m39024vf(), c8591i3.f38107dt - 4);
                c8515a.m39023dt(c8591i3.f38107dt - 4);
                crc32M39795vf.reset();
                crc32M39795vf.update(c8515a.m39022a(), iM39024vf2, c8591i3.f38107dt);
                c8515a.m39019a((int) crc32M39795vf.getValue());
            }
        }
        c8515a.m39026vf(f38120qa);
        return length;
    }

    @Override // com.byazt.p477kd.AbstractC8598y
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public Bitmap mo39793vf(Canvas canvas, Paint paint, int i, Bitmap bitmap, C8515a c8515a) {
        Bitmap bitmapDecodeByteArray;
        try {
            int iM39794vf = m39794vf(c8515a);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inMutable = true;
            options.inBitmap = bitmap;
            byte[] bArrM39022a = c8515a.m39022a();
            try {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM39022a, 0, iM39794vf, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i;
                options2.inMutable = true;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM39022a, 0, iM39794vf, options2);
            }
            if (!f38121w && bitmapDecodeByteArray == null) {
                throw new AssertionError();
            }
            Rect rect = this.f38143ju;
            rect.left = 0;
            rect.top = 0;
            rect.right = bitmapDecodeByteArray.getWidth();
            this.f38143ju.bottom = bitmapDecodeByteArray.getHeight();
            Rect rect2 = this.f38142h;
            int i2 = this.f38140fo;
            float f = i;
            rect2.left = (int) (i2 / f);
            rect2.top = (int) (this.f38147z / f);
            rect2.right = (int) ((i2 / f) + bitmapDecodeByteArray.getWidth());
            this.f38142h.bottom = (int) ((this.f38147z / f) + bitmapDecodeByteArray.getHeight());
            canvas.drawBitmap(bitmapDecodeByteArray, this.f38143ju, this.f38142h, paint);
            return bitmapDecodeByteArray;
        } catch (IOException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }
}
