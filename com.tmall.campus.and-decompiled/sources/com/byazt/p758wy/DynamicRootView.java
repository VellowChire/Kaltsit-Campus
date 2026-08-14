package com.byazt.p758wy;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p265ar.C7042i;
import com.byazt.p265ar.C7046w;
import com.byazt.p265ar.C7047y;
import com.byazt.p454ja.InterfaceC8489a;
import com.byazt.p454ja.InterfaceC8490dt;
import com.byazt.p454ja.InterfaceC8491i;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p598pz.C9540a;
import com.byazt.p641rw.InterfaceC9850vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.InterfaceC10234vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.InterfaceC10662z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, SecExceptionCode.SEC_ERROR_SECURITYBODY_KEY_NOT_EXSITED})
public class DynamicRootView extends FrameLayout implements InterfaceC8490dt, InterfaceC10234vf {

    /* JADX INFO: renamed from: a */
    public boolean f48281a;

    /* JADX INFO: renamed from: cz */
    public String f48282cz;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10662z f48283dt;

    /* JADX INFO: renamed from: fo */
    public int f48284fo;

    /* JADX INFO: renamed from: g */
    public ViewGroup f48285g;

    /* JADX INFO: renamed from: h */
    public int f48286h;

    /* JADX INFO: renamed from: i */
    public DynamicBaseWidget f48287i;

    /* JADX INFO: renamed from: jq */
    public Map<Integer, String> f48288jq;

    /* JADX INFO: renamed from: ju */
    public int f48289ju;

    /* JADX INFO: renamed from: l */
    public InterfaceC8491i f48290l;

    /* JADX INFO: renamed from: lg */
    public C10653ju f48291lg;

    /* JADX INFO: renamed from: mj */
    public ThemeStatusBroadcastReceiver f48292mj;

    /* JADX INFO: renamed from: qa */
    public Context f48293qa;

    /* JADX INFO: renamed from: t */
    public View f48294t;

    /* JADX INFO: renamed from: vf */
    public final C10651h f48295vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC9850vf f48296w;

    /* JADX INFO: renamed from: y */
    public InterfaceC8489a f48297y;

