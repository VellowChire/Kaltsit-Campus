package com.byazt.bdp;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.bdp.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 73})
public final class C7164i extends RuntimeException {

    /* JADX INFO: renamed from: vf */
    public static final Method f29868vf;

    /* JADX INFO: renamed from: a */
    public IOException f29869a;

    static {
        Method declaredMethod;
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            declaredMethod = null;
        }
        f29868vf = declaredMethod;
    }

    public C7164i(IOException iOException) {
        super(iOException);
        this.f29869a = iOException;
    }

    /* JADX INFO: renamed from: vf */
    public IOException m29306vf() {
        return this.f29869a;
    }

    /* JADX INFO: renamed from: vf */
    public void m29307vf(IOException iOException) {
        m29305vf(iOException, this.f29869a);
        this.f29869a = iOException;
    }

    /* JADX INFO: renamed from: vf */
    private void m29305vf(IOException iOException, IOException iOException2) {
        Method method = f29868vf;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }
}
