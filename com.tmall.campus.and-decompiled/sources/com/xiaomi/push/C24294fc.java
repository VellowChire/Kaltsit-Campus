package com.xiaomi.push;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.C24472bf;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: renamed from: com.xiaomi.push.fc */
/* JADX INFO: loaded from: classes8.dex */
public class C24294fc {

    /* JADX INFO: renamed from: a */
    public C24299fh f76631a;

    /* JADX INFO: renamed from: a */
    public InputStream f76632a;

    /* JADX INFO: renamed from: a */
    public volatile boolean f76635a;

    /* JADX INFO: renamed from: a */
    public byte[] f76636a;

    /* JADX INFO: renamed from: a */
    public ByteBuffer f76633a = ByteBuffer.allocate(2048);

    /* JADX INFO: renamed from: b */
    public ByteBuffer f76637b = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: a */
    public Adler32 f76634a = new Adler32();

    /* JADX INFO: renamed from: a */
    public C24297ff f76630a = new C24297ff();

    public C24294fc(InputStream inputStream, C24299fh c24299fh) {
        this.f76632a = new BufferedInputStream(inputStream);
        this.f76631a = c24299fh;
    }

    /* JADX INFO: renamed from: a */
    public C24292fa m84843a() throws IOException {
        int iPosition;
        try {
            ByteBuffer byteBufferM84844a = m84844a();
            iPosition = byteBufferM84844a.position();
            try {
                byteBufferM84844a.flip();
                byteBufferM84844a.position(8);
                C24292fa c24298fg = iPosition == 8 ? new C24298fg() : C24292fa.m84818a(byteBufferM84844a.slice());
                AbstractC24090b.m83717c("[Slim] Read {cmd=" + c24298fg.m84821a() + ";chid=" + c24298fg.m84820a() + ";len=" + iPosition + C3781i.f5608d);
                return c24298fg;
            } catch (IOException e) {
                e = e;
                if (iPosition == 0) {
                    iPosition = this.f76633a.position();
                }
                StringBuilder sb = new StringBuilder();
                sb.append("[Slim] read Blob [");
                byte[] bArrArray = this.f76633a.array();
                if (iPosition > 128) {
                    iPosition = 128;
                }
                sb.append(C24170ag.m84022a(bArrArray, 0, iPosition));
                sb.append("] Err:");
                sb.append(e.getMessage());
                AbstractC24090b.m83710a(sb.toString());
                throw e;
            }
        } catch (IOException e2) {
            e = e2;
            iPosition = 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ByteBuffer m84844a() throws IOException {
        ByteBuffer byteBufferAllocate;
        int i;
        this.f76633a.clear();
        m84846a(this.f76633a, 8);
        short s = this.f76633a.getShort(0);
        short s2 = this.f76633a.getShort(2);
        if (s != -15618 || s2 != 5) {
            throw new IOException("Malformed Input");
        }
        int i2 = this.f76633a.getInt(4);
        int iPosition = this.f76633a.position();
        if (i2 > 32768) {
            throw new IOException("Blob size too large");
        }
        if (i2 + 4 <= this.f76633a.remaining()) {
            if (this.f76633a.capacity() > 4096 && i2 < 2048) {
                byteBufferAllocate = ByteBuffer.allocate(2048);
                byteBufferAllocate.put(this.f76633a.array(), 0, this.f76633a.arrayOffset() + this.f76633a.position());
            }
            m84846a(this.f76633a, i2);
            this.f76637b.clear();
            m84846a(this.f76637b, 4);
            this.f76637b.position(0);
            i = this.f76637b.getInt();
            this.f76634a.reset();
            this.f76634a.update(this.f76633a.array(), 0, this.f76633a.position());
            if (i != ((int) this.f76634a.getValue())) {
                byte[] bArr = this.f76636a;
                if (bArr != null) {
                    C24472bf.m86168a(bArr, this.f76633a.array(), true, iPosition, i2);
                }
                return this.f76633a;
            }
            AbstractC24090b.m83710a("CRC = " + ((int) this.f76634a.getValue()) + " and " + i);
            throw new IOException("Corrupted Blob bad CRC");
        }
        byteBufferAllocate = ByteBuffer.allocate(i2 + 2048);
        byteBufferAllocate.put(this.f76633a.array(), 0, this.f76633a.arrayOffset() + this.f76633a.position());
        this.f76633a = byteBufferAllocate;
        m84846a(this.f76633a, i2);
        this.f76637b.clear();
        m84846a(this.f76637b, 4);
        this.f76637b.position(0);
        i = this.f76637b.getInt();
        this.f76634a.reset();
        this.f76634a.update(this.f76633a.array(), 0, this.f76633a.position());
        if (i != ((int) this.f76634a.getValue())) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84845a() throws IOException {
        try {
            m84848c();
        } catch (IOException e) {
            if (!this.f76635a) {
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84846a(ByteBuffer byteBuffer, int i) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i2 = this.f76632a.read(byteBuffer.array(), iPosition, i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i -= i2;
            iPosition += i2;
        } while (i > 0);
        byteBuffer.position(iPosition);
    }

    /* JADX INFO: renamed from: b */
    public void m84847b() {
        this.f76635a = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m84848c() throws IOException {
        String string;
        StringBuilder sb;
        boolean z = false;
        this.f76635a = false;
        C24292fa c24292faM84843a = m84843a();
        if ("CONN".equals(c24292faM84843a.m84821a())) {
            du$f du_fM84589a = du$f.m84589a(c24292faM84843a.m84831a());
            if (du_fM84589a.m84594a()) {
                this.f76631a.m84901a(du_fM84589a.m84593a());
                z = true;
            }
            if (du_fM84589a.m84598c()) {
                du$b du_bM84590a = du_fM84589a.m84590a();
                C24292fa c24292fa = new C24292fa();
                c24292fa.m84827a("SYNC", "CONF");
                c24292fa.m84829a(du_bM84590a.m84675a(), (String) null);
                this.f76631a.m84869a(c24292fa);
            }
            AbstractC24090b.m83710a("[Slim] CONN: host = " + du_fM84589a.m84596b());
            if (z) {
                this.f76636a = this.f76631a.m84876a();
                while (!this.f76635a) {
                    C24292fa c24292faM84843a2 = m84843a();
                    this.f76631a.m84911c();
                    short sM84823a = c24292faM84843a2.m84823a();
                    if (sM84823a != 1) {
                        if (sM84823a != 2) {
                            if (sM84823a != 3) {
                                string = "[Slim] unknow blob type " + ((int) c24292faM84843a2.m84823a());
                            } else {
                                try {
                                    this.f76631a.m84878b(this.f76630a.m84864a(c24292faM84843a2.m84831a(), this.f76631a));
                                } catch (Exception e) {
                                    e = e;
                                    sb = new StringBuilder();
                                    sb.append("[Slim] Parse packet from Blob chid=");
                                    sb.append(c24292faM84843a2.m84820a());
                                    sb.append("; Id=");
                                    sb.append(c24292faM84843a2.m84839e());
                                    sb.append(" failure:");
                                    sb.append(e.getMessage());
                                    string = sb.toString();
                                    AbstractC24090b.m83710a(string);
                                }
                            }
                        } else if ("SECMSG".equals(c24292faM84843a2.m84821a()) && ((c24292faM84843a2.m84820a() == 2 || c24292faM84843a2.m84820a() == 3) && TextUtils.isEmpty(c24292faM84843a2.m84834b()))) {
                            try {
                                this.f76631a.m84878b(this.f76630a.m84864a(c24292faM84843a2.m84832a(C24462aw.m86124a().m86126a(Integer.valueOf(c24292faM84843a2.m84820a()).toString(), c24292faM84843a2.m84841g()).f77964h), this.f76631a));
                            } catch (Exception e2) {
                                e = e2;
                                sb = new StringBuilder();
                                sb.append("[Slim] Parse packet from Blob chid=");
                                sb.append(c24292faM84843a2.m84820a());
                                sb.append("; Id=");
                                sb.append(c24292faM84843a2.m84839e());
                                sb.append(" failure:");
                                sb.append(e.getMessage());
                                string = sb.toString();
                                AbstractC24090b.m83710a(string);
                            }
                        }
                        AbstractC24090b.m83710a(string);
                    }
                    this.f76631a.m84869a(c24292faM84843a2);
                }
                return;
            }
        }
        AbstractC24090b.m83710a("[Slim] Invalid CONN");
        throw new IOException("Invalid Connection");
    }
}
