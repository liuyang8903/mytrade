package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import defpackage.oi2;
import defpackage.pi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x implements Parcelable.Creator {
    static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, getServiceRequest.m);
        pi2.l(parcel, 2, getServiceRequest.n);
        pi2.l(parcel, 3, getServiceRequest.o);
        pi2.t(parcel, 4, getServiceRequest.p, false);
        pi2.k(parcel, 5, getServiceRequest.q, false);
        pi2.w(parcel, 6, getServiceRequest.r, i, false);
        pi2.e(parcel, 7, getServiceRequest.s, false);
        pi2.r(parcel, 8, getServiceRequest.t, i, false);
        pi2.w(parcel, 10, getServiceRequest.u, i, false);
        pi2.w(parcel, 11, getServiceRequest.v, i, false);
        pi2.c(parcel, 12, getServiceRequest.w);
        pi2.l(parcel, 13, getServiceRequest.x);
        pi2.c(parcel, 14, getServiceRequest.y);
        pi2.t(parcel, 15, getServiceRequest.m0(), false);
        pi2.b(parcel, a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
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
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    i = oi2.E(parcel, C);
                    break;
                case 2:
                    i2 = oi2.E(parcel, C);
                    break;
                case 3:
                    i3 = oi2.E(parcel, C);
                    break;
                case 4:
                    str = oi2.p(parcel, C);
                    break;
                case 5:
                    iBinder = oi2.D(parcel, C);
                    break;
                case 6:
                    scopeArr = (Scope[]) oi2.s(parcel, C, Scope.CREATOR);
                    break;
                case 7:
                    bundle = oi2.f(parcel, C);
                    break;
                case 8:
                    account = (Account) oi2.o(parcel, C, Account.CREATOR);
                    break;
                case 9:
                default:
                    oi2.K(parcel, C);
                    break;
                case 10:
                    featureArr = (Feature[]) oi2.s(parcel, C, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) oi2.s(parcel, C, Feature.CREATOR);
                    break;
                case 12:
                    z = oi2.w(parcel, C);
                    break;
                case 13:
                    i4 = oi2.E(parcel, C);
                    break;
                case 14:
                    z2 = oi2.w(parcel, C);
                    break;
                case 15:
                    str2 = oi2.p(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new GetServiceRequest(i, i2, i3, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z, i4, z2, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