    /* JADX INFO: renamed from: z */
    public List<InterfaceC8492t> f48298z;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, C10653ju c10653ju, InterfaceC9850vf interfaceC9850vf) {
        super(context);
        this.f48285g = null;
        this.f48284fo = 0;
        this.f48298z = new ArrayList();
        this.f48289ju = 0;
        this.f48286h = 0;
        this.f48293qa = context;
        C10651h c10651h = new C10651h();
        this.f48295vf = c10651h;
        c10651h.m51982vf(2);
        this.f48296w = interfaceC9850vf;
        interfaceC9850vf.mo39734vf(this);
        this.f48292mj = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.m49934vf(this);
        this.f48281a = z;
        this.f48291lg = c10653ju;
    }

    public String getBgColor() {
        return this.f48282cz;
    }

    public void setBgColor(String str) {
        this.f48282cz = str;
    }

    public void setRenderListener(InterfaceC10662z interfaceC10662z) {
        this.f48283dt = interfaceC10662z;
        this.f48296w.mo39735vf(interfaceC10662z);
    }

    /* JADX INFO: renamed from: vf */
    public void m51723vf(C7047y c7047y, int i) {
        this.f48287i = m51719vf(c7047y, this, i);
        this.f48295vf.m51985vf(true);
        this.f48295vf.m51980vf(this.f48287i.f48218i);
        this.f48295vf.m51960a(this.f48287i.f48229w);
        this.f48295vf.m51983vf(this.f48294t);
        this.f48283dt.mo40382vf(this.f48295vf);
    }

    /* JADX INFO: renamed from: vf */
    public DynamicBaseWidget m51719vf(C7047y c7047y, ViewGroup viewGroup, int i) {
        if (c7047y == null) {
            return null;
        }
        List<C7047y> listM27490z = c7047y.m27490z();
        DynamicBaseWidget dynamicBaseWidgetM45733vf = C9540a.m45733vf(this.f48293qa, this, c7047y);
        if (dynamicBaseWidgetM45733vf instanceof DynamicUnKnowView) {
            m51722vf(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        m51717vf(c7047y);
        dynamicBaseWidgetM45733vf.m51695vf();
        if (viewGroup != null) {
            viewGroup.addView(dynamicBaseWidgetM45733vf);
            m51716vf(viewGroup, c7047y);
        }
        if (listM27490z == null || listM27490z.size() <= 0) {
            return null;
        }
        Iterator<C7047y> it = listM27490z.iterator();
        while (it.hasNext()) {
            m51719vf(it.next(), dynamicBaseWidgetM45733vf, i);
        }
        return dynamicBaseWidgetM45733vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m51717vf(C7047y c7047y) {
        C7046w c7046wM27112i;
        C7042i c7042iM27459fo = c7047y.m27459fo();
        if (c7042iM27459fo == null || (c7046wM27112i = c7042iM27459fo.m27112i()) == null) {
            return;
        }
        this.f48295vf.m51963a(c7046wM27112i.m27393tb());
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.f48288jq;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.f48288jq = map;
    }

    /* JADX INFO: renamed from: vf */
    private void m51716vf(ViewGroup viewGroup, C7047y c7047y) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !c7047y.m27458e()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51721vf(double d, double d2, double d3, double d4, float f) {
        this.f48295vf.m51976t(d);
        this.f48295vf.m51965dt(d2);
        this.f48295vf.m51971i(d3);
        this.f48295vf.m51987w(d4);
        this.f48295vf.m51981vf(f);
        this.f48295vf.m51961a(f);
        this.f48295vf.m51977t(f);
        this.f48295vf.m51966dt(f);
    }

    /* JADX INFO: renamed from: vf */
    public void m51722vf(int i, String str) {
        this.f48295vf.m51985vf(false);
        this.f48295vf.m51962a(i);
        this.f48295vf.m51984vf(str);
        this.f48283dt.mo40382vf(this.f48295vf);
    }

    public void setMuteListener(InterfaceC8489a interfaceC8489a) {
        this.f48297y = interfaceC8489a;
    }

    public void setDislikeView(View view) {
        this.f48296w.mo39733a(view);
    }

    public InterfaceC10662z getRenderListener() {
        return this.f48283dt;
    }

    public InterfaceC9850vf getDynamicClickListener() {
        return this.f48296w;
    }

    @Override // com.byazt.p702um.InterfaceC10234vf
    /* JADX INFO: renamed from: b_ */
    public void mo34347b_(int i) {
        DynamicBaseWidget dynamicBaseWidget = this.f48287i;
        if (dynamicBaseWidget == null) {
            return;
        }
        dynamicBaseWidget.m51693vf(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m51720vf() {
        m51724vf(this.f48287i, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m51718a() {
        m51724vf(this.f48287i, 4);
    }

    /* JADX INFO: renamed from: vf */
    public void m51724vf(DynamicBaseWidget dynamicBaseWidget, int i) {
        if (dynamicBaseWidget == null) {
            return;
        }
        if (dynamicBaseWidget.getBeginInvisibleAndShow()) {
            dynamicBaseWidget.setVisibility(i);
            View view = dynamicBaseWidget.f48222lg;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = dynamicBaseWidget.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (dynamicBaseWidget.getChildAt(i2) instanceof DynamicBaseWidget) {
                m51724vf((DynamicBaseWidget) dynamicBaseWidget.getChildAt(i2), i);
            }
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8490dt
    /* JADX INFO: renamed from: vf */
    public void mo34448vf(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.f48298z.size(); i3++) {
            if (this.f48298z.get(i3) != null) {
                this.f48298z.get(i3).mo38847vf(charSequence, i == 1, i2, z);
            }
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8490dt
    public void setSoundMute(boolean z) {
        InterfaceC8489a interfaceC8489a = this.f48297y;
        if (interfaceC8489a != null) {
            interfaceC8489a.setSoundMute(z);
        }
    }

    public void setTimeUpdate(int i) {
        this.f48290l.setTimeUpdate(i);
    }

    public ViewGroup getTimeOut() {
        return this.f48285g;
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.f48285g = viewGroup;
    }

    public int getTimedown() {
        return this.f48284fo;
    }

    public void setTimedown(int i) {
        this.f48284fo = i;
    }

    public List<InterfaceC8492t> getTimeOutListener() {
        return this.f48298z;
    }

    public void setTimeOutListener(InterfaceC8492t interfaceC8492t) {
        this.f48298z.add(interfaceC8492t);
    }

    public void setVideoListener(InterfaceC8491i interfaceC8491i) {
        this.f48290l = interfaceC8491i;
    }

    public int getScoreCountWithIcon() {
        return this.f48286h;
    }

    public void setScoreCountWithIcon(int i) {
        this.f48286h = i;
    }

    public int getLogoUnionHeight() {
        return this.f48289ju;
    }

    public void setLogoUnionHeight(int i) {
        this.f48289ju = i;
    }

    public C10653ju getRenderRequest() {
        return this.f48291lg;
    }
}
