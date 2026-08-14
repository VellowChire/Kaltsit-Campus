package com.byazt.svj;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.util.FieldUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.svj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 448, 16})
public final class C10065vf {

    /* JADX INFO: renamed from: vf */
    public static final t f45489vf;

    /* JADX INFO: renamed from: com.byazt.svj.vf$t */
    public interface t {
        /* JADX INFO: renamed from: vf */
        boolean mo49033vf(Context context) throws Throwable;
    }

    static {
        if (Build.VERSION.SDK_INT < 28) {
            f45489vf = new i();
        } else {
            f45489vf = new a();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m49032vf(Application application) {
        if (application != null) {
            try {
                if (C10890g.m53135tn()) {
                    f45489vf.mo49033vf(application.getBaseContext());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.svj.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 448, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a extends i {
        @Override // com.byazt.svj.C10065vf.i, com.byazt.svj.C10065vf.vf, com.byazt.svj.C10065vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo49033vf(Context context) throws Throwable {
            return false;
        }

        private a() {
            super();
        }
    }

    /* JADX INFO: renamed from: com.byazt.svj.vf$i */
    @InterfaceC10114vf(m49241vf = {0, 1, 448, 128})
    public static class i extends vf {
        private i() {
            super();
        }

        @Override // com.byazt.svj.C10065vf.vf, com.byazt.svj.C10065vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo49033vf(Context context) throws Throwable {
            Object objM49036vf = m49036vf(context, "mWhiteListMap");
            if (!(objM49036vf instanceof Map)) {
                return false;
            }
            Map map = (Map) objM49036vf;
            List arrayList = (List) map.get(0);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(0, arrayList);
            }
            arrayList.add(context.getPackageName());
            return true;
        }
    }

    /* JADX INFO: renamed from: com.byazt.svj.vf$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 448, 1292})
    public static class dt extends vf {
        private dt() {
            super();
        }

        @Override // com.byazt.svj.C10065vf.vf, com.byazt.svj.C10065vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo49033vf(Context context) throws Throwable {
            Object objM49036vf = m49036vf(context, "mWhiteList");
            if (!(objM49036vf instanceof List)) {
                return false;
            }
            ((List) objM49036vf).add(context.getPackageName());
            return true;
        }
    }

    /* JADX INFO: renamed from: com.byazt.svj.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 448, 303})
    public static class vf implements t {
        private vf() {
        }

        @Override // com.byazt.svj.C10065vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo49033vf(Context context) throws Throwable {
            Object objM49034a = m49034a(context);
            Object objM49035vf = m49035vf(objM49034a, "mWhiteList");
            if (!(objM49035vf instanceof String[])) {
                if (objM49034a == null) {
                    return false;
                }
                FieldUtils.writeField(objM49034a, "mResourceConfig", (Object) null);
                return false;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(context.getPackageName());
            Collections.addAll(arrayList, (String[]) objM49035vf);
            FieldUtils.writeField(objM49034a, "mWhiteList", arrayList.toArray(new String[arrayList.size()]));
            return true;
        }

        /* JADX INFO: renamed from: vf */
        public Object m49036vf(Context context, String str) {
            return m49035vf(m49034a(context), str);
        }

        /* JADX INFO: renamed from: vf */
        private Object m49035vf(Object obj, String str) {
            if (obj == null) {
                return null;
            }
            try {
                return FieldUtils.readField(obj, str);
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        private Object m49034a(Context context) {
            Field field;
            Object field2;
            try {
                Field field3 = FieldUtils.getField(Class.forName("android.app.LoadedApk"), "mReceiverResource");
                if (field3 == null || (field = FieldUtils.getField(Class.forName("android.app.ContextImpl"), "mPackageInfo")) == null || (field2 = FieldUtils.readField(field, context)) == null) {
                    return null;
                }
                return FieldUtils.readField(field3, field2);
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
