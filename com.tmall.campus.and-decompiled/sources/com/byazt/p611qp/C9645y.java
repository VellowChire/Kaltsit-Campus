package com.byazt.p611qp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qp.y */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9645y implements InterfaceC9641mj.vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9641mj.vf f43283a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43284vf;

    public C9645y(InterfaceC9641mj.vf vfVar) {
        this.f43283a = vfVar;
    }

    public C9645y(Function function) {
        this.f43284vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                Object c9636g = sparseArray.get(1);
                if (c9636g != null) {
                    c9636g = new C9636g((Function) c9636g);
                }
                this.f43283a.onCompletion((InterfaceC9641mj) c9636g);
                break;
            case 2:
                Object c9636g2 = sparseArray.get(1);
                Object obj2 = sparseArray.get(2);
                if (c9636g2 != null) {
                    c9636g2 = new C9636g((Function) c9636g2);
                }
                this.f43283a.onRenderStart((InterfaceC9641mj) c9636g2, ((Long) obj2).longValue());
                break;
            case 3:
                Object c9636g3 = sparseArray.get(1);
                if (c9636g3 != null) {
                    c9636g3 = new C9636g((Function) c9636g3);
                }
                this.f43283a.onPrepared((InterfaceC9641mj) c9636g3);
                break;
            case 4:
                Object c9636g4 = sparseArray.get(1);
                Object c9634dt = sparseArray.get(2);
                if (c9636g4 != null) {
                    c9636g4 = new C9636g((Function) c9636g4);
                }
                if (c9634dt != null) {
                    c9634dt = new C9634dt((Function) c9634dt);
                }
                this.f43283a.onError((InterfaceC9641mj) c9636g4, (InterfaceC9642t) c9634dt);
                break;
            case 5:
                Object c9636g5 = sparseArray.get(1);
                Object obj3 = sparseArray.get(2);
                if (c9636g5 != null) {
                    c9636g5 = new C9636g((Function) c9636g5);
                }
                this.f43283a.onSeekCompletion((InterfaceC9641mj) c9636g5, ((Boolean) obj3).booleanValue());
                break;
            case 6:
                Object c9636g6 = sparseArray.get(1);
                if (c9636g6 != null) {
                    c9636g6 = new C9636g((Function) c9636g6);
                }
                this.f43283a.onRelease((InterfaceC9641mj) c9636g6);
                break;
            case 7:
                Object c9636g7 = sparseArray.get(1);
                Object obj4 = sparseArray.get(2);
                Object obj5 = sparseArray.get(3);
                if (c9636g7 != null) {
                    c9636g7 = new C9636g((Function) c9636g7);
                }
                this.f43283a.onVideoSizeChanged((InterfaceC9641mj) c9636g7, ((Integer) obj4).intValue(), ((Integer) obj5).intValue());
                break;
            case 8:
                Object c9636g8 = sparseArray.get(1);
                Object obj6 = sparseArray.get(2);
                Object obj7 = sparseArray.get(3);
                Object obj8 = sparseArray.get(4);
                if (c9636g8 != null) {
                    c9636g8 = new C9636g((Function) c9636g8);
                }
                this.f43283a.onBufferStart((InterfaceC9641mj) c9636g8, ((Integer) obj6).intValue(), ((Integer) obj7).intValue(), ((Integer) obj8).intValue());
                break;
            case 9:
                Object c9636g9 = sparseArray.get(1);
                Object obj9 = sparseArray.get(2);
                if (c9636g9 != null) {
                    c9636g9 = new C9636g((Function) c9636g9);
                }
                this.f43283a.onBufferEnd((InterfaceC9641mj) c9636g9, ((Integer) obj9).intValue());
                break;
            case 10:
                Object c9636g10 = sparseArray.get(1);
                Object obj10 = sparseArray.get(2);
                if (c9636g10 != null) {
                    c9636g10 = new C9636g((Function) c9636g10);
                }
                this.f43283a.onBufferingUpdate((InterfaceC9641mj) c9636g10, ((Integer) obj10).intValue());
                break;
            case 11:
                Object c9636g11 = sparseArray.get(1);
                Object obj11 = sparseArray.get(2);
                Object obj12 = sparseArray.get(3);
                if (c9636g11 != null) {
                    c9636g11 = new C9636g((Function) c9636g11);
                }
                this.f43283a.onPlayPositionUpdate((InterfaceC9641mj) c9636g11, ((Long) obj11).longValue(), ((Long) obj12).longValue());
                break;
            case 12:
                Object c9636g12 = sparseArray.get(1);
                Object obj13 = sparseArray.get(2);
                Object obj14 = sparseArray.get(3);
                if (c9636g12 != null) {
                    c9636g12 = new C9636g((Function) c9636g12);
                }
                this.f43283a.onMonitorLog((InterfaceC9641mj) c9636g12, (JSONObject) obj13, (String) obj14);
                break;
            case 13:
                Object c9636g13 = sparseArray.get(1);
                if (c9636g13 != null) {
                    c9636g13 = new C9636g((Function) c9636g13);
                }
                this.f43283a.onPause((InterfaceC9641mj) c9636g13);
                break;
            case 14:
                Object c9636g14 = sparseArray.get(1);
                if (c9636g14 != null) {
                    c9636g14 = new C9636g((Function) c9636g14);
                }
                this.f43283a.onResume((InterfaceC9641mj) c9636g14);
                break;
            case 15:
                Object c9636g15 = sparseArray.get(1);
                if (c9636g15 != null) {
                    c9636g15 = new C9636g((Function) c9636g15);
                }
                this.f43283a.onStart((InterfaceC9641mj) c9636g15);
                break;
        }
        return null;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onBufferEnd(InterfaceC9641mj interfaceC9641mj, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Integer.valueOf(i));
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onBufferStart(InterfaceC9641mj interfaceC9641mj, int i, int i2, int i3) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(3, Integer.valueOf(i2));
        sparseArray.put(4, Integer.valueOf(i3));
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onBufferingUpdate(InterfaceC9641mj interfaceC9641mj, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Integer.valueOf(i));
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onCompletion(InterfaceC9641mj interfaceC9641mj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onError(InterfaceC9641mj interfaceC9641mj, InterfaceC9642t interfaceC9642t) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        if (interfaceC9642t != null) {
            interfaceC9642t = new C9634dt(interfaceC9642t);
        }
        sparseArray.put(2, interfaceC9642t);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onMonitorLog(InterfaceC9641mj interfaceC9641mj, JSONObject jSONObject, String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, str);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onPause(InterfaceC9641mj interfaceC9641mj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onPlayPositionUpdate(InterfaceC9641mj interfaceC9641mj, long j, long j2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Long.valueOf(j));
        sparseArray.put(3, Long.valueOf(j2));
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onPrepared(InterfaceC9641mj interfaceC9641mj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onRelease(InterfaceC9641mj interfaceC9641mj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onRenderStart(InterfaceC9641mj interfaceC9641mj, long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Long.valueOf(j));
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onResume(InterfaceC9641mj interfaceC9641mj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onSeekCompletion(InterfaceC9641mj interfaceC9641mj, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Boolean.valueOf(z));
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onStart(InterfaceC9641mj interfaceC9641mj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        this.f43284vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj.vf
    public void onVideoSizeChanged(InterfaceC9641mj interfaceC9641mj, int i, int i2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        if (interfaceC9641mj != null) {
            interfaceC9641mj = new C9636g(interfaceC9641mj);
        }
        sparseArray.put(1, interfaceC9641mj);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(3, Integer.valueOf(i2));
        this.f43284vf.apply(sparseArray);
    }
}
