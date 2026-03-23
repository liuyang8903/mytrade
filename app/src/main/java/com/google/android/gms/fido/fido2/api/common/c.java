package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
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
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 2:
                    publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) y72.o(parcel, C, PublicKeyCredentialRpEntity.CREATOR);
                    break;
                case 3:
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) y72.o(parcel, C, PublicKeyCredentialUserEntity.CREATOR);
                    break;
                case 4:
                    bArr = y72.g(parcel, C);
                    break;
                case 5:
                    arrayList = y72.t(parcel, C, PublicKeyCredentialParameters.CREATOR);
                    break;
                case 6:
                    d = y72.z(parcel, C);
                    break;
                case 7:
                    arrayList2 = y72.t(parcel, C, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 8:
                    authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) y72.o(parcel, C, AuthenticatorSelectionCriteria.CREATOR);
                    break;
                case 9:
                    num = y72.F(parcel, C);
                    break;
                case 10:
                    tokenBinding = (TokenBinding) y72.o(parcel, C, TokenBinding.CREATOR);
                    break;
                case 11:
                    str = y72.p(parcel, C);
                    break;
                case 12:
                    authenticationExtensions = (AuthenticationExtensions) y72.o(parcel, C, AuthenticationExtensions.CREATOR);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArr, arrayList, d, arrayList2, authenticatorSelectionCriteria, num, tokenBinding, str, authenticationExtensions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PublicKeyCredentialCreationOptions[i];
    }
}
