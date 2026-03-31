package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.oi2;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        Integer num = null;
        Double d = null;
        Uri uri = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ChannelIdValue channelIdValue = null;
        String str = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 2:
                    num = oi2.F(parcel, C);
                    break;
                case 3:
                    d = oi2.z(parcel, C);
                    break;
                case 4:
                    uri = (Uri) oi2.o(parcel, C, Uri.CREATOR);
                    break;
                case 5:
                    arrayList = oi2.t(parcel, C, RegisterRequest.CREATOR);
                    break;
                case 6:
                    arrayList2 = oi2.t(parcel, C, RegisteredKey.CREATOR);
                    break;
                case 7:
                    channelIdValue = (ChannelIdValue) oi2.o(parcel, C, ChannelIdValue.CREATOR);
                    break;
                case 8:
                    str = oi2.p(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new RegisterRequestParams(num, d, uri, arrayList, arrayList2, channelIdValue, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RegisterRequestParams[i];
    }
}
