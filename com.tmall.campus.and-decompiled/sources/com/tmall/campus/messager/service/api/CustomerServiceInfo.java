package com.tmall.campus.messager.service.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/CustomerServiceInfo;", "Ljava/io/Serializable;", "customerPhoneList", "", "Lcom/tmall/campus/messager/service/api/CustomerPhone;", "(Ljava/util/List;)V", "getCustomerPhoneList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CustomerServiceInfo implements Serializable {

    @Nullable
    private final List<CustomerPhone> customerPhoneList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerServiceInfo copy$default(CustomerServiceInfo customerServiceInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = customerServiceInfo.customerPhoneList;
        }
        return customerServiceInfo.copy(list);
    }

    @Nullable
    public final List<CustomerPhone> component1() {
        return this.customerPhoneList;
    }

    @NotNull
    public final CustomerServiceInfo copy(@Nullable List<CustomerPhone> customerPhoneList) {
        return new CustomerServiceInfo(customerPhoneList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomerServiceInfo) && Intrinsics.areEqual(this.customerPhoneList, ((CustomerServiceInfo) other).customerPhoneList);
    }

    public int hashCode() {
        List<CustomerPhone> list = this.customerPhoneList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "CustomerServiceInfo(customerPhoneList=" + this.customerPhoneList + DinamicTokenizer.TokenRPR;
    }

    public CustomerServiceInfo(@Nullable List<CustomerPhone> list) {
        this.customerPhoneList = list;
    }

    @Nullable
    public final List<CustomerPhone> getCustomerPhoneList() {
        return this.customerPhoneList;
    }
}
