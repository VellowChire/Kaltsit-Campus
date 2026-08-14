package com.anythink.core.common.res.p184a;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5094d;
import com.anythink.core.common.res.C5095e;
import com.anythink.core.common.res.image.AbstractC5097b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.res.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5088b extends AbstractC5097b {

    /* JADX INFO: renamed from: a */
    C5095e f16903a;

    /* JADX INFO: renamed from: b */
    a f16904b;

    /* JADX INFO: renamed from: c */
    String f16905c;

    /* JADX INFO: renamed from: com.anythink.core.common.res.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13494a();

        /* JADX INFO: renamed from: a */
        void mo13495a(C5095e c5095e, String str);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo7220a() {
        return null;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: b */
    public final void mo7225b() {
    }

    public C5088b(C5095e c5095e) {
        super(c5095e.f16987h);
        this.f16903a = c5095e;
        this.f16905c = C5094d.m13569a(C4569s.m8182b().m8317g()).m13583b(c5095e.f16986g, C5200n.m14597a(c5095e.f16987h));
    }

    /* JADX INFO: renamed from: a */
    private void m13498a(a aVar) {
        this.f16904b = aVar;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final boolean mo7224a(InputStream inputStream) {
        if (TextUtils.isEmpty(this.f16905c)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            String strM13579a = C5094d.m13569a(C4569s.m8182b().m8317g()).m13579a(this.f16903a.f16986g);
            if (TextUtils.isEmpty(strM13579a)) {
                return false;
            }
            File file = new File(strM13579a);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(this.f16905c);
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            th.printStackTrace();
            if (fileOutputStream == null) {
                return false;
            }
            try {
                fileOutputStream.close();
                return false;
            } catch (Throwable th4) {
                th4.printStackTrace();
                return false;
            }
        } catch (Throwable th5) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
            }
            throw th5;
        }
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7222a(AbstractRunnableC5187f abstractRunnableC5187f) {
        C5185d.m14395a().m14403a(abstractRunnableC5187f, 4);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: c */
    public final void mo7226c() {
        a aVar = this.f16904b;
        if (aVar != null) {
            aVar.mo13494a();
        }
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7223a(String str) {
        a aVar = this.f16904b;
        if (aVar != null) {
            aVar.mo13495a(this.f16903a, str);
        }
    }
}
