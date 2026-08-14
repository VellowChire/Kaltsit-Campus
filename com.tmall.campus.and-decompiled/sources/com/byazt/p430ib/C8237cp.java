package com.byazt.p430ib;

import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.text.Typography;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.ib.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 193})
public final class C8237cp extends AbstractC8259td {

    /* JADX INFO: renamed from: fo */
    public final C8253ot f35985fo;

    /* JADX INFO: renamed from: g */
    public final C8749w f35986g;

    /* JADX INFO: renamed from: ju */
    public long f35987ju = -1;

    /* JADX INFO: renamed from: l */
    public final List<a> f35988l;

    /* JADX INFO: renamed from: z */
    public final C8253ot f35989z;

    /* JADX INFO: renamed from: vf */
    public static final C8253ot f35982vf = C8253ot.m37523vf("multipart/mixed");

    /* JADX INFO: renamed from: a */
    public static final C8253ot f35977a = C8253ot.m37523vf("multipart/alternative");

    /* JADX INFO: renamed from: t */
    public static final C8253ot f35981t = C8253ot.m37523vf("multipart/digest");

    /* JADX INFO: renamed from: dt */
    public static final C8253ot f35978dt = C8253ot.m37523vf("multipart/parallel");

    /* JADX INFO: renamed from: i */
    public static final C8253ot f35979i = C8253ot.m37523vf("multipart/form-data");

    /* JADX INFO: renamed from: w */
    public static final byte[] f35983w = {58, 32};

    /* JADX INFO: renamed from: mj */
    public static final byte[] f35980mj = {13, 10};

    /* JADX INFO: renamed from: y */
    public static final byte[] f35984y = {45, 45};

    public C8237cp(C8749w c8749w, C8253ot c8253ot, List<a> list) {
        this.f35986g = c8749w;
        this.f35985fo = c8253ot;
        this.f35989z = C8253ot.m37523vf(c8253ot + "; boundary=" + c8749w.mo40526vf());
        this.f35988l = C9649t.m46153vf(list);
    }

    @Override // com.byazt.p430ib.AbstractC8259td
    /* JADX INFO: renamed from: vf */
    public C8253ot mo37388vf() {
        return this.f35989z;
    }

    @Override // com.byazt.p430ib.AbstractC8259td
    /* JADX INFO: renamed from: a */
    public long mo37387a() throws IOException {
        long j = this.f35987ju;
        if (j != -1) {
            return j;
        }
        long jM37385vf = m37385vf((InterfaceC8734dt) null, true);
        this.f35987ju = jM37385vf;
        return jM37385vf;
    }

