package com.smartdigimkt.p1300c;

import com.anythink.core.common.p120g.C4598c;
import com.smartdigimkt.p1398r3.AbstractC18803d;
import com.smartdigimkt.p1398r3.C18802c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C17576n extends AbstractC18803d {

    /* JADX INFO: renamed from: d */
    public final File f65209d;

    /* JADX INFO: renamed from: e */
    public C17578p f65210e;

    /* JADX INFO: renamed from: f */
    public final C17579q f65211f;

    public C17576n(String str, File file, C17579q c17579q) {
        super(str);
        this.f65209d = file;
        this.f65211f = c17579q;
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final boolean mo76546a(InputStream inputStream) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.f65209d.getAbsolutePath());
            byte[] bArr = new byte[1048576];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    return true;
                }
                fileOutputStream.write(bArr, 0, i);
                fileOutputStream.flush();
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76544a(C18802c c18802c) {
        C19202e.m78157a().m78161a(c18802c, 2);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76543a() {
        C17578p c17578p = this.f65210e;
        if (c17578p != null) {
            File file = this.f65209d;
            C17579q c17579q = this.f65211f;
            Objects.toString(file);
            if (file == null || c17579q == null) {
                return;
            }
            if (file.exists() && c17579q.f65220e == file.length() && c17579q.f65218c.equals(AbstractC17572j.m76525a(file.getAbsolutePath()))) {
                try {
                    file.renameTo(new File(file.getAbsolutePath().replace(".tmp", ".jar")));
                    c17578p.f65215b.m76548a(c17579q);
                    JSONObject jSONObject = c17579q.f65223h;
                    String string = jSONObject != null ? jSONObject.toString() : "";
                    String.valueOf(C4598c.f12292a);
                    AbstractC19029h.m77936a("2", "", string, "1", "", c17578p.f65214a);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            file.exists();
            c17579q.f65218c.equals(AbstractC17572j.m76525a(file.getAbsolutePath()));
            file.length();
            c17578p.f65215b.m76548a((C17579q) null);
            JSONObject jSONObject2 = c17579q.f65223h;
            String string2 = jSONObject2 != null ? jSONObject2.toString() : "";
            StringBuilder sb = new StringBuilder("file.exists():");
            sb.append(file.exists());
            sb.append(",md5Check:");
            sb.append(c17579q.f65218c.equals(AbstractC17572j.m76525a(file.getAbsolutePath())));
            sb.append(",fileLength:");
            sb.append(c17579q.f65220e == file.length());
            String string3 = sb.toString();
            String.valueOf(C4598c.f12292a);
            AbstractC19029h.m77936a("2", "", string2, "2", string3, c17578p.f65214a);
        }
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76545a(String str) {
        String string;
        C17578p c17578p = this.f65210e;
        if (c17578p != null) {
            File file = this.f65209d;
            C17579q c17579q = this.f65211f;
            Objects.toString(file);
            if (file == null || c17579q == null) {
                return;
            }
            try {
                if (file.exists()) {
                    file.delete();
                }
                c17578p.f65215b.m76548a((C17579q) null);
                JSONObject jSONObject = c17579q.f65223h;
                if (jSONObject != null) {
                    string = jSONObject.toString();
                } else {
                    string = "";
                }
                String str2 = string;
                String.valueOf(C4598c.f12292a);
                AbstractC19029h.m77936a("2", "", str2, "2", str, c17578p.f65214a);
            } catch (Throwable unused) {
            }
        }
    }
}
