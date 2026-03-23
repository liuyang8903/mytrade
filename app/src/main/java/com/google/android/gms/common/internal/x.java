package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import defpackage.y72;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x implements Parcelable.Creator {
    static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, getServiceRequest.m);
        z72.l(parcel, 2, getServiceRequest.n);
        z72.l(parcel, 3, getServiceRequest.o);
        z72.t(parcel, 4, getServiceRequest.p, false);
        z72.k(parcel, 5, getServiceRequest.q, false);
        z72.w(parcel, 6, getServiceRequest.r, i, false);
        z72.e(parcel, 7, getServiceRequest.s, false);
        z72.r(parcel, 8, getServiceRequest.t, i, false);
        z72.w(parcel, 10, getServiceRequest.u, i, false);
        z72.w(parcel, 11, getServiceRequest.v, i, false);
        z72.c(parcel, 12, getServiceRequest.w);
        z72.l(parcel, 13, getServiceRequest.x);
        z72.c(parcel, 14, getServiceRequest.y);
        z72.t(parcel, 15, getServiceRequest.c0(), false);
        z72.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        Scope[] scopeArr = GetServiceRequest.A;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.B;
        Feature[] featureArr2 = featureArr;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        boolean z2 = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    break;
                case 2:
                    i2 = y72.E(parcel, C);
                    break;
                case 3:
                    i3 = y72.E(parcel, C);
                    break;
                case 4:
                    str = y72.p(parcel, C);
                    break;
                case 5:
                    iBinder = y72.D(parcel, C);
                    break;
                case 6:
                    scopeArr = (Scope[]) y72.s(parcel, C, Scope.CREATOR);
                    break;
                case 7:
                    bundle = y72.f(parcel, C);
                    break;
                case 8:
                    account = (Account) y72.o(parcel, C, Account.CREATOR);
                    break;
                case 9:
                default:
                    y72.K(parcel, C);
                    break;
                case 10:
                    featureArr = (Feature[]) y72.s(parcel, C, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) y72.s(parcel, C, Feature.CREATOR);
                    break;
                case 12:
                    z = y72.w(parcel, C);
                    break;
                case 13:
                    i4 = y72.E(parcel, C);
                    break;
                case 14:
                    z2 = y72.w(parcel, C);
                    break;
                case 15:
                    str2 = y72.p(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new GetServiceRequest(i, i2, i3, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z, i4, z2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
