package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tl3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        String str = null;
        int i = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            int v = oi2.v(C);
            if (v == 1) {
                i = oi2.E(parcel, C);
            } else if (v != 2) {
                oi2.K(parcel, C);
            } else {
                str = oi2.p(parcel, C);
            }
        }
        oi2.u(parcel, L);
        return new ClientIdentity(i, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ClientIdentity[i];
    }
}
