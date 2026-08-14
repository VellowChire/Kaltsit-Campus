package p1609qm.p1610qm.qma;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.qumeng.advlib.common.C17415b;
import com.qumeng.advlib.common.C17417d;
import dalvik.system.DexClassLoader;
import java.util.Map;

/* JADX INFO: renamed from: qm.qm.qma.a */
/* JADX INFO: loaded from: classes9.dex */
public class C25845a extends DexClassLoader {

    /* JADX INFO: renamed from: a */
    private volatile boolean f79009a;

    public C25845a(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, classLoader);
    }

    /* JADX INFO: renamed from: a */
    public void m86813a(@NonNull Map<Class, String> map) {
        String str = new String(Base64.decode("bG9hZENsYXNz", 3));
        for (Map.Entry<Class, String> entry : map.entrySet()) {
            C17415b.m76298c().m76301a(entry.getKey(), (Class) C17417d.m76309a(this).m76331a(str, entry.getValue()).m76338c());
        }
        this.f79009a = true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m86814a() {
        return this.f79009a;
    }
}
