package com.byazt.p505ln;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ln.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 63})
public class C8805a {

    /* JADX INFO: renamed from: com.byazt.ln.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo32159vf();

        /* JADX INFO: renamed from: vf */
        void mo32160vf(Throwable th);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40974vf(Context context, Intent intent, vf vfVar) {
        if (context != null && intent != null) {
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent, ActivityOptions.makeCustomAnimation(context, 0, 0).toBundle());
                if (vfVar == null) {
                    return true;
                }
                vfVar.mo32159vf();
                return true;
            } catch (Throwable th) {
                if (vfVar != null) {
                    vfVar.mo32160vf(th);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40975vf(Context context, Intent intent, vf vfVar, boolean z) {
        if (context == null || intent == null) {
            return false;
        }
        if (z) {
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        }
        return m40974vf(context, intent, vfVar);
    }

    public static void startActivity(Context context, Intent intent, boolean z) {
        if (context == null || intent == null) {
            return;
        }
        if (z) {
            intent.putExtra(BaseConstants.START_ONLY_FOR_ANDROID, true);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: vf */
    public static Activity m40973vf(View view) {
        View viewFindViewById;
        Context context;
        if (view == null) {
            return null;
        }
        Context context2 = view.getContext();
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        View rootView = view.getRootView();
        if (rootView == null || (viewFindViewById = rootView.findViewById(R.id.content)) == null || (context = viewFindViewById.getContext()) == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
        }
        return null;
    }
}
