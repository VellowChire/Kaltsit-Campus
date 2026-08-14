package p1609qm.p1610qm.p1611qm.p1612qm;

import android.content.Context;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.core.C17425c;
import com.qumeng.advlib.core.QMConfig;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p1609qm.p1610qm.qma.C25852h;
import p1609qm.p1610qm.qma.InterfaceC25846b;

/* JADX INFO: renamed from: qm.qm.qm.qm.a */
/* JADX INFO: loaded from: classes9.dex */
public class C25843a {

    /* JADX INFO: renamed from: a */
    public static final String f78985a = "10.447";

    /* JADX INFO: renamed from: b */
    public static final String f78986b = "3.481";

    /* JADX INFO: renamed from: c */
    private static volatile ClassLoader f78987c = null;

    /* JADX INFO: renamed from: d */
    private static AtomicInteger f78988d = null;

    /* JADX INFO: renamed from: e */
    private static String f78989e = null;

    /* JADX INFO: renamed from: f */
    private static volatile boolean f78990f = false;

    /* JADX INFO: renamed from: g */
    public static final String f78991g = "qumeng";

    /* JADX INFO: renamed from: qm.qm.qm.qm.a$a */
    public class a implements InterfaceC25846b {
        @Override // p1609qm.p1610qm.qma.InterfaceC25846b
        /* JADX INFO: renamed from: a */
        public String mo86787a() {
            return C25843a.f78986b;
        }

        @Override // p1609qm.p1610qm.qma.InterfaceC25846b
        /* JADX INFO: renamed from: b */
        public String mo86788b() {
            return C25843a.m86784b();
        }

        @Override // p1609qm.p1610qm.qma.InterfaceC25846b
        /* JADX INFO: renamed from: c */
        public String mo86789c() {
            return "qumeng";
        }

        @Override // p1609qm.p1610qm.qma.InterfaceC25846b
        /* JADX INFO: renamed from: d */
        public String mo86790d() {
            return C25843a.f78985a;
        }

        @Override // p1609qm.p1610qm.qma.InterfaceC25846b
        /* JADX INFO: renamed from: e */
        public Map<Class, String> mo86791e() {
            return C17425c.m76394c();
        }
    }

    static {
        C17418e.f64892b = f78985a;
        C17418e.f64893c = f78986b;
        f78987c = null;
        f78988d = new AtomicInteger(0);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86782a(Context context) {
        return m86783a(new QMConfig.Builder().build(context));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m86785b(QMConfig qMConfig) {
        try {
            qMConfig.getContext().getAssets().open("universal_temp");
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m86786c() {
        return f78987c != null && f78990f;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86783a(QMConfig qMConfig) {
        return C25852h.m86856a(qMConfig, new a());
    }

    /* JADX INFO: renamed from: a */
    public static ClassLoader m86781a() {
        return f78987c;
    }

    /* JADX INFO: renamed from: b */
    public static String m86784b() {
        return C17425c.m76396e();
    }
}
