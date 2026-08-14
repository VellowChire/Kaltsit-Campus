package com.byazt.p332dr;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p515mb.C8894a;
import com.byazt.p575oy.C9420y;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE, 63})
public abstract class AbstractC7546a extends AbstractC7729dt implements InterfaceC8867a, InterfaceC8873vf {

    /* JADX INFO: renamed from: a */
    public boolean f31955a = false;

    /* JADX INFO: renamed from: t */
    public boolean f31956t = false;

    /* JADX INFO: renamed from: vf */
    public InterfaceC8867a f31957vf;

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        return null;
    }

    @Override // com.byazt.p511lx.InterfaceC8873vf
    public String getBiddingToken(Context context, C9885a c9885a, C10105a c10105a) {
        return null;
    }

    public abstract void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map);

    public AbstractC7546a(InterfaceC8867a interfaceC8867a) {
        this.f31957vf = interfaceC8867a;
    }

    @Override // com.byazt.p511lx.InterfaceC8873vf
    public final void adnStartLoad(final Context context, final C9885a c9885a, final C10105a c10105a, final Map<String, Object> map) {
        if (c9885a != null && (TextUtils.equals(MediationConstant.ADN_MINTEGRAL, c9885a.m47763ju()) || TextUtils.equals("baidu", c9885a.m47763ju()))) {
            C8653i.m40024t(new Runnable() { // from class: com.byazt.dr.a.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC7546a.this.m32224vf(context, c9885a, c10105a, map);
                }
            });
        } else {
            m32224vf(context, c9885a, c10105a, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m32224vf(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        this.f31955a = false;
        this.f31956t = false;
        if (C9420y.m44864qa().m44931sh()) {
            startLoad(context, c9885a, c10105a, map);
            m32226vf(c9885a);
            return;
        }
        try {
            startLoad(context, c9885a, c10105a, map);
            m32226vf(c9885a);
        } catch (Throwable th) {
            notifyLoadFail(new C7303vf(C8894a.m41371vf(th)));
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32226vf(C9885a c9885a) {
        if (c9885a != null) {
            C7036t.m27066a(c9885a.m47763ju(), c9885a.mo47746a(), c9885a.m47764l());
        }
    }

    public void notifyLoadSuccess(AbstractC10288t abstractC10288t) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(abstractC10288t);
        notifyLoadSuccess(arrayList);
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void notifyLoadSuccess(List<AbstractC10288t> list) {
        if (this.f31955a) {
            return;
        }
        this.f31955a = true;
        InterfaceC8867a interfaceC8867a = this.f31957vf;
        if (interfaceC8867a != null) {
            interfaceC8867a.notifyLoadSuccess(list);
        }
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void notifyLoadFail(C7303vf c7303vf) {
        this.f31956t = true;
        if (this.f31955a) {
            return;
        }
        this.f31955a = true;
        InterfaceC8867a interfaceC8867a = this.f31957vf;
        if (interfaceC8867a != null) {
            interfaceC8867a.notifyLoadFail(c7303vf);
        }
    }

    public void notifyVideoCache(AbstractC10288t abstractC10288t, C7303vf c7303vf) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(abstractC10288t);
        notifyVideoCache(arrayList, c7303vf);
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void notifyVideoCache(List<AbstractC10288t> list, C7303vf c7303vf) {
        InterfaceC8867a interfaceC8867a;
        if (this.f31956t || (interfaceC8867a = this.f31957vf) == null) {
            return;
        }
        interfaceC8867a.notifyVideoCache(list, c7303vf);
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void nativeDislikeClick(AbstractC10288t abstractC10288t, String str) {
        InterfaceC8867a interfaceC8867a = this.f31957vf;
        if (interfaceC8867a != null) {
            interfaceC8867a.nativeDislikeClick(abstractC10288t, str);
        }
    }

    public boolean hasNotifyFail() {
        return this.f31956t;
    }

    public boolean hasNotifySuccess() {
        return this.f31955a;
    }
}
