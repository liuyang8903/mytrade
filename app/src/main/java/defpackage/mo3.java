package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mo3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        long j2 = 0;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            switch (oi2.v(C)) {
                case 1:
                    i2 = oi2.E(parcel, C);
                    break;
                case 2:
                    i3 = oi2.E(parcel, C);
                    break;
                case 3:
                    i4 = oi2.E(parcel, C);
                    break;
                case 4:
                    j = oi2.G(parcel, C);
                    break;
                case 5:
                    j2 = oi2.G(parcel, C);
                    break;
                case 6:
                    str = oi2.p(parcel, C);
                    break;
                case 7:
                    str2 = oi2.p(parcel, C);
                    break;
                case 8:
                    i5 = oi2.E(parcel, C);
                    break;
                case 9:
                    i = oi2.E(parcel, C);
                    break;
                default:
                    oi2.K(parcel, C);
                    break;
            }
        }
        oi2.u(parcel, L);
        return new MethodInvocation(i2, i3, i4, j, j2, str, str2, i5, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
