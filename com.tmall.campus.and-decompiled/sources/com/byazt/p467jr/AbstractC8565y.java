package com.byazt.p467jr;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.p321de.C7494fo;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p523mj.AbstractC8949a;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jr.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 509, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public abstract class AbstractC8565y extends AbstractC8562t {

    /* JADX INFO: renamed from: fo */
    public int f37721fo;

    /* JADX INFO: renamed from: l */
    public boolean f37722l;

    /* JADX INFO: renamed from: z */
    public int f37723z;

    public abstract void register(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo);

    public AbstractC8565y(AbstractC8949a abstractC8949a, Function<SparseArray<Object>, Object> function) {
        super(abstractC8949a, function);
        this.f37721fo = 0;
        this.f37723z = 0;
        this.f37722l = false;
    }

    public final void checkClick(InterfaceC8563vf interfaceC8563vf) {
        int i = this.f37723z;
        if (i < 60) {
            this.f37723z = i + 1;
            if (interfaceC8563vf != null) {
                interfaceC8563vf.mo39443vf();
                return;
            }
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter click方法回调次数需要小于60次");
    }

    public final void checkShow(InterfaceC8563vf interfaceC8563vf) {
        if (this.f37722l) {
            int i = this.f37721fo;
            if (i < 2) {
                this.f37721fo = i + 1;
                if (interfaceC8563vf != null) {
                    interfaceC8563vf.mo39443vf();
                    return;
                }
                return;
            }
            C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter show方法回调次数需要小于2次");
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, "自定义Adapter show方法回调必须由GroMore触发show时才会生效");
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void registerViewForInteraction(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
        super.registerViewForInteraction(activity, viewGroup, list, list2, list3, c7494fo, list4);
        try {
            this.f37722l = true;
            register(activity, viewGroup, list, list2, list3, c7494fo);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void render() {
        try {
            this.f37722l = true;
            if (((AbstractC8562t) this).f37719g != null) {
                ((AbstractC8562t) this).f37719g.apply(C9289dt.m43885vf().m43888vf(6083).m43890vf(Void.class).m43887a());
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
