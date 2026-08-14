package com.xiaomi.push.service;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24201bk;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.service.bf */
/* JADX INFO: loaded from: classes8.dex */
public class C24472bf {

    /* JADX INFO: renamed from: d */
    public int f78029d = -666;

    /* JADX INFO: renamed from: a */
    public byte[] f78026a = new byte[256];

    /* JADX INFO: renamed from: c */
    public int f78028c = 0;

    /* JADX INFO: renamed from: b */
    public int f78027b = 0;

    /* JADX INFO: renamed from: a */
    public static int m86163a(byte b) {
        return b >= 0 ? b : b + 256;
    }

    /* JADX INFO: renamed from: a */
    public static void m86164a(byte[] bArr, int i, int i2) {
        byte b = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m86165a(String str, String str2) {
        byte[] bArrM84183a = C24201bk.m84183a(str);
        byte[] bytes = str2.getBytes();
        byte[] bArr = new byte[bArrM84183a.length + 1 + bytes.length];
        for (int i = 0; i < bArrM84183a.length; i++) {
            bArr[i] = bArrM84183a[i];
        }
        bArr[bArrM84183a.length] = 95;
        for (int i2 = 0; i2 < bytes.length; i2++) {
            bArr[bArrM84183a.length + 1 + i2] = bytes[i2];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m86166a(byte[] bArr, String str) {
        return m86167a(bArr, C24201bk.m84183a(str));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m86167a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr2.length];
        C24472bf c24472bf = new C24472bf();
        c24472bf.m86172a(bArr);
        c24472bf.m86170a();
        for (int i = 0; i < bArr2.length; i++) {
            bArr3[i] = (byte) (bArr2[i] ^ c24472bf.m86169a());
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m86168a(byte[] bArr, byte[] bArr2, boolean z, int i, int i2) {
        byte[] bArr3;
        int i3;
        if (i < 0 || i > bArr2.length || i + i2 > bArr2.length) {
            throw new IllegalArgumentException("start = " + i + " len = " + i2);
        }
        if (z) {
            bArr3 = bArr2;
            i3 = i;
        } else {
            bArr3 = new byte[i2];
            i3 = 0;
        }
        C24472bf c24472bf = new C24472bf();
        c24472bf.m86172a(bArr);
        c24472bf.m86170a();
        for (int i4 = 0; i4 < i2; i4++) {
            bArr3[i3 + i4] = (byte) (bArr2[i + i4] ^ c24472bf.m86169a());
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public byte m86169a() {
        int i = (this.f78027b + 1) % 256;
        this.f78027b = i;
        int iM86163a = (this.f78028c + m86163a(this.f78026a[i])) % 256;
        this.f78028c = iM86163a;
        m86164a(this.f78026a, this.f78027b, iM86163a);
        byte[] bArr = this.f78026a;
        return bArr[(m86163a(bArr[this.f78027b]) + m86163a(this.f78026a[this.f78028c])) % 256];
    }

    /* JADX INFO: renamed from: a */
    public final void m86170a() {
        this.f78028c = 0;
        this.f78027b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m86171a(int i, byte[] bArr, boolean z) {
        int length = bArr.length;
        for (int i2 = 0; i2 < 256; i2++) {
            this.f78026a[i2] = (byte) i2;
        }
        this.f78028c = 0;
        this.f78027b = 0;
        while (true) {
            int i3 = this.f78027b;
            if (i3 >= i) {
                break;
            }
            int iM86163a = ((this.f78028c + m86163a(this.f78026a[i3])) + m86163a(bArr[this.f78027b % length])) % 256;
            this.f78028c = iM86163a;
            m86164a(this.f78026a, this.f78027b, iM86163a);
            this.f78027b++;
        }
        if (i != 256) {
            this.f78029d = ((this.f78028c + m86163a(this.f78026a[i])) + m86163a(bArr[i % length])) % 256;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("S_");
            int i4 = i - 1;
            sb.append(i4);
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            for (int i5 = 0; i5 <= i; i5++) {
                sb.append(TextNode.PADDING_TEXT);
                sb.append(m86163a(this.f78026a[i5]));
            }
            sb.append("   j_");
            sb.append(i4);
            sb.append("=");
            sb.append(this.f78028c);
            sb.append("   j_");
            sb.append(i);
            sb.append("=");
            sb.append(this.f78029d);
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i4);
            sb.append("]=");
            sb.append(m86163a(this.f78026a[this.f78028c]));
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i);
            sb.append("]=");
            sb.append(m86163a(this.f78026a[this.f78029d]));
            if (this.f78026a[1] != 0) {
                sb.append("   S[1]!=0");
            }
            AbstractC24090b.m83710a(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m86172a(byte[] bArr) {
        m86171a(256, bArr, false);
    }
}
