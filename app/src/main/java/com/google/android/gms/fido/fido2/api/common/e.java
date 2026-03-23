package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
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
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 2:
                    bArr = y72.g(parcel, C);
                    break;
                case 3:
                    d = y72.z(parcel, C);
                    break;
                case 4:
                    str = y72.p(parcel, C);
                    break;
                case 5:
                    arrayList = y72.t(parcel, C, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    num = y72.F(parcel, C);
                    break;
                case 7:
                    tokenBinding = (TokenBinding) y72.o(parcel, C, TokenBinding.CREATOR);
                    break;
                case 8:
                    str2 = y72.p(parcel, C);
                    break;
                case 9:
                    authenticationExtensions = (AuthenticationExtensions) y72.o(parcel, C, AuthenticationExtensions.CREATOR);
                    break;
                case 10:
                    l = y72.H(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new PublicKeyCredentialRequestOptions(bArr, d, str, arrayList, num, tokenBinding, str2, authenticationExtensions, l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PublicKeyCredentialRequestOptions[i];
    }
}
