package com.byazt.p610qo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9414td;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 71})
public final class C9619dt implements Function<Object, Object> {
    public static final String TAG = "AutoService";

    /* JADX INFO: renamed from: a */
    public static C9619dt f43216a;

    /* JADX INFO: renamed from: t */
    public int f43217t = C9414td.f41928a;

    /* JADX INFO: renamed from: vf */
    public final C9627vf f43218vf = new C9627vf();

    private C9619dt() {
    }

    public static C9619dt getInstance() {
        C9619dt c9619dt = f43216a;
        if (c9619dt != null) {
            return c9619dt;
        }
        synchronized (C9619dt.class) {
            try {
                if (f43216a == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    f43216a = new C9619dt();
                    C8826qa.m41136vf(TAG, "getInstance cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f43216a;
    }

    public static <T> T getService(Class<T> cls) {
        throw new RuntimeException("not support");
    }

    public static <T> T getService(Class<T> cls, InterfaceC9827vf interfaceC9827vf) {
        throw new RuntimeException("not support");
    }

    public static <T> T getService(String str) {
        return (T) getService(str, (InterfaceC9827vf) null);
    }

    public static <T> T getService(String str, InterfaceC9827vf interfaceC9827vf) {
        C9627vf c9627vf = getInstance().f43218vf;
        T t = (T) c9627vf.m46104vf(str, interfaceC9827vf, true);
        return t == null ? (T) c9627vf.m46102vf(str, interfaceC9827vf) : t;
    }

    public void setListener(InterfaceC9621g interfaceC9621g) {
        this.f43218vf.m46107vf(interfaceC9621g);
    }

    @Deprecated
    public void setForbiddenReuseList(List<String> list) {
        this.f43218vf.m46108vf(list);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        String str;
        try {
            if (obj == null) {
                return Collections.unmodifiableMap(this.f43218vf.m46105vf());
            }
            if (obj instanceof Function) {
                this.f43218vf.m46106vf(this, (Function) obj);
            } else {
                if (obj instanceof String) {
                    return this.f43218vf.m46104vf(String.valueOf(obj), null, false);
                }
                if (obj instanceof Integer) {
                    return Integer.valueOf(this.f43217t);
                }
            }
            return this.f43218vf.m46101vf(obj);
        } catch (Exception e) {
            C8826qa.m41122a(TAG, "AutoService apply error", e);
            InterfaceC9621g interfaceC9621gM46110w = this.f43218vf.m46110w();
            if (interfaceC9621gM46110w != null) {
                if (obj == null) {
                    str = "";
                } else {
                    str = obj.getClass().getName() + TextNode.PADDING_TEXT + obj;
                }
                interfaceC9621gM46110w.mo46086vf(0, str, e);
            }
            return null;
        }
    }

    public static InterfaceC9827vf getAppContext(String str) {
        return getInstance().f43218vf.m46100vf(str);
    }

    public int getVersion() {
        return this.f43217t;
    }
}
