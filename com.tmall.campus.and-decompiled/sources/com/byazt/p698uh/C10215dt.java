package com.byazt.p698uh;

import android.content.Context;
import com.byazt.p271az.C7088k;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p658so.C9956t;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p806zc.C11054vf;
import com.byazt.sto.AbstractViewOnClickListenerC10009dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.uh.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, 71})
public class C10215dt {

    /* JADX INFO: renamed from: vf */
    public final Map<Class, AbstractC10217vf> f46192vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public C10216t m49866vf(C7088k c7088k, Context context, AbstractViewOnClickListenerC10009dt abstractViewOnClickListenerC10009dt, boolean z) {
        C10216t c10216t = new C10216t(abstractViewOnClickListenerC10009dt);
        C11054vf c11054vf = new C11054vf(c7088k, context);
        this.f46192vf.put(C11054vf.class, c11054vf);
        C10214a c10214a = new C10214a(c7088k, context);
        this.f46192vf.put(C10214a.class, c10214a);
        C9957vf c9957vfM49865vf = m49865vf(c7088k, context);
        this.f46192vf.put(C9957vf.class, c9957vfM49865vf);
        C8154vf c8154vf = new C8154vf(c7088k, context);
        this.f46192vf.put(C8154vf.class, c8154vf);
        C8153t c8153t = new C8153t(c7088k, context);
        this.f46192vf.put(C8153t.class, c8153t);
        c10216t.m49875vf(c8153t);
        c10216t.m49875vf(c11054vf);
        c10216t.m49875vf(c10214a);
        if (c7088k != null && c7088k.m28297mg() == 1) {
            c10216t.m49875vf(c8154vf);
            c10216t.m49875vf(c9957vfM49865vf);
        } else {
            c10216t.m49875vf(c9957vfM49865vf);
            c10216t.m49875vf(c8154vf);
        }
        return c10216t;
    }

    /* JADX INFO: renamed from: vf */
    private C9957vf m49865vf(C7088k c7088k, Context context) {
        C9956t c9956t = new C9956t();
        c9956t.m48085vf(c7088k);
        c9956t.m48084vf(context);
        return c9956t;
    }

    /* JADX INFO: renamed from: vf */
    public <T extends AbstractC10217vf> T m49867vf(Class<T> cls) {
        T t = (T) this.f46192vf.get(cls);
        return t == null ? (T) m49864a(cls) : t;
    }

    /* JADX INFO: renamed from: a */
    private <T extends AbstractC10217vf> T m49864a(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (Throwable unused) {
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(C7088k.class, Context.class);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(null, null);
            } catch (Throwable unused2) {
                return null;
            }
        }
    }
}
