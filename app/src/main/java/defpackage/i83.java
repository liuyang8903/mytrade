package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.MethodInvocation;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i83 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        String str = null;
        String str2 = null;
        long j = 0;
        long j2 = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    i = y72.E(parcel, C);
                    break;
                case 2:
                    i2 = y72.E(parcel, C);
                    break;
                case 3:
                    i3 = y72.E(parcel, C);
                    break;
                case 4:
                    j = y72.G(parcel, C);
                    break;
                case 5:
                    j2 = y72.G(parcel, C);
                    break;
                case 6:
                    str = y72.p(parcel, C);
                    break;
                case 7:
                    str2 = y72.p(parcel, C);
                    break;
                case 8:
                    i4 = y72.E(parcel, C);
                    break;
                case 9:
                    i5 = y72.E(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new MethodInvocation(i, i2, i3, j, j2, str, str2, i4, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new MethodInvocation[i];
    }
}
