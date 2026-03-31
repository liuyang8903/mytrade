package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
        byte[] bArr = null;
        ArrayList arrayList = null;
        Double d = null;
        ArrayList arrayList2 = null;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
        Integer num = null;
        TokenBinding tokenBinding = null;
        String str = null;
        AuthenticationExtensions authenticationExtensions = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 2:
                    publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) oi2.o(parcel, C, PublicKeyCredentialRpEntity.CREATOR);
                    break;
                case 3:
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) oi2.o(parcel, C, PublicKeyCredentialUserEntity.CREATOR);
                    break;
                case 4:
                    bArr = oi2.g(parcel, C);
                    break;
                case 5:
                    arrayList = oi2.t(parcel, C, PublicKeyCredentialParameters.CREATOR);
                    break;
                case 6:
                    d = oi2.z(parcel, C);
                    break;
                case 7:
                    arrayList2 = oi2.t(parcel, C, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 8:
                    authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) oi2.o(parcel, C, AuthenticatorSelectionCriteria.CREATOR);
                    break;
                case 9:
                    num = oi2.F(parcel, C);
                    break;
                case 10:
                    tokenBinding = (TokenBinding) oi2.o(parcel, C, TokenBinding.CREATOR);
                    break;
                case 11:
                    str = oi2.p(parcel, C);
                    break;
                case 12:
                    authenticationExtensions = (AuthenticationExtensions) oi2.o(parcel, C, AuthenticationExtensions.CREATOR);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArr, arrayList, d, arrayList2, authenticatorSelectionCriteria, num, tokenBinding, str, authenticationExtensions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PublicKeyCredentialCreationOptions[i];
    }
}
