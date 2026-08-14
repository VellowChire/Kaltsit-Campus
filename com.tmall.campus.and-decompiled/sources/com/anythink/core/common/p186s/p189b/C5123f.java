package com.anythink.core.common.p186s.p189b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.anythink.core.common.p186s.C5124c;
import com.anythink.core.common.p186s.InterfaceC5100a;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.s.b.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5123f implements InterfaceC5100a {

    /* JADX INFO: renamed from: a */
    private static final String f17187a = "f";

    /* JADX INFO: renamed from: b */
    private final Context f17188b;

    /* JADX INFO: renamed from: c */
    private final String f17189c;

    /* JADX INFO: renamed from: d */
    private final int f17190d;

    /* JADX INFO: renamed from: a */
    private static boolean m13852a(int i) {
        return i != 2;
    }

    public C5123f(C5124c c5124c) {
        this.f17188b = c5124c.m13854a();
        this.f17189c = c5124c.m13855b();
        this.f17190d = c5124c.m13857d();
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final <V> void mo13603a(String str, V v) {
        mo13604a(str, v, this.f17190d);
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final <V> void mo13604a(String str, V v, int i) {
        if (this.f17188b == null || TextUtils.isEmpty(this.f17189c) || TextUtils.isEmpty(str) || v == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f17188b.getSharedPreferences(this.f17189c, 0).edit();
            m13851a(editorEdit, str, v);
            if (m13852a(i)) {
                editorEdit.apply();
            } else {
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final void mo13605a(Map<String, Object> map) {
        mo13606a(map, this.f17190d);
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final void mo13606a(Map<String, Object> map, int i) {
        if (this.f17188b == null || map == null || map.isEmpty()) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f17188b.getSharedPreferences(this.f17189c, 0).edit();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                m13851a(editorEdit, entry.getKey(), entry.getValue());
            }
            if (m13852a(i)) {
                editorEdit.apply();
            } else {
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13851a(SharedPreferences.Editor editor, String str, Object obj) {
        String string = obj.toString();
        if (obj instanceof String) {
            editor.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            editor.putInt(str, Integer.parseInt(string));
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, Long.parseLong(string));
            return;
        }
        if (obj instanceof Double) {
            editor.putFloat(str, Float.parseFloat(string));
        } else if (obj instanceof Float) {
            editor.putFloat(str, Float.parseFloat(string));
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, Boolean.parseBoolean(string));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [V, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [V] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final <V> V mo13608b(String str, V v) {
        if (this.f17188b != null && !TextUtils.isEmpty(this.f17189c) && !TextUtils.isEmpty(str) && v != 0) {
            try {
                SharedPreferences sharedPreferences = this.f17188b.getSharedPreferences(this.f17189c, 0);
                if (v instanceof String) {
                    v = (V) sharedPreferences.getString(str, (String) v);
                } else if (v instanceof Integer) {
                    v = (V) Integer.valueOf(sharedPreferences.getInt(str, ((Integer) v).intValue()));
                } else if (v instanceof Long) {
                    v = (V) Long.valueOf(sharedPreferences.getLong(str, ((Long) v).longValue()));
                } else if (v instanceof Double) {
                    v = (V) Double.valueOf(sharedPreferences.getFloat(str, Float.parseFloat(v.toString())));
                } else if (v instanceof Float) {
                    v = (V) Float.valueOf(sharedPreferences.getFloat(str, ((Float) v).floatValue()));
                } else {
                    boolean z = v instanceof Boolean;
                    v = v;
                    if (z) {
                        v = (V) Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) v).booleanValue()));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return (V) v;
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final void mo13610b(String str) {
        if (this.f17188b == null || TextUtils.isEmpty(this.f17189c)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f17188b.getSharedPreferences(this.f17189c, 0).edit();
            editorEdit.remove(str);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final void mo13609b() {
        if (this.f17188b == null || TextUtils.isEmpty(this.f17189c)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f17188b.getSharedPreferences(this.f17189c, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo13602a() {
        if (this.f17188b != null && !TextUtils.isEmpty(this.f17189c)) {
            try {
                return this.f17188b.getSharedPreferences(this.f17189c, 0).getAll();
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final boolean mo13607a(String str) {
        if (this.f17188b != null && !TextUtils.isEmpty(this.f17189c)) {
            try {
                return this.f17188b.getSharedPreferences(this.f17189c, 0).contains(str);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private String m13853c() {
        return this.f17189c;
    }
}
