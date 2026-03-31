package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        String str = null;
        Boolean bool = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 2) {
                str = oi2.p(parcel, C);
            } else if (v == 3) {
                bool = oi2.x(parcel, C);
            } else if (v == 4) {
                str2 = oi2.p(parcel, C);
            } else if (v != 5) {
                oi2.K(parcel, C);
            } else {
                str3 = oi2.p(parcel, C);
            }
        }
        oi2.u(parcel, L);
        return new AuthenticatorSelectionCriteria(str, bool, str2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AuthenticatorSelectionCriteria[i];
    }
}
