package com.smartdigimkt.p1418u4;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.smartdigimkt.p1399r4.C18807d;
import com.smartdigimkt.p1399r4.InterfaceC18804a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.u4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C19046f implements InterfaceC18804a {

    /* JADX INFO: renamed from: a */
    public final Context f70239a;

    /* JADX INFO: renamed from: b */
    public final String f70240b;

    /* JADX INFO: renamed from: c */
    public final int f70241c;

    public C19046f(C18807d c18807d) {
        this.f70239a = c18807d.f68817a;
        this.f70240b = c18807d.f68818b;
        this.f70241c = c18807d.f68820d;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77577a(Object obj, String str) {
        mo77578a(str, obj, this.f70241c);
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: b */
    public final Object mo77580b(Object obj, String str) {
        if (this.f70239a != null && !TextUtils.isEmpty(this.f70240b) && !TextUtils.isEmpty(str)) {
            try {
                SharedPreferences sharedPreferences = this.f70239a.getSharedPreferences(this.f70240b, 0);
                if (obj instanceof String) {
                    obj = sharedPreferences.getString(str, (String) obj);
                } else if (obj instanceof Integer) {
                    obj = Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
                } else if (obj instanceof Long) {
                    obj = Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
                } else if (obj instanceof Double) {
                    obj = Double.valueOf(sharedPreferences.getFloat(str, Float.parseFloat(obj.toString())));
                } else if (obj instanceof Float) {
                    obj = Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
                } else if (obj instanceof Boolean) {
                    obj = Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return obj;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final void clear() {
        if (this.f70239a == null || TextUtils.isEmpty(this.f70240b)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f70239a.getSharedPreferences(this.f70240b, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final Map getAll() {
        if (this.f70239a != null && !TextUtils.isEmpty(this.f70240b)) {
            try {
                return this.f70239a.getSharedPreferences(this.f70240b, 0).getAll();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final void remove(String str) {
        if (this.f70239a == null || TextUtils.isEmpty(this.f70240b)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f70239a.getSharedPreferences(this.f70240b, 0).edit();
            editorEdit.remove(str);
            editorEdit.apply();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77578a(String str, Object obj, int i) {
        if (this.f70239a == null || TextUtils.isEmpty(this.f70240b) || TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f70239a.getSharedPreferences(this.f70240b, 0).edit();
            m77959a(editorEdit, str, obj);
            if (i != 2) {
                editorEdit.apply();
            } else {
                editorEdit.commit();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77579a(HashMap map) {
        m77960a(this.f70241c, map);
    }

    /* JADX INFO: renamed from: a */
    public final void m77960a(int i, HashMap map) {
        if (this.f70239a == null || map.isEmpty()) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = this.f70239a.getSharedPreferences(this.f70240b, 0).edit();
            for (Map.Entry entry : map.entrySet()) {
                m77959a(editorEdit, (String) entry.getKey(), entry.getValue());
            }
            if (i != 2) {
                editorEdit.apply();
            } else {
                editorEdit.commit();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77959a(SharedPreferences.Editor editor, String str, Object obj) {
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
}
