package com.byazt.p815zl;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p369fl.RunnableC7791fo;
import com.byazt.p373fp.C7868vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.InterfaceC9105w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p781xy.AbstractC10861vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p802yz.C11028dt;
import com.byazt.p802yz.C11029fo;
import com.byazt.p802yz.C11030g;
import com.byazt.p802yz.C11031i;
import com.byazt.p802yz.C11033t;
import com.byazt.p802yz.C11035w;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zl.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C11087g implements InterfaceC11097z {

    /* JADX INFO: renamed from: a */
    public vf f50835a;

    /* JADX INFO: renamed from: dt */
    public Map<String, List<AbstractC11027a>> f50836dt;

    /* JADX INFO: renamed from: fo */
    public boolean f50837fo;

    /* JADX INFO: renamed from: g */
    public C7868vf f50838g;

    /* JADX INFO: renamed from: i */
    public AbstractViewOnTouchListenerC8137t f50839i;

    /* JADX INFO: renamed from: l */
    public boolean f50840l;

    /* JADX INFO: renamed from: mj */
    public InterfaceC11088h f50841mj;

    /* JADX INFO: renamed from: t */
    public Map<String, List<AbstractC11027a>> f50842t;

    /* JADX INFO: renamed from: vf */
    public Handler f50843vf = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: w */
    public InterfaceC9105w f50844w;

    /* JADX INFO: renamed from: y */
    public InterfaceC11090ju f50845y;

    /* JADX INFO: renamed from: z */
    public boolean f50846z;

    public C11087g(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, vf vfVar) {
        this.f50839i = abstractViewOnTouchListenerC8137t;
        this.f50835a = vfVar;
        if (vfVar != null) {
            this.f50842t = vfVar.f50854vf;
            this.f50836dt = vfVar.f50852a;
        }
        if (abstractViewOnTouchListenerC8137t != null && abstractViewOnTouchListenerC8137t.m36685jr() && this.f50838g == null) {
            this.f50838g = new C7868vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54113vf(InterfaceC9105w interfaceC9105w) {
        this.f50844w = interfaceC9105w;
    }

    /* JADX INFO: renamed from: vf */
    public void m54114vf(InterfaceC11088h interfaceC11088h) {
        this.f50841mj = interfaceC11088h;
    }

    /* JADX INFO: renamed from: vf */
    public void m54115vf(InterfaceC11090ju interfaceC11090ju) {
        this.f50845y = interfaceC11090ju;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC11090ju m54110vf() {
        return this.f50845y;
    }

    /* JADX INFO: renamed from: a */
    public void m54104a() {
        List<AbstractC11027a> listM54103a = m54103a("shake");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a != null) {
                abstractC11027a.m53824vf(this);
                abstractC11027a.mo36952vf(new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m54109t() {
        List<AbstractC11027a> listM54103a = m54103a("twist");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a != null) {
                abstractC11027a.m53824vf(this);
                abstractC11027a.mo36952vf(new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m54105dt() {
        List<AbstractC11027a> value;
        vf vfVar = this.f50835a;
        if (vfVar == null) {
            return;
        }
        for (Map.Entry<String, List<AbstractC11027a>> entry : vfVar.f50854vf.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                for (AbstractC11027a abstractC11027a : value) {
                    if (abstractC11027a instanceof C11033t) {
                        abstractC11027a.m53824vf(this);
                        abstractC11027a.mo36952vf(new Object[0]);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m54106i() {
        List<AbstractC11027a> listM54103a = m54103a("animateState");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a != null) {
                abstractC11027a.m53824vf(this);
                abstractC11027a.mo36952vf(new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m54120w() {
        List<AbstractC11027a> listM54103a = m54103a("timerState");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a != null) {
                abstractC11027a.m53824vf(this);
                abstractC11027a.mo36952vf(new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m54107mj() {
        List<AbstractC11027a> listM54103a = m54103a("timer");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a != null) {
                abstractC11027a.m53824vf(this);
                abstractC11027a.mo36952vf(new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54111vf(int i) {
        List<AbstractC11027a> listM54103a = m54103a("timer");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a instanceof C11035w) {
                ((C11035w) abstractC11027a).m53848vf(i);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54118vf(boolean z) {
        List<AbstractC11027a> listM54103a = m54103a("timer");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a instanceof C11035w) {
                ((C11035w) abstractC11027a).m53850vf(z);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54116vf(String str) {
        List<AbstractC11027a> listM54103a = m54103a("timer");
        if (listM54103a == null || listM54103a.isEmpty()) {
            return;
        }
        if (str == null) {
            str = "";
        }
        for (AbstractC11027a abstractC11027a : listM54103a) {
            if (abstractC11027a instanceof C11035w) {
                C11035w c11035w = (C11035w) abstractC11027a;
                if (TextUtils.equals(str, c11035w.m53846a())) {
                    c11035w.m53847vf();
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m54119vf(MotionEvent motionEvent) {
        List<AbstractC11027a> listM54103a = m54103a("touchStart");
        if (listM54103a != null && !listM54103a.isEmpty()) {
            for (AbstractC11027a abstractC11027a : listM54103a) {
                if (abstractC11027a instanceof C11029fo) {
                    abstractC11027a.m53824vf(this);
                    abstractC11027a.mo36952vf(motionEvent);
                }
            }
        }
        List<AbstractC11027a> listM54103a2 = m54103a("touchEnd");
        List<AbstractC11027a> listM54103a3 = m54103a("tap");
        List<AbstractC11027a> listM54103a4 = m54103a("slide");
        if (listM54103a2 != null && !listM54103a2.isEmpty()) {
            for (AbstractC11027a abstractC11027a2 : listM54103a2) {
                if (abstractC11027a2 instanceof C11030g) {
                    abstractC11027a2.m53824vf(this);
                    this.f50840l = abstractC11027a2.mo36952vf(motionEvent);
                }
            }
        }
        if ((listM54103a3 == null || listM54103a3.isEmpty()) && (listM54103a4 == null || listM54103a4.isEmpty())) {
            return this.f50840l;
        }
        if (this.f50840l && motionEvent.getAction() == 1) {
            return true;
        }
        C7868vf c7868vf = this.f50838g;
        if (c7868vf != null) {
            if (c7868vf.m34697vf(motionEvent)) {
                return false;
            }
            this.f50838g.m34696vf(this.f50839i, motionEvent);
        }
        if (listM54103a3 != null && !listM54103a3.isEmpty()) {
            for (AbstractC11027a abstractC11027a3 : listM54103a3) {
                if (abstractC11027a3 instanceof C11031i) {
                    ((C11031i) abstractC11027a3).m53835vf(this.f50841mj);
                    abstractC11027a3.m53824vf(this);
                    this.f50837fo = abstractC11027a3.mo36952vf(motionEvent);
                }
            }
        }
        int action = motionEvent.getAction();
        if ((action == 1 || action == 3) && this.f50837fo) {
            C7868vf c7868vf2 = this.f50838g;
            if (c7868vf2 != null) {
                c7868vf2.m34692vf();
            }
            return true;
        }
        if (listM54103a4 != null && !listM54103a4.isEmpty()) {
            for (AbstractC11027a abstractC11027a4 : listM54103a4) {
                if (abstractC11027a4 instanceof C11028dt) {
                    ((C11028dt) abstractC11027a4).m53832vf(this.f50845y);
                    abstractC11027a4.m53824vf(this);
                    this.f50846z = abstractC11027a4.mo36952vf(motionEvent);
                }
            }
        }
        if (action == 1 || action == 3) {
            if (this.f50846z) {
                C7868vf c7868vf3 = this.f50838g;
                if (c7868vf3 != null) {
                    c7868vf3.m34692vf();
                }
                return true;
            }
            C7868vf c7868vf4 = this.f50838g;
            if (c7868vf4 != null) {
                c7868vf4.m34695vf(this.f50839i);
            }
        }
        return this.f50837fo || this.f50846z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54102vf(String str, List<C11095w.vf> list) {
        AbstractC10861vf abstractC10861vfM53015vf;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (C11095w.vf vfVar : list) {
            if (vfVar != null && (abstractC10861vfM53015vf = AbstractC10861vf.vf.m53015vf(this.f50839i, str, vfVar)) != null) {
                abstractC10861vfM53015vf.mo50382vf();
                abstractC10861vfM53015vf.mo50381a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public List<AbstractC11027a> m54103a(String str) {
        Map<String, List<AbstractC11027a>> map;
        Map<String, List<AbstractC11027a>> map2 = this.f50842t;
        if (((map2 == null || map2.isEmpty()) && ((map = this.f50836dt) == null || map.isEmpty())) || TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, List<AbstractC11027a>> map3 = this.f50842t;
        if (map3 != null && map3.containsKey(str)) {
            return this.f50842t.get(str);
        }
        Map<String, List<AbstractC11027a>> map4 = this.f50836dt;
        if (map4 != null && map4.containsKey(str)) {
            return this.f50836dt.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public List<AbstractC11027a> m54108t(String str) {
        Map<String, List<AbstractC11027a>> map;
        Map<String, List<AbstractC11027a>> map2 = this.f50836dt;
        if (map2 == null || map2.isEmpty() || TextUtils.isEmpty(str) || (map = this.f50836dt) == null || !map.containsKey(str)) {
            return null;
        }
        return this.f50836dt.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m54117vf(String str, Object... objArr) {
        List<AbstractC11027a> listM54108t = m54108t(str);
        if (listM54108t == null || listM54108t.isEmpty()) {
            return;
        }
        for (AbstractC11027a abstractC11027a : listM54108t) {
            abstractC11027a.m53824vf(this);
            abstractC11027a.mo36952vf(objArr);
        }
    }

    /* JADX INFO: renamed from: y */
    public Map<String, List<AbstractC11027a>> m54121y() {
        return this.f50842t;
    }

    @Override // com.byazt.p815zl.InterfaceC11097z
    /* JADX INFO: renamed from: vf */
    public void mo54112vf(final AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, final String str, final List<C11095w.vf> list, C11095w c11095w) {
        if (c11095w.m54128t()) {
            return;
        }
        final int iM54127dt = c11095w.m54127dt();
        if (iM54127dt > 0) {
            this.f50843vf.postDelayed(new RunnableC7791fo(new Runnable() { // from class: com.byazt.zl.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C11087g.this.f50844w != null) {
                        C11087g.this.f50844w.mo29944vf(abstractViewOnTouchListenerC8137t, str, list);
                    }
                    C11087g.this.m54102vf(str, (List<C11095w.vf>) list);
                }
            }), iM54127dt);
            return;
        }
        InterfaceC9105w interfaceC9105w = this.f50844w;
        if (interfaceC9105w != null) {
            interfaceC9105w.mo29944vf(abstractViewOnTouchListenerC8137t, str, list);
        }
        m54102vf(str, list);
    }

    /* JADX INFO: renamed from: vf */
    public static C11087g m54100vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str) {
        AbstractC11027a abstractC11027aM53827vf;
        if (abstractViewOnTouchListenerC8137t != null && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() <= 0) {
                    return null;
                }
                vf vfVar = new vf(new HashMap(), new HashMap(), new HashMap());
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (abstractC11027aM53827vf = AbstractC11027a.vf.m53827vf(abstractViewOnTouchListenerC8137t.m36677g().getContext(), abstractViewOnTouchListenerC8137t, jSONObjectOptJSONObject, abstractViewOnTouchListenerC8137t.m36676fo())) != null) {
                        if (vfVar.f50854vf.containsKey(abstractC11027aM53827vf.m53821mj())) {
                            List<AbstractC11027a> list = vfVar.f50854vf.get(abstractC11027aM53827vf.m53821mj());
                            if (list == null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(abstractC11027aM53827vf);
                                vfVar.f50854vf.put(abstractC11027aM53827vf.m53821mj(), arrayList);
                                vfVar.f50852a.put(abstractC11027aM53827vf.m53820g(), arrayList);
                            } else {
                                list.add(abstractC11027aM53827vf);
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(abstractC11027aM53827vf);
                            vfVar.f50854vf.put(abstractC11027aM53827vf.m53821mj(), arrayList2);
                            vfVar.f50852a.put(abstractC11027aM53827vf.m53820g(), arrayList2);
                        }
                        vfVar.f50853t.put(abstractC11027aM53827vf.m53826y(), abstractC11027aM53827vf);
                    }
                }
                return new C11087g(abstractViewOnTouchListenerC8137t, vfVar);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.zl.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, 147})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public Map<String, List<AbstractC11027a>> f50852a;

        /* JADX INFO: renamed from: t */
        public Map<String, AbstractC11027a> f50853t;

        /* JADX INFO: renamed from: vf */
        public Map<String, List<AbstractC11027a>> f50854vf;

        public vf(Map<String, List<AbstractC11027a>> map, Map<String, AbstractC11027a> map2, Map<String, List<AbstractC11027a>> map3) {
            this.f50854vf = map;
            this.f50853t = map2;
            this.f50852a = map3;
        }
    }
}
