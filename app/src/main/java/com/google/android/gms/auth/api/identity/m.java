package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import defpackage.y72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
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
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    str = y72.p(parcel, C);
                    break;
                case 2:
                    str2 = y72.p(parcel, C);
                    break;
                case 3:
                    str3 = y72.p(parcel, C);
                    break;
                case 4:
                    str4 = y72.p(parcel, C);
                    break;
                case 5:
                    uri = (Uri) y72.o(parcel, C, Uri.CREATOR);
                    break;
                case 6:
                    str5 = y72.p(parcel, C);
                    break;
                case 7:
                    str6 = y72.p(parcel, C);
                    break;
                case 8:
                    str7 = y72.p(parcel, C);
                    break;
                case 9:
                    publicKeyCredential = (PublicKeyCredential) y72.o(parcel, C, PublicKeyCredential.CREATOR);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new SignInCredential(str, str2, str3, str4, uri, str5, str6, str7, publicKeyCredential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SignInCredential[i];
    }
}
