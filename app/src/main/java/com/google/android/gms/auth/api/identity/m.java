package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.oi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        PublicKeyCredential publicKeyCredential = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    str = oi2.p(parcel, C);
                    break;
                case 2:
                    str2 = oi2.p(parcel, C);
                    break;
                case 3:
                    str3 = oi2.p(parcel, C);
                    break;
                case 4:
                    str4 = oi2.p(parcel, C);
                    break;
                case 5:
                    uri = (Uri) oi2.o(parcel, C, Uri.CREATOR);
                    break;
                case 6:
                    str5 = oi2.p(parcel, C);
                    break;
                case 7:
                    str6 = oi2.p(parcel, C);
                    break;
                case 8:
                    str7 = oi2.p(parcel, C);
                    break;
                case 9:
                    publicKeyCredential = (PublicKeyCredential) oi2.o(parcel, C, PublicKeyCredential.CREATOR);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new SignInCredential(str, str2, str3, str4, uri, str5, str6, str7, publicKeyCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SignInCredential[i];
    }
}
