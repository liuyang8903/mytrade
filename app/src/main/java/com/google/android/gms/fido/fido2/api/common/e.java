package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        byte[] bArr = null;
        Double d = null;
        String str = null;
        ArrayList arrayList = null;
        Integer num = null;
        TokenBinding tokenBinding = null;
        String str2 = null;
        AuthenticationExtensions authenticationExtensions = null;
        Long l = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 2:
                    bArr = oi2.g(parcel, C);
                    break;
                case 3:
                    d = oi2.z(parcel, C);
                    break;
                case 4:
                    str = oi2.p(parcel, C);
                    break;
                case 5:
                    arrayList = oi2.t(parcel, C, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    num = oi2.F(parcel, C);
                    break;
                case 7:
                    tokenBinding = (TokenBinding) oi2.o(parcel, C, TokenBinding.CREATOR);
                    break;
                case 8:
                    str2 = oi2.p(parcel, C);
                    break;
                case 9:
                    authenticationExtensions = (AuthenticationExtensions) oi2.o(parcel, C, AuthenticationExtensions.CREATOR);
                    break;
                case 10:
                    l = oi2.H(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new PublicKeyCredentialRequestOptions(bArr, d, str, arrayList, num, tokenBinding, str2, authenticationExtensions, l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PublicKeyCredentialRequestOptions[i];
    }
}
