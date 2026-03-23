package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import defpackage.y72;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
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
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        long j = 0;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    break;
                case 2:
                    str = y72.p(parcel, C);
                    break;
                case 3:
                    str2 = y72.p(parcel, C);
                    break;
                case 4:
                    str3 = y72.p(parcel, C);
                    break;
                case 5:
                    str4 = y72.p(parcel, C);
                    break;
                case 6:
                    uri = (Uri) y72.o(parcel, C, Uri.CREATOR);
                    break;
                case 7:
                    str5 = y72.p(parcel, C);
                    break;
                case 8:
                    j = y72.G(parcel, C);
                    break;
                case 9:
                    str6 = y72.p(parcel, C);
                    break;
                case 10:
                    arrayList = y72.t(parcel, C, Scope.CREATOR);
                    break;
                case 11:
                    str7 = y72.p(parcel, C);
                    break;
                case 12:
                    str8 = y72.p(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new GoogleSignInAccount(i, str, str2, str3, str4, uri, str5, j, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
