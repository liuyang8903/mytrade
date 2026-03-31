package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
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
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        long j = 0;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    i = oi2.E(parcel, C);
                    break;
                case 2:
                    str = oi2.p(parcel, C);
                    break;
                case 3:
                    str2 = oi2.p(parcel, C);
                    break;
                case 4:
                    str3 = oi2.p(parcel, C);
                    break;
                case 5:
                    str4 = oi2.p(parcel, C);
                    break;
                case 6:
                    uri = (Uri) oi2.o(parcel, C, Uri.CREATOR);
                    break;
                case 7:
                    str5 = oi2.p(parcel, C);
                    break;
                case 8:
                    j = oi2.G(parcel, C);
                    break;
                case 9:
                    str6 = oi2.p(parcel, C);
                    break;
                case 10:
                    arrayList = oi2.t(parcel, C, Scope.CREATOR);
                    break;
                case 11:
                    str7 = oi2.p(parcel, C);
                    break;
                case 12:
                    str8 = oi2.p(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new GoogleSignInAccount(i, str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
