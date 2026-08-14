package com.byazt.p496lb;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.lb.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 15})
public class C8776t {

    /* JADX INFO: renamed from: vf */
    public static volatile C8776t f38909vf;

    private C8776t() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8776t m40767vf() {
        if (f38909vf == null) {
            synchronized (C8776t.class) {
                try {
                    if (f38909vf == null) {
                        f38909vf = new C8776t();
                    }
                } finally {
                }
            }
        }
        return f38909vf;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC8766dt m40768vf(View view, C7045vf c7045vf) {
        if (c7045vf == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(c7045vf.m27210g())) {
            return new C8780z(view, c7045vf);
        }
        if (MUSConstants.TRANSLATE.equals(c7045vf.m27210g())) {
            return new C8773lg(view, c7045vf);
        }
        if ("ripple".equals(c7045vf.m27210g())) {
            return new C8779y(view, c7045vf);
        }
        if ("marquee".equals(c7045vf.m27210g())) {
            return new C8774mj(view, c7045vf);
        }
        if ("waggle".equals(c7045vf.m27210g())) {
            return new C8775qa(view, c7045vf);
        }
        if ("shine".equals(c7045vf.m27210g())) {
            return new C8772l(view, c7045vf);
        }
        if ("swing".equals(c7045vf.m27210g())) {
            return new C8769h(view, c7045vf);
        }
        if ("fade".equals(c7045vf.m27210g())) {
            return new C8777vf(view, c7045vf);
        }
        if ("rubIn".equals(c7045vf.m27210g())) {
            return new C8767fo(view, c7045vf);
        }
        if (MUSConstants.ROTATE.equals(c7045vf.m27210g())) {
            return new C8768g(view, c7045vf);
        }
        if ("cutIn".equals(c7045vf.m27210g())) {
            return new C8778w(view, c7045vf);
        }
        if (AtomString.ATOM_EXT_stretch.equals(c7045vf.m27210g())) {
            return new C8771ju(view, c7045vf);
        }
        if ("bounce".equals(c7045vf.m27210g())) {
            return new C8770i(view, c7045vf);
        }
        return null;
    }
}
