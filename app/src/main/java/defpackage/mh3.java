package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.zzcl;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mh3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = y72.L(parcel);
        long j = 0;
        long j2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        String str4 = null;
        boolean z = false;
        while (parcel.dataPosition() < L) {
            int C = y72.C(parcel);
            switch (y72.v(C)) {
                case 1:
                    j = y72.G(parcel, C);
                    break;
                case 2:
                    j2 = y72.G(parcel, C);
                    break;
                case 3:
                    z = y72.w(parcel, C);
                    break;
                case 4:
                    str = y72.p(parcel, C);
                    break;
                case 5:
                    str2 = y72.p(parcel, C);
                    break;
                case 6:
                    str3 = y72.p(parcel, C);
                    break;
                case 7:
                    bundle = y72.f(parcel, C);
                    break;
                case 8:
                    str4 = y72.p(parcel, C);
                    break;
                default:
                    y72.K(parcel, C);
                    break;
            }
        }
        y72.u(parcel, L);
        return new zzcl(j, j2, z, str, str2, str3, bundle, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzcl[i];
    }
}