    @Override // com.byazt.p430ib.AbstractC8259td
    /* JADX INFO: renamed from: vf */
    public void mo37389vf(InterfaceC8734dt interfaceC8734dt) throws IOException {
        m37385vf(interfaceC8734dt, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private long m37385vf(InterfaceC8734dt interfaceC8734dt, boolean z) throws IOException {
        C8746t c8746t;
        if (z) {
            interfaceC8734dt = new C8746t();
            c8746t = interfaceC8734dt;
        } else {
            c8746t = 0;
        }
        int size = this.f35988l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            a aVar = this.f35988l.get(i);
            C8246jq c8246jq = aVar.f35991vf;
            AbstractC8259td abstractC8259td = aVar.f35990a;
            interfaceC8734dt.mo40538t(f35984y);
            interfaceC8734dt.mo40532a(this.f35986g);
            interfaceC8734dt.mo40538t(f35980mj);
            if (c8246jq != null) {
                int iM37455vf = c8246jq.m37455vf();
                for (int i2 = 0; i2 < iM37455vf; i2++) {
                    interfaceC8734dt.mo40533a(c8246jq.m37456vf(i2)).mo40538t(f35983w).mo40533a(c8246jq.m37452a(i2)).mo40538t(f35980mj);
                }
            }
            C8253ot c8253otMo37388vf = abstractC8259td.mo37388vf();
            if (c8253otMo37388vf != null) {
                interfaceC8734dt.mo40533a("Content-Type: ").mo40533a(c8253otMo37388vf.toString()).mo40538t(f35980mj);
            }
            long jMo37387a = abstractC8259td.mo37387a();
            if (jMo37387a != -1) {
                interfaceC8734dt.mo40533a("Content-Length: ").mo40535l(jMo37387a).mo40538t(f35980mj);
            } else if (z) {
                c8746t.m40616jq();
                return -1L;
            }
            byte[] bArr = f35980mj;
            interfaceC8734dt.mo40538t(bArr);
            if (z) {
                j += jMo37387a;
            } else {
                abstractC8259td.mo37389vf(interfaceC8734dt);
            }
            interfaceC8734dt.mo40538t(bArr);
        }
        byte[] bArr2 = f35984y;
        interfaceC8734dt.mo40538t(bArr2);
        interfaceC8734dt.mo40532a(this.f35986g);
        interfaceC8734dt.mo40538t(bArr2);
        interfaceC8734dt.mo40538t(f35980mj);
        if (!z) {
            return j;
        }
        long jM40604a = j + c8746t.m40604a();
        c8746t.m40616jq();
        return jM40604a;
    }

    /* JADX INFO: renamed from: vf */
    public static StringBuilder m37386vf(StringBuilder sb, String str) {
        sb.append(Typography.quote);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append(Typography.quote);
        return sb;
    }

    /* JADX INFO: renamed from: com.byazt.ib.cp$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 697})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC8259td f35990a;

        /* JADX INFO: renamed from: vf */
        public final C8246jq f35991vf;

        /* JADX INFO: renamed from: vf */
        public static a m37390vf(C8246jq c8246jq, AbstractC8259td abstractC8259td) {
            if (abstractC8259td == null) {
                throw new NullPointerException("body == null");
            }
            if (c8246jq != null && c8246jq.m37457vf("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (c8246jq != null && c8246jq.m37457vf(Constants.Protocol.CONTENT_LENGTH) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new a(c8246jq, abstractC8259td);
        }

        /* JADX INFO: renamed from: vf */
        public static a m37391vf(String str, String str2, AbstractC8259td abstractC8259td) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            C8237cp.m37386vf(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                C8237cp.m37386vf(sb, str2);
            }
            return m37390vf(C8246jq.m37449vf("Content-Disposition", sb.toString()), abstractC8259td);
        }

        private a(C8246jq c8246jq, AbstractC8259td abstractC8259td) {
            this.f35991vf = c8246jq;
            this.f35990a = abstractC8259td;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ib.cp$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1048})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public C8253ot f35992a;

        /* JADX INFO: renamed from: t */
        public final List<a> f35993t;

        /* JADX INFO: renamed from: vf */
        public final C8749w f35994vf;

        public vf() {
            this(UUID.randomUUID().toString());
        }

        public vf(String str) {
            this.f35992a = C8237cp.f35982vf;
            this.f35993t = new ArrayList();
            this.f35994vf = C8749w.m40648vf(str);
        }

        /* JADX INFO: renamed from: vf */
        public vf m37393vf(C8253ot c8253ot) {
            if (c8253ot == null) {
                throw new NullPointerException("type == null");
            }
            if (!c8253ot.m37526vf().equals("multipart")) {
                throw new IllegalArgumentException("multipart != ".concat(String.valueOf(c8253ot)));
            }
            this.f35992a = c8253ot;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37394vf(String str, String str2, AbstractC8259td abstractC8259td) {
            return m37392vf(a.m37391vf(str, str2, abstractC8259td));
        }

        /* JADX INFO: renamed from: vf */
        public vf m37392vf(a aVar) {
            if (aVar == null) {
                throw new NullPointerException("part == null");
            }
            this.f35993t.add(aVar);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8237cp m37395vf() {
            if (this.f35993t.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C8237cp(this.f35994vf, this.f35992a, this.f35993t);
        }
    }
}
