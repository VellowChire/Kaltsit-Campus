package com.byazt.p511lx;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.ckr.C7385dt;
import com.byazt.hqs.C8151vf;
import com.byazt.p288bt.InterfaceC7273a;
import com.byazt.p288bt.InterfaceC7275i;
import com.byazt.p291bw.C7303vf;
import com.byazt.p321de.C7494fo;
import com.byazt.p321de.C7496i;
import com.byazt.p321de.InterfaceC7492a;
import com.byazt.p321de.InterfaceC7500w;
import com.byazt.p321de.InterfaceC7501y;
import com.byazt.p332dr.C7548t;
import com.byazt.p559ob.C9274vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p594pu.C9527vf;
import com.byazt.p617qv.InterfaceC9671dt;
import com.byazt.p617qv.InterfaceC9674vf;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p813zj.C11071vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.lx.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 120})
public class C8871mj extends AbstractC8868dt {

    /* JADX INFO: renamed from: fo */
    public C8151vf f39272fo;

    /* JADX INFO: renamed from: z */
    public C7548t f39273z;

    public C8871mj(InterfaceC9886vf interfaceC9886vf, C7548t c7548t) {
        super(interfaceC9886vf);
        this.f39273z = c7548t;
    }

    @Override // com.byazt.p511lx.AbstractC8868dt
    public <T> T callMethod(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        InterfaceC9674vf interfaceC9674vf;
        InterfaceC9674vf interfaceC9674vf2;
        if (i == 8130) {
            if (getAdType() == 5) {
                if (getSubAdType() == 5) {
                    InterfaceC9674vf interfaceC9674vf3 = this.f46782w;
                    if (interfaceC9674vf3 != null) {
                        interfaceC9674vf3.mo33336vf(null);
                    }
                } else {
                    InterfaceC7492a interfaceC7492a = this.f46780vf;
                    if (interfaceC7492a != null) {
                        interfaceC7492a.mo32039vf(null);
                    }
                }
            } else if (getAdType() == 9 && (interfaceC9674vf2 = this.f46782w) != null) {
                interfaceC9674vf2.mo33336vf(null);
            }
        } else if (i == 8113) {
            if (getAdType() == 5) {
                if (getSubAdType() == 5) {
                    InterfaceC9674vf interfaceC9674vf4 = this.f46782w;
                    if (interfaceC9674vf4 != null) {
                        interfaceC9674vf4.mo33334vf();
                    }
                } else {
                    InterfaceC7492a interfaceC7492a2 = this.f46780vf;
                    if (interfaceC7492a2 != null) {
                        interfaceC7492a2.mo32038vf();
                    }
                }
            } else if (getAdType() == 9 && (interfaceC9674vf = this.f46782w) != null) {
                interfaceC9674vf.mo33334vf();
            }
        } else if (i == 8131) {
            if (this.f39273z != null) {
                this.f39273z.nativeDislikeClick(this, pluginValueSet.stringValue(8036));
            }
        } else if (i == 8132) {
            InterfaceC9886vf interfaceC9886vf = ((AbstractC8868dt) this).f39265g;
            if (interfaceC9886vf != null) {
                C9274vf.m43829vf(interfaceC9886vf.mo47746a());
            }
            if (this.f39272fo != null) {
                this.f39272fo.mo31585vf(pluginValueSet.intValue(8038), pluginValueSet.stringValue(8039), false);
            }
        } else if (i == 8133) {
            float fFloatValue = pluginValueSet.floatValue(8040);
            float fFloatValue2 = pluginValueSet.floatValue(8041);
            if (getAdType() == 5) {
                if (getSubAdType() == 5) {
                    InterfaceC9674vf interfaceC9674vf5 = this.f46782w;
                    if (interfaceC9674vf5 instanceof InterfaceC9671dt) {
                        ((InterfaceC9671dt) interfaceC9674vf5).mo33335vf(fFloatValue, fFloatValue2);
                    }
                } else {
                    InterfaceC7492a interfaceC7492a3 = this.f46780vf;
                    if (interfaceC7492a3 instanceof InterfaceC7500w) {
                        ((InterfaceC7500w) interfaceC7492a3).mo32086vf(fFloatValue, fFloatValue2);
                    }
                }
            } else if (getAdType() == 9) {
                InterfaceC9674vf interfaceC9674vf6 = this.f46782w;
                if (interfaceC9674vf6 instanceof InterfaceC9671dt) {
                    ((InterfaceC9671dt) interfaceC9674vf6).mo33335vf(fFloatValue, fFloatValue2);
                }
            }
        } else if (i == 8134) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            View view = (View) pluginValueSet.objectValue(8042, View.class);
            if (getAdType() == 5) {
                if (getSubAdType() == 5) {
                    InterfaceC9674vf interfaceC9674vf7 = this.f46782w;
                    if (interfaceC9674vf7 instanceof InterfaceC9671dt) {
                        ((InterfaceC9671dt) interfaceC9674vf7).mo33337vf(view, strStringValue, iIntValue);
                    }
                } else {
                    InterfaceC7492a interfaceC7492a4 = this.f46780vf;
                    if (interfaceC7492a4 instanceof InterfaceC7500w) {
                        ((InterfaceC7500w) interfaceC7492a4).mo32087vf(view, strStringValue, iIntValue);
                    }
                }
            } else if (getAdType() == 9) {
                InterfaceC9674vf interfaceC9674vf8 = this.f46782w;
                if (interfaceC9674vf8 instanceof InterfaceC9671dt) {
                    ((InterfaceC9671dt) interfaceC9674vf8).mo33337vf(view, strStringValue, iIntValue);
                }
            }
        } else if (i == 8140) {
            String strStringValue2 = pluginValueSet.stringValue(8045);
            String strStringValue3 = pluginValueSet.stringValue(8046);
            int iIntValue2 = pluginValueSet.intValue(8047);
            String strStringValue4 = pluginValueSet.stringValue(8048);
            String strStringValue5 = pluginValueSet.stringValue(8049);
            String strStringValue6 = pluginValueSet.stringValue(8050);
            int iIntValue3 = pluginValueSet.intValue(8051);
            int iIntValue4 = pluginValueSet.intValue(8052);
            List<String> list = (List) pluginValueSet.objectValue(8053, List.class);
            String strStringValue7 = pluginValueSet.stringValue(8054);
            boolean zBooleanValue = pluginValueSet.booleanValue(8055);
            String strStringValue8 = pluginValueSet.stringValue(8056);
            String strStringValue9 = pluginValueSet.stringValue(8057);
            Object objObjectValue = pluginValueSet.objectValue(8036, Object.class);
            String strStringValue10 = pluginValueSet.stringValue(8058);
            double dDoubleValue = pluginValueSet.doubleValue(8016);
            boolean zBooleanValue2 = pluginValueSet.booleanValue(8033);
            int iIntValue5 = pluginValueSet.intValue(8060);
            String strStringValue11 = pluginValueSet.stringValue(8061);
            String strStringValue12 = pluginValueSet.stringValue(8061);
            long jLongValue = pluginValueSet.longValue(8078);
            String strStringValue13 = pluginValueSet.stringValue(8079);
            Map<String, String> map = (Map) pluginValueSet.objectValue(8427, Map.class);
            String strStringValue14 = pluginValueSet.stringValue(8080);
            String strStringValue15 = pluginValueSet.stringValue(8081);
            double dDoubleValue2 = pluginValueSet.doubleValue(8082);
            int iIntValue6 = pluginValueSet.intValue(8059);
            String strStringValue16 = pluginValueSet.stringValue(8551);
            String strStringValue17 = pluginValueSet.stringValue(8559);
            int iIntValue7 = pluginValueSet.intValue(8553);
            setTitle(strStringValue2);
            setAdDescription(strStringValue3);
            setAppSize(iIntValue2);
            setIconUrl(strStringValue4);
            setSource(strStringValue5);
            setImageUrl(strStringValue6);
            setImageHeight(iIntValue3);
            setImageWidth(iIntValue4);
            setImages(list);
            setPackageName(strStringValue7);
            setIsAppDownload(zBooleanValue);
            setAppName(strStringValue8);
            setAuthorName(strStringValue9);
            if (TextUtils.equals(getAdNetWorkName(), "baidu")) {
                putExtraMsg(MediationConstant.BAIDU_DISLIKE_INFO, objObjectValue);
            }
            setLevelTag(strStringValue10);
            setCpm(dDoubleValue);
            setExpressAd(zBooleanValue2);
            setImageMode(iIntValue5);
            setActionText(strStringValue11);
            setStore(strStringValue12);
            setPackageSizeBytes(jLongValue);
            setPermissionsUrl(strStringValue13);
            setPermissionsMap(map);
            setPrivacyAgreement(strStringValue14);
            setVersionName(strStringValue15);
            setRating(dDoubleValue2);
            setInteractionType(iIntValue6);
            setFunctionDescUrl(strStringValue16);
            setRegUrl(strStringValue17);
            setSupportRender(iIntValue7);
        } else {
            if (i == 8143) {
                return (T) Double.valueOf(getCpm());
            }
            if (i == 8145) {
                InterfaceC7501y interfaceC7501y = this.f46707a;
                if (interfaceC7501y != null) {
                    interfaceC7501y.mo32088a();
                }
            } else if (i == 8146) {
                InterfaceC7501y interfaceC7501y2 = this.f46707a;
                if (interfaceC7501y2 != null) {
                    interfaceC7501y2.mo32091t();
                }
            } else if (i == 8118) {
                InterfaceC7501y interfaceC7501y3 = this.f46707a;
                if (interfaceC7501y3 != null) {
                    interfaceC7501y3.mo32090i();
                }
            } else if (i == 8117) {
                int iIntValue8 = pluginValueSet.intValue(8014);
                String strStringValue18 = pluginValueSet.stringValue(8015);
                InterfaceC7501y interfaceC7501y4 = this.f46707a;
                if (interfaceC7501y4 != null) {
                    interfaceC7501y4.mo32094vf(new C7303vf(iIntValue8, strStringValue18));
                }
            } else if (i == 8150) {
                InterfaceC7501y interfaceC7501y5 = this.f46707a;
                if (interfaceC7501y5 != null) {
                    interfaceC7501y5.mo32089dt();
                }
            } else if (i == 1025) {
                if (this.f46707a != null) {
                    this.f46707a.mo32093vf(pluginValueSet.longValue(8072), pluginValueSet.longValue(8073));
                }
            } else if (i == 8152) {
                InterfaceC7273a interfaceC7273a = this.f46771t;
                if (interfaceC7273a != null) {
                    interfaceC7273a.mo27523vf();
                }
            } else if (i == 8153) {
                InterfaceC7273a interfaceC7273a2 = this.f46771t;
                if (interfaceC7273a2 != null) {
                    interfaceC7273a2.mo27521a();
                }
            } else if (i == 8187) {
                if (this.f46771t != null) {
                    this.f46771t.mo27524vf(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.intValue(8064), pluginValueSet.intValue(8065), "", "");
                }
            } else if (i == 8155) {
                if (this.f46771t != null) {
                    this.f46771t.mo27526vf(pluginValueSet.longValue(8062), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8156) {
                if (this.f46771t != null) {
                    this.f46771t.mo27527vf(pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8157) {
                if (this.f46771t != null) {
                    this.f46771t.mo27522a(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8158) {
                if (this.f46771t != null) {
                    this.f46771t.mo27525vf(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else {
                if (i == 8160) {
                    return (T) Boolean.valueOf(isUseCustomVideo());
                }
                if (i == 6069) {
                    return (T) Integer.valueOf(getImageMode());
                }
                if (i == 8185) {
                    C8151vf c8151vf = this.f39272fo;
                    if (c8151vf != null) {
                        c8151vf.mo31608vf();
                    }
                } else if (i == 8184) {
                    C8151vf c8151vf2 = this.f39272fo;
                    if (c8151vf2 != null) {
                        c8151vf2.mo31607a();
                    }
                } else {
                    if (i == 8196) {
                        return (T) Boolean.valueOf(isExpressAd());
                    }
                    if (i == 8197) {
                        InterfaceC7275i interfaceC7275i = this.f46722dt;
                        if (interfaceC7275i != null) {
                            interfaceC7275i.mo30207vf();
                        }
                    } else if (i == 8227) {
                        if (pluginValueSet != null) {
                            putExtraMsg((Map) pluginValueSet.objectValue(8075, Map.class));
                        }
                    } else if (i == 6107 && this.f46739i != null) {
                        this.f46739i.mo32057vf(pluginValueSet.intValue(20055));
                    }
                }
            }
        }
        return (T) C11071vf.m54014vf(cls);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void setDislikeCallback(Activity activity, C8151vf c8151vf) {
        this.f39272fo = c8151vf;
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6085).m43890vf(Void.class).m43889vf(20033, activity).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void render() {
        super.render();
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6083).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public View getAdView() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6081).m43890vf(View.class).m43887a());
            if (objApply instanceof View) {
                return (View) objApply;
            }
            return null;
        }
        return super.getAdView();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public View getVideoView() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6164).m43890vf(View.class).m43887a());
            if (objApply instanceof View) {
                return (View) objApply;
            }
            return null;
        }
        return super.getVideoView();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDislike() {
        try {
            if (((AbstractC8868dt) this).f39266y != null) {
                Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8135).m43890vf(Boolean.class).m43887a());
                if (objApply instanceof Boolean) {
                    return ((Boolean) objApply).booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return super.hasDislike();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Integer isReadyStatus() {
        return AbstractC8868dt.isReadyStatus(((AbstractC8868dt) this).f39266y);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void registerViewForInteraction(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
        super.registerViewForInteraction(activity, viewGroup, list, list2, list3, c7494fo, list4);
        m41271vf(activity, viewGroup, list, list2, list3, c7494fo, list4);
    }

    /* JADX INFO: renamed from: vf */
    private void m41271vf(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7494fo c7494fo, List<View> list4) {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8159).m43890vf(Void.class).m43889vf(20033, activity).m43889vf(8067, viewGroup).m43889vf(8068, list).m43889vf(8069, list2).m43889vf(8070, list3).m43889vf(8071, C7494fo.m32043vf(c7494fo)).m43889vf(8053, list4).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public String getReqId() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8147).m43890vf(String.class).m43887a());
            if (objApply instanceof String) {
                return objApply.toString();
            }
            return null;
        }
        return super.getReqId();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public int getVideoWidth() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8161).m43890vf(Integer.class).m43887a());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
            return 0;
        }
        return super.getVideoWidth();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public int getVideoHeight() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8162).m43890vf(Integer.class).m43887a());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
            return 0;
        }
        return super.getVideoWidth();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public String getVideoUrl() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8163).m43890vf(String.class).m43887a());
            return objApply instanceof String ? objApply.toString() : "";
        }
        return super.getVideoUrl();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public AbstractC9902l getVideoCoverImage() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8269).m43890vf(Map.class).m43887a());
            if (objApply instanceof Map) {
                Map map = (Map) objApply;
                Object obj = map.get("imgUrl");
                final Object obj2 = map.get("width");
                final Object obj3 = map.get("height");
                final Object obj4 = map.get("valid");
                final Object obj5 = map.get("duration");
                if (obj instanceof String) {
                    final String str = (String) obj;
                    if (!TextUtils.isEmpty(str)) {
                        return new AbstractC9902l() { // from class: com.byazt.lx.mj.1
                            @Override // com.byazt.p649se.AbstractC9902l
                            public int getHeight() {
                                Object obj6 = obj3;
                                if (obj6 instanceof Integer) {
                                    return ((Integer) obj6).intValue();
                                }
                                return 0;
                            }

                            @Override // com.byazt.p649se.AbstractC9902l
                            public int getWidth() {
                                Object obj6 = obj2;
                                if (obj6 instanceof Integer) {
                                    return ((Integer) obj6).intValue();
                                }
                                return 0;
                            }

                            @Override // com.byazt.p649se.AbstractC9902l
                            public String getImageUrl() {
                                return str;
                            }

                            @Override // com.byazt.p649se.AbstractC9902l
                            public double getDuration() {
                                Object obj6 = obj5;
                                if (obj6 instanceof Double) {
                                    return ((Double) obj6).doubleValue();
                                }
                                return 0.0d;
                            }

                            @Override // com.byazt.p649se.AbstractC9902l
                            public boolean isValid() {
                                Object obj6 = obj4;
                                return (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
                            }
                        };
                    }
                }
            }
        }
        return super.getVideoCoverImage();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Bitmap getAdLogo() {
        if (TextUtils.equals(getAdnName(), "gdt")) {
            return C7385dt.m31128vf(2);
        }
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8267).m43890vf(Bitmap.class).m43887a());
            if (objApply instanceof Bitmap) {
                return (Bitmap) objApply;
            }
            return null;
        }
        return super.getAdLogo();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public double getVideoDuration() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8268).m43890vf(Double.class).m43887a());
            if (objApply instanceof Double) {
                return ((Double) objApply).doubleValue();
            }
            return 0.0d;
        }
        return super.getVideoDuration();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public C7496i getGMNativeCustomVideoReporter() {
        if (((AbstractC8868dt) this).f39266y == null) {
            return null;
        }
        Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8320).m43890vf(Function.class).m43887a());
        if (objApply instanceof Function) {
            return C9527vf.m45664vf((Function) objApply);
        }
        return null;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void pauseAppDownload() {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8191).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void resumeAppDownload() {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8192).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void cancelDownload() {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(6093).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public int getDownloadStatus() {
        if (((AbstractC8868dt) this).f39266y != null) {
            Object objApply = ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8193).m43890vf(Integer.class).m43887a());
            if (objApply instanceof Integer) {
                return ((Integer) objApply).intValue();
            }
            return 0;
        }
        return super.getDownloadStatus();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void dislikeClick(String str, Map<String, Object> map) {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8194).m43890vf(Integer.class).m43889vf(8036, str).m43889vf(8075, map).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void unregisterView() {
        if (((AbstractC8868dt) this).f39266y != null) {
            ((AbstractC8868dt) this).f39266y.apply(C9289dt.m43885vf().m43888vf(8195).m43890vf(Void.class).m43887a());
        }
    }
}
