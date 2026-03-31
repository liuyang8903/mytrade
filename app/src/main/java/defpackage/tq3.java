package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tq3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int L = oi2.L(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < L) {
            int C = oi2.C(parcel);
            if (oi2.v(C) != 1) {
                oi2.K(parcel, C);
            } else {
                pendingIntent = (PendingIntent) oi2.o(parcel, C, PendingIntent.CREATOR);
            }
        }
        oi2.u(parcel, L);
        return new SaveAccountLinkingTokenResult(pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SaveAccountLinkingTokenResult[i];
    }
}
