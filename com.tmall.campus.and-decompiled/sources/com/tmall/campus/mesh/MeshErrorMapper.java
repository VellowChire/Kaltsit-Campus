package com.tmall.campus.mesh;

import com.mxchip.sdk.mesh.bean.MeshState;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.utils.BaseMapper;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MeshErrorMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/mesh/MeshErrorMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/mesh/constant/MeshError;", "Lcom/mxchip/sdk/mesh/bean/MeshState;", "()V", "transform", "data", "index", "", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MeshErrorMapper extends BaseMapper<MeshError, MeshState> {

    /* JADX INFO: compiled from: MeshErrorMapper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MeshState.values().length];
            try {
                iArr[MeshState.UUID_EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MeshState.NOT_INIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MeshState.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MeshState.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MeshState.TIME_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MeshState.DISCONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MeshState.DEVICE_NOT_SUPPORTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MeshState.PROVISIONING_UNICAST_ADDRESS_IS_NULL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MeshState.PROVISIONING_UNICAST_ADDRESS_INVALID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MeshState.PROVISIONING_UNICAST_ADDRESS_USED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MeshState.PROVISIONING_AUTHENTICATION_INPUT_WAITING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MeshState.PROVISIONING_CONFIRMATION_RECEIVED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[MeshState.PROVISIONING_RANDOM_RECEIVED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[MeshState.PROVISIONING_BIND_APP_KEY_FAILED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MeshState.PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[MeshState.PARAMETER_EMPTY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[MeshState.NODE_NOT_EXIST.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[MeshState.ELEMENT_NOT_EXIST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[MeshState.MODEL_NOT_EXIST.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[MeshState.MODEL_NOT_BOUND_APP_KEY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[MeshState.NET_KEY_NOT_EXIST.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[MeshState.APP_KEY_NOT_EXIST.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[MeshState.NET_KEY_EXIST.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[MeshState.APP_KEY_EXIST.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public MeshError transform(@NotNull MeshState data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        switch (WhenMappings.$EnumSwitchMapping$0[data.ordinal()]) {
            case 1:
                return MeshError.PROVISION_EMPTY_UUID;
            case 2:
                return MeshError.NOT_INIT;
            case 3:
                return MeshError.FAIL;
            case 4:
                return MeshError.SUCCESS;
            case 5:
                return MeshError.TIME_OUT;
            case 6:
                return MeshError.DISCONNECTED;
            case 7:
                return MeshError.DEVICE_NOT_SUPPORT;
            case 8:
                return MeshError.PROVISIONING_UNICAST_ADDRESS_IS_NULL;
            case 9:
                return MeshError.PROVISIONING_UNICAST_ADDRESS_INVALID;
            case 10:
                return MeshError.PROVISIONING_UNICAST_ADDRESS_USED;
            case 11:
                return MeshError.PROVISIONING_AUTHENTICATION_INPUT_WAITING;
            case 12:
                return MeshError.PROVISIONING_CONFIRMATION_RECEIVED;
            case 13:
                return MeshError.PROVISIONING_RANDOM_RECEIVED;
            case 14:
                return MeshError.PROVISIONING_BIND_APP_KEY_FAILED;
            case 15:
                return MeshError.PROVISIONING_CONFIG_COMPOSITION_DATA_FAILED;
            case 16:
                return MeshError.PARAMETER_EMPTY;
            case 17:
                return MeshError.NODE_NOT_EXIST;
            case 18:
                return MeshError.ELEMENT_NOT_EXIST;
            case 19:
                return MeshError.MODEL_NOT_EXIST;
            case 20:
                return MeshError.MODEL_NOT_BOUND_APP_KEY;
            case 21:
                return MeshError.NET_KEY_NOT_EXIST;
            case 22:
                return MeshError.APP_KEY_NOT_EXIST;
            case 23:
                return MeshError.NET_KEY_EXIST;
            case 24:
                return MeshError.APP_KEY_EXIST;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
