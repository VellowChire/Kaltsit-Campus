package com.smartdigimkt.p1325f3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.bytedance.pangle.LocalBroadcastManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.smartdigimkt.f3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17868d {

    /* JADX INFO: renamed from: f */
    public static final Object f66070f = new Object();

    /* JADX INFO: renamed from: g */
    public static C17868d f66071g;

    /* JADX INFO: renamed from: a */
    public final Context f66072a;

    /* JADX INFO: renamed from: b */
    public final HashMap f66073b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f66074c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f66075d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HandlerC17865a f66076e;

    public C17868d(Context context) {
        this.f66072a = context;
        this.f66076e = new HandlerC17865a(this, context.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public static C17868d m76841a(Context context) {
        C17868d c17868d;
        synchronized (f66070f) {
            try {
                if (f66071g == null) {
                    f66071g = new C17868d(context.getApplicationContext());
                }
                c17868d = f66071g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17868d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    public final void m76842a(Intent intent) {
        ArrayList arrayList;
        int i;
        String str;
        boolean z;
        String str2;
        synchronized (this.f66073b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f66072a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z2 = true;
                Object[] objArr = (intent.getFlags() & 8) != 0;
                if (objArr != false) {
                    Log.v(LocalBroadcastManager.TAG, "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList2 = (ArrayList) this.f66074c.get(intent.getAction());
                if (arrayList2 != null) {
                    if (objArr != false) {
                        Log.v(LocalBroadcastManager.TAG, "Action list: " + arrayList2);
                    }
                    ArrayList arrayList3 = null;
                    int i2 = 0;
                    while (i2 < arrayList2.size()) {
                        C17867c c17867c = (C17867c) arrayList2.get(i2);
                        if (objArr != false) {
                            Log.v(LocalBroadcastManager.TAG, "Matching against filter " + c17867c.f66066a);
                        }
                        if (c17867c.f66068c) {
                            if (objArr != false) {
                                Log.v(LocalBroadcastManager.TAG, "  Filter's target already added");
                            }
                            arrayList = arrayList2;
                            i = i2;
                            str = action;
                            z = z2;
                        } else {
                            String str3 = action;
                            arrayList = arrayList2;
                            i = i2;
                            str = action;
                            z = z2;
                            int iMatch = c17867c.f66066a.match(str3, strResolveTypeIfNeeded, scheme, data, categories, LocalBroadcastManager.TAG);
                            if (iMatch >= 0) {
                                if (objArr != false) {
                                    Log.v(LocalBroadcastManager.TAG, "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(c17867c);
                                c17867c.f66068c = z;
                            } else if (objArr != false) {
                                if (iMatch == -4) {
                                    str2 = "category";
                                } else if (iMatch == -3) {
                                    str2 = "action";
                                } else if (iMatch == -2) {
                                    str2 = "data";
                                } else if (iMatch != -1) {
                                    str2 = "unknown reason";
                                } else {
                                    str2 = "type";
                                }
                                Log.v(LocalBroadcastManager.TAG, "  Filter did not match: " + str2);
                            }
                        }
                        i2 = i + 1;
                        z2 = z;
                        arrayList2 = arrayList;
                        action = str;
                    }
                    boolean z3 = z2;
                    if (arrayList3 != null) {
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            ((C17867c) arrayList3.get(i3)).f66068c = false;
                        }
                        this.f66075d.add(new C17866b(intent, arrayList3));
                        if (!this.f66076e.hasMessages(z3 ? 1 : 0)) {
                            this.f66076e.sendEmptyMessage(z3 ? 1 : 0);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
