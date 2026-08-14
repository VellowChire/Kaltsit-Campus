package com.byazt.p441in;

import android.app.Activity;
import android.app.Application;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.in.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 15})
public class C8384t {

    /* JADX INFO: renamed from: vf */
    public static volatile C8384t f36899vf;

    /* JADX INFO: renamed from: a */
    public final ArrayList<String> f36900a = new ArrayList<>();

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f36906t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: dt */
    public long f36901dt = System.currentTimeMillis();

    /* JADX INFO: renamed from: i */
    public long f36904i = 0;

    /* JADX INFO: renamed from: w */
    public long f36907w = 0;

    /* JADX INFO: renamed from: mj */
    public String f36905mj = "";

    /* JADX INFO: renamed from: y */
    public String f36908y = "";

    /* JADX INFO: renamed from: g */
    public String f36903g = "";

    /* JADX INFO: renamed from: fo */
    public boolean f36902fo = false;

    /* JADX INFO: renamed from: z */
    public boolean f36909z = false;

    /* JADX INFO: renamed from: vf */
    public static C8384t m38380vf(Application application) {
        if (f36899vf == null) {
            synchronized (C8384t.class) {
                try {
                    if (f36899vf == null) {
                        C8384t c8384t = new C8384t();
                        f36899vf = c8384t;
                        c8384t.f36902fo = C8380fo.m38355vf(application);
                        f36899vf.f36909z = C8380fo.m38354vf(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        f36899vf.m38381vf();
                    }
                } finally {
                }
            }
        }
        return f36899vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m38384vf(@ForbidWrapParam Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.f36900a.size() == 0) {
            this.f36905mj = localClassName;
            this.f36904i = System.currentTimeMillis();
            this.f36907w = System.currentTimeMillis() - this.f36901dt;
            this.f36906t.set(false);
        }
        if (!this.f36900a.contains(localClassName)) {
            this.f36900a.add(localClassName);
        }
        this.f36903g = localClassName;
    }

    /* JADX INFO: renamed from: a */
    public void m38382a(@ForbidWrapParam Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.f36900a.contains(localClassName)) {
            this.f36900a.remove(localClassName);
        }
        if (this.f36900a.size() == 0) {
            this.f36901dt = System.currentTimeMillis();
            this.f36906t.set(true);
            this.f36908y = localClassName;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m38381vf() {
        int size;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField(DXRecyclerLayout.LOAD_MORE_STOPED);
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i = 0; i < size; i++) {
                    Object objValueAt = arrayMap.valueAt(i);
                    if (!((Boolean) declaredField2.get(objValueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(objValueAt)).getLocalClassName();
                        if (!this.f36900a.contains(localClassName)) {
                            this.f36900a.add(localClassName);
                        }
                    }
                }
                this.f36906t.set(this.f36900a.size() <= 0);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m38383vf(String str, long j, int i, boolean z) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.f36904i;
        long j3 = jCurrentTimeMillis - j;
        int i2 = j3 < 500 ? 1 : 0;
        if (this.f36906t.get() && this.f36909z) {
            i2 |= 2;
        }
        if (!this.f36906t.get() && this.f36907w >= 5000 && j2 < 1000) {
            i2 = this.f36908y.equals(this.f36903g) ? i2 | 4 : i2 | 8;
        }
        try {
            string = new JSONObject().put("rst", i2).put("bakdur", this.f36907w).put("popt", j2).put("uct", j3).put("isbak", this.f36906t).put("alert", this.f36909z).put("rit", i).put("tag", str).put(NotificationCompat.CATEGORY_SYSTEM, this.f36902fo).put("size", this.f36900a.size()).put("mutipro", z).toString();
        } catch (JSONException unused) {
            string = "";
        }
        this.f36905mj = "";
        this.f36907w = 0L;
        this.f36904i = 0L;
        this.f36901dt = System.currentTimeMillis();
        return string;
    }
}
